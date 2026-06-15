# Day 32 – Login Process, systemd, Shells and Initialization Files
## June 9th, 2026

## Objective

In this lab I practiced Linux system information commands, systemd verification, shell identification, process management, initialization files, troubleshooting commands, and backup procedures.

---

# Task 1 – Check Kernel and Operating System Version

Commands used:

```bash
uname -a
uname -r
cat /etc/os-release
```

### Screenshot

![Task 1](32t1.png)

### Findings

- Displayed kernel version information.
- Verified Linux operating system details.
- Learned how to identify system version information.

---

# Task 2 – Verify systemd is Running as PID 1

Commands used:

```bash
ps 1
ps -e
```

### Screenshot

![Task 2](32t2.png)

### Findings

- Verified that `systemd` is running as PID 1.
- Observed running processes on the system.
- Understood why PID 1 is important.

---

# Task 3 – Identify Current Linux Shell

Command used:

```bash
echo $SHELL
```

### Screenshot

![Task 3](32t3.png)

### Findings

- Identified the current shell being used.
- Learned the difference between various Linux shells.

---

# Task 4 – Find the PID of Your Current Shell

Commands used:

```bash
ps $$
echo $$
echo $0
```

### Screenshot

![Task 4](32t4.png)

### Findings

- Displayed the shell PID.
- Verified the shell name.
- Learned how processes are identified in Linux.

---

# Task 5 – Explore the /etc Configuration Directory

Commands used:

```bash
ls -l /etc
cd /etc
ls
```

### Screenshot

![Task 5](32t5.png)

### Findings

- Explored Linux configuration files.
- Learned the importance of the `/etc` directory.
- Identified important system configuration files.

---

# Task 6 – Read the /etc/shells File

Commands used:

```bash
cat /etc/shells
cd /etc
cat shells
```

### Screenshot

![Task 6](32t6.png)

### Findings

- Viewed available shells on the system.
- Practiced using both absolute and relative paths.

---

# Task 7 – Practice the ping Command

Commands used:

```bash
ping google.com
ping -c 5 google.com
ping 8.8.8.8
```

### Screenshot

![Task 7](32t7.png)

### Findings

- Tested network connectivity.
- Verified DNS resolution.
- Learned how to stop running processes using `Ctrl + C`.

---

# Task 8 – Global Initialization Files and Backup

Commands used:

```bash
cat /etc/profile
cat /etc/bashrc
cp -r /etc/profile /etc/profile_bak
```

### Screenshot

![Task 8](32t8.png)

### Findings

- Examined global initialization files.
- Learned the difference between login and non-login shell configuration.
- Created a backup before modifying a critical file.

---

# Lab Summary

In this lab, I learned how to check Linux kernel and operating system information, verify that systemd is running as PID 1, identify my current shell and its PID, explore important configuration files in the `/etc` directory, read the `/etc/shells` file using absolute and relative paths, test network connectivity using the `ping` command, and examine global Bash initialization files. I also learned the importance of creating backups before modifying critical system files. This lab strengthened my understanding of Linux system administration and troubleshooting fundamentals.

#NIT #Linux #SystemAdministration #DevOps #LearningLinux