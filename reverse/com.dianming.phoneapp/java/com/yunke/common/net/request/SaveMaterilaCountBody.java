package com.yunke.common.net.request;
public class SaveMaterilaCountBody implements com.yunke.common.net.request.Body {
    private String materialId;
    private String materialType;

    public SaveMaterilaCountBody()
    {
        return;
    }

    public String getMaterialId()
    {
        return this.materialId;
    }

    public String getMaterialType()
    {
        return this.materialType;
    }

    public com.yunke.common.net.request.SaveMaterilaCountBody setMaterialId(String p1)
    {
        this.materialId = p1;
        return this;
    }

    public com.yunke.common.net.request.SaveMaterilaCountBody setMaterialType(String p1)
    {
        this.materialType = p1;
        return this;
    }
}
