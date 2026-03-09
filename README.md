# 🍕 Pizza Billing System (Java OOP)

A simple **Java console-based Pizza Billing System** built using **Object-Oriented Programming (OOP)** concepts such as **classes, inheritance, encapsulation, and method overriding**.

This program allows users to select:

* Veg or Non-Veg pizza
* Extra cheese
* Extra toppings
* Takeaway option

It then calculates and prints the **final bill**.

---

## 🚀 Features

* Supports **Veg and Non-Veg pizzas**
* Option to add:

  * Extra Cheese (+₹100)
  * Extra Toppings (+₹150)
* **Takeaway packaging** option (+₹20)
* **Deluxe Pizza** automatically includes:

  * Extra cheese
  * Extra toppings
* Simple **console-based user interaction**

---

## 🧱 Project Structure

```
PizzaBillingSystem
│
├── Main.java
├── Pizza.java
└── DeluxPizza.java
```

### 1️⃣ Main.java

Handles:

* User input
* Pizza selection
* Takeaway option
* Bill generation

### 2️⃣ Pizza.java

Base class representing a normal pizza.

**Attributes**

* `price`
* `extraCheesePrice`
* `extraToppingsPrice`
* `parcel`
* `veg`

**Methods**

* `addExtraCheese()`
* `addExtraToppings()`
* `takeAway()`
* `getBill()`

### 3️⃣ DeluxPizza.java

Child class that **extends Pizza**.

* Automatically adds **extra cheese** and **extra toppings**
* Demonstrates **inheritance**

---

## 💰 Pricing

| Item           | Price |
| -------------- | ----- |
| Veg Pizza      | ₹300  |
| Non-Veg Pizza  | ₹400  |
| Extra Cheese   | ₹100  |
| Extra Toppings | ₹150  |
| Takeaway       | ₹20   |

---

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/pizza-billing-system.git
```

### 2. Navigate to the folder

```bash
cd pizza-billing-system
```

### 3. Compile the program

```bash
javac Main.java
```

### 4. Run the program

```bash
java Main
```

---

## 🖥 Example Output

```
Is the pizza veg? (y/n): y
Do you want to take away i.e 20 rupee (y/n): y
420
```

---

## 📚 Concepts Used

* Object-Oriented Programming (OOP)
* Inheritance
* Constructor chaining
* Encapsulation
* Java Scanner for user input

---

## 🎯 Future Improvements

* Support **multiple pizza orders**
* Generate **detailed bill receipt**
* Add **different pizza sizes**

---

## 👨‍💻 Author

Developed as a practice project to understand **Java OOP concepts**.
