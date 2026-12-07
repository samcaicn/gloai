package com.yunke.common.net.entity;
public final class PostLogModel {
    private int dateType;
    private String endDate;
    private Integer month;
    private String startDate;
    private Integer year;

    public PostLogModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public PostLogModel(int p1, String p2, String p3, Integer p4, Integer p5)
    {
        this.dateType = p1;
        this.startDate = p2;
        this.endDate = p3;
        this.year = p4;
        this.month = p5;
        return;
    }

    public synthetic PostLogModel(int p2, String p3, String p4, Integer p5, Integer p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 1;
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = Integer.valueOf(0);
        }
        if ((p7 & 16) != 0) {
            p6 = Integer.valueOf(0);
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PostLogModel copy$default(com.yunke.common.net.entity.PostLogModel p0, int p1, String p2, String p3, Integer p4, Integer p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.dateType;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.startDate;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.endDate;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.year;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.month;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.dateType;
    }

    public final String component2()
    {
        return this.startDate;
    }

    public final String component3()
    {
        return this.endDate;
    }

    public final Integer component4()
    {
        return this.year;
    }

    public final Integer component5()
    {
        return this.month;
    }

    public final com.yunke.common.net.entity.PostLogModel copy(int p7, String p8, String p9, Integer p10, Integer p11)
    {
        return new com.yunke.common.net.entity.PostLogModel(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.PostLogModel)) {
                if (this.dateType == ((com.yunke.common.net.entity.PostLogModel) p5).dateType) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.startDate, ((com.yunke.common.net.entity.PostLogModel) p5).startDate)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.endDate, ((com.yunke.common.net.entity.PostLogModel) p5).endDate)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.year, ((com.yunke.common.net.entity.PostLogModel) p5).year)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.month, ((com.yunke.common.net.entity.PostLogModel) p5).month)) {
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

    public final int getDateType()
    {
        return this.dateType;
    }

    public final String getEndDate()
    {
        return this.endDate;
    }

    public final Integer getMonth()
    {
        return this.month;
    }

    public final String getStartDate()
    {
        return this.startDate;
    }

    public final Integer getYear()
    {
        return this.year;
    }

    public int hashCode()
    {
        Integer v1_6;
        int v0_8 = (Integer.hashCode(this.dateType) * 31);
        Integer v1_5 = this.startDate;
        int v2 = 0;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        Integer v1_1;
        int v0_2 = ((v0_8 + v1_6) * 31);
        Integer v1_0 = this.endDate;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        Integer v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        Integer v1_2 = this.year;
        if (v1_2 != null) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_7 = ((v0_4 + v1_3) * 31);
        Integer v1_4 = this.month;
        if (v1_4 != null) {
            v2 = v1_4.hashCode();
        }
        return (v0_7 + v2);
    }

    public final void setDateType(int p1)
    {
        this.dateType = p1;
        return;
    }

    public final void setEndDate(String p1)
    {
        this.endDate = p1;
        return;
    }

    public final void setMonth(Integer p1)
    {
        this.month = p1;
        return;
    }

    public final void setStartDate(String p1)
    {
        this.startDate = p1;
        return;
    }

    public final void setYear(Integer p1)
    {
        this.year = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PostLogModel(dateType=");
        v0_1.append(this.dateType);
        v0_1.append(", startDate=");
        v0_1.append(this.startDate);
        v0_1.append(", endDate=");
        v0_1.append(this.endDate);
        v0_1.append(", year=");
        v0_1.append(this.year);
        v0_1.append(", month=");
        v0_1.append(this.month);
        v0_1.append(41);
        return v0_1.toString();
    }
}
