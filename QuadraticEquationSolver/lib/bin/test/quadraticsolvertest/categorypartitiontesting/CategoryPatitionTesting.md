# Category-Partition Testing - Qaudratic Equation Solver

## Step 1: Identify the units under test 
### Unit 1: `solveQuadratic` Function

```java
void solveQuadratic(double a, double b, double c);
```

### Unit 2: vaidateInput Function
```java
double validateInput(String input);
```

## Step 2: Identify parameters for each unit.
### Parameters of Unit 1: solveQuadratic
**Parameter List:**
* Co-efficient *a*
* Co-efficient $b$
* Co-efficient $c$

### Parameters of Unit 2: validateInput
**Parameter List:**
* Input String

## Step 3: Identify *characterstics* for each parameter
### Characterstic for parameters of Unit 1:
- Characterstics of *a* 
    * What is the numerical value of *a*?

- Characterstics of $b$
    * What is the numerical value of $b$?

- Characterstics of $c$
    * What is the numerical value of $c$?

### Characterstic for parameters of Unit 2:
- Characterstic of input string:
    * String size?
    * String has numerical value?
    * String is alpha numeric?

## Step 4: For each characteristic, identify blocks
### Blocks for characterstic for parameters of Unit 1:
For each characterstic defined in step 3 identify all posible blocks to cover the domain. Done by adding column "Block #Id" and "Description" in [Category-Partition Testing Table - solveQuadratic][table-solveQuadratic] 

### Blocks for characterstic for parameters of Unit 2:
For each characterstic defined in step 3 identify all posible blocks to cover the domain. Done by adding column "Block #Id" and "Description" in [Category-Partition Testing Table - validateInput][table-validateInput]

## Step 5: Boundry Analysis
The value of coefficient a determine if the equation if quadratic or linear. if a = 0 the equation is Liner else quadratic.
* On-point: a = 0 (Covered in Block#Id A2 and A4)
* Off-Point: a > 0 (Covered in Block#Id A1)
* Off-Point: a < 0 (Covered in Block#Id A3)

## Step 5: Properties and constrains
### Properties and constrains for Unit 1:
Done by adding the "Property" and "Constrain" colummn to [Category-Partition Testing Table - solveQuadratic][table-solveQuadratic]

Similarly for Unit 2:
[Category-Partition Testing Table - validateInput][table-validateInput]

## Table 1: Category-Partition Testing - solveQuadratic
<h3 id="table-solveQuadratic"></h3>

| Parameter | Characterstic | Block #Id |  Property | Constrain | Description |
|:--:|:---|:---:|:---|:---:|:---:|
| $a$   | numerical value of *a*    |A1| [A_NON_ZERO] |                             |(base choise)<br>$a$ is > 0  |
|       |                           |A2| [A_ZERO]     |[ERROR]                      |$a$ is Zero                  |
|       |                           |A3| [A_NON_ZERO] |                             |$a$ is < 0                   |
|       |                           |A4| [A_NON_ZERO] |[ERROR]                      |$a$ is near zero (on-point)  |
|       |                           |A5| [A_NON_ZERO] |[SINGLE]                     |$a$ is near zero (off-point) |
|       |                           |A6| [A_NON_ZERO] |[ERROR]                      |$a$ is non-Finite            |
| $b$   | Numerical value of $b$    |B1|              |[if A_NON_ZERO]              |(base choise)<br>$b$ is > 0  |
|       |                           |B2|              |[if A_NON_ZERO]              |$b$  is zero                 |
|       |                           |B3|              |[if A_NON_ZERO]              |$b$  is < 0                  |
|       |                           |B4|              |[ERROR]<br> [if A_NON_ZERO]  |$b$  extremly large          |
|       |                           |B5|              |[ERROR]<br> [if A_NON_ZERO]  |$b$  is Non-finite           |
| $c$   | Numerical value of $c$    |C1|              |[if A_NON_ZERO]              |(base choise)<br>$c$ is > 0  |
|       |                           |C2|              |[if A_NON_ZERO]              |$c$ is zero                  |
|       |                           |C3|              |[if A_NON_ZERO]              |$c$ is < 0                   |
|       |                           |C4|              |[ERROR]<br> [if A_NON_ZERO]  |$c$ is Non-finite            |

## Table 2: Category-Partition Testing Qaudratic Equation Solver
<h3 id="table-validateInput"></h3>

| Parameter | Characterstic | Block #Id | Description | Property | Constrain|
|:--:|:---|:---:|:---|:---:|:---:|
|input| String size | A1 | Empty string||[Error]|
|||A2| Not Empty|[NOT_EMPTY]|(base choice)
||Numeric value | B1 | Positive number|[POSITIVE]|(base choice)
|||B2| Negative number|[NEGATIVE]
|||B3| Zero|
|||B4| Non-decimal|
||Alpha numeric|C1| only numeric|(base choice)|  
|||C2| only alphabets|| [Error]
|||C3| exponential notation > 0||[Single]<br>[if NOT_EMPTY and POSITIVE]
|||C4| exponential notation < 0||[Single]<br>[if NOT_EMPTY and NEGATIVE]
|||C5| extremly large exponential value||[Single]<br>[if NOT_EMPTY and POSITIVE]
|||C6| extremly small exponential value||[Single]<br>[if NOT_EMPTY and POSITIVE]
|||C7| alpha-numeric|| [Error]
|||C8| Contain special character|| [Error]

## Block Criterion (BCC) 

### Identify the Happy Path test case Unit 1
Happy Path test case: (A1, B1, C1)

### Identify the Happy Path test case Unit 2
Happy Path Test case: (A2, B1, C1)

## Create Test frames
Subsequent test frames are chosen by holding all but one base choice constant.
The test frame are formed considering the contrains for each block.
[Test Frame Table - solveQuadratic][table-SQ_TF-solveQuadratic]

## Formulate concrete test cases from test frames

### Unit 1:
This complished by identifying numerical values for each test frame.
Added the "concrete test case" and "Oracle column" to [Test Frame Table - solveQuadratic][table-SQ_TF-solveQuadratic]

### Unit 2:
Added the "concrete test case" and "Oracle column" to [Test Frame Table - table-SQ_TF-ValidateInput][table-SQ_TF-ValidateInput]

### Table-3 Test Frames for Unit 1 - solveQuadratic
<h3 id="table-SQ_TF-solveQuadratic"></h3>

|Test Frame #Id| Change | Test Frame |Comment| Concrete Test Cases <br> (a, b, c)| Expected output (Oracle)|
|:---:|:---:|:---:|:---:|:---:|:---:|
|SQ_TF-HappyPath            |   -   | (A1, B1, C1) |Normal| (2, 5, 3)           | x1 = -1.5 <br> x2 = -1 |
|SQ_TF-Negative_A           | A1->A3| (A3, B1, C1) |Normal| (-2, 3, 1)          | x1 = 1.7807764064044151 <br> x2 = -0.28077640640441515|
|SQ_TF-Zero_B               | B1->B2| (A1, B2, C1) |Normal| (2, 0, 3)           | x1 = 1.224744871391589i <br> x2 = -1.224744871391589i|
|SQ_TF-Negative_B           | B1->B3| (A1, B3, C1) |Normal| (2, -5, 3)          | x1 = 1.5<BR>x2 = 1|
|SQ_TF-Zero_C               | C1->C2| (A1, B1, C2) |Normal| (2, 5, 0)           | x1 = -2.5 <br> x2 = 0|
|SQ_TF-Negative_C           | C1->C3| (A1, B1, C3) |Normal| (2, 5, -3)          | x1 = -3 <br> x2 = 0.5|
|SQ_TF-NearZero_A_OffPoint  | A1->A5| (A5, B1, C1) |Single| (1.0e-15, 5, 3)     | x1 = -5.0000000000000e+15 <br> x2= -0.6|
|SQ_TF-NearZero_A_OnPoint   | A1->A4| (A4, B1, C1) |Error | (1.0e-16, 5, 3)     | Arithematic Exception|
|SQ_TF-Large_B              | B1->B4| (A1, B4, C1) |Error | (2, 1.0e55, 3)      | Arithematic Exception|
|SQ_TF-Zero_A               | A1->A2| (A2, B1, C1) |Error | (0, 5, 3)           | Arithematic Exception|
|SQ_TF-NaN_A                | A1->A6| (A6, B1, C1) |Error | (Double.NaN, 5, 3)  | Arithematic Exception|
|SQ_TF-NaN_B                | B1->B5| (A1, B5, C1) |Error | (2, Double.NaN, 3)  | Arithematic Exception|
|SQ_TF-NaN_C                | C1->C4| (A1, B1, C4) |Error | (2, 5, Double.NaN)  | Arithematic Exception|



### Table-4 Test Frames for Unit 2 - ValidateInput
<h3 id="table-SQ_TF-ValidateInput"></h3>

|Test Frame #Id| Change | Test Frame |Comment| Concrete Test Cases <br> (a, b, c)|Expected output (Oracle)|
|:---:|:---:|:---:|:---:|:---:|:---:|
|VI_TF-DecimalPositive| - | (A2, B1, C1) | Normal |("1.2345")| 1.2345|
|VI_TF-DecimalNegative| B1->B2 | (A2, B2, C1) | Normal |("-1.2345")| -1.2345|
|VI_TF-Zero| B1->B3 | (A2, B3, C1) | Normal |("0.0")| 0.0|
|VI_TF-PositiveInteger| B1->B4 | (A2, B4, C1) | Normal |("1234")| 1234|
|VI_TF-NegativeInteger| B1->B5 | (A2, B5, C1) | Normal |("-1234")| -1234|
|VI_TF-PositiveExp| C1->C3 | (A2, B1, C3) | Single |("1.0e10")| 1.0e10|
|VI_TF-NegativeExp| C1->C4 | (A2, B2, C4) | Single |("-1.0e10")| 1.2345|
|VI_TF-LargeExpValue| C1-C5 | (A2, B1, C5) | Single |("1.7976931348623157E+308")| Double.MAX_VALUE|
|VI_TF-SmallExpValue| C1-C6 | (A2, B1, C6) | Single |("4.9E-324")| Double.MIN_VALUE
|VI_TF-EmptySting| A2->A1 | (A1, B1, C1) | Error |("")| Exception |
|VI_TF-Alphabetic| C1->C2 | (A1, B1, C2) | Error |("abcd")| Exception |
|VI_TF-Alphanumeric| C1->C7 | (A1, B1, C7) | Error |("1234abcd")| Exception |
|VI_TF-SpecialSymbol| C1->C8 | (A1, B1, C8) | Error |("1234abcd!@#")| Exception |


[table-SQ_TF-solveQuadratic]: #table-SQ_TF-solveQuadratic
[table-SQ_TF-ValidateInput]: #table-SQ_TF-ValidateInput
[table-solveQuadratic]: #table-solveQuadratic
[table-validateInput]: #table-validateInput