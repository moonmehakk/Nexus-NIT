# Day 33 – Login Process, systemd, Shells and Initialization Files

## June 10th, 2026

## Objective

In this practice lab, I learned the importance of creating backups before making changes to Linux configuration files. I also practiced verifying backups using different methods to ensure data integrity.

---

# Task 1 – Identify Critical Configuration Files

Commands used:

```bash
ls -l /etc/profile
ls -l /etc/bashrc
```

### Screenshot

![Task 1](33t1.png)

### Findings

* Identified important Linux configuration files.
* Learned that `/etc/profile` affects login shells.
* Learned that `/etc/bashrc` affects interactive shells.
* Observed that these files are system-wide configuration files and should be modified carefully.

---

# Task 2 – Create and Verify a Backup

Commands used:

```bash
cd /etc
cp -r profile profile_bak
ls
diff profile profile_bak
md5sum profile
md5sum profile_bak
```

### Screenshot

![Task 2](33t2.png)

### Findings

* Successfully created a backup of the `/etc/profile` file.
* Verified that the backup file existed.
* Used `diff` to compare both files and confirmed they were identical.
* Used `md5sum` to verify that both files had matching hash values.
* Learned that backups should always be verified before making changes.

---

# Lab Summary

In this lab, I learned how to identify critical Linux configuration files and create backups before modifying them. I practiced using the `cp` command to create backup files, `diff` to compare file contents, and `md5sum` to verify file integrity. This lab reinforced an important Linux administration principle: always create and verify backups before making any system changes.

## Key Lesson Learned

```text
Backup First, Change Later
```

---

# Review Answers

### 1. What is the purpose of `/etc/profile`?

It provides global login shell configuration settings for all users.

### 2. What is the purpose of `/etc/bashrc`?

It provides global interactive shell configuration settings.

### 3. What command is used to create a backup?

```bash
cp
```

### 4. Why should backups be created before making changes?

To allow recovery if a mistake is made.

### 5. What does the `diff` command do?

It compares the contents of two files.

### 6. What does the `md5sum` command do?

It generates a hash value used to verify file integrity.

### 7. What does it mean when two files have the same MD5 hash?

The files are identical.

### 8. Which verification method is stronger: `diff` or `md5sum`?

`md5sum` provides stronger integrity verification.

### 9. Why is backup verification important?

It confirms that the backup was created correctly.

### 10. What is the Golden Rule of Linux Administration?

```text
Backup First, Change Later
```

---

# End of Lab

🐧 Happy Learning Linux Administration!
