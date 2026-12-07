package com.yunke.repository.model;
public final class BtyxQueueIdBody {
    private String groupId;
    private Integer limit;
    private java.util.List queueIds;

    public BtyxQueueIdBody(java.util.List p1, String p2, Integer p3)
    {
        this.queueIds = p1;
        this.groupId = p2;
        this.limit = p3;
        return;
    }

    public static synthetic com.yunke.repository.model.BtyxQueueIdBody copy$default(com.yunke.repository.model.BtyxQueueIdBody p0, java.util.List p1, String p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.queueIds;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.groupId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.limit;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.queueIds;
    }

    public final String component2()
    {
        return this.groupId;
    }

    public final Integer component3()
    {
        return this.limit;
    }

    public final com.yunke.repository.model.BtyxQueueIdBody copy(java.util.List p2, String p3, Integer p4)
    {
        return new com.yunke.repository.model.BtyxQueueIdBody(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.BtyxQueueIdBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.queueIds, ((com.yunke.repository.model.BtyxQueueIdBody) p5).queueIds)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.repository.model.BtyxQueueIdBody) p5).groupId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.limit, ((com.yunke.repository.model.BtyxQueueIdBody) p5).limit)) {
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

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final Integer getLimit()
    {
        return this.limit;
    }

    public final java.util.List getQueueIds()
    {
        return this.queueIds;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.queueIds;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        Integer v2_0;
        int v0_5 = (v0_4 * 31);
        Integer v2_2 = this.groupId;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        Integer v2_1 = this.limit;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setLimit(Integer p1)
    {
        this.limit = p1;
        return;
    }

    public final void setQueueIds(java.util.List p1)
    {
        this.queueIds = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.queueIds;
        String v1 = this.groupId;
        Integer v2 = this.limit;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("BtyxQueueIdBody(queueIds=");
        v3_1.append(v0_0);
        v3_1.append(", groupId=");
        v3_1.append(v1);
        v3_1.append(", limit=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
