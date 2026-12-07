package com.yunke.rpa.model;
public final class GetWssInfoRequest {
    private final String roomcode;

    public GetWssInfoRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomcode");
        this.roomcode = p2;
        return;
    }

    public static synthetic com.yunke.rpa.model.GetWssInfoRequest copy$default(com.yunke.rpa.model.GetWssInfoRequest p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.roomcode;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.roomcode;
    }

    public final com.yunke.rpa.model.GetWssInfoRequest copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "roomcode");
        com.yunke.rpa.model.GetWssInfoRequest v0_1 = new com.yunke.rpa.model.GetWssInfoRequest;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.rpa.model.GetWssInfoRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomcode, ((com.yunke.rpa.model.GetWssInfoRequest) p4).roomcode)) {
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

    public final String getRoomcode()
    {
        return this.roomcode;
    }

    public int hashCode()
    {
        return this.roomcode.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.roomcode;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetWssInfoRequest(roomcode=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
