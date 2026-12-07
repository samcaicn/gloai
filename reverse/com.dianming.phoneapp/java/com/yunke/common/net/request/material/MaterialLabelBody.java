package com.yunke.common.net.request.material;
public class MaterialLabelBody implements com.yunke.common.net.request.Body {
    private String groupType;

    public MaterialLabelBody()
    {
        return;
    }

    public String getGroupType()
    {
        return this.groupType;
    }

    public com.yunke.common.net.request.material.MaterialLabelBody setGroupType(String p1)
    {
        this.groupType = p1;
        return this;
    }
}
