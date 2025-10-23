package euclidean;

import java.util.Observable;

public class Model extends Observable {
  private int inputA;
  private int inputB;
  private int output;

  public Model() {
    this.compute();
  }

  public int computeAB(int a, int b) {
    setInputA(a);
    setInputB(b);
    int result = compute();

    return this.output;
  }

  public int compute() {
    // Ensure we are dealing with non-negative numbers for GCD calculation.
    // The GCD of a and b is the same as GCD of |a| and |b|.
    int absA = Math.abs(inputA);
    int absB = Math.abs(inputB);

    // Handle the edge case where both inputs are 0.
    // GCD(0, 0) is often considered undefined or 0 depending on context.
    // For practical purposes in programming, 0 is a reasonable result.
    if (absA == 0 && absB == 0) {
      this.output = 0;
    } else {
      this.output = computeHelper(absA, absB);
    }

    // Notify all registered observers that the state has changed.
    // The first argument (this) is the object that changed.
    // The second argument (null) means no specific data is being passed beyond the
    // change itself.
    setChanged(); // Marks this observable object as having been changed.
    notifyObservers(); // Notifies all observers.
    return this.output;
  }

  private int computeHelper(int a, int b) {
    // Base case: If the second number (b) is 0,
    // then the GCD is the first number (a).
    if (b == 0) {
      return a;
    }
    // Recursive step:
    // The GCD(a, b) is the same as GCD(b, a % b).
    // a % b is the remainder when a is divided by b.
    int remainder = a % b;
    return computeHelper(b, remainder);
  }

  public int getInputA() {
    return this.inputA;
  }

  public int getInputB() {
    return this.inputB;
  }

  public int getOutput() {
    return this.output;
  }

  public void setInputA(int a) {
    this.inputA = a;
  }

  public void setInputB(int b) {
    this.inputB = b;
  }

}
