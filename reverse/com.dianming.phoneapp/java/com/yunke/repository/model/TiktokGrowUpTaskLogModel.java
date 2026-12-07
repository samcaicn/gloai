package com.yunke.repository.model;
public final class TiktokGrowUpTaskLogModel {
    private Integer browseCount;
    private String executeDate;
    private String id;
    private java.util.List logs;
    private String platform;
    private Integer source;
    private String taskKey;

    public TiktokGrowUpTaskLogModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public TiktokGrowUpTaskLogModel(String p1, String p2, Integer p3, String p4, String p5, Integer p6, java.util.List p7)
    {
        this.id = p1;
        this.platform = p2;
        this.source = p3;
        this.taskKey = p4;
        this.executeDate = p5;
        this.browseCount = p6;
        this.logs = p7;
        return;
    }

    public synthetic TiktokGrowUpTaskLogModel(String p2, String p3, Integer p4, String p5, String p6, Integer p7, java.util.List p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 0;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        java.util.List v9_2;
        if ((p9 & 64) == 0) {
            v9_2 = p8;
        } else {
            v9_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, v9_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpTaskLogModel copy$default(com.yunke.repository.model.TiktokGrowUpTaskLogModel p0, String p1, String p2, Integer p3, String p4, String p5, Integer p6, java.util.List p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.platform;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.source;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.taskKey;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.executeDate;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.browseCount;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.logs;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.platform;
    }

    public final Integer component3()
    {
        return this.source;
    }

    public final String component4()
    {
        return this.taskKey;
    }

    public final String component5()
    {
        return this.executeDate;
    }

    public final Integer component6()
    {
        return this.browseCount;
    }

    public final java.util.List component7()
    {
        return this.logs;
    }

    public final com.yunke.repository.model.TiktokGrowUpTaskLogModel copy(String p9, String p10, Integer p11, String p12, String p13, Integer p14, java.util.List p15)
    {
        return new com.yunke.repository.model.TiktokGrowUpTaskLogModel(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpTaskLogModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).platform)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).source)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).taskKey)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeDate, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).executeDate)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.browseCount, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).browseCount)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.logs, ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) p5).logs)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final Integer getBrowseCount()
    {
        return this.browseCount;
    }

    public final String getExecuteDate()
    {
        return this.executeDate;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getLogs()
    {
        return this.logs;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final Integer getSource()
    {
        return this.source;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        java.util.List v2_0;
        int v0_13 = (v0_9 * 31);
        java.util.List v2_10 = this.platform;
        if (v2_10 != null) {
            v2_0 = v2_10.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        java.util.List v2_1 = this.source;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        java.util.List v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v2_3 = this.taskKey;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        java.util.List v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        java.util.List v2_5 = this.executeDate;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        java.util.List v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        java.util.List v2_7 = this.browseCount;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        java.util.List v2_9 = this.logs;
        if (v2_9 != null) {
            v1 = v2_9.hashCode();
        }
        return (v0_11 + v1);
    }

    public final void setBrowseCount(Integer p1)
    {
        this.browseCount = p1;
        return;
    }

    public final void setExecuteDate(String p1)
    {
        this.executeDate = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setLogs(java.util.List p1)
    {
        this.logs = p1;
        return;
    }

    public final void setPlatform(String p1)
    {
        this.platform = p1;
        return;
    }

    public final void setSource(Integer p1)
    {
        this.source = p1;
        return;
    }

    public final void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.platform;
        Integer v2 = this.source;
        String v3 = this.taskKey;
        String v4 = this.executeDate;
        Integer v5 = this.browseCount;
        java.util.List v6 = this.logs;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("TiktokGrowUpTaskLogModel(id=");
        v7_1.append(v0_0);
        v7_1.append(", platform=");
        v7_1.append(v1);
        v7_1.append(", source=");
        v7_1.append(v2);
        v7_1.append(", taskKey=");
        v7_1.append(v3);
        v7_1.append(", executeDate=");
        v7_1.append(v4);
        v7_1.append(", browseCount=");
        v7_1.append(v5);
        v7_1.append(", logs=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
