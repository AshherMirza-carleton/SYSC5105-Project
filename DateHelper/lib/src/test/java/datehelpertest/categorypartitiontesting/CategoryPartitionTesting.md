# Category-Partition Testing - Date Helper

## Step 1: Identify the units under test
### Unit 1: prettifyDate Function, long param

```java
String prettifyDate(long timestamp);
```

### Unit 2: prettifyDate Function, String param
```java
String prettifyDate(String timestamp);
```
### Unit 3: getDateOnly Function, long param
```java
String getDateOnly(long date);
```

### Unit 4: getDateOnly Function, String param
```java
long getDateOnly(String date);
```

### Unit 5: getDateAndTime Function, long param
```java
String getDateAndTime(long time);
```

### Unit 6: getDateAndTime Function, String param
```java
String getDateAndTime(String time);
```

### Unit 7: getTimeOnly Function
```java
String getTimeOnly(long time);
```

### Unit 8: getDaysBetweenTwoDate Function
```java
Long getDaysBetweenTwoDate(String old, String newDate, DateFormats dateFormats);
```

### Unit 9: getHoursBetweenTwoDate Function
```java
Long getHoursBetweenTwoDate(String old, String newDate, DateFormats dateFormats);
```

### Unit 10: getMinutesBetweenTwoDates Function
```java
Long getMinutesBetweenTwoDates(String old, String newDate, DateFormats dateFormats);
```

### Unit 11: parseAnyDate Function
```java
long parseAnyDate(String date);
```

### Unit 12: parseDate Function
```java
long parseDate(String date, DateFormats dateFormats);
```

### Unit 13: getDesiredFormat Function, single param
```java
String getDesiredFormat(DateFormats formats);
```

### Unit 14: getDesiredFormat Function, double param
```java
tring getDesiredFormat(DateFormats formats, long date);
```

### Unit 15: getDateFromDays
```java
String getDateFromDays(int numOfDays);
```

*We are omitting testing UI elements (i.e, the dialog functions) as it is outside the scope of this course. We are only 
testing the functionality of the class as a date converter and not as an Android UI element.*

## Step 2: Identify parameters for each unit.
### Tabulated list of parameters for each unit.

| Unit # | Parameters        |
|--------|-------------------|
| 1      | timestamp(long)   |
| 2      | timestamp(String) |
| 3      | time(long)        |
| 4      | time(string)      |
| 5      | time(long)        |
| 6      | time(string)      |
| 7      | time(long)        |
| 8      | old(String)       |
|        | newDate(String)   |
|        | dateFormats(Enum) |
| 9      | old(String)       |
|        | newDate(String)   |
|        | dateFormats(Enum) |
| 10     | old(String)       |
|        | newDate(String)   |
|        | dateFormats(Enum) |
| 11     | date(String)      |
| 12     | date(String)      |
|        | dateFormats(Enum) |
| 13     | dateFormats(Enum) |
| 14     | dateFormats(Enum) |
|        | date(long)        |
| 15     | numOfDays(int)    |

## Step 3: Characteristics, Blocks, Constraints
### Unit 1:
| Parameter | Characteristic                  | Block ID | Description                       | Properties                           | Constraints   |
|-----------|---------------------------------|----------|-----------------------------------|--------------------------------------|---------------|
| timestamp | C1:What epoch is being inputed? | A1       | Post-Epoch > 0                    | [BASE]<br/>[NON_ZERO]<br/>[POSITIVE] |               |
|           |                                 | A2       | Unix Epoch = 0                    | [ZERO]                               |               |
|           |                                 | A3       | Pre-Epoch  < 0                    | [NON-ZERO]<br/>[NEGATIVE]            |               |
|           |                                 | A4       | Way into the future               | [POSITIVE_EX]                        | [SINGLE]      |
|           |                                 | A5       | Way into the past                 | [NEGATIVE_EX]                        | [SINGLE]      |
|           | C2:Is it 'today'?               | B1       | Yesterday < Today 00:00:00        | [YESTERDAY_TIME]                     | [if POSITIVE] |
|           |                                 | B2       | Today, [00:00:00, 12:59:59.999pm] | [TODAY_TIME]                         | [if POSITIVE] |
|           |                                 | B2       | Tomorrow > Today 12:59:59.999pm   | [TOMORROW_TIME]                      | [if POSITIVE] |


