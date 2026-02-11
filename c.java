class c1 {
  double width, height, depth;
}
public  class c {
  public static void main(String[] args)
  // {
  //   c1 mybox1 = new c1();
  //   c1 mybox2 = new c1();
  //   double vol;
  //   mybox1.width = 10;
  //   mybox1.height = 20;
  //   mybox1.depth = 15;
  //   mybox2.width = 3;
  //   mybox2.height = 6;
  //   mybox2.depth = 9;
  //   vol = mybox1.width * mybox1.height * mybox1.depth;
  //   System.out.println("Volume of Box 1 is " + vol);
  //   vol = mybox2.width * mybox2.height * mybox2.depth;
  //   System.out.println("Volume of Box 2 is " + vol);
  // }
  {
  c1 box1 = new c1();
  c1 box2 = box1;
  double vol;
  box2.width = 10;
  box2.height = 20;
  box2.depth = 30;
  vol = box1.width * box1.height * box1.depth;
  System.out.println("Volume of Box is " + vol);
  }
}
