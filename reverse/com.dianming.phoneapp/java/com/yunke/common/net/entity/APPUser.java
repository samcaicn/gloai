package com.yunke.common.net.entity;
public class APPUser implements x2.b, android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    public String bindState;
    private String company;
    public String companyCode;
    public String headUrl;
    private String id;
    public String name;
    public String phone;
    public String token;
    public String type;
    public String userId;
    public String userType;

    static APPUser()
    {
        com.yunke.common.net.entity.APPUser.CREATOR = new com.yunke.common.net.entity.APPUser$1();
        return;
    }

    public APPUser()
    {
        this.type = "0";
        return;
    }

    protected APPUser(android.os.Parcel p2)
    {
        this.type = "0";
        this.phone = p2.readString();
        this.name = p2.readString();
        this.token = p2.readString();
        this.userType = p2.readString();
        this.userId = p2.readString();
        this.companyCode = p2.readString();
        this.bindState = p2.readString();
        this.headUrl = p2.readString();
        this.company = p2.readString();
        this.id = p2.readString();
        this.type = p2.readString();
        return;
    }

    public APPUser(com.yunke.common.net.entity.SwitchUser p3)
    {
        this.type = "0";
        this.phone = p3.getPhone();
        this.name = p3.getName();
        this.token = p3.getToken();
        this.userId = p3.getId();
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append(p3.getUserType());
        v0_4.append("");
        this.type = v0_4.toString();
        this.companyCode = p3.getCompanyCode();
        this.company = p3.getCompany();
        this.company = p3.getCompany();
        StringBuilder v0_10 = new StringBuilder();
        v0_10.append(p3.getUserType());
        v0_10.append("");
        this.userType = v0_10.toString();
        return;
    }

    public APPUser(String p1, String p2, String p3, String p4, String p5)
    {
        this.phone = p1;
        this.name = p2;
        this.token = p3;
        this.userId = p4;
        this.type = p5;
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getBindState()
    {
        return this.bindState;
    }

    public String getCompany()
    {
        return this.company;
    }

    public String getCompanyCode()
    {
        if (!android.text.TextUtils.isEmpty(this.companyCode)) {
            return this.companyCode;
        } else {
            return "";
        }
    }

    public String getHeadUrl()
    {
        return this.headUrl;
    }

    public String getName()
    {
        return this.name;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getToken()
    {
        return this.token;
    }

    public String getType()
    {
        return this.type;
    }

    public String getUserId()
    {
        if (!android.text.TextUtils.isEmpty(this.userId)) {
            return this.userId;
        } else {
            return "";
        }
    }

    public String getUserType()
    {
        return this.userType;
    }

    public void readFromParcel(android.os.Parcel p2)
    {
        this.phone = p2.readString();
        this.name = p2.readString();
        this.token = p2.readString();
        this.userType = p2.readString();
        this.userId = p2.readString();
        this.companyCode = p2.readString();
        this.bindState = p2.readString();
        this.headUrl = p2.readString();
        this.company = p2.readString();
        this.id = p2.readString();
        this.type = p2.readString();
        return;
    }

    public void setBindState(String p1)
    {
        this.bindState = p1;
        return;
    }

    public void setCompany(String p1)
    {
        this.company = p1;
        return;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setHeadUrl(String p1)
    {
        this.headUrl = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setToken(String p1)
    {
        this.token = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setUserType(String p1)
    {
        this.userType = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("APPUser{phone=\'");
        v0_1.append(this.phone);
        v0_1.append(39);
        v0_1.append(", name=\'");
        v0_1.append(this.name);
        v0_1.append(39);
        v0_1.append(", token=\'");
        v0_1.append(this.token);
        v0_1.append(39);
        v0_1.append(", userType=\'");
        v0_1.append(this.userType);
        v0_1.append(39);
        v0_1.append(", userId=\'");
        v0_1.append(this.userId);
        v0_1.append(39);
        v0_1.append(", companyCode=\'");
        v0_1.append(this.companyCode);
        v0_1.append(39);
        v0_1.append(", bindState=\'");
        v0_1.append(this.bindState);
        v0_1.append(39);
        v0_1.append(", type=\'");
        v0_1.append(this.type);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.phone);
        p1.writeString(this.name);
        p1.writeString(this.token);
        p1.writeString(this.userType);
        p1.writeString(this.userId);
        p1.writeString(this.companyCode);
        p1.writeString(this.bindState);
        p1.writeString(this.headUrl);
        p1.writeString(this.company);
        p1.writeString(this.id);
        p1.writeString(this.type);
        return;
    }
}
