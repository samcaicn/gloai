package com.yunke.repository.model;
public final class GrowUpPlatformLogsModel {
    private String batchId;
    private int pageNum;
    private int pageSize;
    private String platform;

    public GrowUpPlatformLogsModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GrowUpPlatformLogsModel(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "batchId");
        this.platform = p2;
        this.batchId = p3;
        this.pageNum = p4;
        this.pageSize = p5;
        return;
    }

    public synthetic GrowUpPlatformLogsModel(String p2, String p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 1;
        }
        if ((p6 & 8) != 0) {
            p5 = 10;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.GrowUpPlatformLogsModel copy$default(com.yunke.repository.model.GrowUpPlatformLogsModel p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.platform;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.batchId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pageNum;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.pageSize;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final String component2()
    {
        return this.batchId;
    }

    public final int component3()
    {
        return this.pageNum;
    }

    public final int component4()
    {
        return this.pageSize;
    }

    public final com.yunke.repository.model.GrowUpPlatformLogsModel copy(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "batchId");
        return new com.yunke.repository.model.GrowUpPlatformLogsModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GrowUpPlatformLogsModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.GrowUpPlatformLogsModel) p5).platform)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.GrowUpPlatformLogsModel) p5).batchId)) {
                        if (this.pageNum == ((com.yunke.repository.model.GrowUpPlatformLogsModel) p5).pageNum) {
                            if (this.pageSize == ((com.yunke.repository.model.GrowUpPlatformLogsModel) p5).pageSize) {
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
            return 1;
        }
    }

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public int hashCode()
    {
        return ((((((this.platform.hashCode() * 31) + this.batchId.hashCode()) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize));
    }

    public final void setBatchId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.batchId = p2;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.platform;
        String v1 = this.batchId;
        int v2 = this.pageNum;
        int v3 = this.pageSize;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GrowUpPlatformLogsModel(platform=");
        v4_1.append(v0_0);
        v4_1.append(", batchId=");
        v4_1.append(v1);
        v4_1.append(", pageNum=");
        v4_1.append(v2);
        v4_1.append(", pageSize=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
