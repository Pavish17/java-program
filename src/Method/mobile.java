package Method;
class Mobiledemo{
	private String brand;
	private String model;
	private double price;
	 
	public void  setbrand(String brand) {
		this.brand=brand;
	}
	public String getbrand() {
		return brand;
	}
	public void setmodel(String model) {
		this.model=model;
	}
	public String getmodel() {
		return model;
	}
	public void  setprice(double price) {
		this.price=price;
	}
	public double getprice() {
		return price;
	}
}
public class mobile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobiledemo s=new Mobiledemo();
		s.setbrand("AAA");
		s.setmodel("BBB");	
		s.setprice(123465);
		System.out.println("Brand: " + s.getbrand());
		System.out.println("Model: " + s.getmodel());
		System.out.println("Price: " + s.getprice());
	}

}
