Calculator Client/Server

files:
- CalculatorServer.java: TCP server listening on port 5000. Accepts expressions like `5 + 4` and returns results.
- CalculatorClient.java: Simple interactive client connecting to localhost:5000.

build & run:

compile:
```
cd "c:\Users\deols\OneDrive\Desktop\CS 31 Java\Exercise 13"
javac CalculatorServer.java CalculatorClient.java
```

run server (in one terminal):
```
cd "c:\Users\deols\OneDrive\Desktop\CS 31 Java\Exercise 13"
java CalculatorServer
```

run client (in another terminal):
```
cd "c:\Users\deols\OneDrive\Desktop\CS 31 Java\Exercise 13"
java CalculatorClient
```

usage:
- enter expressions in the form: `<number> <operator> <number>` where operator is one of `+ - * /`.
- type `quit` to end the session.

examples:
- `5 + 4` -> `9`
- `10 / 0` -> `Error: Divide by zero`
- `9 & 2` -> `Error: Invalid operator`
- `hello world` -> `Error: Invalid format`
