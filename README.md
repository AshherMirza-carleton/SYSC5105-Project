# SYSC5105 - Software Validation Project
# Automated Test Case Generation

## Dependencies
- java (openjdk 21.0.13.1 2026-11-17)
- python3 (3.11.6)
- Android SDK follow the folowing instructions to install the required SDK packages.

### Android plugin dependency requirement

#### Dependency installation on MacOS
The DateHelper part of this project requires an android SDK to compile. This cna be achieved very easily by enabling the
**Android** plugin in the **Settings**->**Plugins** window like so:

![PluginWindow](readmeImages/PluginWindow.png)

>java SetupSDK.java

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
Execute the folloing comamnd in the terminal to run the tests and generate the reports:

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

Just for test