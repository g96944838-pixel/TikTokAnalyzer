package com.example.tiktokanalyzer;

import java.util.List;

public class AnalysisResult {
    private boolean success;
    private String errorMessage;
    private String username1;
    private String username2;
    private List<String> commonFollowers;
    private List<String> commonFollowing;
    private UserData user1Data;
    private UserData user2Data;

    // Геттеры и сеттеры
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public String getUsername1() { return username1; }
    public void setUsername1(String username1) { this.username1 = username1; }

    public String getUsername2() { return username2; }
    public void setUsername2(String username2) { this.username2 = username2; }

    public List<String> getCommonFollowers() { return commonFollowers; }
    public void setCommonFollowers(List<String> commonFollowers) {
        this.commonFollowers = commonFollowers;
    }

    public List<String> getCommonFollowing() { return commonFollowing; }
    public void setCommonFollowing(List<String> commonFollowing) {
        this.commonFollowing = commonFollowing;
    }

    public UserData getUser1Data() { return user1Data; }
    public void setUser1Data(UserData user1Data) { this.user1Data = user1Data; }

    public UserData getUser2Data() { return user2Data; }
    public void setUser2Data(UserData user2Data) { this.user2Data = user2Data; }
}
