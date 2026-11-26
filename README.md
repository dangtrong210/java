# Bài tập Java hướng đối tượng

Tập hợp các bài tập lập trình hướng đối tượng với **Java**: lớp, đóng gói, hợp thành (composition), kế thừa, lớp trừu tượng và đa hình.

## Mục lục

- [Bài 2: Hệ thống tính lương cho một công ty](#bài-2-hệ-thống-tính-lương-cho-một-công-ty)
- [Bài 3: Lớp phân số (`Phanso`)](#bài-3-lớp-phân-số-phanso)
- [Bài 4: Lớp ngày tháng năm (`Date`) và lớp nhân viên (`Employee`)](#bài-4-lớp-ngày-tháng-năm-date-và-lớp-nhân-viên-employee)
- [Cấu trúc thư mục](#cấu-trúc-thư-mục)
- [Biên dịch và chạy](#biên-dịch-và-chạy)

> Java không có tham số mặc định như C++. Các constructor "có giá trị mặc định" được cài đặt bằng **nạp chồng constructor** (constructor overloading) và gọi `this(...)`.

---

## Bài 2: Hệ thống tính lương cho một công ty

Minh họa **kế thừa**, **lớp trừu tượng** và **đa hình** qua hệ thống tính lương hàng tuần cho 4 loại nhân viên.

| Loại nhân viên | Lớp | Cách tính lương |
|---|---|---|
| Lương cố định (không tính giờ làm việc) | `SalariedEmployee` | `weeklySalary` |
| Lương theo giờ | `HourlyEmployee` | Giờ ≤ 40: `wage * hours`. Giờ > 40: `40 * wage + (hours - 40) * wage * 1.5` |
| Hoa hồng | `CommissionEmployee` | `grossSales * commissionRate` |
| Lương cơ bản + hoa hồng | `BasePlusCommissionEmployee` | `baseSalary + grossSales * commissionRate` |

### Sơ đồ lớp

```mermaid
classDiagram
    class Employee {
        <<abstract>>
        -String firstName
        -String lastName
        -String socialSecurityNumber
        +Employee(first, last, ssn)
        +getFirstName() String
        +setFirstName(String) void
        +getLastName() String
        +setLastName(String) void
        +getSocialSecurityNumber() String
        +setSocialSecurityNumber(String) void
        +earnings() double*
        +print() void
    }
    class SalariedEmployee {
        -double weeklySalary
        +SalariedEmployee(first, last, ssn)
        +SalariedEmployee(first, last, ssn, weeklySalary)
        +getWeeklySalary() double
        +setWeeklySalary(double) void
        +earnings() double
        +print() void
    }
    class HourlyEmployee {
        -double wage
        -double hours
        +HourlyEmployee(first, last, ssn)
        +HourlyEmployee(first, last, ssn, wage, hours)
        +getWage() double
        +setWage(double) void
        +getHours() double
        +setHours(double) void
        +earnings() double
        +print() void
    }
    class CommissionEmployee {
        -double grossSales
        -double commissionRate
        +CommissionEmployee(first, last, ssn)
        +CommissionEmployee(first, last, ssn, grossSales, commissionRate)
        +getGrossSales() double
        +setGrossSales(double) void
        +getCommissionRate() double
        +setCommissionRate(double) void
        +earnings() double
        +print() void
    }
    class BasePlusCommissionEmployee {
        -double baseSalary
        +BasePlusCommissionEmployee(first, last, ssn)
        +BasePlusCommissionEmployee(first, last, ssn, grossSales, commissionRate, baseSalary)
        +getBaseSalary() double
        +setBaseSalary(double) void
        +earnings() double
        +print() void
    }
    Employee <|-- SalariedEmployee
    Employee <|-- HourlyEmployee
    Employee <|-- CommissionEmployee
    CommissionEmployee <|-- BasePlusCommissionEmployee
```

### Chi tiết các lớp

**`Employee` (lớp cơ sở trừu tượng, `abstract class`)**
- Dữ liệu `private`: `String firstName`, `String lastName`, `String socialSecurityNumber` (số bảo hiểm xã hội).
- Constructor nhận 03 tham số chuỗi: `firstName`, `lastName`, `socialSecurityNumber`.
- Các phương thức `get`/`set` cho từng thành viên dữ liệu `private`.
- Phương thức trừu tượng `public abstract double earnings();` → tương đương hàm thuần ảo của C++, buộc lớp con phải cài đặt.
- Phương thức `public void print()` để lớp con ghi đè (`@Override`) thực hiện đa hình.

**`SalariedEmployee`**
- Dữ liệu `private`: `double weeklySalary` (lương tuần).
- Constructor mặc định `weeklySalary = 0` (nạp chồng) và constructor đầy đủ.
- `setWeeklySalary` / `getWeeklySalary`.

**`HourlyEmployee`**
- Dữ liệu `private`: `double wage` (lương/giờ), `double hours` (số giờ làm việc trong tuần).
- Constructor mặc định `wage = 0`, `hours = 0` (nạp chồng) và constructor đầy đủ.
- `set`/`get` cho `wage` và `hours`.

**`CommissionEmployee`**
- Dữ liệu `private`: `double grossSales` (tổng doanh số bán), `double commissionRate` (tỉ lệ hoa hồng).
- Constructor mặc định `grossSales = 0`, `commissionRate = 0` (nạp chồng) và constructor đầy đủ.
- `set`/`get` cho `grossSales` và `commissionRate`.

**`BasePlusCommissionEmployee`**
- Kế thừa từ `CommissionEmployee` (`extends`).
- Dữ liệu `private`: `double baseSalary` (lương cơ bản/tuần).
- Constructor mặc định `baseSalary = 0` (nạp chồng) và constructor đầy đủ.
- `setBaseSalary` / `getBaseSalary`; `earnings()` = `baseSalary + super.earnings()`.

### Mã mẫu (rút gọn)

```java
package bai2;

public abstract class Employee {
    private String firstName;
    private String lastName;
    private String socialSecurityNumber;

    public Employee(String firstName, String lastName, String socialSecurityNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
    }

    // get/set ...

    public abstract double earnings();

    public void print() {
        System.out.printf("%s %s%nSSN: %s%n", firstName, lastName, socialSecurityNumber);
    }
}
```

```java
package bai2;

public class HourlyEmployee extends Employee {
    private double wage;
    private double hours;

    public HourlyEmployee(String first, String last, String ssn) {
        this(first, last, ssn, 0, 0);
    }

    public HourlyEmployee(String first, String last, String ssn, double wage, double hours) {
        super(first, last, ssn);
        this.wage = wage;
        this.hours = hours;
    }

    // get/set ...

    @Override
    public double earnings() {
        return hours <= 40 ? wage * hours : 40 * wage + (hours - 40) * wage * 1.5;
    }

    @Override
    public void print() {
        System.out.print("Nhan vien luong theo gio: ");
        super.print();
    }
}
```

### Ví dụ sử dụng đa hình

```java
package bai2;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
            new SalariedEmployee("An", "Nguyen", "111-11-1111", 800),
            new HourlyEmployee("Binh", "Tran", "222-22-2222", 16.75, 45),
            new CommissionEmployee("Cuong", "Le", "333-33-3333", 10000, 0.06),
            new BasePlusCommissionEmployee("Dung", "Pham", "444-44-4444", 5000, 0.04, 300)
        };

        for (Employee e : employees) {
            e.print();                                       // gọi đa hình
            System.out.printf("Luong tuan: %.2f%n%n", e.earnings());
        }
    }
}
```

---

## Bài 3: Lớp phân số (`Phanso`)

Xây dựng lớp `Phanso` biểu diễn phân số và các phép toán số học cơ bản.

### Thuộc tính

| Thuộc tính | Kiểu | Ý nghĩa |
|---|---|---|
| `tuso` | `int` | Tử số |
| `mauso` | `int` | Mẫu số (phải khác 0) |

### Phương thức

| Phương thức | Mô tả |
|---|---|
| `Phanso()` | Hàm khởi tạo không tham số (mặc định `0/1`) |
| `nhap()` | Nhập tử số và mẫu số từ bàn phím bằng `Scanner` (nhập lại nếu mẫu số = 0) |
| `xuat()` | Xuất phân số ra màn hình dạng `tuso/mauso` |
| `cong(Phanso)` | Cộng hai phân số: `a/b + c/d = (a*d + b*c)/(b*d)` |
| `tru(Phanso)` | Trừ hai phân số: `a/b - c/d = (a*d - b*c)/(b*d)` |
| `nhan(Phanso)` | Nhân hai phân số: `a/b * c/d = (a*c)/(b*d)` |
| `chia(Phanso)` | Chia hai phân số: `a/b : c/d = (a*d)/(b*c)` (với `c ≠ 0`) |

### Sơ đồ lớp

```mermaid
classDiagram
    class Phanso {
        -int tuso
        -int mauso
        +Phanso()
        +nhap() void
        +xuat() void
        +cong(Phanso) Phanso
        +tru(Phanso) Phanso
        +nhan(Phanso) Phanso
        +chia(Phanso) Phanso
    }
```

### Mã mẫu

```java
package bai3;

import java.util.Scanner;

public class Phanso {
    private int tuso;
    private int mauso;

    public Phanso() {
        this.tuso = 0;
        this.mauso = 1;
    }

    private Phanso(int tuso, int mauso) {
        this.tuso = tuso;
        this.mauso = mauso;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tu so: ");
        tuso = sc.nextInt();
        do {
            System.out.print("Mau so (khac 0): ");
            mauso = sc.nextInt();
        } while (mauso == 0);
    }

    public void xuat() {
        System.out.print(tuso + "/" + mauso);
    }

    public Phanso cong(Phanso p) {
        return new Phanso(tuso * p.mauso + mauso * p.tuso, mauso * p.mauso);
    }

    public Phanso tru(Phanso p) {
        return new Phanso(tuso * p.mauso - mauso * p.tuso, mauso * p.mauso);
    }

    public Phanso nhan(Phanso p) {
        return new Phanso(tuso * p.tuso, mauso * p.mauso);
    }

    public Phanso chia(Phanso p) {
        if (p.tuso == 0) {
            throw new ArithmeticException("Khong the chia cho phan so co tu so bang 0");
        }
        return new Phanso(tuso * p.mauso, mauso * p.tuso);
    }
}
```

### Ví dụ sử dụng

```java
package bai3;

public class Main {
    public static void main(String[] args) {
        Phanso a = new Phanso();
        Phanso b = new Phanso();

        System.out.println("Nhap phan so a:"); a.nhap();
        System.out.println("Nhap phan so b:"); b.nhap();

        System.out.print("a + b = "); a.cong(b).xuat(); System.out.println();
        System.out.print("a - b = "); a.tru(b).xuat();  System.out.println();
        System.out.print("a * b = "); a.nhan(b).xuat(); System.out.println();
        System.out.print("a / b = "); a.chia(b).xuat(); System.out.println();
    }
}
```

---

## Bài 4: Lớp ngày tháng năm (`Date`) và lớp nhân viên (`Employee`)

Minh họa quan hệ **hợp thành** (composition): `Employee` chứa hai đối tượng `Date`.

> Lớp `Employee` ở bài này **khác** lớp `Employee` của Bài 2. Mỗi bài nằm trong **package riêng** (`bai2`, `bai4`) để tránh trùng tên.

### Lớp `Date`

**Thành viên dữ liệu**
- `day`: số nguyên từ 1 đến 31 tùy theo tháng.
- `month`: số nguyên từ 1 đến 12.
- `year`: số nguyên.

**Hàm thành viên**
- Constructor với 3 tham số (ngày, tháng, năm); constructor không tham số đặt giá trị mặc định `1/1/1900`.
- Hàm xuất ngày tháng năm theo dạng `ngày/tháng/năm`.
- Hàm kiểm tra ngày tháng năm có hợp lệ không (kiểm tra theo ngày, tháng và năm):
  - Tháng 1, 3, 5, 7, 8, 10, 12: tối đa 31 ngày.
  - Tháng 4, 6, 9, 11: tối đa 30 ngày.
  - Tháng 2: 29 ngày nếu là năm nhuận (`năm % 400 == 0` hoặc `năm % 4 == 0 && năm % 100 != 0`), ngược lại 28 ngày.

### Lớp `Employee`

**Thành viên dữ liệu**
- `lastName`: họ nhân viên (`String`).
- `firstName`: tên nhân viên (`String`).
- `birthDate`: ngày sinh (kiểu `Date`).
- `hireDate`: ngày vào làm (kiểu `Date`).

**Hàm thành viên**
- Constructor với 4 tham số: họ, tên, ngày sinh, ngày vào làm.
- Hàm xuất đối tượng nhân viên ra màn hình gồm: họ, tên, ngày sinh, ngày vào làm.

### Sơ đồ lớp

```mermaid
classDiagram
    class Date {
        -int day
        -int month
        -int year
        +Date()
        +Date(day, month, year)
        +xuat() void
        +hopLe() boolean
    }
    class Employee {
        -String lastName
        -String firstName
        -Date birthDate
        -Date hireDate
        +Employee(last, first, birthDate, hireDate)
        +xuat() void
    }
    Employee *-- Date : birthDate
    Employee *-- Date : hireDate
```

### Mã mẫu

```java
package bai4;

public class Date {
    private int day;
    private int month;
    private int year;

    public Date() {
        this(1, 1, 1900);
    }

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    private static boolean namNhuan(int y) {
        return (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
    }

    public boolean hopLe() {
        if (year < 1 || month < 1 || month > 12 || day < 1) return false;
        int[] ngayTrongThang = {31, namNhuan(year) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        return day <= ngayTrongThang[month - 1];
    }

    public void xuat() {
        System.out.printf("%d/%d/%d", day, month, year);
    }
}
```

```java
package bai4;

public class Employee {
    private String lastName;
    private String firstName;
    private Date birthDate;
    private Date hireDate;

    public Employee(String lastName, String firstName, Date birthDate, Date hireDate) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.hireDate = hireDate;
    }

    public void xuat() {
        System.out.println("Ho: " + lastName);
        System.out.println("Ten: " + firstName);
        System.out.print("Ngay sinh: "); birthDate.xuat(); System.out.println();
        System.out.print("Ngay vao lam: "); hireDate.xuat(); System.out.println();
    }
}
```

### Ví dụ sử dụng

```java
package bai4;

public class Main {
    public static void main(String[] args) {
        Date macDinh = new Date();                 // 1/1/1900
        Date sinh = new Date(15, 8, 2000);
        Date vaoLam = new Date(1, 9, 2022);
        Date saiNgay = new Date(31, 2, 2023);

        macDinh.xuat(); System.out.println(" - hop le: " + macDinh.hopLe());
        saiNgay.xuat(); System.out.println(" - hop le: " + saiNgay.hopLe());   // false

        Employee nv = new Employee("Nguyen", "An", sinh, vaoLam);
        nv.xuat();
    }
}
```

---

## Cấu trúc thư mục

```
.
├── src/
│   ├── bai2/
│   │   ├── Employee.java
│   │   ├── SalariedEmployee.java
│   │   ├── HourlyEmployee.java
│   │   ├── CommissionEmployee.java
│   │   ├── BasePlusCommissionEmployee.java
│   │   └── Main.java
│   ├── bai3/
│   │   ├── Phanso.java
│   │   └── Main.java
│   └── bai4/
│       ├── Date.java
│       ├── Employee.java
│       └── Main.java
└── README.md
```

> Mỗi lớp `public` nằm trong một file `.java` trùng tên lớp.

## Biên dịch và chạy

Yêu cầu: JDK 8 trở lên.

```bash
# Biên dịch
javac -d out src/bai2/*.java
javac -d out src/bai3/*.java
javac -d out src/bai4/*.java

# Chạy
java -cp out bai2.Main
java -cp out bai3.Main
java -cp out bai4.Main
```

Hoặc mở thư mục bằng IntelliJ IDEA / Eclipse / NetBeans / VS Code (Extension Pack for Java), đánh dấu `src` là Sources Root rồi chạy từng `Main`.

## Kiến thức áp dụng

- Đóng gói: thành viên dữ liệu `private`, truy cập qua `get`/`set`.
- Nạp chồng constructor thay cho tham số mặc định; gọi `this(...)` và `super(...)`.
- Kế thừa (`extends`), lớp trừu tượng (`abstract`), phương thức trừu tượng, ghi đè (`@Override`), đa hình (Bài 2).
- Quan hệ hợp thành: đối tượng `Date` là thành viên của `Employee` (Bài 4).
- Trả về đối tượng mới từ phương thức để xâu chuỗi phép toán (Bài 3).
- Tổ chức mã bằng `package`.
