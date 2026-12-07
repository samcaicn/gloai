package com.yunke.common.net.entity;
public class QueryCompanyListItemEntity implements x2.b {
    private String id;
    private String name;
    private String oper_name;
    private String start_date;

    public QueryCompanyListItemEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getOper_name()
    {
        return this.oper_name;
    }

    public String getStart_date()
    {
        return this.start_date;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setOper_name(String p1)
    {
        this.oper_name = p1;
        return;
    }

    public void setStart_date(String p1)
    {
        this.start_date = p1;
        return;
    }
}
