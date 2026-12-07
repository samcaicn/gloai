package com.yunke.rpa.model.db;
public final class LikeEntity {
    private final long count;
    private final int id;
    private boolean isUpload;
    private final String nickname;
    private java.util.Date recordTime;
    private final long taskId;
    private final long total;

    public LikeEntity(int p2, long p3, String p5, long p6, long p8, java.util.Date p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "recordTime");
        this.id = p2;
        this.taskId = p3;
        this.nickname = p5;
        this.count = p6;
        this.total = p8;
        this.recordTime = p10;
        this.isUpload = p11;
        return;
    }

    public synthetic LikeEntity(int p4, long p5, String p7, long p8, long p10, java.util.Date p12, boolean p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p4 = 0;
        }
        if ((p14 & 4) != 0) {
            p7 = "";
        }
        if ((p14 & 8) != 0) {
            p8 = 0;
        }
        if ((p14 & 16) != 0) {
            p10 = 0;
        }
        if ((p14 & 32) != 0) {
            p12 = new java.util.Date();
        }
        if ((p14 & 64) != 0) {
            p13 = 0;
        }
        this(p4, p5, p7, p8, p10, p12, p13);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.LikeEntity copy$default(com.yunke.rpa.model.db.LikeEntity p0, int p1, long p2, String p4, long p5, long p7, java.util.Date p9, boolean p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.taskId;
        }
        if ((p11 & 4) != 0) {
            p4 = p0.nickname;
        }
        if ((p11 & 8) != 0) {
            p5 = p0.count;
        }
        if ((p11 & 16) != 0) {
            p7 = p0.total;
        }
        if ((p11 & 32) != 0) {
            p9 = p0.recordTime;
        }
        if ((p11 & 64) != 0) {
            p10 = p0.isUpload;
        }
        return p0.copy(p1, p2, p4, p5, p7, p9, p10);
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
        return this.count;
    }

    public final long component5()
    {
        return this.total;
    }

    public final java.util.Date component6()
    {
        return this.recordTime;
    }

    public final boolean component7()
    {
        return this.isUpload;
    }

    public final com.yunke.rpa.model.db.LikeEntity copy(int p12, long p13, String p15, long p16, long p18, java.util.Date p20, boolean p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "recordTime");
        return new com.yunke.rpa.model.db.LikeEntity(p12, p13, p15, p16, p18, p20, p21);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.LikeEntity)) {
                if (this.id == ((com.yunke.rpa.model.db.LikeEntity) p8).id) {
                    if (this.taskId == ((com.yunke.rpa.model.db.LikeEntity) p8).taskId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.model.db.LikeEntity) p8).nickname)) {
                            if (this.count == ((com.yunke.rpa.model.db.LikeEntity) p8).count) {
                                if (this.total == ((com.yunke.rpa.model.db.LikeEntity) p8).total) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.rpa.model.db.LikeEntity) p8).recordTime)) {
                                        if (this.isUpload == ((com.yunke.rpa.model.db.LikeEntity) p8).isUpload) {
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

    public final long getCount()
    {
        return this.count;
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
        return (Boolean.hashCode(this.isUpload) + ((this.recordTime.hashCode() + com.yunke.live.business.avsync.j.a(this.total, com.yunke.live.business.avsync.j.a(this.count, b.a.a(com.yunke.live.business.avsync.j.a(this.taskId, (Integer.hashCode(this.id) * 31), 31), this.nickname, 31), 31), 31)) * 31));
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
        long v4 = this.count;
        long v6 = this.total;
        java.util.Date v8 = this.recordTime;
        String v11_3 = this.isUpload;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("LikeEntity(id=");
        v9_1.append(v0_0);
        v9_1.append(", taskId=");
        v9_1.append(v1);
        v9_1.append(", nickname=");
        v9_1.append(v3);
        v9_1.append(", count=");
        v9_1.append(v4);
        v9_1.append(", total=");
        v9_1.append(v6);
        v9_1.append(", recordTime=");
        v9_1.append(v8);
        v9_1.append(", isUpload=");
        v9_1.append(v11_3);
        v9_1.append(")");
        return v9_1.toString();
    }
}
