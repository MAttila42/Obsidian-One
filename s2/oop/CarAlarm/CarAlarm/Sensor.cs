namespace CarAlarm;

public abstract class SensorState
{
	protected Sensor sensor;

	protected SensorState(Sensor sensor)
	{
		this.sensor = sensor;
	}

	public virtual SensorState Transition(Signal signal) => this;
}

public class Asleep : SensorState
{
	private static Asleep instance = null;

	private Asleep(Sensor sensor) : base(sensor) { }

	public static Asleep Instance(Sensor sensor) =>
		instance ??= new(sensor);

	public override SensorState Transition(Signal signal)
	{
		if (signal == Signal.Activate)
			return Awake.Instance(this.sensor);
		else
			return this;
	}
}

public class Awake : SensorState
{
	private static Awake instance = null;

	private Awake(Sensor sensor) : base(sensor) { }

	public static Awake Instance(Sensor sensor) =>
		instance ??= new(sensor);

	public override SensorState Transition(Signal signal)
	{
		if (signal == Signal.Deactivate)
			return Asleep.Instance(this.sensor);
		if (signal == Signal.Motion)
			this.sensor.AlarmSet.Send(Signal.Motion);
		return this;
	}
}

public class Sensor : StateMachine.StateMachine<Signal>
{
	private SensorState currentState;

	public AlarmSet AlarmSet { get; private set; }

	public Sensor() : base(Signal.None, Signal.Final)
	{
		this.currentState = Asleep.Instance(this);
		Start();
	}

	public void Control(AlarmSet alarmSet) =>
		AlarmSet = alarmSet;

	protected override void Transition(Signal signal) =>
		this.currentState = this.currentState.Transition(signal);

	public override string ToString() =>
		$"sensor is {(Awake.Instance(this) == this.currentState ? "active" : "passive")}";
}
