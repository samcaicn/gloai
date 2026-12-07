package com.yunke.home.model.request;
public final class ScriptCategoryDetailRequest {
    private final int id;

    public ScriptCategoryDetailRequest(int p1)
    {
        this.id = p1;
        return;
    }

    public static synthetic com.yunke.home.model.request.ScriptCategoryDetailRequest copy$default(com.yunke.home.model.request.ScriptCategoryDetailRequest p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.id;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final com.yunke.home.model.request.ScriptCategoryDetailRequest copy(int p1)
    {
        this = new com.yunke.home.model.request.ScriptCategoryDetailRequest;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.request.ScriptCategoryDetailRequest)) {
                if (this.id == ((com.yunke.home.model.request.ScriptCategoryDetailRequest) p4).id) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.id);
    }

    public String toString()
    {
        String v2_1 = this.id;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ScriptCategoryDetailRequest(id=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
