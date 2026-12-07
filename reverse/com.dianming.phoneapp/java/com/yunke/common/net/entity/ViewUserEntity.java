package com.yunke.common.net.entity;
public class ViewUserEntity implements x2.b {
    private String bindState;
    private String company;
    private String companyname;
    private String headUrl;
    private String major;
    private String name;
    private String phone;
    private String profession;
    private String token;
    private String userCellphone;
    private String userCompanyId;
    private String userEmail;
    private String userHeaderImgUrl;
    private String userId;
    private String userRealname;
    private int userType;

    public ViewUserEntity()
    {
        return;
    }

    public String getBindState()
    {
        return this.bindState;
    }

    public String getCompany()
    {
        return this.company;
    }

    public String getCompanyName()
    {
        return this.companyname;
    }

    public String getHeadUrl()
    {
        return this.headUrl;
    }

    public String getMajor()
    {
        return this.major;
    }

    public String getName()
    {
        return this.name;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getProfession()
    {
        return this.profession;
    }

    public String getToken()
    {
        return this.token;
    }

    public String getUserCellphone()
    {
        return this.userCellphone;
    }

    public String getUserCompanyId()
    {
        return this.userCompanyId;
    }

    public String getUserEmail()
    {
        return this.userEmail;
    }

    public String getUserHeaderImgUrl()
    {
        return this.userHeaderImgUrl;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getUserRealname()
    {
        return this.userRealname;
    }

    public int getUserType()
    {
        return this.userType;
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

    public void setCompanyName(String p1)
    {
        this.companyname = p1;
        return;
    }

    public void setHeadUrl(String p1)
    {
        this.headUrl = p1;
        return;
    }

    public void setMajor(String p1)
    {
        this.major = p1;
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

    public void setProfession(String p1)
    {
        this.profession = p1;
        return;
    }

    public void setToken(String p1)
    {
        this.token = p1;
        return;
    }

    public void setUserCellphone(String p1)
    {
        this.userCellphone = p1;
        return;
    }

    public void setUserCompanyId(String p1)
    {
        this.userCompanyId = p1;
        return;
    }

    public void setUserEmail(String p1)
    {
        this.userEmail = p1;
        return;
    }

    public void setUserHeaderImgUrl(String p1)
    {
        this.userHeaderImgUrl = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setUserRealname(String p1)
    {
        this.userRealname = p1;
        return;
    }

    public void setUserType(int p1)
    {
        this.userType = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("UserEntity{token=\'");
        v0_1.append(this.token);
        v0_1.append(39);
        v0_1.append(", company=\'");
        v0_1.append(this.company);
        v0_1.append(39);
        v0_1.append(", userId=\'");
        v0_1.append(this.userId);
        v0_1.append(39);
        v0_1.append(", bindState=\'");
        v0_1.append(this.bindState);
        v0_1.append(39);
        v0_1.append(", name=\'");
        v0_1.append(this.name);
        v0_1.append(39);
        v0_1.append(", phone=\'");
        v0_1.append(this.phone);
        v0_1.append(39);
        v0_1.append(", headUrl=\'");
        v0_1.append(this.headUrl);
        v0_1.append(39);
        v0_1.append(", companyname=\'");
        v0_1.append(this.companyname);
        v0_1.append(39);
        v0_1.append(", userRealname=\'");
        v0_1.append(this.userRealname);
        v0_1.append(39);
        v0_1.append(", userCellphone=\'");
        v0_1.append(this.userCellphone);
        v0_1.append(39);
        v0_1.append(", userHeaderImgUrl=\'");
        v0_1.append(this.userHeaderImgUrl);
        v0_1.append(39);
        v0_1.append(", userEmail=\'");
        v0_1.append(this.userEmail);
        v0_1.append(39);
        v0_1.append(", profession=\'");
        v0_1.append(this.profession);
        v0_1.append(39);
        v0_1.append(", major=\'");
        v0_1.append(this.major);
        v0_1.append(39);
        v0_1.append(", userCompanyId=\'");
        v0_1.append(this.userCompanyId);
        v0_1.append(39);
        v0_1.append(", userType=");
        v0_1.append(this.userType);
        v0_1.append(125);
        return v0_1.toString();
    }
}
