package com.yunke.common.net.request;
public final class ProtectListBody implements com.yunke.common.net.request.Body {
    private int source;

    public ProtectListBody()
    {
        this(0, 1, 0);
        return;
    }

    public ProtectListBody(int p1)
    {
        this.source = p1;
        return;
    }

    public synthetic ProtectListBody(int p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.common.net.request.ProtectListBody copy$default(com.yunke.common.net.request.ProtectListBody p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.source;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.source;
    }

    public final com.yunke.common.net.request.ProtectListBody copy(int p2)
    {
        return new com.yunke.common.net.request.ProtectListBody(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.common.net.request.ProtectListBody)) {
                if (this.source == ((com.yunke.common.net.request.ProtectListBody) p4).source) {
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

    public final int getSource()
    {
        return this.source;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.source);
    }

    public final void setSource(int p1)
    {
        this.source = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("ProtectListBody(source=");
        v0_1.append(this.source);
        v0_1.append(41);
        return v0_1.toString();
    }
}
