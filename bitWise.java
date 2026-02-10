public class bitWise {

  public static void main(String[] args) {
    int a = 60; // In binary: 0011 1100
    int b = 13; // In binary: 0000 1101

    System.out.println("a & b: " + (a & b)); // Bitwise AND 0000 1100 = 12
    System.out.println("a | b: " + (a | b)); // Bitwise OR  00111101 = 61
    System.out.println("a ^ b: " + (a ^ b)); // Bitwise XOR 00110001 = 49
    System.out.println("~a: " + (~a)); // Bitwise NOT 1100 0011 = -61
    System.out.println("a << 2: " + (a << 2)); // Left shift
    System.out.println("a >> 2: " + (a >> 2)); // Right shift
    System.out.println("a >>> 1: " + (a >>> 2)); // Unsigned right shift
  }
} 