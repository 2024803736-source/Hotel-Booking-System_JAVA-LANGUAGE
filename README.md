Aduh, minta maaf! Saya faham, maksud anda mahu teks biasa markdown yang sedia untuk disalin (*copy-paste*) bulat-bulat tanpa ia terperangkap di dalam satu lagi kotak kod pembungkus.

Berikut adalah teks penuh `README.md` tersebut. Anda boleh terus sorot (*highlight*) dari tajuk utama hinggalah ke baris paling bawah, salin, dan tampal terus ke dalam fail `README.md` anda:

---

# Java-Based Hospitality Resource & Booking Management System 🏨

## 📌 Overview

A pure Object-Oriented Programming (OOP) Java terminal application engineered to simulate real-time hotel room reservations, dynamic inventory state tracking, and analytical revenue mapping. The system models complex hospitality workflows via structural inheritance hierarchies, encapsulating business rules entirely within high-performance core data structures.

Built with a focus on strict runtime memory integrity, dynamic polymorphic data routing, and structural data persistence via text-based storage streams.

---

## 🚀 Core Features & OOP Architecture

* **Robust Inheritance & Polymorphic Design:** Employs an abstract `Room` base class subclassed into distinct `Regular` and `Suite` computational blueprints to enforce dry and clean object definitions.
* **Dynamic Multi-Type Inventory Framework:** Maps temporary room availability logs utilizing a localized Primitive Array matrix for high-speed sequential room assignments, paired with a `HashMap` registry for instantaneous key-value suite tracking.
* **Stateful Checkout Recovery Ledger:** Seamlessly logs active customer stay durations, calculates dynamic pricing schemas on the fly, and systematically releases tracking nodes back into the vacant pool upon checkout execution.
* **Flat-File Database Persistence:** Implements robust I/O streams (`Scanner` and `PrintWriter`) to serialize, backup, and load active customer data grids from persistent storage buffers (`bookings.txt`).

---

## 💻 Terminal Execution Preview

Below is the clean structural preview of the application's runtime terminal environment executing customer check-in initialization, allocation constraints, and analytical tracking loops:

```text
--- Hotel Booking System ---
1. Book a Room
2. View All Bookings
3. Update Booking
4. Remove/Check-Out Booking
5. Search Booking by Name
6. Show Revenue
7. Exit
Choose option: 1

How many rooms would you like to book? 1
Enter customer name: Siti Maisarah
Enter phone number: 60123456789
Stay duration (nights): 3

Available Suites:
- DELUXE: RM600.0
- ROYAL: RM3000.0
Available Regular Rooms: 10
Choose room type (Regular/Suite): regular
Enter your budget: 600

[SYSTEM LOG] Regular Room #200 successfully allocated under 'Budget-Friendly' tier.
Booking completed.

```

---

## 🛠️ Tech Stack & Language Specifications

* **Language & Runtime:** Java (JDK 17+)
* **Core Concepts Applied:** Encapsulation, Polymorphism, Inheritance, Object Downcasting, Input Validation Regex, Exception Handling.
* **Data Structures Utilized:** `ArrayList` (Dynamic ledger manipulation), `HashMap` (O(1) dictionary mapping), Primitive Array (Fixed memory allocation tracks).
* **Data Persistence:** I/O Text-based local serialization (`bookings.txt`).

---

## 👩‍💻 My Role & Technical Implementation (STAR Breakdown)

### **Situation**

In volatile terminal-based application engines, coordinating real-time asset availability (detecting vacant slots, tracking tier capacities, and isolating object types) requires absolute runtime memory integrity. The platform had to dynamically provision room entities to incoming customers and manage state transitions cleanly without relying on structural database automation tools, third-party libraries, or dedicated management servers.

### **Task**

The primary engineering challenge was twofold:

1. **Dynamic Category Mapping:** Safely scanning a fixed-size 10-room array for Regular rooms to assign the lowest available sequence number (`200 + i`), while concurrently mutating object references inside a `HashMap` for unique high-tier Suites to flag them as instantly unavailable (`null`).
2. **Memory Leaks & State Inversion:** Ensuring that when a customer executes a "Check-Out" sequence, the exact assigned physical asset is dynamically decoded via polymorphism and returned back to the available inventory pool without corrupting unrelated booking pointers.

### **Action & Crucial Code Implementation**

I engineered a robust, stateful resource allocator and cleanup pipeline using native Java memory controls. To prevent double-booking anomalies, I designed a predictive sequential array loop that locks slot indexes at the exact runtime location. For state recovery, I built a high-performance `releaseRoom(Room r)` module leveraging downcasting structures (`instanceof`) to dynamically analyze and restore data states back to standard parameters based on the object's original polymorphic signature.

```java
public static void releaseRoom(Room r) {
    // 1. Evaluate Abstract Entity Type Using Runtime Class Inspection
    if (r instanceof Regular) {
        // Extract mathematical offset to isolate the precise array tracking index
        int index = r.roomNumber - 200;
        if (index >= 0 && index < regularRoomSlots.length) {
            regularRoomSlots[index] = 0; // Set array slot to 0 (Vacant & available for re-booking)
            System.out.println("[SYSTEM LOG] Regular Room slot successfully cleared in memory.");
        }
    } 
    // 2. Fallback for Dynamic Dictionary Allocations
    else if (r instanceof Suite) {
        Suite s = (Suite) r; // Downcast base Room back into specific Suite layout
        // Push the suite object instance back into the global registry mapping
        suiteRooms.put(s.getSuiteName().toUpperCase(), s);
        System.out.println("[SYSTEM LOG] Suite structural node successfully restored to available HashMap.");
    }
}

```

### **Result**

* **Zero Overlap Allocation:** Eradicated memory state corruption and runtime index collision risks, maintaining a 100% accurate tracking matrix between active reservations and vacant layout pools.
* **Clean Polymorphic Structure:** Utilized pure OOP defensive coding patterns, enabling smooth operations where checked-out rooms immediately shift back to availability matrices in the same execution cycle.
* **Performant Data Inversion:** Kept data restoration complexities operating at a fast execution scale (`O(1)` for suites, and a predictable capped `O(N)` loop for regular slots).

---