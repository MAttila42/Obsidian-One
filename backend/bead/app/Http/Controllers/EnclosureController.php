<?php

namespace App\Http\Controllers;

use App\Models\Enclosure;
use Illuminate\Support\Facades\Auth;
use Illuminate\Http\Request;

class EnclosureController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $enclosures = Enclosure::all()->toQuery();
        if (!Auth::user()->admin) {
            $enclosures = Auth::user()->enclosures->toQuery();
        }
        $enclosures = $enclosures->orderByRaw('LOWER(name)')->paginate(5);

        return view('enclosures.index', [
            'enclosures' => $enclosures,
        ]);
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        //
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(Request $request)
    {
        //
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $enclosure = Enclosure::findOrFail($id);

        if (!Auth::user()->enclosures->contains($enclosure) && !Auth::user()->admin) {
            abort(401);
        }

        return view('enclosures.enclosure', [
            'enclosure' => $enclosure,
            'animals' => $enclosure->animals()->orderBy('species')->orderBy('born_at')->get(),
        ]);
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Enclosure $enclosure)
    {
        //
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, Enclosure $enclosure)
    {
        //
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        $enclosure = Enclosure::findOrFail($id);

        if (!Auth::user()->admin) {
            abort(401);
        }

        $enclosure->animals()->each(function ($animal) {
            $animal->delete();
        });
        $enclosure->users()->each(function ($user) use ($enclosure) {
            $user->enclosures()->detach($enclosure);
        });
        $enclosure->delete();

        return redirect()->route('enclosures.index');
    }
}
