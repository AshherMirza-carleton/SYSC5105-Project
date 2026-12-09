# Metamorphic Testing - Date Helper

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

### MR3: String outputs from getters (i.e getDateOnly) can be converted to the same long input.
This MR specifically calls out that String outputs from getters like getDateOnly should be able to return the same value
as the input long when converted, if the input matches the output format. For example, 
getDateOnly returns a String in dd/MM/yyyy, if the long 


