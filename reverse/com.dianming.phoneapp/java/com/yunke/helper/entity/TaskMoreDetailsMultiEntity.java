package com.yunke.helper.entity;
public class TaskMoreDetailsMultiEntity {
    private boolean isOpen;
    private com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean item;
    private String title;
    private int type;

    public TaskMoreDetailsMultiEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean getItem()
    {
        return this.item;
    }

    public String getTitle()
    {
        return this.title;
    }

    public int getType()
    {
        return this.type;
    }

    public boolean isOpen()
    {
        return this.isOpen;
    }

    public void setItem(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p1)
    {
        this.item = p1;
        return;
    }

    public void setOpen(boolean p1)
    {
        this.isOpen = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
