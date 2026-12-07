package com.yunke.rpa.model.db;
public final class AudienceEntity {
    private final int id;
    private boolean isUpload;
    private final String nickname;
    private java.util.Date recordTime;
    private final long taskId;
    private final long total;

    public AudienceEntity(int p2, long p3, String p5, long p6, java.util.Date p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "recordTime");
        this.id = p2;
        this.taskId = p3;
        this.nickname = p5;
        this.total = p6;
        this.recordTime = p8;
        this.isUpload = p9;
        return;
    }

    public synthetic AudienceEntity(int p2, long p3, String p5, long p6, java.util.Date p8, boolean p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 4) != 0) {
            p5 = "";
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p8 = new java.util.Date();
        }
        if ((p10 & 32) != 0) {
            p9 = 0;
        }
        this(p2, p3, p5, p6, p8, p9);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.AudienceEntity copy$default(com.yunke.rpa.model.db.AudienceEntity p0, int p1, long p2, String p4, long p5, java.util.Date p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.taskId;
        }
        if ((p9 & 4) != 0) {
            p4 = p0.nickname;
        }
        if ((p9 & 8) != 0) {
            p5 = p0.total;
        }
        if ((p9 & 16) != 0) {
            p7 = p0.recordTime;
        }
        if ((p9 & 32) != 0) {
            p8 = p0.isUpload;
        }
        return p0.copy(p1, p2, p4, p5, p7, p8);
    }

    public final int component1()
    {
        return this.id;
    }

    public final long component2()
    {
        return this.taskId;
    }

    public final String component3()
    {
        return this.nickname;
    }

    public final long component4()
    {
        return this.total;
    }

    public final java.util.Date component5()
    {
        return this.recordTime;
    }

    public final boolean component6()
    {
        return this.isUpload;
    }

    public final com.yunke.rpa.model.db.AudienceEntity copy(int p10, long p11, String p13, long p14, java.util.Date p16, boolean p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "recordTime");
        return new com.yunke.rpa.model.db.AudienceEntity(p10, p11, p13, p14, p16, p17);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.AudienceEntity)) {
                if (this.id == ((com.yunke.rpa.model.db.AudienceEntity) p8).id) {
                    if (this.taskId == ((com.yunke.rpa.model.db.AudienceEntity) p8).taskId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.model.db.AudienceEntity) p8).nickname)) {
                            if (this.total == ((com.yunke.rpa.model.db.AudienceEntity) p8).total) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.rpa.model.db.AudienceEntity) p8).recordTime)) {
                                    if (this.isUpload == ((com.yunke.rpa.model.db.AudienceEntity) p8).isUpload) {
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

    public final int getId()
    {
        return this.id;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final java.util.Date getRecordTime()
    {
        return this.recordTime;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final long getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isUpload) + ((this.recordTime.hashCode() + com.yunke.live.business.avsync.j.a(this.total, b.a.a(com.yunke.live.business.avsync.j.a(this.taskId, (Integer.hashCode(this.id) * 31), 31), this.nickname, 31), 31)) * 31));
    }

    public final boolean isUpload()
    {
        return this.isUpload;
    }

    public final void setRecordTime(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.recordTime = p2;
        return;
    }

    public final void setUpload(boolean p1)
    {
        this.isUpload = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        long v1 = this.taskId;
        String v3 = this.nickname;
        long v4 = this.total;
        java.util.Date v6 = this.recordTime;
        String v9_3 = this.isUpload;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("AudienceEntity(id=");
        v7_1.append(v0_0);
        v7_1.append(", taskId=");
        v7_1.append(v1);
        v7_1.append(", nickname=");
        v7_1.append(v3);
        v7_1.append(", total=");
        v7_1.append(v4);
        v7_1.append(", recordTime=");
        v7_1.append(v6);
        v7_1.append(", isUpload=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }
}
