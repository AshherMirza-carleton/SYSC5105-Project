# Category-Partition Testing - Date Helper

## Step 1: Identify the units under test

For the DateHelper we have decided to stick to testing these units down below. Note, we choose to omit testing UI elements 
(i.e, the dialog functions) as it is outside the scope of this course. We are only testing the functionality of the class 
as a date converter and not as an Android UI element.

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

### Unit 4: parseAnyDate Function
```java
long parseAnyDate(String date);
```

### Unit 5: parseDate Function
```java
long parseDate(String date, DateFormats dateFormats);
```

### Unit 6: getDesiredFormat Function, single param
```java
String getDesiredFormat(DateFormats formats);
```

### Unit 7: getDesiredFormat Function, double param
```java
tring getDesiredFormat(DateFormats formats, long date);
```

### Unit 8: getDateFromDays
```java
String getDateFromDays(int numOfDays);
```

## Step 2: Identify parameters for each unit.
### Tabulated list of parameters for each unit.

| Unit # | Parameters                                         |
|--------|----------------------------------------------------|
| unit 1 | old String,newDate String, dateFormats DateFormats |
| unit 2 | old String,newDate String, dateFormats DateFormats |
| unit 3 | old String,newDate String, dateFormats DateFormats |
| unit 4 | date String                                        |
| unit 5 | date String, dateFormats DateFormats               |
| unit 6 | dateFormats DateFormats                            |
| unit 7 | dateFormats DateFormats, date long                 |
| unit 8 | numOfDays int                                      |

## Step 3: Characteristics, Blocks, Constraints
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
|            | Does old equal new?           | A5       | same date             | [OLDER_DATE_HOURS]            |                      |
|            |                               | A6       | earlier then new date | [NEWER_DATE_HOURS]            |                      |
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
|            | Does old equal new?           | A5       | same date             | [OLDER_DATE_MINUTES]          |                      |
|            |                               | A6       | earlier then new date | [NEWER_DATE_MINUTES]          |                      |
|            |                               | A7       | later then new date   | [SAME_DATE]                   |                      |
| new        | Is the new date a valid date? | B1       | valid date string     | [VALID_DATE_HM]<br/>[BASE]    |                      |
|            |                               | B2       | invalid date string   | [INVALID_DATE]                |                      |
|            |                               | B3       | empty string          | [EMPTY]                       | [ERROR]              |
|            |                               | B4       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
| dateFormat | Is the enum valid?            | C1       | null                  | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                               | C2       | all valid enums       | [ALL_DATE_FORMATS]<br/>[BASE] |                      |

### Unit 4: parseAnyDate
| Parameter  | Characteristic     | Block ID | Description     | Properties                    | Constraints          |
|------------|--------------------|----------|-----------------|-------------------------------|----------------------|
| dateFormat | Is the enum valid? | B1       | null            | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                    | B2       | all valid enums | [ALL_DATE_FORMATS]<br/>[BASE] |                      |

### Unit 5: parseDate
| Parameter  | Characteristic     | Block ID | Description         | Properties                    | Constraints          |
|------------|--------------------|----------|---------------------|-------------------------------|----------------------|
| dateFormat | Is the enum valid? | A1       | null                | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                    | A2       | all valid enums     | [ALL_DATE_FORMATS]<br/>[BASE] | [DATE_FORMAT_PAIR]   |
| date       | Is the date valid? | B1       | all valid date long | [ALL_VALID_DATE]<br/>[BASE]   | [DATE_FORMAT_PAIR]   |
|            |                    | B2       | invalid date long   | [INVALID_DATE]                |                      |
|            |                    | B3       | empty string        | [EMPTY]                       | [ERROR]              |
|            |                    | B4       | null                | [NULL]                        | [SINGLE]<br/>[ERROR] |


### Unit 6: getDesiredFormat
| Parameter  | Characteristic     | Block ID | Description     | Properties                    | Constraints          |
|------------|--------------------|----------|-----------------|-------------------------------|----------------------|
| dateFormat | Is the enum valid? | A1       | null            | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                    | A2       | all valid enums | [ALL_DATE_FORMATS]<br/>[BASE] |                      |


### Unit 7: getDesiredFormat
| Parameter  | Characteristic     | Block ID | Description     | Properties                    | Constraints          |
|------------|--------------------|----------|-----------------|-------------------------------|----------------------|
| dateFormat | Is the enum valid? | A1       | null            | [NULL]                        | [SINGLE]<br/>[ERROR] |
|            |                    | A2       | all valid enums | [ALL_DATE_FORMATS]<br/>[BASE] |                      |
| date       | Is date valid?     | B1       | date is zero    | [ZERO]                        | [SINGLE]             |
|            |                    | B2       |                 | [VALID_DATE_HM]<br/>[BASE]    | [AS_LONG]            |

### Unit 8: getDateFromDays
| Parameter | Characteristic     | Block ID | Description         | Properties            | Constraints |
|-----------|--------------------|----------|---------------------|-----------------------|-------------|
| numOfDays | is num positive?   | A1       | postive num         | [POSITIVE]<br/>[BASE] |             |
|           |                    | A2       | negative num        | [NEGATIVE]            |             |
|           |                    | A3       | num equals zero     | [ZERO]                |             |
|           | is num a leap day? | A4       | num equals feb 29th | [LEAP_DAY_OFFSET]     |             |



