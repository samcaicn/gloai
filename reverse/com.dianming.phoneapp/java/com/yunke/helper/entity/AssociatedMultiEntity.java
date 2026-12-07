package com.yunke.helper.entity;
public class AssociatedMultiEntity {
    private com.yunke.common.net.entity.AssociatedFriendEntity data;
    private String title;
    private int type;

    public AssociatedMultiEntity()
    {
        this.type = 0;
        return;
    }

    public AssociatedMultiEntity(String p2, com.yunke.common.net.entity.AssociatedFriendEntity p3)
    {
        this.type = 0;
        this.title = p2;
        this.data = p3;
        return;
    }

    public com.yunke.common.net.entity.AssociatedFriendEntity getData()
    {
        return this.data;
    }

    public String getTitle()
    {
        return this.title;
    }

    public int getType()
    {
        return this.type;
    }

    public void setData(com.yunke.common.net.entity.AssociatedFriendEntity p1)
    {
        this.data = p1;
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
