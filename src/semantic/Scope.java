package semantic;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a single lexical scope linked to its enclosing parent scope.
 */
public class Scope {
    private final Scope parent;
    private final Map<String, Symbol> symbols = new LinkedHashMap<>();

    public Scope(Scope parent) {
        this.parent = parent;
    }

    public Scope getParent() {
        return parent;
    }

    /**
     * Defines a symbol in this scope.
     *
     * @return {@code false} if an identifier with the same name already exists in this scope.
     */
    public boolean define(Symbol symbol) {
        if (symbols.containsKey(symbol.getName())) {
            return false;
        }
        symbols.put(symbol.getName(), symbol);
        return true;
    }

    /**
     * Looks up a symbol starting from this scope and walking up enclosing scopes.
     */
    public Symbol resolve(String name) {
        Symbol found = symbols.get(name);
        if (found != null) {
            return found;
        }
        return parent != null ? parent.resolve(name) : null;
    }
}
