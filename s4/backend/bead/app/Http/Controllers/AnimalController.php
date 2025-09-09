<?php

namespace App\Http\Controllers;

use App\Models\Animal;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class AnimalController extends Controller
{
    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        $animal = Animal::findOrFail($id);

        if (!Auth::user()->admin) {
            abort(401);
        }

        $animal->delete();

        return redirect()->route('enclosures.show', [
            'enclosure' => $animal->enclosure_id
        ]);
    }
}
