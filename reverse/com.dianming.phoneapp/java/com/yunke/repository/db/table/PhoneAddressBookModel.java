package com.yunke.repository.db.table;
public final class PhoneAddressBookModel implements java.io.Serializable {
    private java.util.Date createTime;
    private String name;
    private String phone;
    private boolean select;
    private int state;

    public PhoneAddressBookModel()
    {
        this.phone = "";
        return;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final boolean getSelect()
    {
        return this.select;
    }

    public final int getState()
    {
        return this.state;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public final void setPhone(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.phone = p2;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.select = p1;
        return;
    }

    public final void setState(int p1)
    {
        this.state = p1;
        return;
    }
}
