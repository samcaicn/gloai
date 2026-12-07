package com.yunke.common.net.request;
public class GroupOperateLogsBody implements com.yunke.common.net.request.Body {
    private int addMemberStatus;
    private int createGroupStatus;
    private int disbandGroupStatus;
    private int forbidAddContactStatus;
    private int forbidRenameStatus;
    private Integer id;
    private String nickname;
    private Integer objectId;
    private int operateObjectType;
    private Integer parentId;
    private int removeMemberStatus;
    private int setAdminStatus;
    private int setOwnerStatus;
    private int transferOwnerStatus;
    private int updateAnnouncementStatus;
    private int updateGroupNameStatus;

    public GroupOperateLogsBody()
    {
        return;
    }

    public int getAddMemberStatus()
    {
        return this.addMemberStatus;
    }

    public int getCreateGroupStatus()
    {
        return this.createGroupStatus;
    }

    public int getDisbandGroupStatus()
    {
        return this.disbandGroupStatus;
    }

    public int getForbidAddContactStatus()
    {
        return this.forbidAddContactStatus;
    }

    public int getForbidRenameStatus()
    {
        return this.forbidRenameStatus;
    }

    public Integer getId()
    {
        return this.id;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public Integer getObjectId()
    {
        return this.objectId;
    }

    public int getOperateObjectType()
    {
        return this.operateObjectType;
    }

    public Integer getParentId()
    {
        return this.parentId;
    }

    public int getRemoveMemberStatus()
    {
        return this.removeMemberStatus;
    }

    public int getSetAdminStatus()
    {
        return this.setAdminStatus;
    }

    public int getSetOwnerStatus()
    {
        return this.setOwnerStatus;
    }

    public int getTransferOwnerStatus()
    {
        return this.transferOwnerStatus;
    }

    public int getUpdateAnnouncementStatus()
    {
        return this.updateAnnouncementStatus;
    }

    public int getUpdateGroupNameStatus()
    {
        return this.updateGroupNameStatus;
    }

    public void setAddMemberStatus(int p1)
    {
        this.addMemberStatus = p1;
        return;
    }

    public void setCreateGroupStatus(int p1)
    {
        this.createGroupStatus = p1;
        return;
    }

    public void setDisbandGroupStatus(int p1)
    {
        this.disbandGroupStatus = p1;
        return;
    }

    public void setForbidAddContactStatus(int p1)
    {
        this.forbidAddContactStatus = p1;
        return;
    }

    public void setForbidRenameStatus(int p1)
    {
        this.forbidRenameStatus = p1;
        return;
    }

    public void setId(Integer p1)
    {
        this.id = p1;
        return;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setObjectId(Integer p1)
    {
        this.objectId = p1;
        return;
    }

    public void setOperateObjectType(int p1)
    {
        this.operateObjectType = p1;
        return;
    }

    public void setParentId(Integer p1)
    {
        this.parentId = p1;
        return;
    }

    public void setRemoveMemberStatus(int p1)
    {
        this.removeMemberStatus = p1;
        return;
    }

    public void setSetAdminStatus(int p1)
    {
        this.setAdminStatus = p1;
        return;
    }

    public void setSetOwnerStatus(int p1)
    {
        this.setOwnerStatus = p1;
        return;
    }

    public void setTransferOwnerStatus(int p1)
    {
        this.transferOwnerStatus = p1;
        return;
    }

    public void setUpdateAnnouncementStatus(int p1)
    {
        this.updateAnnouncementStatus = p1;
        return;
    }

    public void setUpdateGroupNameStatus(int p1)
    {
        this.updateGroupNameStatus = p1;
        return;
    }
}
