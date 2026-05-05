PROJECT OVERVIEW
This project implements a train station scheduling system using custom data 
structures. The simulation manages the flow of trains through three stages:
  1. Arrival Queue (FIFO)
  2. Holding Stack (LIFO)
  3. Departure Queue (FIFO)

All events are logged in order using a custom singly-linked list

SIMULATION RULES

MENU OPTIONS
Add arriving train
   - Input: Train ID (e.g., T1, T2), arrival time (integer), priority (y/n)
   - Adds train to arrival queue and logs the event

Process next event tick
   - Executes one cycle of the scheduling logic (see SIMULATION RULES above)
   - May trigger multiple movements and log entries per tick

Show arrival queue
   - Displays all trains waiting in the arrival queue (FIFO order)
   - Shows: "FRONT -> trains -> REAR"

Show holding stack
   - Displays all trains currently held (LIFO order)
   - Shows: "TOP -> trains -> BOTTOM"

Show departure queue
   - Displays all trains ready to depart (FIFO order)
   - Shows: "FRONT -> trains -> REAR"

Print daily log
   - Displays all events in chronological order
   - Each event on its own line

Quit
   - Exits the simulator

HOW TO RUN
1. Compile all files:
   > javac *.java

2. Run the simulator:
   > java TrainStationSimulator

3. Follow the menu prompts to:
   - Add trains to the system
   - Process ticks to move trains through the station
   - View the state of each queue/stack
   - Check the event log at any time

SAMPLE RUN / EXAMPLE SESSION
INITIAL SETUP: Add 4 trains with different properties

>>> Menu option: 1
    Train ID: T1
    Arrival time: 1
    Priority: n
    Result: T1 added to arrival queue

>>> Menu option: 1
    Train ID: T2
    Arrival time: 2
    Priority: y
    Result: T2 added to arrival queue

>>> Menu option: 1
    Train ID: T3
    Arrival time: 3
    Priority: n
    Result: T3 added to arrival queue

>>> Menu option: 1
    Train ID: T4
    Arrival time: 4
    Priority: y
    Result: T4 added to arrival queue

DESIGN NOTES & KEY DECISIONS

PRIORITY CARGO IMPLEMENTATION:
   - Priority trains follow standard LIFO rules in the holding stack
   - They don't bypass other trains, but are subject to stack ordering
   - The priority flag is logged for reference but doesn't affect routing

LOGGING STRATEGY:
   - Every significant event is logged immediately
   - Timestamps are included in arrival logs
   - Log is implemented using a singly-linked list for O(1) appends

TICK BEHAVIOR:
   - One tick = one complete scheduling cycle
   - May result in multiple movements per tick
   - Depart → Load → Hold logic ensures FIFO/LIFO compliance