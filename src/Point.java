class Point implements Movable {
    int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void moveUp()    { y++; }
    public void moveDown()  { y--; }
    public void moveLeft()  { x--; }
    public void moveRight() { x++; }

    public void printPosition() {
        System.out.println("x=" + x + ", y=" + y);
    }
}