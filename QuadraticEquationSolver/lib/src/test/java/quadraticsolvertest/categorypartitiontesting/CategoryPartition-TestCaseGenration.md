## Block Criterion (BCC) 

### Identify the Happy Path test case Unit 1
Happy Path test case: (A1, B1, C2, D1, E2, F1)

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
|SQ_TF-1 |   -   | (A1, B1, C2, D1, E2, F1) |Normal| (2, 5, 3) | x1 = -1.5 <br> x2 = -1 |
|SQ_TF-2 | A1->A3| (A3, B1, C2, D1, E2, F1) |Normal| (-2, 3, 1)| x1 = 1.7807764064044151 <br> x2 = -0.28077640640441515|
|SQ_TF-3 | C2->C1| (A1, B1, C1, D1, E2, F1) |Normal| (2, 0, 3) | x1 = 1.224744871391589i <br> x2 = -1.224744871391589i|
|SQ_TF-4 | C2->C3| (A1, B1, C3, D1, E2, F1) |Normal| (2, -5, 3)| x1 = 1.5<BR>x2 = 1|
|SQ_TF-5 | E2->E1| (A1, B1, C2, D1, E1, F1) |Normal| (2, 5, 0) | x1 = -2.5 <br> x2 = 0|
|SQ_TF-6 | E2->E3| (A1, B1, C2, D1, E3, F1) |Normal| (2, 5, -3) | x1 = -3 <br> x2 = 0.5|
|SQ_TF-2 | A1->A5| (A5, B1, C2, D1, E2, F1) |Single| (1.0e-15, 5, 3)| x1 = -5.0000000000000e+15 <br> x2= -0.6|
|SQ_TF-7 | A1->A4| (A4, B1, C2, D1, E2, F1) |Error| (1.0e-16, 5, 3)| Arithematic Exception|
|SQ_TF-8 | C2->C4| (A1, B1, C4, D1, E2, F1) |Error| (2, 1.0e5, 3)| Arithematic Exception|
|SQ_TF-9 | A1->A2| (A2, B1, C2, D1, E2, F1) |Error| (0, 5, 3) | Arithematic Exception|
|SQ_TF-10| B1->B2| (A1, B2, C2, D1, E2, F1) |Error| (Double.NaN, 5, 3) | Arithematic Exception|
|SQ_TF-11| D1->D2| (A1, B1, C2, D2, E2, F1) |Error| (2, Double.NaN, , 3) | Arithematic Exception|
|SQ_TF-12| F1->F2| (A1, B1, C2, D1, E2, F2) |Error| (2, 5, , Double.NaN) | Arithematic Exception|



### Table-4 Test Frames for Unit 2 - ValidateInput
<h3 id="table-SQ_TF-ValidateInput"></h3>

|Test Frame #Id| Change | Test Frame |Comment| Concrete Test Cases <br> (a, b, c)|Expected output (Oracle)|
|:---:|:---:|:---:|:---:|:---:|:---:|
|VI_TF-1| - | (A2, B1, C1) | Normal |("1.2345")| 1.2345|
|VI_TF-2| B1->B2 | (A2, B2, C1) | Normal |("-1.2345")| -1.2345|
|VI_TF-3| B1->B3 | (A2, B3, C1) | Normal |("0.0")| 0.0|
|VI_TF-3| B1->B4 | (A2, B4, C1) | Normal |("0.0")| 0.0|
|VI_TF-4| C1->C3 | (A2, B1, C3) | Single |("1.0e10")| 1.0e10|
|VI_TF-5| C1->C4 | (A2, B2, C4) | Single |("-1.0e10")| 1.2345|
|VI_TF-6| C1-C5 | (A2, B1, C5) | Single |("1.7976931348623157E+308")| Double.MAX_VALUE|
|VI_TF-7| C1-C6 | (A2, B1, C6) | Single |("4.9E-324")| Double.MIN_VALUE
|VI_TF-8| A2->A1 | (A1, B1, C1) | Error |("")| Exception |
|VI_TF-9| C1->C2 | (A1, B1, C2) | Error |("abcd")| Exception |
|VI_TF-10| C1->C7 | (A1, B1, C7) | Error |("1234abcd")| Exception |
|VI_TF-11| C1->C8 | (A1, B1, C8) | Error |("1234abcd!@#")| Exception |


[table-SQ_TF-solveQuadratic]: #table-SQ_TF-solveQuadratic
[table-SQ_TF-ValidateInput]: #table-SQ_TF-ValidateInput