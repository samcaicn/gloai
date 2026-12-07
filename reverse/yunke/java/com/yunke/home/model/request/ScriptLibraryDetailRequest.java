package com.yunke.home.model.request;
public final class ScriptLibraryDetailRequest {
    private final long id;

    public ScriptLibraryDetailRequest(long p1)
    {
        this.id = p1;
        return;
    }

    public static synthetic com.yunke.home.model.request.ScriptLibraryDetailRequest copy$default(com.yunke.home.model.request.ScriptLibraryDetailRequest p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        return p0.copy(p1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final com.yunke.home.model.request.ScriptLibraryDetailRequest copy(long p1)
    {
        this = new com.yunke.home.model.request.ScriptLibraryDetailRequest;
        this(p1);
        return this;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.home.model.request.ScriptLibraryDetailRequest)) {
                if (this.id == ((com.yunke.home.model.request.ScriptLibraryDetailRequest) p6).id) {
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

    public final long getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return Long.hashCode(this.id);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = new StringBuilder;
        v3_1();
        v3_1.append("ScriptLibraryDetailRequest(id=");
        v3_1.append(v0_0);
        v3_1.append(")");
        return v3_1.toString();
    }
}
