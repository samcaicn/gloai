package com.yunke.common.net.request.wechat;
public class UserInfoBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private String contactLabelValues;
    private String description;
    private String friendAlias;
    private String friendNickName;
    private String friendPhone;
    private String friendWxRemark;
    private String gender;
    private String pin;
    private String productType;
    private String region;
    private String taskFrom;

    public UserInfoBody()
    {
        return;
    }

    public String getContactLabelValues()
    {
        return this.contactLabelValues;
    }

    public String getDescription()
    {
        return this.description;
    }

    public String getFriendAlias()
    {
        return this.friendAlias;
    }

    public String getFriendNickName()
    {
        return this.friendNickName;
    }

    public String getFriendPhone()
    {
        return this.friendPhone;
    }

    public String getFriendWxRemark()
    {
        return this.friendWxRemark;
    }

    public String getGender()
    {
        return this.gender;
    }

    public String getPin()
    {
        return this.pin;
    }

    public String getProductType()
    {
        return this.productType;
    }

    public String getRegion()
    {
        return this.region;
    }

    public String getTaskFrom()
    {
        return this.taskFrom;
    }

    public void setContactLabelValues(String p1)
    {
        this.contactLabelValues = p1;
        return;
    }

    public void setDescription(String p1)
    {
        this.description = p1;
        return;
    }

    public void setFriendAlias(String p1)
    {
        this.friendAlias = p1;
        return;
    }

    public void setFriendNickName(String p1)
    {
        this.friendNickName = p1;
        return;
    }

    public void setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return;
    }

    public void setFriendWxRemark(String p1)
    {
        this.friendWxRemark = p1;
        return;
    }

    public void setGender(String p1)
    {
        this.gender = p1;
        return;
    }

    public void setPin(String p1)
    {
        this.pin = p1;
        return;
    }

    public void setProductType(String p1)
    {
        this.productType = p1;
        return;
    }

    public void setRegion(String p1)
    {
        this.region = p1;
        return;
    }

    public void setTaskFrom(String p1)
    {
        this.taskFrom = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("UserInfoBody{contactLabelValues=\'");
        v0_1.append(this.contactLabelValues);
        v0_1.append(39);
        v0_1.append(", description=\'");
        v0_1.append(this.description);
        v0_1.append(39);
        v0_1.append(", friendAlias=\'");
        v0_1.append(this.friendAlias);
        v0_1.append(39);
        v0_1.append(", friendNickName=\'");
        v0_1.append(this.friendNickName);
        v0_1.append(39);
        v0_1.append(", friendPhone=\'");
        v0_1.append(this.friendPhone);
        v0_1.append(39);
        v0_1.append(", friendWxRemark=\'");
        v0_1.append(this.friendWxRemark);
        v0_1.append(39);
        v0_1.append(", gender=\'");
        v0_1.append(this.gender);
        v0_1.append(39);
        v0_1.append(", region=\'");
        v0_1.append(this.region);
        v0_1.append(39);
        v0_1.append(", pin=\'");
        v0_1.append(this.pin);
        v0_1.append(39);
        v0_1.append(", productType=\'");
        v0_1.append(this.productType);
        v0_1.append(39);
        v0_1.append(", taskFrom=\'");
        v0_1.append(this.taskFrom);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
