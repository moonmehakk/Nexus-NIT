# Day 31 – Login Process, systemd, Shells and Initialization Files

**Date:** 8th June 2026

## Overview

Today I learned how the Linux login process works, how `systemd` starts as PID 1, how shells are launched, and how initialization files configure the user environment. I also explored the PATH variable and created a custom command using Bash.

---

## Task 1 – Verify systemd (PID 1)

Command used:

```bash
ps 1
```

This command showed the first process running on the system. I learned that `systemd` is responsible for starting and managing system services.

### Screenshot 1

```markdown
![PID 1 - systemd](images/31t1.png)
```

---

## Task 2 – Identify Current Shell

Commands used:

```bash
echo $SHELL
shopt login_shell
echo $$
ps $$
```

I learned:

* My current shell is Bash.
* Every process has a PID.
* Login shells are displayed as `-bash`.

### Screenshot 2

```markdown
![Current Shell Information](images/31t2.png)
```

---

## Task 3 – Understand Process Hierarchy

Commands used:

```bash
ps -fp $PPID
pstree -p $PPID
```

I observed the relationship between:

```text
systemd
 └── sshd
      └── bash
```

This helped me understand parent and child processes.

### Screenshot 3

```markdown
![Process Tree](images/31t3.png)
```

---

## Task 4 – Examine Initialization Files

Commands used:

```bash
ls -l /etc/profile
ls -l /etc/bashrc
ls -la ~ | grep bash
```

I learned about:

### Global Files

```text
/etc/profile
/etc/bashrc
```

### User Files

```text
~/.bash_profile
~/.bashrc
~/.bash_logout
```

These files control environment settings, aliases, and shell behavior.

---

## Task 5 – Examine PATH Variable

Commands used:

```bash
echo $PATH
whereis date
whereis uptime
whereis ls
whereis mkdir
whereis touch
```

I learned that Linux searches directories listed in PATH from left to right when executing commands.

### Screenshot 4

```markdown
![PATH Variable](images/31t4.png)
```

---

## Task 6 – Create a Custom Command

Commands used:

```bash
mkdir -p /getstuff/bin

echo -e '#!/bin/bash\necho "Success! The getstuff application is running!"' > /getstuff/bin/hello

chmod +x /getstuff/bin/hello

echo 'PATH=$PATH:/getstuff/bin ; export PATH' >> ~/.bashrc

source ~/.bashrc

hello
```

After updating the PATH variable, Linux was able to locate and execute my custom command.

### Screenshot 5

```markdown
![Custom Command Working](images/31t5.png)
```

---

# Review Questions

### 1. What is PID 1?

PID 1 is `systemd`, the first process started by the Linux kernel.

### 2. What is the role of systemd?

It manages system services, processes, and system startup.

### 3. What is the difference between PID and PPID?

* PID = Process ID
* PPID = Parent Process ID

### 4. What is a Login Shell?

The first shell started after user authentication.

### 5. What is a Non-Login Shell?

A shell started from an already active shell session.

### 6. What files are executed during login?

```text
/etc/profile
~/.bash_profile
~/.profile
```

### 7. What is the purpose of .bashrc?

To configure aliases, functions, and environment variables for interactive shells.

### 8. What is the purpose of .bash_profile?

To configure settings executed when a login shell starts.

### 9. What is the purpose of .bash_logout?

To run commands when logging out of a login shell.

### 10. What is PATH?

An environment variable that tells Linux where executable commands are located.

### 11. Why does Linux search PATH from left to right?

Linux checks each directory in PATH sequentially until it finds the command.

### 12. What command displays your shell PID?

```bash
echo $$
```

### 13. What command displays the current shell?

```bash
echo $SHELL
```

### 14. What command reloads .bashrc?

```bash
source ~/.bashrc
```

### 15. What command displays the process tree?

```bash
pstree
```

---

# Lab Summary

In this lab I learned how Linux starts the login process using `systemd`, how processes are organized using PID and PPID, and the difference between Login and Non-Login shells. I explored Bash initialization files such as `.bashrc`, `.bash_profile`, and `.bash_logout`, and learned how the PATH variable helps Linux locate commands. The most interesting activity was creating my own custom command and making it available system-wide through PATH configuration.
