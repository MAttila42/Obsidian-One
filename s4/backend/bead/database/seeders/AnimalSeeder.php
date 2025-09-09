<?php

namespace Database\Seeders;

use App\Models\Animal;
use App\Models\Enclosure;
use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;

class AnimalSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        $species = [
            'cow' => 0,
            'sheep' => 0,
            'goat' => 0,
            'chicken' => 0,
            'duck' => 0,
            'pig' => 0,
            'lion' => 1,
            'tiger' => 1,
            'bear' => 1,
            'wolf' => 1,
            'fox' => 1,
        ];
        $enclosures = Enclosure::all();
        foreach ($enclosures as $enclosure) {
            $is_predator = random_int(0, 1);
            for ($i = 0; $i < random_int(1, $enclosure->limit); $i++) {
                Animal::factory()
                    ->for($enclosure)
                    ->create([
                        'species' => array_rand(array_filter($species, function ($value) use ($is_predator) {
                            return $value == $is_predator;
                        })),
                        'is_predator' => $is_predator,
                    ]);
            }
        }
    }
}
