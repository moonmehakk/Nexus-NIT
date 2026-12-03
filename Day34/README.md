# Day 34 – Creating, Managing and Deleting Aliases in Linux

## June 11th, 2026

## Objective

In this lab, I learned how to create, manage, and delete aliases in Linux. Aliases help simplify long commands, improve productivity, and reduce typing errors by creating custom shortcut commands.

---

# Task 1 – View Existing Aliases

Command used:

```bash
alias
```

### Screenshot

![Task 1](34t1.png)

### Observation

* Displayed all existing aliases configured on the system.
* Learned that Linux distributions often include default aliases such as `ll`, `la`, and `l`.

---

# Task 2 – Create a Temporary Alias

Command used:

```bash
alias lh='ls -l /root'
alias
```

### Screenshot

![Task 2](34t2.png)

### Observation

* Successfully created a temporary alias named `lh`.
* Verified that the alias appeared in the alias list.

---

# Task 3 – Use a Temporary Alias

Command used:

```bash
lh
```

### Screenshot

![Task 3](34t3.png)

### Observation

* The alias executed the command `ls -l /root`.
* Displayed the contents of the `/root` directory.
* Confirmed that aliases save time by shortening commands.

---

# Task 4 – Create Additional Temporary Aliases

Commands used:

```bash
alias mydate='date'
alias myuser='whoami'
alias myhost='hostname'
alias myup='uptime'

mydate
myuser
myhost
myup
```

### Screenshot

![Task 4](34t4.png)

### Observation

* Created multiple useful aliases.
* Tested each alias successfully.
* Learned how administrators can customize commands for daily tasks.

---

# Task 5 – Delete a Temporary Alias

Commands used:

```bash
unalias lh
alias
lh
```

### Screenshot

![Task 5](34t5.png)

### Observation

* Removed the temporary alias successfully.
* Confirmed that the alias no longer existed.
* Received a command not found message when attempting to run it again.

---

# Task 6 – Create a Permanent Alias

Commands used:

```bash
vi ~/.bashrc
```

Added:

```bash
alias llroot='ls -l /root'
```

Reloaded:

```bash
source ~/.bashrc
alias
llroot
```

### Screenshot

![Task 6](34t6.png)

### Observation

* Added a permanent alias to `.bashrc`.
* Reloaded the shell configuration.
* Verified that the alias worked successfully.

---

# Task 7 – Administrator Aliases

Commands used:

```bash
alias mylogs='ls -l /var/log'
alias mydisk='df -h'
alias mymem='free -h'
alias myproc='ps -ef'

mylogs
mydisk
mymem
myproc
```

### Screenshot

![Task 7](34t7.png)

### Observation

* Created useful administrator shortcuts.
* Learned how aliases can simplify system administration tasks.

---

# Lab Summary

In this lab, I learned how aliases can simplify Linux command usage by creating shortcut commands. I practiced creating temporary aliases, deleting them, creating permanent aliases using the `.bashrc` file, and reloading shell configurations using `source ~/.bashrc`. I also created useful administrator aliases for common system management tasks. This lab demonstrated how aliases improve efficiency and reduce typing effort in Linux administration.

## Key Lesson

```text
Aliases help Linux administrators work faster, reduce typing mistakes, and improve productivity.
```

---

# Review Answers

### 1. What is an Alias?

An alias is a shortcut name for a command.

### 2. Why are aliases useful?

They simplify long commands and improve productivity.

### 3. What command displays all aliases?

```bash
alias
```

### 4. What command creates an alias?

```bash
alias name='command'
```

### 5. What command removes an alias?

```bash
unalias alias_name
```

### 6. What is the difference between temporary and permanent aliases?

Temporary aliases exist only during the current session, while permanent aliases remain after logout and reboot.

### 7. Which file stores permanent aliases?

```text
~/.bashrc
```

### 8. What does source ~/.bashrc do?

It reloads the Bash configuration without logging out.

### 9. Why should Linux Administrators use aliases?

To improve efficiency and reduce repetitive typing.

### 10. Give three useful aliases.

```bash
alias mylogs='ls -l /var/log'
alias mydisk='df -h'
alias mymem='free -h'
```

---

# End of Lab

🐧 Happy Learning Linux Administration!
