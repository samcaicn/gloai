package com.yunke.rpa.model.db;
public final class LiveAudienceCountModel {
    private int count;
    private java.util.Date record_time;

    public LiveAudienceCountModel(int p2, java.util.Date p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "record_time");
        this.count = p2;
        this.record_time = p3;
        return;
    }

    public synthetic LiveAudienceCountModel(int p1, java.util.Date p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.LiveAudienceCountModel copy$default(com.yunke.rpa.model.db.LiveAudienceCountModel p0, int p1, java.util.Date p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.count;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.record_time;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.count;
    }

    public final java.util.Date component2()
    {
        return this.record_time;
    }

    public final com.yunke.rpa.model.db.LiveAudienceCountModel copy(int p1, java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "record_time");
        com.yunke.rpa.model.db.LiveAudienceCountModel v0_1 = new com.yunke.rpa.model.db.LiveAudienceCountModel;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.db.LiveAudienceCountModel)) {
                if (this.count == ((com.yunke.rpa.model.db.LiveAudienceCountModel) p5).count) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.record_time, ((com.yunke.rpa.model.db.LiveAudienceCountModel) p5).record_time)) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final java.util.Date getRecord_time()
    {
        return this.record_time;
    }

    public int hashCode()
    {
        return (this.record_time.hashCode() + (Integer.hashCode(this.count) * 31));
    }

    public final void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public final void setRecord_time(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.record_time = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.count;
        String v3_1 = this.record_time;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("LiveAudienceCountModel(count=");
        v1_1.append(v0_0);
        v1_1.append(", record_time=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
