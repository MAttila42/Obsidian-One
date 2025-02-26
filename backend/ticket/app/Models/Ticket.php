<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Relations\BelongsToMany;
use Illuminate\Database\Eloquent\Relations\HasMany;
use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Ticket extends Model
{
    /** @use HasFactory<\Database\Factories\TicketFactory> */
    use HasFactory;

    /**
     * The attributes that are mass assignable.
     *
     * @var list<string>
     */
    protected $fillable = [
        'title',
        'done',
        'priority',
    ];

    /**
     * Get the attributes that should be cast.
     *
     * @return array<string, string>
     */
    protected function casts(): array
    {
        return [
            'done' => 'boolean',
        ];
    }

    public function users(): BelongsToMany
    {
        return $this->belongsToMany(User::class)->withTimestamps();
    }

    public function owner(): BelongsToMany
    {
        return $this->belongsToMany(User::class)
            ->wherePivot(
                'owner',
                true
            )->withTimestamps();
    }

    public function notOwner(): BelongsToMany
    {
        return $this->belongsToMany(User::class)
            ->wherePivot(
                'owner',
                false
            )->withTimestamps();
    }

    public function comments(): HasMany
    {
        return $this->hasMany(Comment::class)->withTimestamps();
    }
}
