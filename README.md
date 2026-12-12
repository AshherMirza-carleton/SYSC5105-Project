# SYSC5105 - Software Validation Project
# Automated Test Case Generation

Please ensure the necessary dependencies are installed before executing. To run all tests and produce the JaCoCo and PIT 
reports, execute the following:

```
bash run-all-tests-and-pit.sh
```
NOTE: The project has been tested on MacOS and Ubuntu. Windows is not supported at this time.

## Dependencies
- java (openjdk 21.0.13.1 2026-11-17)
- python3 (3.11.6)
- Android SDK follow the folowing instructions to install the required SDK packages.

### Android plugin dependency requirement

#### Dependency installation on MacOS and Windows

Within DateHelper there two setup-android-sdk files, one more bash and one for powershell. Simply navigate to the DateHelper
directory (```cd DateHelper```) and run the following commands:

For mac, run this:

```
bash setup-android-sdk.sh
```

For windows powershell, run this:

```
.\setup-android-sdk.ps1
```

#### Dependency installation on Ubuntu
- Download the Android commandline tool by executing the following command in the terminal:
```
curl -fsSL https://dl.google.com/linux/linux_signing_key.pub | sudo tee /etc/apt/keyrings/google.asc >/dev/null
sudo sh -c 'echo "deb [arch=amd64 signed-by=/etc/apt/keyrings/google.asc] http://dl.google.com/android/cli/latest/debian/ stable main" > /etc/apt/sources.list.d/android-cli.list'
sudo apt-get update
sudo apt-get install android-cli
```

- Execute the following command to install the required SDK packages:
```
android sdk install platform-tools platforms/android-36 build-tools/36.0.0
echo 'export ANDROID_HOME=$HOME/Android/Sdk' >> ~/.bashrc
echo 'export PATH=$PATH:$ANDROID_HOME/platform-tools' >> ~/.bashrc
source ~/.bashrc

# Verify the installation
ls -la ~/Android/Sdk
echo $ANDROID_HOME

# Execute the setup java file 
java SetupSDK.java

```

## Case Study 1 - Quadratic Equation Solver
The task is to apply automated test case generation techniques - combinational testing, category partition testing and metamorphic testing to a given program that solves quadratic equations.

Link to the reference program - [Quadratic Equation Solver](https://github.com/pof-mchliakh/Quadratic-Equation-Solver)

Directory structure of the project is as follows:

```
QuadraticEquationSolver
│   └── src
│       ├── main
│       │   └── java
│       │       └── quadraticsolver
│       │           ├── Quadratic.java
│       │           └── Quadratic.java:Zone.Identifier
│       └── test
│           ├── java
│           │   └── quadraticsolvertest
│           │       ├── categorypartitiontesting
│           │       │   ├── CP_TestCaseGenerator.py
│           │       │   ├── CategoryPatitionTesting.md
│           │       │   ├── QuadraticCategoryPartitionTest.java
│           │       │   └── ValidateInputCategoryPartitionTest.java
│           │       ├── combinatorialtesting
│           │       │   ├── CombinatorialTesting.md
│           │       │   └── QuadraticCombinatorialTest.java
│           │       ├── metamorphictesting
│           │       │   ├── MetamorphicTesting.md
│           │       │   └── QuadraticMetamorphicTest.java
│           │       └── utils
│           │           └── RootHelper.java
│           └── resources
│               ├── CategoryPartitionTest_ERROR_TC_Quadratic.csv
│               ├── CategoryPartitionTest_TF_Quadratic.txt
│               ├── CategoryPartitionTest_VALID_TC_Quadratic.csv
│               └── CategoryPartitionTest_VALID_ValidateInput.csv
```
### Test case generation:
- **Combinatorial Test Case Generator** The combinatorial test case generation is inline with the test code. The pairwise and three-way test cases are generated and suppliend to the test code for execution. 
- **Category Partition Test Case Generator** The category partition test case generation is done using a python script. The generated test frame and test cases are located in the resources folder. It is not required to run the geenrator every time, only when the test cases need to be regenerated. 
To execute the generated use the following command in the terminal:
```
cd ~/SYSC5105-Project
python3 ./QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/categorypartitiontesting/CP_TestCaseGenerator.py
```

### Test case execution and report generation:
Execute the following command in the terminal to run the tests and generate the reports:

```
cd ~/SYSC5105-Project/QuadraticEquationSolver/
./gradlew categoryPartitionTest combinatorialTest metamorphicTest pitest
```
Once the execution is completed the reports can be found in the following locations:
`~/SYSC5105-Project/QuadraticEquationSolver/lib/build/reports`

### Documentation
Each testing technique has its own mark down (.md) file which can be found in the respective folders.
- Documentation for Combinatorial Testing - [Combinatorial Testing](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/combinatorialtesting/CombinatorialTesting.md)
- Documentation for Category Partition Testing - [Category Partition Testing](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/categorypartitiontesting/CategoryPatitionTesting.md)
- Documentation for Metamorphic Testing - [Metamorphic Testing](QuadraticEquationSolver/lib/src/test/java/quadraticsolvertest/metamorphictesting/MetamorphicTesting.md)

## Case Study 2 - Date Converter
The task is to apply automated test case generation techniques - combinational testing, category partition testing and 
metamorphic testing to an Android DateHelper class.

Link to the reference program - [DateHelper](https://github.com/k0shk0sh/The-Flash/blob/master/app/src/main/java/com/fastaccess/tfl/helper/DateHelper.java)

The automated DateHelper test project is structured like so:

```
.
├── lib
│         └── src
│             ├── main
│             │     ├── java
│             │     │      └── datehelper
│             │     │             └── DateHelper.java
│             │     └── resources
│             └── test
│                 ├── java
│                 │    └── datehelpertest
│                 │             ├── categorypartitiontesting
│                 │             │         ├── CategoryPartitionTesting.md
│                 │             │         └── CategoryPartitioningTests.java
│                 │             ├── combinatorialtesting
│                 │             │         ├── CombinatorialTesting.md
│                 │             │         └── CombinatorialTests.java
│                 │             ├── metamorphictesting
│                 │             │         ├── MetamorphicTesting.md
│                 │             │         └── MetamorphicTests.java
│                 │             └── utils
│                 │                 ├── Block.java
│                 │                 ├── DHProperties.java
│                 │                 ├── DateHelperBlockTestGenerator.java
│                 │                 └── DateHelperOracle.java
│                 └── resources
│                     ├── test-inputs
│                     │         ├── CategoryTestInput_getDateFromDays.txt
│                     │         ├── CategoryTestInput_getDaysBetweenTwoDate.txt
│                     │         ├── CategoryTestInput_getDesiredFormat1.txt
│                     │         ├── CategoryTestInput_getDesiredFormat2.txt
│                     │         ├── CategoryTestInput_getHoursBetweenTwoDate.txt
│                     │         ├── CategoryTestInput_getMinutesBetweenTwoDate.txt
│                     │         ├── CategoryTestInput_parseAnyDate.txt
│                     │         ├── CategoryTestInput_parseDate.txt
│                     │         ├── CombinatorialTestInput_getDaysBetweenTwoDate.txt
│                     │         ├── CombinatorialTestInput_getDesiredFormat.txt
│                     │         └── CombinatorialTestInput_parseDate.txt
│                     └── test-outputs
│                         ├── CategoryTestOutput_getDateFromDays_ValidSet.txt
│                         ├── CategoryTestOutput_getDaysBetweenTwoDate_ErrorSet.txt
│                         ├── CategoryTestOutput_getDaysBetweenTwoDate_ValidSet.txt
│                         ├── CategoryTestOutput_getDesiredFormat1_ErrorSet.txt
│                         ├── CategoryTestOutput_getDesiredFormat1_ValidSet.txt
│                         ├── CategoryTestOutput_getDesiredFormat2_ErrorSet.txt
│                         ├── CategoryTestOutput_getDesiredFormat2_ValidSet.txt
│                         ├── CategoryTestOutput_getHoursBetweenTwoDate_ErrorSet.txt
│                         ├── CategoryTestOutput_getHoursBetweenTwoDate_ValidSet.txt
│                         ├── CategoryTestOutput_getMinutesBetweenTwoDate_ErrorSet.txt
│                         ├── CategoryTestOutput_getMinutesBetweenTwoDate_ValidSet.txt
│                         ├── CategoryTestOutput_parseAnyDate_ErrorSet.txt
│                         ├── CategoryTestOutput_parseAnyDate_ValidSet.txt
│                         ├── CategoryTestOutput_parseDate_ErrorSet.txt
│                         ├── CategoryTestOutput_parseDate_ValidSet.txt
│                         ├── CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ErrorSet.txt
│                         ├── CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ValidSet.txt
│                         ├── CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ErrorSet.txt
│                         ├── CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ValidSet.txt
│                         ├── CombinatorialTestOutput_getDesiredFormat_ErrorSet.txt
│                         ├── CombinatorialTestOutput_getDesiredFormat_ValidSet.txt
│                         ├── CombinatorialTestOutput_parseDate_ErrorSet.txt
│                         └── CombinatorialTestOutput_parseDate_ValidSet.txt
├── setup-android-sdk.ps1
└── setup-android-sdk.sh
```

### Test generation
- **Category Partition Test Case Generator** The category partition uses the same generator [DateHelperBlockTestGenerator](DateHelper/lib/src/test/java/datehelpertest/utils/DateHelperBlockTestGenerator.java) as combinatorial. Generator 
is feed a csv containing blockID, properties, and constraints. The properties and constraints are only accepted if they are 
from the [DHProperties.java](DateHelper/lib/src/test/java/datehelpertest/utils/DHProperties) enum. The generator then generically converts the input into [Block](DateHelper/lib/src/test/java/datehelpertest/utils/Block.java) objects before combining 
them based on some combinationTypes criteria. Final test case sets are exported and stored in [test-outputs](DateHelper/lib/src/test/resources/test-outputs).
  - For example: ```gen.generate("CategoryTestInput_getDaysBetweenTwoDate.txt",
                "CategoryTestOutput_getDaysBetweenTwoDate.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);```
- **Combinatorial Test Case Generator** The combinatorial uses the same generator. However instead of using BCC, it uses either
PW for 2nd order pairwise or TW of 3rd order. Test sets are output the same as category partitioning.
- **Metamorphic Test Case Generator** Unlike combinatorial and category partitioning, the test generation is backed into 
metamorphic test itself. Seeded inputs are given to the tests via JUnit @CsvSource and the follow up inputs are generated
and tested directly within the test.


### Test case execution and report generation:
Execute the following commands in the terminal to run the tests and generate the reports:

```
cd ~/SYSC5105-Project/QuadraticEquationSolver/
./gradlew :lib:jacocoAllSuiteReports
./gradlew :lib:pitestDebug --no-configuration-cache
```

## Authors
* **Mirza Ashher Ul Islam** - (Carleton Id - 101373326)
* **Vimal Gunasegaran** - (Carleton Id - 101155249)​