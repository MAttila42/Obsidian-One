// Ezt a komponenst ne változtasd meg!
export function EventIcon({handleClick, icon}){
    return (
        <div onClick={handleClick} className="flex cursor-pointer size-14 text-4xl hover:shadow-lg hover:scale-105 transition-shadow transition-translate active:scale-[103%] select-none active:bg-indigo-300 rounded-md items-center justify-center p-4 bg-indigo-200">
            {icon}
        </div>
    )
}