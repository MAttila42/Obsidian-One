<?php

namespace Database\Seeders;

use App\Models\Enclosure;
use App\Models\User;
use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;

class EnclosureSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        for ($i = 0; $i < 5; $i++) {
            Enclosure::factory()
                ->hasAttached(User::all()->random(3))
                ->create();
        }

        Enclosure::factory()
            ->hasAttached(User::find(1))
            ->create([
                'name' => 'My Enclosure',
                'limit' => 10,
                'feeding_at' => now()->addHour(),
            ]);
    }
}
