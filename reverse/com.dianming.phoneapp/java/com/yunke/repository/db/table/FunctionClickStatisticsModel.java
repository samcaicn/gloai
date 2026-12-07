package com.yunke.repository.db.table;
public final class FunctionClickStatisticsModel {
    private int clickCount;
    private final int clickType;
    private long createTime;
    private final String functionKey;
    private final String recordDate;
    private int taskOnCancel;
    private int taskOnError;
    private int taskOnSuccess;
    private long updateTime;
    private final String userId;

    public FunctionClickStatisticsModel(String p2, int p3, String p4, String p5, int p6, int p7, int p8, int p9, long p10, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recordDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "functionKey");
        this.recordDate = p2;
        this.clickType = p3;
        this.userId = p4;
        this.functionKey = p5;
        this.clickCount = p6;
        this.taskOnSuccess = p7;
        this.taskOnError = p8;
        this.taskOnCancel = p9;
        this.createTime = p10;
        this.updateTime = p12;
        return;
    }

    public synthetic FunctionClickStatisticsModel(String p17, int p18, String p19, String p20, int p21, int p22, int p23, int p24, long p25, long p27, int p29, kotlin.jvm.internal.DefaultConstructorMarker p30)
    {
        String v4;
        if ((p29 & 1) == 0) {
            v4 = p17;
        } else {
            long v1_1 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "SimpleDateFormat(\"yyyy-M…Default()).format(Date())");
            v4 = v1_1;
        }
        int v8;
        if ((p29 & 16) == 0) {
            v8 = p21;
        } else {
            v8 = 0;
        }
        int v9;
        if ((p29 & 32) == 0) {
            v9 = p22;
        } else {
            v9 = 0;
        }
        int v10;
        if ((p29 & 64) == 0) {
            v10 = p23;
        } else {
            v10 = 0;
        }
        int v11;
        if ((p29 & 128) == 0) {
            v11 = p24;
        } else {
            v11 = 0;
        }
        long v12;
        if ((p29 & 256) == 0) {
            v12 = p25;
        } else {
            v12 = System.currentTimeMillis();
        }
        long v14;
        if ((p29 & 512) == 0) {
            v14 = p27;
        } else {
            v14 = System.currentTimeMillis();
        }
        this(v4, p18, p19, p20, v8, v9, v10, v11, v12, v14);
        return;
    }

    public static synthetic com.yunke.repository.db.table.FunctionClickStatisticsModel copy$default(com.yunke.repository.db.table.FunctionClickStatisticsModel p0, String p1, int p2, String p3, String p4, int p5, int p6, int p7, int p8, long p9, long p11, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.recordDate;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.clickType;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.userId;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.functionKey;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.clickCount;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.taskOnSuccess;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.taskOnError;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.taskOnCancel;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.createTime;
        }
        if ((p13 & 512) != 0) {
            p11 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p11);
    }

    public final String component1()
    {
        return this.recordDate;
    }

    public final long component10()
    {
        return this.updateTime;
    }

    public final int component2()
    {
        return this.clickType;
    }

    public final String component3()
    {
        return this.userId;
    }

    public final String component4()
    {
        return this.functionKey;
    }

    public final int component5()
    {
        return this.clickCount;
    }

    public final int component6()
    {
        return this.taskOnSuccess;
    }

    public final int component7()
    {
        return this.taskOnError;
    }

    public final int component8()
    {
        return this.taskOnCancel;
    }

    public final long component9()
    {
        return this.createTime;
    }

    public final com.yunke.repository.db.table.FunctionClickStatisticsModel copy(String p15, int p16, String p17, String p18, int p19, int p20, int p21, int p22, long p23, long p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "recordDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "functionKey");
        return new com.yunke.repository.db.table.FunctionClickStatisticsModel(p15, p16, p17, p18, p19, p20, p21, p22, p23, p25);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.FunctionClickStatisticsModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordDate, ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).recordDate)) {
                    if (this.clickType == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).clickType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).userId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.functionKey, ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).functionKey)) {
                                if (this.clickCount == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).clickCount) {
                                    if (this.taskOnSuccess == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).taskOnSuccess) {
                                        if (this.taskOnError == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).taskOnError) {
                                            if (this.taskOnCancel == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).taskOnCancel) {
                                                if (this.createTime == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).createTime) {
                                                    if (this.updateTime == ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p8).updateTime) {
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

    public final int getClickCount()
    {
        return this.clickCount;
    }

    public final int getClickType()
    {
        return this.clickType;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getFunctionKey()
    {
        return this.functionKey;
    }

    public final String getRecordDate()
    {
        return this.recordDate;
    }

    public final int getTaskOnCancel()
    {
        return this.taskOnCancel;
    }

    public final int getTaskOnError()
    {
        return this.taskOnError;
    }

    public final int getTaskOnSuccess()
    {
        return this.taskOnSuccess;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return ((((((((((((((((((this.recordDate.hashCode() * 31) + Integer.hashCode(this.clickType)) * 31) + this.userId.hashCode()) * 31) + this.functionKey.hashCode()) * 31) + Integer.hashCode(this.clickCount)) * 31) + Integer.hashCode(this.taskOnSuccess)) * 31) + Integer.hashCode(this.taskOnError)) * 31) + Integer.hashCode(this.taskOnCancel)) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime));
    }

    public final void setClickCount(int p1)
    {
        this.clickCount = p1;
        return;
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setTaskOnCancel(int p1)
    {
        this.taskOnCancel = p1;
        return;
    }

    public final void setTaskOnError(int p1)
    {
        this.taskOnError = p1;
        return;
    }

    public final void setTaskOnSuccess(int p1)
    {
        this.taskOnSuccess = p1;
        return;
    }

    public final void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.recordDate;
        int v1 = this.clickType;
        String v2 = this.userId;
        String v3 = this.functionKey;
        int v4 = this.clickCount;
        int v5 = this.taskOnSuccess;
        int v6 = this.taskOnError;
        int v7 = this.taskOnCancel;
        long v8 = this.createTime;
        long v10 = this.updateTime;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("FunctionClickStatisticsModel(recordDate=");
        v12_1.append(v0_0);
        v12_1.append(", clickType=");
        v12_1.append(v1);
        v12_1.append(", userId=");
        v12_1.append(v2);
        v12_1.append(", functionKey=");
        v12_1.append(v3);
        v12_1.append(", clickCount=");
        v12_1.append(v4);
        v12_1.append(", taskOnSuccess=");
        v12_1.append(v5);
        v12_1.append(", taskOnError=");
        v12_1.append(v6);
        v12_1.append(", taskOnCancel=");
        v12_1.append(v7);
        v12_1.append(", createTime=");
        v12_1.append(v8);
        v12_1.append(", updateTime=");
        v12_1.append(v10);
        v12_1.append(")");
        return v12_1.toString();
    }
}
