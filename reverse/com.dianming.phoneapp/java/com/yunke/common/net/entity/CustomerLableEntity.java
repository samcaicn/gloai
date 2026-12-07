package com.yunke.common.net.entity;
public class CustomerLableEntity implements x2.b {
    private boolean checked;
    private String groupId;
    private String groupName;
    private String id;
    private String tag;

    public CustomerLableEntity()
    {
        return;
    }

    public String getGroupId()
    {
        return this.groupId;
    }

    public String getGroupName()
    {
        return this.groupName;
    }

    public String getId()
    {
        return this.id;
    }

    public String getTag()
    {
        return this.tag;
    }

    public boolean isChecked()
    {
        return this.checked;
    }

    public void setChecked(boolean p1)
    {
        this.checked = p1;
        return;
    }

    public void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public void setGroupName(String p1)
    {
        this.groupName = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setTag(String p1)
    {
        this.tag = p1;
        return;
    }
}
