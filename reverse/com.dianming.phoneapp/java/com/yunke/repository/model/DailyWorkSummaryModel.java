package com.yunke.repository.model;
public final class DailyWorkSummaryModel {
    private final String date;
    private final java.util.List privateMsgDetail;
    private final int privateMsgReplyTotal;
    private final int privateMsgTotal;
    private final java.util.List taskDetail;
    private final int taskTotal;

    public DailyWorkSummaryModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public DailyWorkSummaryModel(String p2, int p3, int p4, java.util.List p5, int p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "date");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "privateMsgDetail");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskDetail");
        this.date = p2;
        this.privateMsgTotal = p3;
        this.privateMsgReplyTotal = p4;
        this.privateMsgDetail = p5;
        this.taskTotal = p6;
        this.taskDetail = p7;
        return;
    }

    public synthetic DailyWorkSummaryModel(String p2, int p3, int p4, java.util.List p5, int p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.repository.model.DailyWorkSummaryModel copy$default(com.yunke.repository.model.DailyWorkSummaryModel p0, String p1, int p2, int p3, java.util.List p4, int p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.date;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.privateMsgTotal;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.privateMsgReplyTotal;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.privateMsgDetail;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.taskTotal;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.taskDetail;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.date;
    }

    public final int component2()
    {
        return this.privateMsgTotal;
    }

    public final int component3()
    {
        return this.privateMsgReplyTotal;
    }

    public final java.util.List component4()
    {
        return this.privateMsgDetail;
    }

    public final int component5()
    {
        return this.taskTotal;
    }

    public final java.util.List component6()
    {
        return this.taskDetail;
    }

    public final com.yunke.repository.model.DailyWorkSummaryModel copy(String p9, int p10, int p11, java.util.List p12, int p13, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "date");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "privateMsgDetail");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskDetail");
        return new com.yunke.repository.model.DailyWorkSummaryModel(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.DailyWorkSummaryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.repository.model.DailyWorkSummaryModel) p5).date)) {
                    if (this.privateMsgTotal == ((com.yunke.repository.model.DailyWorkSummaryModel) p5).privateMsgTotal) {
                        if (this.privateMsgReplyTotal == ((com.yunke.repository.model.DailyWorkSummaryModel) p5).privateMsgReplyTotal) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.privateMsgDetail, ((com.yunke.repository.model.DailyWorkSummaryModel) p5).privateMsgDetail)) {
                                if (this.taskTotal == ((com.yunke.repository.model.DailyWorkSummaryModel) p5).taskTotal) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskDetail, ((com.yunke.repository.model.DailyWorkSummaryModel) p5).taskDetail)) {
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
            return 1;
        }
    }

    public final String getDate()
    {
        return this.date;
    }

    public final java.util.List getPrivateMsgDetail()
    {
        return this.privateMsgDetail;
    }

    public final int getPrivateMsgReplyTotal()
    {
        return this.privateMsgReplyTotal;
    }

    public final int getPrivateMsgTotal()
    {
        return this.privateMsgTotal;
    }

    public final java.util.List getTaskDetail()
    {
        return this.taskDetail;
    }

    public final int getTaskTotal()
    {
        return this.taskTotal;
    }

    public int hashCode()
    {
        return ((((((((((this.date.hashCode() * 31) + Integer.hashCode(this.privateMsgTotal)) * 31) + Integer.hashCode(this.privateMsgReplyTotal)) * 31) + this.privateMsgDetail.hashCode()) * 31) + Integer.hashCode(this.taskTotal)) * 31) + this.taskDetail.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.date;
        int v1 = this.privateMsgTotal;
        int v2 = this.privateMsgReplyTotal;
        java.util.List v3 = this.privateMsgDetail;
        int v4 = this.taskTotal;
        java.util.List v5 = this.taskDetail;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("DailyWorkSummaryModel(date=");
        v6_1.append(v0_0);
        v6_1.append(", privateMsgTotal=");
        v6_1.append(v1);
        v6_1.append(", privateMsgReplyTotal=");
        v6_1.append(v2);
        v6_1.append(", privateMsgDetail=");
        v6_1.append(v3);
        v6_1.append(", taskTotal=");
        v6_1.append(v4);
        v6_1.append(", taskDetail=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
