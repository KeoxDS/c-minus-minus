package semantic;

/**
 * Common interface for entries stored in the {@link SymbolTable}.
 */
public interface Symbol {
    String getName();
    int getLine();
}
