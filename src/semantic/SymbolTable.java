package semantic;

/**
 * Manages nested lexical scopes during semantic analysis.
 */
public class SymbolTable {
    private Scope currentScope = new Scope(null);

    public void enterScope() {
        currentScope = new Scope(currentScope);
    }

    public void exitScope() {
        if (currentScope.getParent() != null) {
            currentScope = currentScope.getParent();
        }
    }

    public boolean define(Symbol symbol) {
        return currentScope.define(symbol);
    }

    public Symbol resolve(String name) {
        return currentScope.resolve(name);
    }
}
