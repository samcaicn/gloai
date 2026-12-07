package com.yunke.home.model.request;
public final class SwapScriptRequest {
    private final int idFrom;
    private final int idTo;
    private final String roomId;

    public SwapScriptRequest(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        this.idFrom = p3;
        this.idTo = p4;
        return;
    }

    public static synthetic com.yunke.home.model.request.SwapScriptRequest copy$default(com.yunke.home.model.request.SwapScriptRequest p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.roomId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.idFrom;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.idTo;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.roomId;
    }

    public final int component2()
    {
        return this.idFrom;
    }

    public final int component3()
    {
        return this.idTo;
    }

    public final com.yunke.home.model.request.SwapScriptRequest copy(String p1, int p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "roomId");
        com.yunke.home.model.request.SwapScriptRequest v0_1 = new com.yunke.home.model.request.SwapScriptRequest;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.SwapScriptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.request.SwapScriptRequest) p5).roomId)) {
                    if (this.idFrom == ((com.yunke.home.model.request.SwapScriptRequest) p5).idFrom) {
                        if (this.idTo == ((com.yunke.home.model.request.SwapScriptRequest) p5).idTo) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getIdFrom()
    {
        return this.idFrom;
    }

    public final int getIdTo()
    {
        return this.idTo;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public int hashCode()
    {
        return ((((this.roomId.hashCode() * 31) + Integer.hashCode(this.idFrom)) * 31) + Integer.hashCode(this.idTo));
    }

    public String toString()
    {
        String v0_0 = this.roomId;
        int v1 = this.idFrom;
        String v4_3 = this.idTo;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("SwapScriptRequest(roomId=");
        v2_1.append(v0_0);
        v2_1.append(", idFrom=");
        v2_1.append(v1);
        v2_1.append(", idTo=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
