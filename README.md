# SYSC5105 - Software Validation Project
# Automated Test Case Generation

## Android plugin dependency requirement

The DateHelper part of this project requires an android SDK to compile. This cna be achieved very easily by enabling the
**Android** plugin in the **Settings**->**Plugins** window like so:

![PluginWindow](readmeImages/PluginWindow.png)

>java SetupSDK.java

## Case Study 1 - Quadratic Equation Solver
The task is to apply automated test case generation techniques - combinational testing, category partition testing and metamorphic testing to a given program that solves quadratic equations.

Link to the reference program - [Quadratic Equation Solver](https://github.com/pof-mchliakh/Quadratic-Equation-Solver)

Directory structure of the project is as follows:

```
QuadraticEquationSolver
── src
    ├── main
    │   └── java
    │       └── quadraticsolver
    │           └── Quadratic.java
    └── test
        ├── java
        │   └── quadraticsolvertest
        │       ├── categorypartitiontesting
        │       │   ├── CategoryPatitionTesting.md
        │       │   ├── QuadraticCategoryPartitionTest.java
        │       │   └── ValidateInputCategoryPartitionTest.java
        │       ├── combinatorialtesting
        │       │   ├── CombinationalTesting.md
        │       │   └── QuadraticCombinatorialTest.java
        │       ├── metamorphictesting
        │       │   ├── MetamorphicTesting.md
        │       │   └── QuadraticMetamorphicTest.java
        │       └── utils
        │           └── RootHelper.java
        └── resources
            ├── CategoryPartitionTest_ERROR_Quadratic.csv
            ├── CategoryPartitionTest_VALID_Quadratic.csv
            └── CategoryPartitionTest_VALID_ValidateInput.csv
```
- **Combinational Testing** : 

    * The details of the combinational testing is provided in [CombinatorialTesting.md](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/combinatorialtesting/CombinatorialTesting.md)
    * The code for the combinational testing is provided in [QuadraticCombinatorialTest.java](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/combinatorialtesting/QuadraticCombinatorialTest.java)

- **Category Partition Testing** : 

    * The details of the category partition testing is provided in [CategoryPatitionTesting.md](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/categorypartitiontesting/CategoryPatitionTesting.md)
    * The code for the category partition testing is provided in [QuadraticCategoryPartitionTest.java](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/categorypartitiontesting/QuadraticCategoryPartitionTest.java) and [ValidateInputCategoryPartitionTest.java](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/categorypartitiontesting/ValidateInputCategoryPartitionTest.java)
    * The code for generating the test data for the category partition testing is provided in [CP_TestCaseGenerator.py](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/categorypartitiontesting/CP_TestCaseGenerator.py)
    * The test generated test frame is present in [CategoryPartitionTest_TF_Quadratic.txt](QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_TF_Quadratic.txt)
    * The test data for the category partition testing is provided in [CategoryPartitionTest_ERROR_Quadratic.csv](QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_ERROR_TC_Quadratic.csv), [CategoryPartitionTest_VALID_Quadratic.csv](QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_VALID_TC_Quadratic.csv) and [CategoryPartitionTest_VALID_ValidateInput.csv](QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_VALID_ValidateInput.csv)

- **Metamorphic Testing** : 

    * The details of the metamorphic testing is provided in [MetamorphicTesting.md](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/metamorphictesting/MetamorphicTesting.md)
    * The code for the metamorphic testing is provided in [QuadraticMetamorphicTest.java](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/metamorphictesting/QuadraticMetamorphicTest.java)

## Case Study 2 - Date Converter
The task is to apply automated test case generation techniques - combinational testing, category partition testing and 
metamorphic testing to an Android DateHelper class.

Link to the reference program - [Quadratic Equation Solver](https://github.com/k0shk0sh/The-Flash/blob/master/app/src/main/java/com/fastaccess/tfl/helper/DateHelper.java)

The automated DateHelper test project is structured like so:

```
stuff here
```

- **Category Partition Testing** :
  - 
- **Combinational Testing** :
- **Metamorphic Testing** :

>./gradlew :lib:jacocoAllSuiteReports

>./gradlew :lib:pitestDebug --no-configuration-cache
The task for this case study is the same as the first, creating automated

## Authors
* **Mirza Ashher Ul Islam** - (Carleton Id - 101373326)
* **Vimal Gunasegaran** - (Carleton Id - 101155249)​