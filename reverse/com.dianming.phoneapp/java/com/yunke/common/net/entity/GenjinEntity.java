package com.yunke.common.net.entity;
public class GenjinEntity implements x2.b {
    private int actionType;
    private java.util.List customerTags;
    private com.yunke.common.net.entity.GenjinEntity$FollowUpInfoBean followUpInfo;
    private String lastAction;
    private int progress;
    private String progressName;
    private java.util.List saleList;

    public GenjinEntity()
    {
        return;
    }

    public int getActionType()
    {
        return this.actionType;
    }

    public java.util.List getCutomerTags()
    {
        return this.customerTags;
    }

    public com.yunke.common.net.entity.GenjinEntity$FollowUpInfoBean getFollowUpInfo()
    {
        return this.followUpInfo;
    }

    public String getLastAction()
    {
        return this.lastAction;
    }

    public int getProgress()
    {
        return this.progress;
    }

    public String getProgressName()
    {
        return this.progressName;
    }

    public java.util.List getSaleList()
    {
        return this.saleList;
    }

    public void setActionType(int p1)
    {
        this.actionType = p1;
        return;
    }

    public void setCutomerTags(java.util.List p1)
    {
        this.customerTags = p1;
        return;
    }

    public void setFollowUpInfo(com.yunke.common.net.entity.GenjinEntity$FollowUpInfoBean p1)
    {
        this.followUpInfo = p1;
        return;
    }

    public void setLastAction(String p1)
    {
        this.lastAction = p1;
        return;
    }

    public void setProgress(int p1)
    {
        this.progress = p1;
        return;
    }

    public void setProgressName(String p1)
    {
        this.progressName = p1;
        return;
    }

    public void setSaleList(java.util.List p1)
    {
        this.saleList = p1;
        return;
    }
}
