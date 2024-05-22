//Author:   Gregorics Tibor
//Date:     2024.05.15.
//Title:    class of statemachine

using System.Threading;

namespace StateMachine
{
    //public abstract class State { }
    
    /*public abstract class Signal
    {
        public abstract State Transition(State state);
    }*/

    public abstract class StateMachine<Signal>
    {
        //protected State currentState;

        private readonly Thread thread;
        private readonly MyQueue<Signal> eventQueue;
        private readonly Signal finalSignal;

        public StateMachine(Signal none, Signal final)
        {
            finalSignal = final;
            eventQueue = new MyQueue<Signal>(none);
            thread = new Thread(new ThreadStart(StateMachineProcess));
        }
        public void Start()
        {
            thread.Start();
        }
        public void Send(Signal signal)
        {
            eventQueue.Enqueue(signal);
        }
        private bool _inProcess;
        private void StateMachineProcess()
        {
            _inProcess = true;
            while (_inProcess)
            {
                try
                {
                    Signal signal = eventQueue.Dequeue();
                    if (signal.Equals(finalSignal)) _inProcess = false;
                    else Transition(signal);
                }
                catch (System.InvalidOperationException) { }
            }
        }
        protected abstract void Transition(Signal signal);
    }
}
