package com.yunke.rpa.model.db;
public final class ShareEntity {
    private final int id;
    private boolean isUpload;
    private final String nickname;
    private java.util.Date recordTime;
    private final long taskId;

    public ShareEntity(int p2, long p3, String p5, java.util.Date p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "recordTime");
        this.id = p2;
        this.taskId = p3;
        this.nickname = p5;
        this.recordTime = p6;
        this.isUpload = p7;
        return;
    }

    public synthetic ShareEntity(int p2, long p3, String p5, java.util.Date p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = new java.util.Date();
        }
        if ((p8 & 16) != 0) {
            p7 = 0;
        }
        this(p2, p3, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.ShareEntity copy$default(com.yunke.rpa.model.db.ShareEntity p0, int p1, long p2, String p4, java.util.Date p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.taskId;
        }
        if ((p7 & 4) != 0) {
            p4 = p0.nickname;
        }
        if ((p7 & 8) != 0) {
            p5 = p0.recordTime;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.isUpload;
        }
        return p0.copy(p1, p2, p4, p5, p6);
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

    public final java.util.Date component4()
    {
        return this.recordTime;
    }

    public final boolean component5()
    {
        return this.isUpload;
    }

    public final com.yunke.rpa.model.db.ShareEntity copy(int p8, long p9, String p11, java.util.Date p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "recordTime");
        return new com.yunke.rpa.model.db.ShareEntity(p8, p9, p11, p12, p13);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.ShareEntity)) {
                if (this.id == ((com.yunke.rpa.model.db.ShareEntity) p8).id) {
                    if (this.taskId == ((com.yunke.rpa.model.db.ShareEntity) p8).taskId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.model.db.ShareEntity) p8).nickname)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.rpa.model.db.ShareEntity) p8).recordTime)) {
                                if (this.isUpload == ((com.yunke.rpa.model.db.ShareEntity) p8).isUpload) {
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

    public int hashCode()
    {
        return (Boolean.hashCode(this.isUpload) + ((this.recordTime.hashCode() + b.a.a(com.yunke.live.business.avsync.j.a(this.taskId, (Integer.hashCode(this.id) * 31), 31), this.nickname, 31)) * 31));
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
        java.util.Date v4 = this.recordTime;
        String v7_3 = this.isUpload;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ShareEntity(id=");
        v5_1.append(v0_0);
        v5_1.append(", taskId=");
        v5_1.append(v1);
        v5_1.append(", nickname=");
        v5_1.append(v3);
        v5_1.append(", recordTime=");
        v5_1.append(v4);
        v5_1.append(", isUpload=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
