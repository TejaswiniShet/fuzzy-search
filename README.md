# 🔍 Fuzzy Search — Spring Boot

## 🌿 1. Overview

This project implements **Fuzzy Search** in Spring Boot.
It helps users get correct results even when the input has spelling mistakes.

Instead of exact matching, it uses:

### ✨ Levenshtein Distance

> Measures how many edits (insert, delete, replace) are required to convert one word to another.

---

## 📝 Example

```
Query : jav sprng
Result: Java Spring Boot
```

Even though the spelling is wrong, the closest match is returned.

---

## 🎯 2. Why Fuzzy Search?

### ❌ Traditional Search (Exact Match)

```
User types: jav sprng
Result: No data found
```

### ✅ Fuzzy Search (Our System)

```
User types: jav sprng
Result: Java Spring Boot
```

Small spelling mistakes are allowed.

---

## 🏗 3. Architecture

```
User ➝ REST API ➝ Fuzzy Search Logic ➝ Return Best Matches
```

---

## 🔎 4. How It Works

For every stored text, we calculate distance between:

```
User Query  ↔ Stored Text
```

Then, we return values where distance is less than or equal to the chosen threshold.

### ✔ Distance Example

| Query     | Data             | Distance | Match? |
| --------- | ---------------- | -------- | ------ |
| jav sprng | Java Spring Boot | 2        | ✅ Yes  |
| reids     | Redis Cache      | 1        | ✅ Yes  |
| mango db  | MongoDB          | 2        | ✅ Yes  |
| xyz       | Java Spring Boot | 6        | ❌ No   |

---

## 🌐 5. API Endpoint

### Request

```
GET /api/fuzzy?query=<text>&threshold=<number>
```

### Example

```
http://localhost:8080/api/fuzzy?query=jav sprng&threshold=3
```

### Response

```json
[
  "Java Spring Boot"
]
```

---

## 🛠 6. Technologies

* Java
* Spring Boot
* REST API
* Maven

---

## ▶️ 7. Running the Project

### 1️⃣ Run the app

```
mvn spring-boot:run
```

### 2️⃣ Open in browser 

```
http://localhost:8080/api/fuzzy?query=redis&threshold=2
```

---

## 📚 8. What I Learned

* How fuzzy search works
* Levenshtein distance concept
* Building simple search APIs
* Improving user search experience

---

## 🚀 9. Future Enhancements

* Show similarity score
* Partial word search
* Add UI search interface

---

## ✅ Summary

> Fuzzy search makes search smarter by handling spelling mistakes and returning closest possible results.

---


