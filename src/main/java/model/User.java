package model;

public class User {
    private int userId;
    private String name;
    private String username;
    private String password;
    private double revenue;

    public User(int userId, String name, String username, String password, double revenue) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.revenue = revenue;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public double getRevenue() { return revenue; }

    public void setName(String name) { this.name = name; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setRevenue(double revenue) { this.revenue = revenue; }

	@Override
	public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", username=" + username + ", revenue=" + revenue + "]";
	}
}