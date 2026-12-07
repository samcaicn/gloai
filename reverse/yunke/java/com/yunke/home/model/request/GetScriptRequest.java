package com.yunke.home.model.request;
public final class GetScriptRequest {
    private final int id;
    private final String roomId;

    public GetScriptRequest(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        this.id = p3;
        return;
    }

    public static synthetic com.yunke.home.model.request.GetScriptRequest copy$default(com.yunke.home.model.request.GetScriptRequest p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.roomId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.id;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.roomId;
    }

    public final int component2()
    {
        return this.id;
    }

    public final com.yunke.home.model.request.GetScriptRequest copy(String p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "roomId");
        com.yunke.home.model.request.GetScriptRequest v0_1 = new com.yunke.home.model.request.GetScriptRequest;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GetScriptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.request.GetScriptRequest) p5).roomId)) {
                    if (this.id == ((com.yunke.home.model.request.GetScriptRequest) p5).id) {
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

    public final int getId()
    {
        return this.id;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public int hashCode()
    {
        return ((this.roomId.hashCode() * 31) + Integer.hashCode(this.id));
    }

    public String toString()
    {
        String v0_0 = this.roomId;
        String v3_1 = this.id;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GetScriptRequest(roomId=");
        v1_1.append(v0_0);
        v1_1.append(", id=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
