 **Lab 5 Reflection**

1. Power of Interface
No changes needed in App.java or SmartphoneService when switching from ArrayList to HashMap.
Both implement IRepository, proving decoupling through interfaces.

2. O(n) vs O(1)
ArrayList: O(n) - loops through all items
HashMap: O(1) - direct lookup by key
HashMap is faster for large datasets, but UI code stays identical.

3. Production vs Development
MySQL: Persistent data (survives restarts)
RAM/H2: Volatile data (lost on restart)
Production needs MySQL for data persistence.

4. Manual IoC
All 'new' keywords moved to Main.java (single wiring location). 
Spring Boot automates this with Service and Repository annotations.

5. Single Responsibility
SmartphoneService handles all business logic. App.java only handles UI. 
Could reuse Service layer for mobile app without changes.