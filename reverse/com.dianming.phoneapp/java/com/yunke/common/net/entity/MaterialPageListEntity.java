package com.yunke.common.net.entity;
public class MaterialPageListEntity implements x2.b {
    private String createTime;
    private String desc;
    private String id;
    private java.util.List msgs;
    private String name;
    private com.yunke.common.net.entity.MaterialStatsEntity stats;
    private int type;
    private String updateTime;

    public MaterialPageListEntity()
    {
        return;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getId()
    {
        return this.id;
    }

    public java.util.List getMsgs()
    {
        return this.msgs;
    }

    public String getName()
    {
        return this.name;
    }

    public com.yunke.common.net.entity.MaterialStatsEntity getStats()
    {
        return this.stats;
    }

    public int getType()
    {
        return this.type;
    }

    public String getUpdateTime()
    {
        return this.updateTime;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setStats(com.yunke.common.net.entity.MaterialStatsEntity p1)
    {
        this.stats = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setUpdateTime(String p1)
    {
        this.updateTime = p1;
        return;
    }
}
