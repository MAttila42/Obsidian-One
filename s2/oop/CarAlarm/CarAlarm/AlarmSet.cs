using System.Text;

namespace CarAlarm;

public abstract class AlarmState
{
	protected AlarmSet alarmSet;
	
	protected AlarmState(AlarmSet alarmSet)
	{
		this.alarmSet = alarmSet;
	}

	public virtual AlarmState Transition(Signal _) => this;
}

public class Passive : AlarmState
{
	private static Passive instance = null;

	private Passive(AlarmSet alarmSet) : base(alarmSet) { }

	public static Passive Instance(AlarmSet alarmSet) =>
		instance ??= new(alarmSet);
}

public class Active : AlarmState
{
	private static Active instance = null;

	private Active(AlarmSet alarmSet) : base(alarmSet) { }

	public static Active Instance(AlarmSet alarmSet) =>
		instance ??= new(alarmSet);

	public override AlarmState Transition(Signal signal)
	{
		if (signal == Signal.Opened || signal == Signal.Motion)
			return Alert.Instance(this.alarmSet);
		return this;
	}
}

public class Alert : AlarmState
{
	private static Alert instance = null;

	private Alert(AlarmSet alarmSet) : base(alarmSet) { }

	public static Alert Instance(AlarmSet alarmSet) =>
		instance ??= new(alarmSet);
}

public class AlarmSet : StateMachine.StateMachine<Signal>
{
	private AlarmState currentState;

	public Door[] Doors { get; private set; }
	public Sensor Sensor {  get; private set; }

	public AlarmSet(Sensor sensor, Door[] doors) :
		base(Signal.None, Signal.Final)
	{
		currentState = Passive.Instance(this);
		Sensor = sensor;
		Doors = doors;

		Sensor.Control(this);
		foreach (Door door in Doors)
			door.Control(this);
		
		Start();
	}

	public bool AllDoorsClosed() =>
		Doors.All(d => d.CurrentState == Door.DoorState.Opened);

	public void TurnOn()
	{
		if (AllDoorsClosed())
		{
			this.currentState = Active.Instance(this);
			Sensor.Send(Signal.Activate);
		}
	}

	public void TurnOff()
	{
		this.currentState = Passive.Instance(this);
		Sensor.Send(Signal.Deactivate);
	}

	protected override void Transition(Signal signal) =>
		this.currentState = this.currentState.Transition(signal);

	public override string ToString()
	{
		StringBuilder sr = new();
		sr.Append("alarm is ");
		if (this.currentState == Active.Instance(this))
			sr.Append("active");
		else if (this.currentState == Passive.Instance(this))
			sr.Append("passive");
		else
			sr.Append("beeping");
		return sr.ToString();
	}
}
