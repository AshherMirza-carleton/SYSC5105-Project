package datehelpertest.utils;

public abstract class DateHelperTestGenerator {
    private enum constraints {ERROR, NOT_EMPTY, NON_NUMERIC, POSITIVE, NEGATIVE}
    private enum properties {BASE, LONG_something, STRING_something, ENUM_something} //TODO: flesh out the various properties

    abstract void generate();
}
