# Terminal Post Manager

A simple **console-based Java application** that manages text posts.  
The project uses the **Strategy Pattern** to handle menu actions and **Jackson** to persist data into a JSON file.

---

## 📌 Features

- Add new posts  
- Update existing posts  
- Delete posts  
- List all posts  
- Store posts in a JSON file  
- Input validation for menu options  
- Extensible design using the **Strategy Pattern**

---

## 🧱 Project Structure
src/
├── main/java/com/porfolio/   
│   ├── enums/         
│   ├── models/    
│   ├── repositories/         
│   ├── strategies/      
│   ├── utils/   
│   ├── Main


---

## 🚀 How to Run

### **Prerequisites**
- Java 21+
- Maven

### **Steps**

1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/terminal_app.git
   cd terminal_app
   ```

2. Build the project:
   ```bash
    mvn clean install
   ```

3. Run the application:
   ```bash
    mvn exec:java -Dexec.mainClass="com.porfolio.utils.Main"
    ```

   Or, if running directly:
   ```bash
    java -cp target/terminal_app-1.0-SNAPSHOT.jar com.porfolio.utils.Main
   ```
---

## 🧩 Design Overview

### Strategy Pattern

Each menu option is implemented as a separate strategy:

  - AddPostImpl

  - DeletePostImpl

  - UpdatePostImpl

  - GetPostsImpl

  - ExitImpl

This makes the application easy to extend — simply add another strategy and register it.

### Repository Pattern

**PostRepository** handles:

  - Loading posts from posts.json

  - Saving posts back to the file

Using Jackson ensures clean and readable JSON output.

---

📦 Dependencies

From pom.xml:
  ```pom
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.15.2</version>
</dependency>
```
---

## 📁 Data Storage

Posts are stored in:

src/main/resources/posts.json


Example entry:
  ```json
[
  {
    "message": "Hello world!"
  }
]
  ```

You can delete this file safely — the application will recreate it automatically.

---

## 🧪 Input Validation

The project includes a readInt() method that prevents crashes by handling invalid numeric input:

  - Rejects letters

  - Rejects empty input

  - Loops until a valid number is entered

---

## 👨‍💻 Author

**szMauricio**  
GitHub: [@SzMauricio](https://github.com/szMauricio)  

---
