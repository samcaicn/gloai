package com.yunke.common.net.request;
public class MaterialLabelSettingBody implements com.yunke.common.net.request.Body {
    private java.util.List auGroups;
    private java.util.List delGroupIds;
    private java.util.List hideGroups;

    public MaterialLabelSettingBody()
    {
        return;
    }

    public java.util.List getAuGroups()
    {
        return this.auGroups;
    }

    public java.util.List getDelGroupIds()
    {
        return this.delGroupIds;
    }

    public java.util.List getHideGroups()
    {
        return this.hideGroups;
    }

    public void setAuGroups(java.util.List p1)
    {
        this.auGroups = p1;
        return;
    }

    public void setDelGroupIds(java.util.List p1)
    {
        this.delGroupIds = p1;
        return;
    }

    public void setHideGroups(java.util.List p1)
    {
        this.hideGroups = p1;
        return;
    }
}
