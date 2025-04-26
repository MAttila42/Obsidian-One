<?php

use App\Http\Controllers\EnclosureController;
use App\Http\Controllers\ProfileController;
use App\Models\Animal;
use App\Models\Enclosure;
use Carbon\Carbon;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Route;

Route::get('/dashboard', function () {
    return view('dashboard');
})->middleware(['auth', 'verified'])->name('dashboard');

Route::middleware('auth')->group(function () {
    Route::get('/', function () {
        return view('index', [
            'enclosure_count' => Enclosure::count(),
            'animal_count' => Animal::count(),
            'my_enclosures' => Auth::user()->enclosures->filter(function ($enclosure) {
                $t = Carbon::parse($enclosure->feeding_at);
                $time = (int) $t->format('H') * 60 + (int) $t->format('i');
                $now = (int) now()->format('H') * 60 + (int) now()->format('i');
                return $time >= $now;
            })->sortBy(function ($enclosure) {
                $t = Carbon::parse($enclosure->feeding_at);
                $time = (int) $t->format('H') * 60 + (int) $t->format('i');
                return $time;
            }),
        ]);
    });

    Route::resource('enclosures', EnclosureController::class);

    Route::get('/profile', [ProfileController::class, 'edit'])->name('profile.edit');
    Route::patch('/profile', [ProfileController::class, 'update'])->name('profile.update');
    Route::delete('/profile', [ProfileController::class, 'destroy'])->name('profile.destroy');
});

require __DIR__ . '/auth.php';
