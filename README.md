# FizzBuzz – Lab 3.3 Working with Collaborators

โปรเจกต์ของรายวิชา **CP353004 Software Engineering** (ภาคเรียน 2/2569)
วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## เกี่ยวกับโปรเจกต์

โปรแกรม **FizzBuzz** เขียนด้วยภาษา **Java** และพัฒนาตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit** ทดสอบระดับ Unit

โปรแกรมพิมพ์ตัวเลขจำนวนเต็มตั้งแต่ 1 ถึง 100 ตามเงื่อนไขต่อไปนี้

| เงื่อนไข | สิ่งที่แสดงแทนตัวเลข |
|---|---|
| หาร 3 ลงตัว | `Fizz` |
| หาร 5 ลงตัว | `Buzz` |
| หารทั้ง 3 และ 5 ลงตัว | `FizzBuzz` |
| ไม่ตรงเงื่อนไขใดเลย | ตัวเลขนั้น |

ตัวอย่างผลลัพธ์: `1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz, ...`

## สมาชิกในทีม

| ชื่อ - นามสกุล | รหัสนักศึกษา | Branch | หน้าที่ |
|---|---|---|---|
|นางสาว กมลพร เกตุแก้ว  | 673380571-1 | Kamolpon_5711 |  ทำ`FizzBuzz` |
|นางสาว สรนันท์ บุสดี  | 673380605-0 | Soranan_6050 | ทำ`Buzz` |
|นายจิรภัทร สีสาร  | 673380574-5 | Jirapat_5745 |  ทำ`Fizz` |

## โครงสร้าง Repository

```
.
├── README.md
├── AboutMyTeam/
│   └── TeamWorkflow.md      # รายละเอียดสมาชิกและวิธีทำงานร่วมกันของทีม
└── Project/                 # Source code และ test ของทีม
    ├── pom.xml
    └── src/
        ├── main/java/FizzBuzz.java
        └── test/java/FizzBuzzTest.java
```

## วิธีรันโปรแกรม

ต้องมี JDK 17 ขึ้นไปและ Maven

```bash
cd Project
mvn test          # รัน Unit test ทั้งหมด
mvn compile exec:java -Dexec.mainClass=FizzBuzz   # พิมพ์ผล 1-100
```

## วิธีทำงานร่วมกัน

ดูรายละเอียดได้ที่ [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)
