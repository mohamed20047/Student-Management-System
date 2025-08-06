# Student Management System API

basic backend system to manage students and the courses they register for.

it will add a student at the start automatically.

---

## Base URL

```
/api/students
```

---

## Endpoints

### 🔍 Get All Students

**Request**

```http
GET /api/students
```

**Response**

* `200 OK`: Returns a list of all student entities.

---

### 🔍 Get Student By ID

**Request**

```http
GET /api/students/{id}
```

**Path Variables**

* `id`: The ID of the student (Long)

**Response**

* `200 OK`: Returns the student with the specified ID.
* `404 Not Found`: If the student with the given ID does not exist.

---

### ➕ Create a New Student

**Request**

```http
POST /api/students
```

**Body** (JSON)

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
}
```

**Response**

* `200 OK`: Returns the created `StudentDto` object.

---

### ❌ Delete a Student

**Request**

```http
DELETE /api/students/{id}
```

**Path Variables**

* `id`: The ID of the student to delete

**Response**

* `200 OK`: If the student was deleted successfully.
* `404 Not Found`: If the student with the given ID does not exist.

---

## DTO vs Entity

* `Student`: The entity mapped to the database.
* `StudentDto`: A lightweight object used for creating or transferring student data to avoid direct exposure of the entity.

---

## Error Handling

* The controller throws `ResponseStatusException` with `404 Not Found` if a student is not found by ID.

---


## Author

Created by \Mohamed Mostafa 
