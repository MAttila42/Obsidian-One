<x-app-layout>
    <x-slot name="header">
        <h2 class="font-semibold text-xl text-gray-800 leading-tight">
            Kifutó {{ $enclosure->name }}
        </h2>
    </x-slot>

    <div class="py-12">
        <div class="flex flex-col gap-3 max-w-7xl mx-auto sm:px-6 lg:px-8">
            @if (!$animals->isEmpty() && $animals[0]->is_predator)
                <div class="bg-red-300 overflow-hidden shadow-sm sm:rounded-lg">
                    <div class="p-6 text-gray-900">
                        <h2 class="text-xl">
                            <span class="font-bold">Vigyázat!</span> Ebben a kifutóban ragadozó állatok találhatóak!
                        </h2>
                    </div>
                </div>
            @endif
            <div class="bg-white overflow-hidden shadow-sm sm:rounded-lg">
                <div class="p-6 text-gray-900">
                    <h2 class="text-xl">
                        Kihasználtság: <span
                            class="font-bold">{{ count($enclosure->animals) }}/{{ $enclosure->limit }}</span>
                    </h2>
                </div>
            </div>
            @foreach ($animals as $animal)
                <div class="flex justify-between items-center bg-white overflow-hidden shadow-sm sm:rounded-lg">
                    <div class="flex flex-col justify-between items-start p-6 text-gray-900 h-56">
                        <div>
                            <h2 class="text-xl font-bold">
                                {{ $animal->name }}
                            </h2>
                            <p>
                                Faj: <span class="font-bold">{{ $animal->species }}</span>
                            </p>
                            <p>
                                Születési idő: <span class="font-bold">{{ $animal->born_at }}</span>
                            </p>
                        </div>
                        @if (Auth::user()->admin)
                            <div class="flex gap-3">
                                <button class="bg-orange-300 text-white font-bold py-2 px-4 rounded" disabled>
                                    Szerkesztés
                                </button>
                                <form
                                    action="{{ route('animals.destroy', [
                                        'animal' => $animal->id,
                                    ]) }}"
                                    method="post" class="inline-block">
                                    @csrf
                                    @method('delete')
                                    <button class="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded">
                                        Archiválás
                                    </button>
                                </form>
                            </div>
                        @endif
                    </div>
                    <img class="w-56 h-56 object-cover"
                        src="{{ $animal->image ??'data:image/png;base64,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' }}">
                </div>
            @endforeach
        </div>
    </div>
</x-app-layout>
