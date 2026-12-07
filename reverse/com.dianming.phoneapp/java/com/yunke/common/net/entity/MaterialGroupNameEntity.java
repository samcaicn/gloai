package com.yunke.common.net.entity;
public class MaterialGroupNameEntity implements x2.b {
    private String id;
    private int isAuth;
    private int isDefault;
    private int isDelete;
    private int isSort;
    private int materialCount;
    private String name;
    private int type;

    public MaterialGroupNameEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public int getIsAuth()
    {
        return this.isAuth;
    }

    public int getIsDefault()
    {
        return this.isDefault;
    }

    public int getIsDelete()
    {
        return this.isDelete;
    }

    public int getIsSort()
    {
        return this.isSort;
    }

    public int getMaterialCount()
    {
        return this.materialCount;
    }

    public String getName()
    {
        return this.name;
    }

    public int getType()
    {
        return this.type;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setIsAuth(int p1)
    {
        this.isAuth = p1;
        return;
    }

    public void setIsDefault(int p1)
    {
        this.isDefault = p1;
        return;
    }

    public void setIsDelete(int p1)
    {
        this.isDelete = p1;
        return;
    }

    public void setIsSort(int p1)
    {
        this.isSort = p1;
        return;
    }

    public void setMaterialCount(int p1)
    {
        this.materialCount = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
