# Metamorphic Testing - Date Helper

Metamorphic testing works 

## Step 1: Identify the relations

### MR1: Inversing the dateFormat (DDMMYY to YYMMDD) for valid old and newDate in getBetweenDays method produces a negative long.
This MR is specifically targeting the relation found in getBetweenDays methods, where if oldDate and newDate are valid 
older dates and newer dates but the format is swapped to the opposite like so:

> oldDate = 12/11/20 (DDMMYY), 
> newDate = 13/11/20(DDMMYY), 
> format = YYMMDD

The resulting difference should always be negative if and only if DD < YY.

### MR2: Passing the same value for oldDate and newDate in the getBetweenDays method produces 0
If oldDate == newDate, and format is the correct format for both dates, then the resulting difference should always be 0.

### MR3: The output of getDateAndTime should equal the output of getDate + ', ' + getTimeOnly
This MR specifically calls out that String outputs from getters, like getDateOnly, should return strings will only keep 
the format it is relevant to the getter. For example:
- For getDateAndTime should return the full long from the output String.
- For getDate, the output String should return only the calendar date.
- For getTimeOnly, the output String when converted should return only the timestamp without the date.
Therefore, as long as the input long is the same, the output of getDateAndTime should equal getDate + ', ' + getTimeOnly.


