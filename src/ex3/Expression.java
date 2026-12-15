package ex3;

import java.util.function.IntBinaryOperator;

public class Expression {
	private char op;
	private Expression left;
	private Expression right;
	private int constant;

	public Expression(int constant) {
		this.op = 'c';
		this.constant = constant;
	}

	public Expression(char op, Expression left, Expression right) {
		this.op = op;
		this.left = left;
		this.right = right;
	}

	public int evaluate() {
		switch (op) {
			case 'c':
				return constant;
			case '+':
				return evaluateBinary(Integer::sum);
			case '-':
				return evaluateBinary((a, b) -> a - b);
			case '*':
				return evaluateBinary((a, b) -> a * b);
			case '/':
				return evaluateBinary((a, b) -> a / b);
			default:
				throw new IllegalStateException();
		}
	}

	// Removes duplicated left.evaluate() and right.evaluate() calls from each operator branch
	private int evaluateBinary(IntBinaryOperator operator) {
		return operator.applyAsInt(left.evaluate(), right.evaluate());
	}
}