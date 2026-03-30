# 🥐 Bake and Sell Tycoon

## 📖 Overview

**Bake and Sell Tycoon** is a Java-based web simulation that challenges players to run a successful bakery business.  
The project serves as a practical demonstration of **Data Structures and Algorithms (DSA)**, specifically utilizing **Queues** to manage real-time production and order fulfillment.  
Players must manage their revenue, purchase ingredients, bake items according to recipes, and serve customers before they lose patience.  

---

## ✨ Features

- **Real-time Queue Management**: 
  - **Baking Queue**: Items in production are processed in a FIFO (First-In, First-Out) manner.
  - **Order Queue**: Customer orders arrive dynamically and must be served within a strict time limit.
- **Dynamic Economy & Bankruptcy System**: 
  - Earn revenue by selling baked goods.
  - Fail to serve orders on time and face penalties.
  - If revenue drops to zero, the business goes bankrupt (inventory and shop items are cleared).
- **Ingredient & Inventory System**: 
  - Purchase ingredients (Flour, Sugar, Butter, etc.) from the store.
  - Track stock levels to ensure production never stops.
- **Recipe-Based Production**: 
  - 8 unique bakery items (Bread, Sponge Cake, Muffins, etc.) with specific ingredient requirements and baking times.
- **User Authentication**: Secure signup and login system to save progress (Revenue and Inventory).
- **Interactive Web Interface**: Clean UI built with JSP and CSS, featuring a dashboard, production area, and store.

---

## ⚙️ How It Works

1. **Setup**: The user signs up and starts with a base revenue of $100.
2. **Restock**: Visit the **Ingredient Store** to buy raw materials based on their unit price.
3. **Bake**: Go to the **Production Area**, select a bakery item, and start baking. The item is added to the **Baking Queue**.
4. **Queue Processing**: A background processor handles the baking time. Once finished, items move to the **Bakery Shop** inventory.
5. **Serve**: Monitor the **Order Queue**. As orders appear, check if you have the items in stock to "Serve" them.
6. **Revenue & Penalties**:
   - **Successful Sale**: Receive the selling price as revenue.
   - **Time Penalty**: If an order expires, a portion of the selling price is deducted.
   - **Bankruptcy**: If revenue hits $0, the game resets.

---

## 🚀 **How to Run**

### Prerequisites
- **Java JDK 8 or higher**
- **Apache Tomcat 9.0+**
- **Eclipse IDE for Enterprise Java Developers**
- **MySQL** (Execute `schema.sql` to set up tables)

### Steps
1. Clone the repository to your local machine.
2. Import the project into Eclipse as an **Existing Project**.
3. Configure your database connection in `src/main/java/util/DBConnection.java`.
4. Right-click the project → **Run As** → **Run on Server**.
5. Select your Tomcat server and click **Finish**.

---

## 📂 Repository Structure

```
bake-and-sell-tycoon/
├── src/
│   └── main/
│       ├── java/
│       │   ├── controller/                 [Servlets handling user requests]
│       │   ├── dao/                        [Database Access Objects]
│       │   ├── model/                      [POJOs: User, Order, Ingredient, etc.]
│       │   ├── service/                    [Business logic & Queue implementations]
│       │   └── util/                       [DB connection & Queue processors]
│       └── webapp/
│           ├── pages/                      [JSP files for UI]
│           ├── images/                     [Project assets]
│           └── index.jsp                   [Landing page]
├── schema.sql                              [Database schema and seed data]
├── .project / .classpath / .settings       [Eclipse configuration files and folder]
└── README.md                               [Project documentation]
```

---

## 🔒 Reuse & Contribution

This project is provided publicly **for portfolio and demonstration purposes only**. You may **not copy, modify, redistribute, or use** this code **without my explicit permission**.

If you’d like to request permission, please contact me at: [hafizmuhammadasimofficial@gmail.com](mailto:hafizmuhammadasimofficial@gmail.com)

---
## 👤 Author

**Asim**
