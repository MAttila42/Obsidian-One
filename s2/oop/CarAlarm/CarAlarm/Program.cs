namespace CarAlarm;

class Program
{
	static void Main()
	{
		Sensor sensor = new();
		Door[] doors =
		{
			new(),
			new(),
			new(),
		};
		AlarmSet alarmSet = new(sensor, doors);

		Console.WriteLine(alarmSet);

		alarmSet.TurnOn();
		Thread.Sleep(500);
		Console.WriteLine(alarmSet);

		alarmSet.Doors[1].Open();
		Thread.Sleep(500);
		Console.WriteLine(alarmSet);

		alarmSet.TurnOff();
		Thread.Sleep(500);
		Console.WriteLine(alarmSet);

		alarmSet.TurnOn();
		Thread.Sleep(500);
		Console.WriteLine(alarmSet);

		alarmSet.Sensor.Send(Signal.Motion);
		Thread.Sleep(500);
		Console.WriteLine(alarmSet);

		alarmSet.TurnOff();
		Thread.Sleep(500);
		Console.WriteLine(alarmSet);
	}
}
