package com.yunke.home.model.response;
public final class HBScriptListData {
    private final int count;
    private final boolean has_more;
    private final java.util.List list;

    public HBScriptListData(int p1, boolean p2, java.util.List p3)
    {
        this.count = p1;
        this.has_more = p2;
        this.list = p3;
        return;
    }

    public final int getCount()
    {
        return this.count;
    }

    public final boolean getHas_more()
    {
        return this.has_more;
    }

    public final java.util.List getList()
    {
        return this.list;
    }
}
