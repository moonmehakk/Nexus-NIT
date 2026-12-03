# Day 37 – Introduction to Identity and Access Management (IAM)

## June 14th, 2026

> Learning Notes – Linux Administration & Security Fundamentals

---

# Objective

In this learning session, I studied the fundamentals of Identity and Access Management (IAM) and learned how organizations control user access to systems, applications, and resources.

---

# What is IAM?

IAM stands for:

**Identity and Access Management**

IAM is a security framework that ensures the right people have the right access to the right resources at the right time.

It helps organizations:

* Manage user identities
* Control access to systems
* Protect sensitive information
* Enforce security policies
* Reduce unauthorized access

---

# Key Components of IAM

## 1. Identity

An identity represents a user, application, or device.

Examples:

* Employee account
* Administrator account
* Service account
* Application account

---

## 2. Authentication

Authentication verifies who a user is.

Common authentication methods:

* Username and Password
* PIN
* Fingerprint
* Face Recognition
* Multi-Factor Authentication (MFA)

Example:

```text
Username: mehak
Password: ********
```

---

## 3. Authorization

Authorization determines what an authenticated user can access.

Examples:

* Read files
* Modify files
* Delete files
* Access applications
* Manage servers

---

## 4. Accounting (Auditing)

Accounting records user activities.

Examples:

* Login time
* Logout time
* Commands executed
* Files accessed

This helps administrators track user actions and investigate security incidents.

---

# Principle of Least Privilege

A user should receive only the permissions required to perform their job.

Example:

* HR users access employee records
* Developers access code repositories
* System Administrators manage servers

Users should not receive unnecessary permissions.

---

# Multi-Factor Authentication (MFA)

MFA requires more than one verification method.

Examples:

1. Password
2. Mobile Authentication Code

Benefits:

* Stronger security
* Reduced risk of account compromise
* Protection against stolen passwords

---

# Role-Based Access Control (RBAC)

RBAC assigns permissions based on job roles.

Examples:

| Role          | Permissions        |
| ------------- | ------------------ |
| User          | Basic Access       |
| Developer     | Application Access |
| Administrator | Full Access        |
| Security Team | Audit Access       |

Benefits:

* Easier management
* Improved security
* Consistent permissions

---

# IAM in Linux

Linux uses several IAM concepts:

* User Accounts
* Groups
* Permissions
* Authentication
* Sudo Privileges

Useful commands:

```bash
whoami
id
groups
passwd
sudo
```

---

# Why IAM is Important

IAM helps organizations:

* Protect sensitive data
* Prevent unauthorized access
* Meet compliance requirements
* Improve security posture
* Monitor user activities

---

# Key Takeaways

During Day 37, I learned:

* What IAM is
* The difference between Authentication and Authorization
* The importance of user identities
* How MFA improves security
* The Principle of Least Privilege
* The purpose of RBAC
* How Linux implements IAM concepts

---

# Conclusion

Identity and Access Management (IAM) is one of the most important security concepts in IT. Proper IAM implementation ensures that users receive appropriate access while protecting systems and sensitive information from unauthorized use.

#NIT #Linux #IAM #CyberSecurity #LinuxAdministration #NITPakistan
