package com.yunke.common.net.entity;
public class PublishLabelGroupEntity implements x2.b {
    private String content;
    private String id;
    private int isCompanyMaterial;
    private int labelType;
    private boolean selected;
    private int type;

    public PublishLabelGroupEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.PublishLabelGroupEntity content(String p1)
    {
        this.content = p1;
        return this;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getId()
    {
        return this.id;
    }

    public int getIsCompanyMaterial()
    {
        return this.isCompanyMaterial;
    }

    public int getLabelType()
    {
        return this.labelType;
    }

    public int getType()
    {
        return this.type;
    }

    public com.yunke.common.net.entity.PublishLabelGroupEntity id(String p1)
    {
        this.id = p1;
        return this;
    }

    public boolean isSelected()
    {
        return this.selected;
    }

    public com.yunke.common.net.entity.PublishLabelGroupEntity labelType(int p1)
    {
        this.labelType = p1;
        return this;
    }

    public com.yunke.common.net.entity.PublishLabelGroupEntity selected(boolean p1)
    {
        this.selected = p1;
        return this;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setIsCompanyMaterial(int p1)
    {
        this.isCompanyMaterial = p1;
        return;
    }

    public void setLabelType(int p1)
    {
        this.labelType = p1;
        return;
    }

    public void setSelected(boolean p1)
    {
        this.selected = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PublishLableEntity{id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", labelType=");
        v0_1.append(this.labelType);
        v0_1.append(", content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", isCompanyMaterial=");
        v0_1.append(this.isCompanyMaterial);
        v0_1.append(", selected=");
        v0_1.append(this.selected);
        v0_1.append(125);
        return v0_1.toString();
    }

    public com.yunke.common.net.entity.PublishLabelGroupEntity type(int p1)
    {
        this.type = p1;
        return this;
    }
}
