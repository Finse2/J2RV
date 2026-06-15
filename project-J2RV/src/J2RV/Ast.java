package J2RV;
import java.util.List;

public class Ast {
    public static class Program {
        public final List<Stmt> statements;

        public Program(List<Stmt> statements) {
            this.statements = statements;
        }
    }
    public static abstract class Stmt {}
    
    public static class IntDecl extends Stmt {
        public final String name;
        public final Expr initializer;

        public IntDecl(String name, Expr initializer) {
            this.name = name;
            this.initializer = initializer;
        }
    }
    public static class PrintStmt extends Stmt {
        public final Expr expression;

        public PrintStmt(Expr expression) {
            this.expression = expression;
        }
    }

    public static class IfStmt extends Stmt {
        public final Expr condition;
        public final Stmt thenBranch;
        public final Stmt elseBranch;

        public IfStmt(Expr condition, Stmt thenBranch, Stmt elseBranch) {
            this.condition = condition;
            this.thenBranch = thenBranch;
            this.elseBranch = elseBranch;
        }
    }
    public static abstract class Expr {
    }

    public static class Literal extends Expr {
        public final int value;

        public Literal(int value) {
            this.value = value;
        }
    }

    public static class Variable extends Expr {
        public final String name;

        public Variable(String name) {
            this.name = name;
        }
    }

    public static class Binary extends Expr {
        public final Expr left;
        public final TokenType operator;
        public final Expr right;

        public Binary(Expr left, TokenType operator, Expr right) {
            this.left = left;
            this.operator = operator;
            this.right = right;
        }
    }
}
