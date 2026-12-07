package com.yunke.home.model.request;
public final class GetDYRoomInfoRequest {
    private final String share_link;

    public GetDYRoomInfoRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "share_link");
        this.share_link = p2;
        return;
    }

    public static synthetic com.yunke.home.model.request.GetDYRoomInfoRequest copy$default(com.yunke.home.model.request.GetDYRoomInfoRequest p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.share_link;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.share_link;
    }

    public final com.yunke.home.model.request.GetDYRoomInfoRequest copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "share_link");
        com.yunke.home.model.request.GetDYRoomInfoRequest v0_1 = new com.yunke.home.model.request.GetDYRoomInfoRequest;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.request.GetDYRoomInfoRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.share_link, ((com.yunke.home.model.request.GetDYRoomInfoRequest) p4).share_link)) {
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

    public final String getShare_link()
    {
        return this.share_link;
    }

    public int hashCode()
    {
        return this.share_link.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.share_link;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetDYRoomInfoRequest(share_link=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
