package com.yunke.repository.model;
public final class TiktokFollowersBatchIdModel {
    private final int num;
    private final String platform;

    public TiktokFollowersBatchIdModel(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platform");
        this.num = p2;
        this.platform = p3;
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersBatchIdModel copy$default(com.yunke.repository.model.TiktokFollowersBatchIdModel p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.num;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.platform;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.num;
    }

    public final String component2()
    {
        return this.platform;
    }

    public final com.yunke.repository.model.TiktokFollowersBatchIdModel copy(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platform");
        return new com.yunke.repository.model.TiktokFollowersBatchIdModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokFollowersBatchIdModel)) {
                if (this.num == ((com.yunke.repository.model.TiktokFollowersBatchIdModel) p5).num) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokFollowersBatchIdModel) p5).platform)) {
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

    public final int getNum()
    {
        return this.num;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.num) * 31) + this.platform.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.num;
        String v1 = this.platform;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TiktokFollowersBatchIdModel(num=");
        v2_1.append(v0_0);
        v2_1.append(", platform=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
