package com.example.customfunmotoworxapp.data;

public class UserProfile {
    private long id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String homeAddress;
    private String shippingAddress;
    private String avatarColorHex;
    private int selectedLogoOption; // 1 to 5

    public UserProfile() {
        this.selectedLogoOption = 1;
        this.avatarColorHex = "#FF6B00";
    }

    public UserProfile(long id, String username, String password, String firstName, String lastName,
                       String email, String phone, String homeAddress, String shippingAddress,
                       String avatarColorHex, int selectedLogoOption) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.homeAddress = homeAddress;
        this.shippingAddress = shippingAddress;
        this.avatarColorHex = avatarColorHex;
        this.selectedLogoOption = selectedLogoOption;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDisplayName() {
        if (firstName != null && !firstName.isEmpty()) {
            return firstName + " " + (lastName != null ? lastName : "");
        }
        return username;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getAvatarColorHex() { return avatarColorHex; }
    public void setAvatarColorHex(String avatarColorHex) { this.avatarColorHex = avatarColorHex; }

    public int getSelectedLogoOption() { return selectedLogoOption; }
    public void setSelectedLogoOption(int selectedLogoOption) { this.selectedLogoOption = selectedLogoOption; }
}