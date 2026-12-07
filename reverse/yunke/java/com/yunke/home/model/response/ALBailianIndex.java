package com.yunke.home.model.response;
public final class ALBailianIndex {
    private final String createTime;
    private final String description;
    private final String indexId;
    private final String name;
    private final String updateTime;

    public ALBailianIndex(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "indexId");
        this.indexId = p2;
        this.name = p3;
        this.description = p4;
        this.createTime = p5;
        this.updateTime = p6;
        return;
    }

    public static synthetic com.yunke.home.model.response.ALBailianIndex copy$default(com.yunke.home.model.response.ALBailianIndex p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.indexId;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.description;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.createTime;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.indexId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.description;
    }

    public final String component4()
    {
        return this.createTime;
    }

    public final String component5()
    {
        return this.updateTime;
    }

    public final com.yunke.home.model.response.ALBailianIndex copy(String p7, String p8, String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "indexId");
        return new com.yunke.home.model.response.ALBailianIndex(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.ALBailianIndex)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.indexId, ((com.yunke.home.model.response.ALBailianIndex) p5).indexId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.ALBailianIndex) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.home.model.response.ALBailianIndex) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.ALBailianIndex) p5).createTime)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.response.ALBailianIndex) p5).updateTime)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getIndexId()
    {
        return this.indexId;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_5;
        int v0_8 = (this.indexId.hashCode() * 31);
        int v1_4 = this.name;
        int v2 = 0;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_5) * 31);
        int v1_0 = this.description;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.createTime;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_7 = ((v0_4 + v1_3) * 31);
        String v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public String toString()
    {
        String v0_0 = this.indexId;
        String v1 = this.name;
        String v2 = this.description;
        String v3 = this.createTime;
        String v6_3 = this.updateTime;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ALBailianIndex(indexId=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", description=");
        v4_1.append(v2);
        v4_1.append(", createTime=");
        v4_1.append(v3);
        v4_1.append(", updateTime=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
