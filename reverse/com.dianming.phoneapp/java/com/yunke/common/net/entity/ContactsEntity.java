package com.yunke.common.net.entity;
public class ContactsEntity implements x2.b {
    private String cellPhone;
    private boolean check;
    private String company;
    private int custLevel;
    private String customerName;
    private String editorID;
    private String id;
    private String letters;
    private boolean mFlag;
    private String userKey;

    public ContactsEntity()
    {
        this.mFlag = 0;
        this.check = 0;
        return;
    }

    public String getCellPhone()
    {
        return this.cellPhone;
    }

    public String getCompany()
    {
        return this.company;
    }

    public int getCustLevel()
    {
        return this.custLevel;
    }

    public String getCustomerName()
    {
        return this.customerName;
    }

    public String getEditorID()
    {
        return this.editorID;
    }

    public String getId()
    {
        return this.id;
    }

    public String getLetters()
    {
        return this.letters;
    }

    public String getUserKey()
    {
        return this.userKey;
    }

    public boolean isCheck()
    {
        return this.check;
    }

    public boolean ismFlag()
    {
        return this.mFlag;
    }

    public void setCellPhone(String p1)
    {
        this.cellPhone = p1;
        return;
    }

    public void setCheck(boolean p1)
    {
        this.check = p1;
        return;
    }

    public void setCompany(String p1)
    {
        this.company = p1;
        return;
    }

    public void setCustLevel(int p1)
    {
        this.custLevel = p1;
        return;
    }

    public void setCustomerName(String p1)
    {
        this.customerName = p1;
        return;
    }

    public void setEditorID(String p1)
    {
        this.editorID = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setLetters(String p1)
    {
        this.letters = p1;
        return;
    }

    public void setUserKey(String p1)
    {
        this.userKey = p1;
        return;
    }

    public void setmFlag(boolean p1)
    {
        this.mFlag = p1;
        return;
    }
}
