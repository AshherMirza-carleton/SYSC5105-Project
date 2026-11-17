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
* Co-efficient *b*
* Co-efficient *c*

### Parameters of Unit 2: validateInput
**Parameter List:**
* Input String

## Step 3: Identify *characterstics* for each parameter
### Characterstic for parameters of Unit 1:
- Characterstics of *a* 
    * Is *a* non-numerical?
    * What is the numerical value of *a*?

- Characterstics of *b*
    * Is *b* non-numerical?
    * What is the numerical value of *b*?

- Characterstics of *c*
    * Is *c* non-numerical?
    * What is the numerical value of *b*?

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

| Parameter | Characterstic | Block #Id | Description | Property | Constrain|
|:--:|:---|:---:|:---|:---:|:---:|
| *a* | numerical value of *a* | A1 | a is > 0 | (base choice)<br>[A_NON_ZERO]|[if A_FINITE] |
|||A2| a is Zero | A_ZERO| [Error]<br>[if A_FINITE]|
|||A3| a is < 0 | [A_NON_ZERO]|[if A_FINITE] 
|||A4| a is near zero (on-point) | | [Error] <br> [if A_FINITE]|
|||A5| a is near zero (off-point) | | [Single] <br> [if A_FINITE]|
|| *a* non-numerical | B1 | a is Finite |(Base Choice) <br>[A_FINITE]|
|||B2| a is non-Finite | | [Error]<br>[if A_NON_ZERO]|
| *b* | Numerical value of *b* | C1 | b is Zero | [B_ZERO]| [if A_NON_ZERO and B_FINITE]
|||C2| b is > 0 | (base choice) |[if A_NON_ZERO and B_FINITE]|
|||C3| b is < 0 |  |[if A_NON_ZERO and B_FINITE]|
|||C4| b extremly large | | [Error]<br>[if A_NON_ZERO and B_FINITE]
|| *b* non-numerical | D1 | b is Finite|(Base Choice)<br>[B_FINITE]| 
|||D2| b is Non-finite || [Error]<br>[if A_NON_ZERO]
| *c* | Numerical value of *c* | E1 | c is Zero | C_ZERO|[if A_NON_ZERO and C_FINITE]|
|||E2| c is > 0 |(base choice)|[if A_NON_ZERO and C_FINITE]|
|||E3| c is < 0 | |[if A_NON_ZERO and C_FINITE]|
|| *c* non-numerical | F1 |  c is Finite |(Base Choice)<br>[C_FINITE]||
|||F2|c is Non-finite ||[Error]<br>[if A_NON_ZERO]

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

[table-solveQuadratic]: #table-solveQuadratic
[table-validateInput]: #table-validateInput