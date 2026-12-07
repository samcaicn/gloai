package com.yunke.common.net.entity;
public class EnterpriseBaseEntity implements x2.b {
    private java.util.List agents;
    private int limit;
    private int offset;
    private int total_count;

    public EnterpriseBaseEntity()
    {
        return;
    }

    public java.util.List getAgents()
    {
        return this.agents;
    }

    public int getLimit()
    {
        return this.limit;
    }

    public int getOffset()
    {
        return this.offset;
    }

    public int getTotal_count()
    {
        return this.total_count;
    }

    public void setAgents(java.util.List p1)
    {
        this.agents = p1;
        return;
    }

    public void setLimit(int p1)
    {
        this.limit = p1;
        return;
    }

    public void setOffset(int p1)
    {
        this.offset = p1;
        return;
    }

    public void setTotal_count(int p1)
    {
        this.total_count = p1;
        return;
    }
}
