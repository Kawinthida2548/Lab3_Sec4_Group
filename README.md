# Fizz Buzz

โปรแกรมเกมทายตัวเลข **FizzBuzz** (ช่วงตัวเลข 1–100) พัฒนาด้วยภาษา Java โดยใช้กระบวนการ **Test-Driven Development (TDD)** ร่วมกับการจัดการโค้ดแบบ **Git Branching Workflow**

## Member

1. นางสาวกวินธิดา อนุนิวัฒน์ 673380390-5
2. นางสาวกัญญาวีร์ สิงห์ลี 673380573-7
3. นายฉัตรดนัย ไกรราช 673380397-1

---

## Project Overview & Rules

โปรแกรมจะรับค่าจำนวนเต็มตั้งแต่ **1 ถึง 100** และแปลงผลลัพธ์ตามเงื่อนไขดังนี้:
* หากหารด้วย **3 และ 5 ลงตัว** -> แสดงคำว่า `"FizzBuzz"`
* หากหารด้วย **3 ลงตัว** -> แสดงคำว่า `"Fizz"`
* หากหารด้วย **5 ลงตัว** -> แสดงคำว่า `"Buzz"`
* กรณีอื่นๆ -> แสดงตัวเลขนั้นออกมาตามปกติ

---

## Tech Stack & Tools

* **Language:** Java (JDK)
* **Build Tool:** Apache Maven (`pom.xml`)
* **Testing Framework:** JUnit 5
* **Version Control:** Git & GitHub

---

## Project Structure

```text
Lab3_Sec4_Group/
├── AboutMyTeam/
│   ├── TeamWorkflow.md        # แนวทางการทำงานร่วมกัน
│   └── About_Author.md        # รายละเอียดสมาชิกและหน้าที่รับผิดชอบแต่ละคน
├── Project/
│   ├── pom.xml                # ไฟล์ตั้งค่า Maven และ JUnit 5
│   └── src/
│       ├── main/java/
│       │   └── FizzBuzz.java          # โค้ดหลักของโปรแกรม (Production Code)
│       └── test/java/
│           ├── FizzBuzz1_40Test.java  # ชุดทดสอบช่วงตัวเลข 1–40 (Kawinthida)
│           ├── FizzBuzz41_70Test.java # ชุดทดสอบช่วงตัวเลข 41–70 (Kanyawee)
│           └── FizzBuzz71_100Test.java# ชุดทดสอบช่วงตัวเลข 71–100 (Chatdanay)
└── README.md                  # เอกสารแนะนำโปรเจกต์
```

---

## How to Run

1. **เข้าไปยังโฟลเดอร์โปรเจกต์:**
   ```bash
   cd Project
   ```
   
2. **รัน Unit Tests ทั้งหมด (JUnit 5):**
   ```bash
   mvn test
   ```
3. **compile และรันโปรแกรมหลัก (แสดงผล 1–100):**
   ```bash
   mvn compile
   java -cp target/classes FizzBuzz
   ```
