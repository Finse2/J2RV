package J2RV;

public enum TokenType {
    // Keywords
    INT,
    PRINT,
    IF,
    ELSE,
    ELIF,

    // Literals and identifiers
    IDENTIFIER,
    INTEGER,

    // Arithmetic operators
    PLUS,
    MINUS,
    STAR,
    SLASH,

    // Assignment = 
    ASSIGN,

    BANG_EQUAL,
    EQUAL_EQUAL,
    GREATER,
    GREATER_EQUAL,
    LESS,
    LESS_EQUAL,

    LEFT_PAREN,
    RIGHT_PAREN,
    LEFT_BRACE,
    RIGHT_BRACE,
    SEMICOLON,

    // End-of-file
    EOF
}
