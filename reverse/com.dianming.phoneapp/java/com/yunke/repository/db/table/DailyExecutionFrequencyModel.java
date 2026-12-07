package com.yunke.repository.db.table;
public final class DailyExecutionFrequencyModel {
    private int batchCount;
    private int dayCount;
    private int hourCount;
    private java.util.Date lastBatchTime;
    private java.util.Date lastDayTime;
    private java.util.Date lastHourTime;
    private int searchBatchCount;
    private int searchHourCount;
    private final String type;
    private java.util.Date updateTime;
    private final String wechatId;

    public DailyExecutionFrequencyModel(String p2, String p3, int p4, int p5, int p6, int p7, int p8, java.util.Date p9, java.util.Date p10, java.util.Date p11, java.util.Date p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        this.wechatId = p2;
        this.type = p3;
        this.dayCount = p4;
        this.hourCount = p5;
        this.batchCount = p6;
        this.searchHourCount = p7;
        this.searchBatchCount = p8;
        this.lastHourTime = p9;
        this.lastDayTime = p10;
        this.lastBatchTime = p11;
        this.updateTime = p12;
        return;
    }

    public synthetic DailyExecutionFrequencyModel(String p2, String p3, int p4, int p5, int p6, int p7, int p8, java.util.Date p9, java.util.Date p10, java.util.Date p11, java.util.Date p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 4) != 0) {
            p4 = 0;
        }
        if ((p13 & 8) != 0) {
            p5 = 0;
        }
        if ((p13 & 16) != 0) {
            p6 = 0;
        }
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 0;
        }
        java.util.Date v13_2;
        if ((p13 & 1024) == 0) {
            v13_2 = p12;
        } else {
            v13_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, v13_2);
        return;
    }

    public final int getBatchCount()
    {
        return this.batchCount;
    }

    public final int getDayCount()
    {
        return this.dayCount;
    }

    public final int getHourCount()
    {
        return this.hourCount;
    }

    public final java.util.Date getLastBatchTime()
    {
        return this.lastBatchTime;
    }

    public final java.util.Date getLastDayTime()
    {
        return this.lastDayTime;
    }

    public final java.util.Date getLastHourTime()
    {
        return this.lastHourTime;
    }

    public final int getSearchBatchCount()
    {
        return this.searchBatchCount;
    }

    public final int getSearchHourCount()
    {
        return this.searchHourCount;
    }

    public final String getType()
    {
        return this.type;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getWechatId()
    {
        return this.wechatId;
    }

    public final boolean isIntervalGreaterThan(java.util.Date p7, long p8)
    {
        if (p7 != 0) {
            java.util.Calendar v1 = java.util.Calendar.getInstance();
            long v2_2 = java.util.Calendar.getInstance();
            v1.setTime(p7);
            v2_2.setTime(new java.util.Date());
            if ((v2_2.getTimeInMillis() - v1.getTimeInMillis()) < ((p8 * ((long) 60)) * ((long) 1000))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final boolean isToday(java.util.Date p6)
    {
        if (p6 != 0) {
            int v1_1 = java.util.Calendar.getInstance();
            int v2_1 = java.util.Calendar.getInstance();
            v1_1.setTime(p6);
            v2_1.setTime(new java.util.Date());
            if ((v1_1.get(1) != v2_1.get(1)) || (v1_1.get(6) != v2_1.get(6))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final void setBatchCount(int p1)
    {
        this.batchCount = p1;
        return;
    }

    public final void setDayCount(int p1)
    {
        this.dayCount = p1;
        return;
    }

    public final void setHourCount(int p1)
    {
        this.hourCount = p1;
        return;
    }

    public final void setLastBatchTime(java.util.Date p1)
    {
        this.lastBatchTime = p1;
        return;
    }

    public final void setLastDayTime(java.util.Date p1)
    {
        this.lastDayTime = p1;
        return;
    }

    public final void setLastHourTime(java.util.Date p1)
    {
        this.lastHourTime = p1;
        return;
    }

    public final void setSearchBatchCount(int p1)
    {
        this.searchBatchCount = p1;
        return;
    }

    public final void setSearchHourCount(int p1)
    {
        this.searchHourCount = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }
}
