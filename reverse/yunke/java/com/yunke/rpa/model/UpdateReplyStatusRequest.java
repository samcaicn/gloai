package com.yunke.rpa.model;
public final class UpdateReplyStatusRequest {
    private final String id;
    private final String reason;
    private final int status;

    public UpdateReplyStatusRequest(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        this.id = p2;
        this.status = p3;
        this.reason = p4;
        return;
    }

    public static synthetic com.yunke.rpa.model.UpdateReplyStatusRequest copy$default(com.yunke.rpa.model.UpdateReplyStatusRequest p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.status;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.reason;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.status;
    }

    public final String component3()
    {
        return this.reason;
    }

    public final com.yunke.rpa.model.UpdateReplyStatusRequest copy(String p1, int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "reason");
        com.yunke.rpa.model.UpdateReplyStatusRequest v0_2 = new com.yunke.rpa.model.UpdateReplyStatusRequest;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UpdateReplyStatusRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.rpa.model.UpdateReplyStatusRequest) p5).id)) {
                    if (this.status == ((com.yunke.rpa.model.UpdateReplyStatusRequest) p5).status) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.reason, ((com.yunke.rpa.model.UpdateReplyStatusRequest) p5).reason)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final String getReason()
    {
        return this.reason;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return (this.reason.hashCode() + com.yunke.live.business.avsync.i.a(this.status, (this.id.hashCode() * 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.id;
        int v1 = this.status;
        String v4_3 = this.reason;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("UpdateReplyStatusRequest(id=");
        v2_1.append(v0_0);
        v2_1.append(", status=");
        v2_1.append(v1);
        v2_1.append(", reason=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
