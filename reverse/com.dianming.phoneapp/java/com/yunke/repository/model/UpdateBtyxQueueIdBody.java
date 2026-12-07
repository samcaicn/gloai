package com.yunke.repository.model;
public final class UpdateBtyxQueueIdBody {
    private String queueId;
    private String reason;
    private int status;

    public UpdateBtyxQueueIdBody(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "queueId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        this.queueId = p2;
        this.status = p3;
        this.reason = p4;
        return;
    }

    public static synthetic com.yunke.repository.model.UpdateBtyxQueueIdBody copy$default(com.yunke.repository.model.UpdateBtyxQueueIdBody p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.queueId;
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
        return this.queueId;
    }

    public final int component2()
    {
        return this.status;
    }

    public final String component3()
    {
        return this.reason;
    }

    public final com.yunke.repository.model.UpdateBtyxQueueIdBody copy(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "queueId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        return new com.yunke.repository.model.UpdateBtyxQueueIdBody(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.UpdateBtyxQueueIdBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.queueId, ((com.yunke.repository.model.UpdateBtyxQueueIdBody) p5).queueId)) {
                    if (this.status == ((com.yunke.repository.model.UpdateBtyxQueueIdBody) p5).status) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.reason, ((com.yunke.repository.model.UpdateBtyxQueueIdBody) p5).reason)) {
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

    public final String getQueueId()
    {
        return this.queueId;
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
        return ((((this.queueId.hashCode() * 31) + Integer.hashCode(this.status)) * 31) + this.reason.hashCode());
    }

    public final void setQueueId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.queueId = p2;
        return;
    }

    public final void setReason(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reason = p2;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.queueId;
        int v1 = this.status;
        String v2 = this.reason;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("UpdateBtyxQueueIdBody(queueId=");
        v3_1.append(v0_0);
        v3_1.append(", status=");
        v3_1.append(v1);
        v3_1.append(", reason=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
