# Combinatorial Testing - Date Helper

Functionally combinatorial testing works similiar to category partitioning. We identify the methods under test, find the 
parameters the methods use, develop blocks and then generate tests base on some combinatorial method. The combinatorial 
tests use the same generator as the category partition testing, we can use the same blocks but instead of using Base-Choice 
it is use pair-wise at 2nd order(PW) and 3rd order(TW).

## Step 1: Identify the units under test

Because the combinatorial testing works same and uses the same block inputs, we decided to simply test methods with 2 and 
3 params respectively to ensure the pairwise combination of blocks works as intended. These can easily be extended to other
methods found in category partitioning as the tests and inputs are the same.

### Unit 1: getDaysBetweenTwoDate Function
```java
Long getDaysBetweenTwoDate(String old, String newDate, DateFormats dateFormats);
```
### Unit 2: getHoursBetweenTwoDate Function
```java
Long getHoursBetweenTwoDate(String old, String newDate, DateFormats dateFormats);
```

### Unit 3: getMinutesBetweenTwoDates Function
```java
Long getMinutesBetweenTwoDates(String old, String newDate, DateFormats dateFormats);
```

### Unit 4: parseDate Function
```java
long parseDate(String date, DateFormats dateFormats);
```

### Unit 5: getDesiredFormat Function
```java
String getDesiredFormat(DateFormats formats, long date);
```

## Step 2: Identify the blocks 
### Unit 1: getDaysBetweenTwoDate
| Parameter  | Characteristic                | Block ID | Description           | Properties                    | Constraints          |
|------------|-------------------------------|----------|-----------------------|-------------------------------|----------------------|
| old        | Is the old date a valid date? | A1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | A2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | A3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | A4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            | Does old equal new?           | A5       | same date             | [OLDER_DATE]                  |                      |
|            |                               | A6       | earlier then new date | [NEWER_DATE]                  |                      |
|            |                               | A7       | later then new date   | [SAME_DATE]                   |                      |
| new        | Is the new date a valid date? | B1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | B2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | B3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | B4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
| dateFormat | Is the enum valid?            | C1       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                               | C2       | all valid enums       | [ALL_DATE_FORMATS]<br/>[BASE] |                      |

### Unit 2: getHoursBetweenTwoDate
| Parameter  | Characteristic                | Block ID | Description           | Properties                    | Constraints          |
|------------|-------------------------------|----------|-----------------------|-------------------------------|----------------------|
| old        | Is the old date a valid date? | A1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | A2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | A3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | A4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            | Does old equal new?           | A5       | same date             | [OLDER_DATE]                  |                      |
|            |                               | A6       | earlier then new date | [NEWER_DATE]                  |                      |
|            |                               | A7       | later then new date   | [SAME_DATE]                   |                      |
| new        | Is the new date a valid date? | B1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | B2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | B3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | B4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
| dateFormat | Is the enum valid?            | C1       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                               | C2       | all valid enums       | [ALL_DATE_FORMATS]<br/>[BASE] |                      |

### Unit 3: getMinutesBetweenTwoDate
| Parameter  | Characteristic                | Block ID | Description           | Properties                    | Constraints          |
|------------|-------------------------------|----------|-----------------------|-------------------------------|----------------------|
| old        | Is the old date a valid date? | A1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | A2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | A3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | A4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            | Does old equal new?           | A5       | same date             | [OLDER_DATE]                  |                      |
|            |                               | A6       | earlier then new date | [NEWER_DATE]                  |                      |
|            |                               | A7       | later then new date   | [SAME_DATE]                   |                      |
| new        | Is the new date a valid date? | B1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | B2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | B3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | B4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
| dateFormat | Is the enum valid?            | C1       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                               | C2       | all valid enums       | [ALL_DATE_FORMATS]<br/>[BASE] |                      |


### Unit 4: parseDate
| Parameter  | Characteristic     | Block ID | Description         | Properties                    | Constraints          |
|------------|--------------------|----------|---------------------|-------------------------------|----------------------|
| dateFormat | Is the enum valid? | A1       | null                | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                    | A2       | all valid enums     | [ALL_DATE_FORMATS]<br/>[BASE] | [DATE_FORMAT_PAIR]   |
| date       | Is the date valid? | B1       | all valid date long | [ALL_VALID_DATE]<br/>[BASE]   | [DATE_FORMAT_PAIR]   |
|            |                    | B2       | invalid date long   | [INVALID_DATE]                |                      |
|            |                    | B3       | empty string        | [EMPTY]                       | [ERROR]              |
|            |                    | B4       | null                | [NULL]                        | [SINGLE]<br/>[ERROR] |

### Unit 5: getDesiredFormat
| Parameter  | Characteristic     | Block ID | Description     | Properties                    | Constraints          |
|------------|--------------------|----------|-----------------|-------------------------------|----------------------|
| dateFormat | Is the enum valid? | A1       | null            | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                    | A2       | all valid enums | [ALL_DATE_FORMATS]<br/>[BASE] |                      |
| date       | Is date valid?     | B1       | date is zero    | [ZERO]                        | [SINGLE]             |
|            |                    | B2       |                 | [VALID_DATE_HM]<br/>[BASE]    | [AS_LONG]            |


## Step 3: The combinatorial methods
- combinePW():
  - combinePW() is the 2nd order pairwise test frame generator within [DateHelperBlockTestGenerator.java](../utils/DateHelperBlockTestGenerator.java).
  - used for all test units.
- combineTW():
  - combineTW() is the 3rd order variant of combinePW().
  - used for test units with 3 or more params.