import { EventIcon } from './EventIcon'
import { getIcon } from '../data/categoryIcons'

export function Events({ events, selectEvent }) {
    const weekdays = ["hétfő", "kedd", "szerda", "csütörtök", "péntek", "szombat", "vasárnap"];

    return (<div className="p-4 flex flex-col gap-4 w-1/2 min-w-96">
        {weekdays.map(weekday => (
            <div key={weekday} className="flex flex-col">

                <h2 className="text-4xl ml-1 bg-yellow-100 w-44 text-center rounded-t-md">{weekday}</h2>
                <div className="flex flex-wrap gap-4 p-4 bg-indigo-50 rounded-md">
                    {events.filter(e => e.time.split('/')[0] === weekday).map((event) => (
                        <EventIcon
                            key={event.id}
                            icon={getIcon(event.category)}
                            handleClick={() => selectEvent(event.id)}
                        />
                    ))}
                </div>
            </div>
        ))}
    </div>);
}