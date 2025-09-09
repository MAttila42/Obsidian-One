<x-app-layout>
    <x-slot name="header">
        <h2 class="font-semibold text-xl text-gray-800 leading-tight">
            Kifutók
        </h2>
    </x-slot>

    <div class="py-12">
        <div class="flex flex-col gap-3 max-w-7xl mx-auto sm:px-6 lg:px-8">
            @foreach ($enclosures as $enclosure)
                <div class="flex justify-between items-center bg-white overflow-hidden shadow-sm sm:rounded-lg">
                    <div class="p-6 text-gray-900">
                        <h2 class="text-xl">
                            Kifutó neve: <span class="font-bold">{{ $enclosure->name }}</span>
                        </h2>
                        <p>Kihasználtság: {{ count($enclosure->animals) }}/{{ $enclosure->limit }}</p>
                    </div>
                    <div class="flex gap-3 p-6 text-gray-900">
                        @if (Auth::user()->admin)
                            <form
                                action="{{ route('enclosures.destroy', [
                                    'enclosure' => $enclosure->id,
                                ]) }}"
                                method="post">
                                @csrf
                                @method('delete')
                                <button class="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded">
                                    Törlés
                                </button>
                            </form>
                            <button class="bg-orange-300 text-white font-bold py-2 px-4 rounded" disabled>
                                Szerkesztés
                            </button>
                        @endif
                        <a href="{{ route('enclosures.show', [
                            'enclosure' => $enclosure->id,
                        ]) }}"
                            class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                            Megjelenítés
                        </a>
                    </div>
                </div>
            @endforeach
            {{ $enclosures->links() }}
        </div>
    </div>
</x-app-layout>
