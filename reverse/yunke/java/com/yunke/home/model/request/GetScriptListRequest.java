package com.yunke.home.model.request;
public final class GetScriptListRequest {
    private final String roomId;

    public GetScriptListRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        return;
    }

    public static synthetic com.yunke.home.model.request.GetScriptListRequest copy$default(com.yunke.home.model.request.GetScriptListRequest p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.roomId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.roomId;
    }

    public final com.yunke.home.model.request.GetScriptListRequest copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "roomId");
        com.yunke.home.model.request.GetScriptListRequest v0_1 = new com.yunke.home.model.request.GetScriptListRequest;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.request.GetScriptListRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.request.GetScriptListRequest) p4).roomId)) {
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

    public final String getRoomId()
    {
        return this.roomId;
    }

    public int hashCode()
    {
        return this.roomId.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.roomId;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetScriptListRequest(roomId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
