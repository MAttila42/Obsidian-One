namespace CarAlarm;

public class Door
{
	public enum DoorState { Closed, Opened }

	private AlarmSet alarmSet;

	public DoorState CurrentState { get; private set; }

	public void Control(AlarmSet alarmSet) =>
		this.alarmSet = alarmSet;

	public void Open()
	{
		if (CurrentState == DoorState.Closed)
		{
			CurrentState = DoorState.Opened;
			this.alarmSet.Send(Signal.Opened);
		}
	}

	public void Close() =>
		CurrentState = DoorState.Closed;
}
