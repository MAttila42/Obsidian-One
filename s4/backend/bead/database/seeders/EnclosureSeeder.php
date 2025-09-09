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
        for ($i = 0; $i < 10; $i++) {
            Enclosure::factory()
                ->hasAttached(User::all()->random(3))
                ->create();
            Enclosure::factory()
                ->hasAttached(User::find(2))
                ->create([
                    'name' => 'My Enclosure ' . fake()->unique()->word(),
                    'limit' => fake()->numberBetween(10, 20),
                    'feeding_at' => now()->addHour()->addMinutes(fake()->numberBetween(1, 59)),
                ]);
        }
    }
}
