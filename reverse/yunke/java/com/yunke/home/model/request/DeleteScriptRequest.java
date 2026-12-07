package com.yunke.home.model.request;
public final class DeleteScriptRequest {
    private final Integer id;
    private final String roomId;

    public DeleteScriptRequest(Integer p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomId");
        this.id = p2;
        this.roomId = p3;
        return;
    }

    public synthetic DeleteScriptRequest(Integer p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.request.DeleteScriptRequest copy$default(com.yunke.home.model.request.DeleteScriptRequest p0, Integer p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.roomId;
        }
        return p0.copy(p1, p2);
    }

    public final Integer component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.roomId;
    }

    public final com.yunke.home.model.request.DeleteScriptRequest copy(Integer p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        com.yunke.home.model.request.DeleteScriptRequest v0_1 = new com.yunke.home.model.request.DeleteScriptRequest;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.DeleteScriptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.request.DeleteScriptRequest) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.request.DeleteScriptRequest) p5).roomId)) {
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

    public final String getRoomId()
    {
        return this.roomId;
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
        return ((v0_1 * 31) + this.roomId.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = this.roomId;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("DeleteScriptRequest(id=");
        v1_1.append(v0_0);
        v1_1.append(", roomId=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
