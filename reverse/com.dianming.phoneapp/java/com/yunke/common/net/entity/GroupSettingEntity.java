package com.yunke.common.net.entity;
public class GroupSettingEntity implements x2.b {
    private String announcement;
    private boolean bdCreate;
    private String bdNickname;
    private int createCount;
    private String createMode;
    private int disband;
    private int forbidAddContact;
    private int forbidRename;
    private int id;
    private String joinNotice;
    private java.util.List members;
    private String newNickname;
    private String nickname;
    private int operateType;
    private String parentIdStr;
    private int type;
    private Integer wxGroupType;

    public GroupSettingEntity()
    {
        return;
    }

    public String getAnnouncement()
    {
        if (!android.text.TextUtils.isEmpty(this.announcement)) {
            return this.announcement;
        } else {
            return "";
        }
    }

    public String getBdNickname()
    {
        return this.bdNickname;
    }

    public int getCreateCount()
    {
        return this.createCount;
    }

    public String getCreateMode()
    {
        return this.createMode;
    }

    public int getDisband()
    {
        return this.disband;
    }

    public int getForbidAddContact()
    {
        return this.forbidAddContact;
    }

    public int getForbidRename()
    {
        return this.forbidRename;
    }

    public int getId()
    {
        return this.id;
    }

    public String getJoinNotice()
    {
        return this.joinNotice;
    }

    public int getMaxMemberCount499()
    {
        int v0_0 = this.createCount;
        if (v0_0 <= 1) {
            return 499;
        } else {
            return v0_0;
        }
    }

    public int getMaxMemberCount499Add()
    {
        return 499;
    }

    public int getMaxMemberCount500()
    {
        int v0_0 = this.createCount;
        if (v0_0 <= 1) {
            return 500;
        } else {
            return v0_0;
        }
    }

    public int getMaxMemberCount500Add()
    {
        return 500;
    }

    public java.util.List getMembers()
    {
        return this.members;
    }

    public String getNewNickname()
    {
        return this.newNickname;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public int getOperateType()
    {
        return this.operateType;
    }

    public String getParentIdStr()
    {
        return this.parentIdStr;
    }

    public int getType()
    {
        return this.type;
    }

    public Integer getWxGroupType()
    {
        return this.wxGroupType;
    }

    public boolean isBdCreate()
    {
        return this.bdCreate;
    }

    public void setAnnouncement(String p1)
    {
        this.announcement = p1;
        return;
    }

    public void setBdCreate(boolean p1)
    {
        this.bdCreate = p1;
        return;
    }

    public void setBdNickname(String p1)
    {
        this.bdNickname = p1;
        return;
    }

    public void setCreateCount(int p1)
    {
        this.createCount = p1;
        return;
    }

    public void setCreateMode(String p1)
    {
        this.createMode = p1;
        return;
    }

    public void setDisband(int p1)
    {
        this.disband = p1;
        return;
    }

    public void setForbidAddContact(int p1)
    {
        this.forbidAddContact = p1;
        return;
    }

    public void setForbidRename(int p1)
    {
        this.forbidRename = p1;
        return;
    }

    public void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public void setJoinNotice(String p1)
    {
        this.joinNotice = p1;
        return;
    }

    public void setMembers(java.util.List p1)
    {
        this.members = p1;
        return;
    }

    public void setNewNickname(String p1)
    {
        this.newNickname = p1;
        return;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setOperateType(int p1)
    {
        this.operateType = p1;
        return;
    }

    public void setParentIdStr(String p1)
    {
        this.parentIdStr = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setWxGroupType(Integer p1)
    {
        this.wxGroupType = p1;
        return;
    }
}
