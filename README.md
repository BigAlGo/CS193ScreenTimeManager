# CS193 Final Project : Screen Time Manager

> [!Important]
> Must be run on Windows.

This project will help people manage their screen time.

Many students, especially people with ADHD (like me), have trouble keeping to a consistent schedule that works for them. This app solves that by allowing users to customize how this works for them, like constantly reminding them of what they should be doing, or just a tool to look back at their week and see how productive they were, and they spent most of their time.

### How it works

Every time that they sit down at their computer, the program will automatically create a new screen time session file. This file is stored locally but is encrypted with a Base 64 XOR Cipher so they can't change it easily. This file will hold what they have done and for how long by reading the current process.

There will be a minimalistic GUI with options for debugging and reading graphs of what has been recorded by the software, including trend lines.

### Tech stack
 - Google's Gson (`lib/gson-2.15.0.jar`), a json file encoder and decoder.
 - Java Native Access (`lib/jna-5.19.1.jar` and `lib/jna-platform-5.9.0.jar`), Calls Windows APIs (`User32` and `Kernel32`) directly from Java for very quick for process detection.

### Data Flow Architecture

![Data Flow Diagram](System-Diagram.jpg)

### How to run
Navigate to the main folder which contains src, lib, readme, run, and system diagram

run ```run.bat```

To read the outputs, you can go to the ```data``` folder and decode the file with "PassW0rd #Safe" XOR after base 64 encryption

[Decoder Website](https://gchq.github.io/CyberChef/#recipe=From_Base64('A-Za-z0-9%2B/%3D',false,false)XOR(%7B'option':'UTF8','string':'PassW0rd%20%23Safe'%7D,'Standard',false)&input=SzBNWEVpTlJVRjU3V0hFVkh4VTFRMGxSUFZFRUJRNUdLd1FhTmpNVEZoWTVFQ1lOVFVaekxBY0xNUVlXQVhVY1VCQkpUalpEWEZWK1VRNHVleElCRUVGUkp6VVBDRFZEU1VONUFBOD0&ieol=CRLF&oeol=VT)
### RoadMap
- [X] JSON storage of data
- [X] Encryption of local data
  - [ ] ~~Full AES implementation~~
  - [X] Base 64 XOR encryption
- [X] Process detection
- [X] ~~Chromium-like~~ > All tab detection
- [X] GUI 
  - [X] Debugging
  - [ ] Looking at data
  - [ ] Graphs and trend lines
- [ ] User Settings
  - [ ] Password
- [X] ~~Automatic session starter~~ > Manual session starting
- [ ] Automatic idle detection
  - [ ] Make sure movies and videos aren't affected
- [ ] Options for the user to create their own categories and types with their respective processes.
- [ ] Options for the user to allocate time to what they want to work on
- [ ] Web interaction to be able to read from scheduling websites like Shovel, Apple Calendar, or Google Calendar.