# Java RMI Bank Service - Exercise 12

Files:
- `BankService.java` - remote interface
- `BankServiceImpl.java` - remote implementation
- `BankServer.java` - server that starts RMI registry and binds service
- `BankClient.java` - interactive client

Compile (PowerShell):

```powershell
cd "c:/Users/deols/OneDrive/Desktop/CS 31 Java/Exercise 12"
javac -d . *.java
```

Run the server (it creates the registry on port 1099). The server will stay running
and you can stop it by typing `exit` and pressing Enter:

```powershell
java BankServer
# then type "exit" and press Enter in the server terminal to stop
```

In a separate terminal, run the client:

```powershell
java BankClient
```

Usage:
-Choose `1` to show current balance
-Choose `2` to deposit (enter a positive number)
-Choose `3` to withdraw (enter a positive number)
-Choose `4` to exit
