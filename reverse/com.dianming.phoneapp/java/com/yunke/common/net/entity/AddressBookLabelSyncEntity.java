package com.yunke.common.net.entity;
public class AddressBookLabelSyncEntity {
    private java.util.List labelList;
    private String nikeName;
    private String userWxid;

    public AddressBookLabelSyncEntity()
    {
        return;
    }

    public java.util.List getLabelList()
    {
        return this.labelList;
    }

    public String getNikeName()
    {
        return this.nikeName;
    }

    public String getUserWxid()
    {
        return this.userWxid;
    }

    public com.yunke.common.net.entity.AddressBookLabelSyncEntity setLabelList(java.util.List p1)
    {
        this.labelList = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddressBookLabelSyncEntity setNikeName(String p1)
    {
        this.nikeName = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddressBookLabelSyncEntity setUserWxid(String p1)
    {
        this.userWxid = p1;
        return this;
    }
}
