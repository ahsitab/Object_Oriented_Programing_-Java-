
class B extends A {

	public B() {
		setI(30);
		
		System.out.println("i from B is "+i);
	}
	@Override
	public void setI(int i) {
		this.i = 4*i;
	}
}
