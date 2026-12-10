## Combinational Testing - Quadratic Equation Solver

For a standard quadratic equation $ax^2+bx+c = 0$ the roots are calculated using the following formula

<div align="center">  

$x = \frac{-b \pm \sqrt{b^2-4ac}}{2a}$

</div>

### Determinant
The term ${b^2-4ac}$ is call the determinant $\delta$. The value of $\delta$ determines the types of roots

* $\delta$ > 0  Two distinct real roots
* $\delta$ = 0  One repeated real root
* $\delta$ < 0  Complex conjugate roots
* $\delta = b^2$ or $\delta >> 4ac$ The roots cannot be computed

## Unit under test - solveQuadratic
 ```
 void solveQuadratic(Double a, Double b, Double c)
 ```
 The input parameters are identified as $a$, $b$ and $c$, the coefficients of the standard quadaratic equation.

 The other public method in the quadratice equation solver is the ` validateInput` method. The method take only one input parameter `String input`. Combinational testing cannot be performed for a method accepting one input parameter. The testing of this method is covered under category partition testing.

 ## Selecting numerical values for each parameter

 | Parameter | Value | Reason |
 | :---:|:---:|:---|
 | $a$  | 0   | When $a=0$ the equation evaluates to $bx+c = 0$. <br> The equation is no longer quadratic.|
 |      | 2   | Positive integer value |
 |      |-3   | Negative integer value |
 |      | 1   | Used in combination with $b = 2$ and $c = 1$ to achive $b^2 = 4ac$||
 |      | 1.0E308| Double.MAX_VALUE for extreme large value| 
 |      | 1.0E-8 | Near zero value to test $\frac{1}{2a} \neq \infty$ |
 | $b$  | 0     | 
 |      | 2     | Positive value |
 |      | -2    | Negative Value |
 |      | 4     | Test $\delta > 0$ when $a =1$ and $c =1$ |
 |      |1.0E8  | Test $b^2 >>4ac$ The value 1.0E8 when square is within the limit of Double |
 |      |1.0E308| Test $b^2 \approx  \infty$, test boundry|
 | $c$  | 0     | Zero Value |
 |      | 2     | Positive Value|
 |      | 1     |  Used in combination with $b = 2$ and $a = 1$ to achive $b^2 = 4ac$|
 |      |-5     | Negative Value |
 |      |1.0E-8 | When $a = 1.0E8$ the value $4ac4 is within the limits of double|
 |      |1.0E308| Boundry $4ac = \infty$ when $a \neq 0$|


## Test Cases Generator

**Pairwise Testing** - The code implementes logic to genrate pairwise combinations of the input parameters (`PairwiseListGenerator`). The generated cases are written to a array and is provided as parameterized input to the JUnit test case. 

**Three-way Testing** - The code implementes logic to genrate three-way combinations of the input parameters (`ThreeWayListGenerator`). The generated cases are written to a array and is provided as parameterized input to the JUnit test case. In this case the number of parameter are three hence in this case the three-way testing is equivalent to all combinations of the input parameters.
