# Bài tập Java hướng đối tượng

Tập hợp các bài tập lập trình hướng đối tượng với **Java**: lớp, đóng gói, hợp thành (composition), kế thừa, lớp trừu tượng và đa hình.

## Mục lục

- [Hệ thống tính lương cho một công ty](#hệ-thống-tính-lương-cho-một-công-ty)
- [Lớp phân số (`Phanso`)](#bài-3-lớp-phân-số-phanso)
- [Lớp ngày tháng năm (`Date`) và lớp nhân viên (`Employee`)](#lớp-ngày-tháng-năm-date-và-lớp-nhân-viên-employee)
- [Cấu trúc thư mục](#cấu-trúc-thư-mục)
- [Biên dịch và chạy](#biên-dịch-và-chạy)

---

## Hệ thống tính lương cho một công ty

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

## Lớp phân số (`Phanso`)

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


## Lớp ngày tháng năm (`Date`) và lớp nhân viên (`Employee`)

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

## Kiến thức áp dụng

- Đóng gói: thành viên dữ liệu `private`, truy cập qua `get`/`set`.
- Nạp chồng constructor thay cho tham số mặc định; gọi `this(...)` và `super(...)`.
- Kế thừa (`extends`), lớp trừu tượng (`abstract`), phương thức trừu tượng, ghi đè (`@Override`), đa hình.
- Quan hệ hợp thành: đối tượng `Date` là thành viên của `Employee`.
- Trả về đối tượng mới từ phương thức để xâu chuỗi phép toán.
