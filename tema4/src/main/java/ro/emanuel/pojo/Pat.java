package ro.emanuel.pojo;

public class Pat {
	
	private int id;
	private String material;
	private String type;
	
	public Pat() {
		super();
	}

	public Pat(int id, String material, String type) {
		super();
		this.id = id;
		this.material = material;
		this.type = type;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	

}
