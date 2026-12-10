package com.example.customfunmotoworxapp.data;

public class ChatMessage {
    private long id;
    private long projectId;
    private long profileId;
    private String senderName;
    private String senderType; // USER, SPECIALIST, SYSTEM
    private String text;
    private String timestamp;
    private String messageType; // TEXT, APPROVAL_REQUEST, PAYMENT_REQUEST
    private String approvalStatus; // PENDING, APPROVED, DECLINED
    private String itemTitle;
    private String itemDetails;
    private double itemPrice;

    public ChatMessage() {
        this.senderType = "SPECIALIST";
        this.messageType = "TEXT";
        this.approvalStatus = "PENDING";
    }

    public ChatMessage(long id, long projectId, long profileId, String senderName,
                       String senderType, String text, String timestamp, String messageType,
                       String approvalStatus, String itemTitle, String itemDetails, double itemPrice) {
        this.id = id;
        this.projectId = projectId;
        this.profileId = profileId;
        this.senderName = senderName;
        this.senderType = senderType;
        this.text = text;
        this.timestamp = timestamp;
        this.messageType = messageType;
        this.approvalStatus = approvalStatus;
        this.itemTitle = itemTitle;
        this.itemDetails = itemDetails;
        this.itemPrice = itemPrice;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getProjectId() { return projectId; }
    public void setProjectId(long projectId) { this.projectId = projectId; }

    public long getProfileId() { return profileId; }
    public void setProfileId(long profileId) { this.profileId = profileId; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public String getSenderType() { return senderType; }
    public void setSenderType(String senderType) { this.senderType = senderType; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }

    public String getItemTitle() { return itemTitle; }
    public void setItemTitle(String itemTitle) { this.itemTitle = itemTitle; }

    public String getItemDetails() { return itemDetails; }
    public void setItemDetails(String itemDetails) { this.itemDetails = itemDetails; }

    public double getItemPrice() { return itemPrice; }
    public void setItemPrice(double itemPrice) { this.itemPrice = itemPrice; }
}