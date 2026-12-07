package com.yunke.repository.model;
public final class TiktokGrowUpPostIdModel {
    private String executeDate;
    private String platform;
    private String source;
    private String taskKey;

    public TiktokGrowUpPostIdModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public TiktokGrowUpPostIdModel(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        this.platform = p2;
        this.source = p3;
        this.taskKey = p4;
        this.executeDate = p5;
        return;
    }

    public synthetic TiktokGrowUpPostIdModel(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "dy";
        }
        if ((p6 & 2) != 0) {
            p3 = "1";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpPostIdModel copy$default(com.yunke.repository.model.TiktokGrowUpPostIdModel p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.platform;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.source;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.taskKey;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.executeDate;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final String component2()
    {
        return this.source;
    }

    public final String component3()
    {
        return this.taskKey;
    }

    public final String component4()
    {
        return this.executeDate;
    }

    public final com.yunke.repository.model.TiktokGrowUpPostIdModel copy(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        return new com.yunke.repository.model.TiktokGrowUpPostIdModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpPostIdModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokGrowUpPostIdModel) p5).platform)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.TiktokGrowUpPostIdModel) p5).source)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.TiktokGrowUpPostIdModel) p5).taskKey)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeDate, ((com.yunke.repository.model.TiktokGrowUpPostIdModel) p5).executeDate)) {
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

    public final String getExecuteDate()
    {
        return this.executeDate;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public int hashCode()
    {
        String v1_0;
        int v0_7 = (((this.platform.hashCode() * 31) + this.source.hashCode()) * 31);
        String v1_4 = this.taskKey;
        int v2 = 0;
        if (v1_4 != null) {
            v1_0 = v1_4.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_7 + v1_0) * 31);
        String v1_1 = this.executeDate;
        if (v1_1 != null) {
            v2 = v1_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public final void setExecuteDate(String p1)
    {
        this.executeDate = p1;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setSource(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.source = p2;
        return;
    }

    public final void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.platform;
        String v1 = this.source;
        String v2 = this.taskKey;
        String v3 = this.executeDate;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("TiktokGrowUpPostIdModel(platform=");
        v4_1.append(v0_0);
        v4_1.append(", source=");
        v4_1.append(v1);
        v4_1.append(", taskKey=");
        v4_1.append(v2);
        v4_1.append(", executeDate=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
