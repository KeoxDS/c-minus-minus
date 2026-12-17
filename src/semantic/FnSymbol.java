package semantic;

import ast.DataType;

import java.util.List;

/**
 * Symbol table entry for a function declaration.
 */
public class FnSymbol implements Symbol {
    private final String name;
    private final DataType returnType;
    private final List<VarSymbol> parameters;
    private final int line;

    public FnSymbol(String name, DataType returnType, List<VarSymbol> parameters, int line) {
        this.name = name;
        this.returnType = returnType;
        this.parameters = List.copyOf(parameters);
        this.line = line;
    }

    @Override
    public String getName() {
        return name;
    }

    public DataType getReturnType() {
        return returnType;
    }

    public List<VarSymbol> getParameters() {
        return parameters;
    }

    @Override
    public int getLine() {
        return line;
    }

    @Override
    public String toString() {
        return returnType + " " + name + "(" + parameters.size() + " params)";
    }
}
