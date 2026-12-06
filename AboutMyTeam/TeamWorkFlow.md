# Team Workflow

## สมาชิกในทีม

| รหัสนักศึกษา | ชื่อ - นามสกุล | Branch | หน้าที่ |
|---|---|---|---|
| 673380574-5 | นายจิรภัทร สีสาร | `Jirapat_5745` | เงื่อนไขข้อ 1: **Fizz** (ผลคูณของ 3) พร้อม JUnit test, ตั้งค่า Maven (`pom.xml`) |
| 673380605-0 | นางสาวสรนันท์ บุสดี | `Soranan_6050` | เงื่อนไขข้อ 2: **Buzz** (ผลคูณของ 5) พร้อม JUnit test |
| 673380571-1 | นางสาวกมลพร เกตุแก้ว | `Kamolpon_5711` | เงื่อนไขข้อ 3: **FizzBuzz** (ผลคูณของทั้ง 3 และ 5) พร้อม JUnit test |

## Branch ที่ใช้

| Branch | หน้าที่ |
|---|---|
| `main` | เก็บงานฉบับสมบูรณ์ที่ test ผ่านทั้งหมดแล้ว |
| `Development` | รวมงานของสมาชิกทุกคนก่อนนำเข้า `main` |
| `ชื่อ_รหัส 4 ตัวท้าย` | branch ส่วนตัวของสมาชิกแต่ละคน แต่ละคนทำงานบน branch ของตัวเองเท่านั้น |

```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Create README, TeamWorkflow"
    branch Development
    branch Jirapat_5745
    commit id: "Fizz + test"
    checkout Development
    merge Jirapat_5745
    branch Soranan_6050
    commit id: "Buzz + test"
    checkout Development
    merge Soranan_6050
    branch Kamolpon_5711
    commit id: "Failing test FizzBuzz"
    commit id: "Implement FizzBuzz"
    checkout Development
    merge Kamolpon_5711
    checkout main
    merge Development
```

## ขั้นตอนการทำงาน

1. **ดึงงานล่าสุด** แล้วสลับไปที่ branch ของตัวเอง
   ```bash
   git pull
   git switch <branch ของตัวเอง>
   git merge origin/Development   # รับงานล่าสุดของเพื่อน
   ```
2. **พัฒนาแบบ TDD** วนรอบ Red → Green → Refactor
   - 🔴 **Red:** เขียน JUnit test ของเงื่อนไขที่ตัวเองรับผิดชอบก่อน แล้วรัน `mvn test` ต้องเห็นว่า test ไม่ผ่าน
   - 🟢 **Green:** เขียนโค้ดให้น้อยที่สุดที่ทำให้ test ผ่าน
   - 🔵 **Refactor:** ปรับโค้ดให้อ่านง่ายขึ้น โดยที่ test ยังผ่านทั้งหมด
3. **Commit และ Push** ขึ้น branch ของตัวเอง เขียนข้อความ commit ให้สื่อความหมาย เช่น
   - `Add failing test for Buzz`
   - `Implement Buzz rule`
   ```bash
   git push origin <branch ของตัวเอง>
   ```
4. **เปิด Pull Request** จาก branch ของตัวเองเข้า `Development` บน GitHub แจ้งเพื่อนในกลุ่มให้ช่วยตรวจ แล้วค่อย merge
5. **ลำดับการ merge** คือ Fizz → Buzz → FizzBuzz ใครจะ merge ให้แจ้งในกลุ่มก่อน เพื่อไม่ให้ merge ชนกัน
6. **Merge `Development` เข้า `main`** เมื่องานทุกคนรวมกันครบ และ `mvn test` ผ่านทั้งหมดแล้ว

## ข้อตกลงของทีม

- Source code และ test ทั้งหมดเก็บไว้ในโฟลเดอร์ `Project/`
- ห้าม push ตรงเข้า `main` และห้าม merge โค้ดที่ test ไม่ผ่าน
- ใน `convert()` ต้องตรวจเงื่อนไข **FizzBuzz ก่อน Fizz และ Buzz** เสมอ ไม่อย่างนั้น 15 จะได้ผลเป็น `Fizz`
- ไม่ commit ไฟล์ที่ได้จากการ build (`target/`) ซึ่งกันไว้ใน `.gitignore` แล้ว

## การจัดการ Conflict

1. ถ้า `git merge` หรือ Pull Request แจ้งว่ามี conflict ให้หยุดและแจ้งในกลุ่มทันที
2. เปิดไฟล์ที่ conflict แล้วดูส่วนที่อยู่ระหว่าง `<<<<<<<`, `=======` และ `>>>>>>>`
3. ตกลงร่วมกันในทีมว่าจะเก็บโค้ดส่วนไหน แก้ให้ถูกแล้วลบเครื่องหมายเหล่านั้นออก
4. รัน `mvn test` ให้ผ่าน แล้ว `git add`, `git commit` และ `git push`
