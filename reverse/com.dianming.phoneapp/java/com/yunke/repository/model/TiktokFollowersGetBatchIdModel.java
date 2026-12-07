package com.yunke.repository.model;
public final class TiktokFollowersGetBatchIdModel {
    private final String batchId;

    public TiktokFollowersGetBatchIdModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "batchId");
        this.batchId = p2;
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersGetBatchIdModel copy$default(com.yunke.repository.model.TiktokFollowersGetBatchIdModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.batchId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.batchId;
    }

    public final com.yunke.repository.model.TiktokFollowersGetBatchIdModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "batchId");
        return new com.yunke.repository.model.TiktokFollowersGetBatchIdModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.TiktokFollowersGetBatchIdModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.TiktokFollowersGetBatchIdModel) p4).batchId)) {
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

    public final String getBatchId()
    {
        return this.batchId;
    }

    public int hashCode()
    {
        return this.batchId.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.batchId;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("TiktokFollowersGetBatchIdModel(batchId=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
