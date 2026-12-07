package com.yunke.home.model.request;
public final class GetAgentsRequest {
    private final int limit;
    private final int offset;
    private final int type;
    private final String user_id;

    public GetAgentsRequest(int p1, int p2, int p3, String p4)
    {
        this.type = p1;
        this.limit = p2;
        this.offset = p3;
        this.user_id = p4;
        return;
    }

    public final int getLimit()
    {
        return this.limit;
    }

    public final int getOffset()
    {
        return this.offset;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }
}
