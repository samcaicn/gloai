package com.yunke.common.net.request.phrasery;
public final class GroupAuBody implements com.yunke.common.net.request.Body {
    private Integer id;
    private String name;

    public GroupAuBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GroupAuBody(Integer p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        return;
    }

    public synthetic GroupAuBody(Integer p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.GroupAuBody copy$default(com.yunke.common.net.request.phrasery.GroupAuBody p0, Integer p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.name;
        }
        return p0.copy(p1, p2);
    }

    public final Integer component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final com.yunke.common.net.request.phrasery.GroupAuBody copy(Integer p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        return new com.yunke.common.net.request.phrasery.GroupAuBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.GroupAuBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.request.phrasery.GroupAuBody) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.request.phrasery.GroupAuBody) p5).name)) {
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

    public final Integer getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.id;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + this.name.hashCode());
    }

    public final void setId(Integer p1)
    {
        this.id = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GroupAuBody(id=");
        v0_1.append(this.id);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(41);
        return v0_1.toString();
    }
}
