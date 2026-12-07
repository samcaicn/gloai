package com.yunke.common.net.request.phrasery;
public final class DelBody implements com.yunke.common.net.request.Body {
    private String id;
    private java.util.List ids;

    public DelBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public DelBody(String p1, java.util.List p2)
    {
        this.id = p1;
        this.ids = p2;
        return;
    }

    public synthetic DelBody(String p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.DelBody copy$default(com.yunke.common.net.request.phrasery.DelBody p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.ids;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final java.util.List component2()
    {
        return this.ids;
    }

    public final com.yunke.common.net.request.phrasery.DelBody copy(String p2, java.util.List p3)
    {
        return new com.yunke.common.net.request.phrasery.DelBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.DelBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.request.phrasery.DelBody) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.ids, ((com.yunke.common.net.request.phrasery.DelBody) p5).ids)) {
                        return 1;
                    } else {
                        return 0;
                    }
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

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getIds()
    {
        return this.ids;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2 = this.ids;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setIds(java.util.List p1)
    {
        this.ids = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("DelBody(id=");
        v0_1.append(this.id);
        v0_1.append(", ids=");
        v0_1.append(this.ids);
        v0_1.append(41);
        return v0_1.toString();
    }
}
