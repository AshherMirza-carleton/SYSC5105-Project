# Category-Partition Testing - Date Helper

## Step 1: Identify the units under test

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

*We are omitting testing UI elements (i.e, the dialog functions) as it is outside the scope of this course. We are only 
testing the functionality of the class as a date converter and not as an Android UI element.*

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
### Unit 1:
| Parameter | Characteristic                      | Block ID | Description | Properties | Constraints |
|-----------|-------------------------------------|----------|-------------|------------|-------------|
| old       | Is the old date before the new date | A1       | Same date   |

### Unit 2:
| Parameter | Characteristic | Block ID | Description | Properties | Constraints |
|-----------|----------------|----------|-------------|------------|-------------|

### Unit 3:


### Unit 4:


### Unit 5:


### Unit 6:


### Unit 7:


### Unit 8:


