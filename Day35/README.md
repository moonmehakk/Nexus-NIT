# Day 35 – Understanding and Using the ping Command in Linux
## June 12th, 2026

### Lab Summary

In this practice lab, I learned how to use the `ping` command to test network connectivity and troubleshoot network-related issues in Linux. I explored how ping works using ICMP (Internet Control Message Protocol) and learned how to verify Internet access by pinging both hostnames and IP addresses. I practiced stopping a running ping process using `Ctrl + C`, sending a specific number of packets with the `-c` option, adjusting packet intervals with the `-i` option, and displaying summary statistics using the `-q` option.

I also learned how to test DNS resolution by pinging a hostname and observing how it resolves to an IP address. Additionally, I verified the functionality of the local TCP/IP stack using loopback addresses such as `127.0.0.1`, `::1`, and `localhost`. This lab helped me understand how network administrators use ping as a basic but powerful troubleshooting tool for diagnosing connectivity and networking issues.

### Key Concepts Learned

- Understanding the purpose of the `ping` command
- Using ICMP to test connectivity
- Testing Internet access and DNS resolution
- Sending a fixed number of packets using `-c`
- Adjusting packet intervals using `-i`
- Displaying summary statistics using `-q`
- Testing IPv4 and IPv6 loopback interfaces
- Stopping running processes with `Ctrl + C`
- Viewing available ping options using `ping --help`

### Commands Practiced

```bash
ping google.com
ping 8.8.8.8
ping -c 4 google.com
ping -c 1 google.com
ping -i 4 google.com
ping -i 0.5 google.com
ping -c 10 -q google.com
ping 127.0.0.1
ping ::1
ping localhost
ping --help