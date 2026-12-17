package semantic;

import ast.DataType;

/**
 * Symbol table entry for a variable, array, or formal parameter.
 */
public class VarSymbol implements Symbol {
    private final String name;
    private final DataType type;
    private final boolean array;
    private final Integer arraySize;
    private final int line;
    private final boolean global;
    private final int offset;

    public VarSymbol(String name, DataType type, Integer arraySize, int line) {
        this(name, type, arraySize, line, false, 0);
    }

    public VarSymbol(String name, DataType type, Integer arraySize, int line, boolean global, int offset) {
        this.name = name;
        this.type = type;
        this.array = arraySize != null;
        this.arraySize = arraySize;
        this.line = line;
        this.global = global;
        this.offset = offset;
    }

    @Override
    public String getName() {
        return name;
    }

    public DataType getType() {
        return type;
    }

    public boolean isArray() {
        return array;
    }

    public Integer getArraySize() {
        return arraySize;
    }

    @Override
    public int getLine() {
        return line;
    }

    public boolean isGlobal() {
        return global;
    }

    public int getOffset() {
        return offset;
    }

    @Override
    public String toString() {
        return array
                ? type + " " + name + "[" + arraySize + "]"
                : type + " " + name;
    }
}
