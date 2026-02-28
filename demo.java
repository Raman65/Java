class demo {
  public static void main(String[] args) {
    String s = "Hello, World!";
    s=s+" Welcome to Java programming.";
    System.out.println(s);

    StringBuffer sb = new StringBuffer("Hello, World!");
    sb.append(" Welcome to Java programming.");
    System.out.println(sb);
    sb.reverse();
    System.out.println(sb);

    StringBuffer sb2 = new StringBuffer("Hello, World!");
    sb2.append(" Welcome to Java programming.");
    System.out.println(sb2);   
    System.out.println(sb2.reverse());
    System.out.println(sb2);
  }
}
