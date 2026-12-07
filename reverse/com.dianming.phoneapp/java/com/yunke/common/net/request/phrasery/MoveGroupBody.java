package com.yunke.common.net.request.phrasery;
public final class MoveGroupBody implements com.yunke.common.net.request.Body {
    private int groupId;
    private String id;

    public MoveGroupBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public MoveGroupBody(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.groupId = p3;
        return;
    }

    public synthetic MoveGroupBody(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.MoveGroupBody copy$default(com.yunke.common.net.request.phrasery.MoveGroupBody p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.groupId;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.groupId;
    }

    public final com.yunke.common.net.request.phrasery.MoveGroupBody copy(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.common.net.request.phrasery.MoveGroupBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.MoveGroupBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.request.phrasery.MoveGroupBody) p5).id)) {
                    if (this.groupId == ((com.yunke.common.net.request.phrasery.MoveGroupBody) p5).groupId) {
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

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return ((this.id.hashCode() * 31) + Integer.hashCode(this.groupId));
    }

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MoveGroupBody(id=");
        v0_1.append(this.id);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(41);
        return v0_1.toString();
    }
}
