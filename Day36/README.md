# PRACTICE LAB

# Day 36 – Changing Date and Time on the Linux Command Line

## June 13th, 2026

## Objective

In this practice lab, I learned how to display, modify, and verify the system date and time in Linux. I also explored different date formats, understood the importance of accurate system time, and learned how NTP helps synchronize clocks automatically.

---

## Commands Practiced

### Display Current Date and Time

```bash
date
```

### Display Date in Different Formats

```bash
date +"%Y-%m-%d"
date +"%H:%M:%S"
date +"%A %d %B %Y %H:%M:%S"
```

### Change the System Date

```bash
date +%Y%m%d -s "20260615"
```

### Change the System Time

```bash
date +%T -s "14:30:00"
```

### Change Date and Time Together

```bash
date -s "2026-06-20 09:15:00"
```

### Verify Changes

```bash
date
uptime
```

### Check Time Synchronization

```bash
timedatectl
timedatectl status
systemctl status chronyd
chronyc sources -v
```

### View Log File Timestamps

```bash
ls -l /var/log
```

---

## What I Learned

* The `date` command displays the current system date and time.
* Linux relies on accurate time for logs, authentication, backups, certificates, and scheduled jobs.
* Date and time can be displayed in custom formats.
* System administrators can manually change the system clock when needed.
* NTP (Network Time Protocol) automatically synchronizes time with remote servers.
* Incorrect system time can cause authentication and SSL certificate errors.
* Verifying date and time is an important troubleshooting step.

---

## Review Questions and Answers

### 1. What command displays the current date and time?

```bash
date
```

### 2. Why is system time important?

It is used for logging, security, scheduling, backups, and many system services.

### 3. Which command changes only the date?

```bash
date +%Y%m%d -s "20260615"
```

### 4. Which command changes only the time?

```bash
date +%T -s "14:30:00"
```

### 5. Which command changes both date and time?

```bash
date -s "2026-06-20 09:15:00"
```

### 6. Why must a System Administrator verify changes?

To ensure the system clock was updated correctly.

### 7. What is NTP?

Network Time Protocol, used to synchronize system clocks automatically.

### 8. Why are timestamps important?

They help track events, logs, backups, and troubleshooting activities.

### 9. What problems can incorrect time cause?

* Authentication failures
* Certificate errors
* Incorrect logs
* Backup issues
* Scheduled task failures

### 10. How can you verify the current system time?

```bash
date
timedatectl
```

---

## Lab Summary

In this lab, I practiced displaying and formatting date and time information, changing the system clock, verifying modifications, and understanding the importance of time synchronization. I also learned how NTP helps maintain accurate time and why checking system time is an essential troubleshooting step for Linux administrators.

### Important Lesson

Always verify the system date and time before troubleshooting complex Linux issues because many services depend on accurate timestamps.

### Golden Rule

```text
Always Verify System Time Before Troubleshooting Complex Problems
```

---

# End of Lab

🐧 Happy Learning Linux Administration!
