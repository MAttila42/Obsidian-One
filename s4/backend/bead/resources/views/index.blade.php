<?php
use Carbon\Carbon;
?>

<x-app-layout>
    <x-slot name="header">
        <h2 class="font-semibold text-xl text-gray-800 leading-tight">
            Főoldal
        </h2>
    </x-slot>

    <div class="py-12">
        <div class="flex flex-col gap-3 max-w-7xl mx-auto sm:px-6 lg:px-8">
            <div class="bg-white overflow-hidden shadow-sm sm:rounded-lg">
                <div class="p-6 text-gray-900">
                    <h1 class="text-xl mb-2">
                        Üdvözöllek ezen a ✨Laravel✨ beadandó oldalon!
                    </h1>
                    <p>
                        Kifutók száma: <span class="font-bold">{{ $enclosure_count }}</span>
                    </p>
                    <p>
                        Állatok száma: <span class="font-bold">{{ $animal_count }}</span>
                    </p>
                </div>
            </div>
            @foreach ($my_enclosures as $enclosure)
                <div class="bg-white overflow-hidden shadow-sm sm:rounded-lg">
                    <div class="p-6 text-gray-900">
                        <h2 class="text-xl">
                            Kifutó neve: <span class="font-bold">{{ $enclosure->name }}</span>
                        </h2>
                        <p>Etetési idő: {{ Carbon::parse($enclosure->feeding_at)->format('H:i') }}</p>
                    </div>
                </div>
            @endforeach
        </div>
    </div>
</x-app-layout>
