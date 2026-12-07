package com.yunke.repository.db.table;
public final class TokerTiktokLocalityLookHistoryModel {
    private String collectNumber;
    private String comment;
    private String commentNumber;
    private int id;
    private String key;
    private String likeNumber;
    private String name;
    private String shareNumber;
    private String time;
    private String uid;

    public TokerTiktokLocalityLookHistoryModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public TokerTiktokLocalityLookHistoryModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "uid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "likeNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "collectNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "commentNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "shareNumber");
        this.id = p2;
        this.uid = p3;
        this.key = p4;
        this.name = p5;
        this.comment = p6;
        this.time = p7;
        this.likeNumber = p8;
        this.collectNumber = p9;
        this.commentNumber = p10;
        this.shareNumber = p11;
        return;
    }

    public synthetic TokerTiktokLocalityLookHistoryModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p2 = 0;
        }
        if ((p12 & 2) != 0) {
            p3 = "";
        }
        if ((p12 & 4) != 0) {
            p4 = "";
        }
        if ((p12 & 8) != 0) {
            p5 = "";
        }
        if ((p12 & 16) != 0) {
            p6 = "";
        }
        if ((p12 & 32) != 0) {
            p7 = "";
        }
        if ((p12 & 64) != 0) {
            p8 = "";
        }
        if ((p12 & 128) != 0) {
            p9 = "";
        }
        if ((p12 & 256) != 0) {
            p10 = "";
        }
        String v7_1;
        String v8_1;
        String v9_1;
        String v10_1;
        com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v5_1;
        com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v3_1;
        String v11_1;
        int v4_1;
        String v12_2;
        int v6_1;
        String v13_8;
        if ((p12 & 512) == 0) {
            v13_8 = p11;
            v12_2 = p10;
            v10_1 = p8;
            v11_1 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        } else {
            v13_8 = "";
            v11_1 = p9;
            v12_2 = p10;
            v9_1 = p7;
            v10_1 = p8;
            v7_1 = p5;
            v8_1 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        }
        v3_1(v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_2, v13_8);
        return;
    }

    public final String getCollectNumber()
    {
        return this.collectNumber;
    }

    public final String getComment()
    {
        return this.comment;
    }

    public final String getCommentNumber()
    {
        return this.commentNumber;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getLikeNumber()
    {
        return this.likeNumber;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getShareNumber()
    {
        return this.shareNumber;
    }

    public final String getTime()
    {
        return this.time;
    }

    public final String getUid()
    {
        return this.uid;
    }

    public final void setCollectNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.collectNumber = p2;
        return;
    }

    public final void setComment(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comment = p2;
        return;
    }

    public final void setCommentNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentNumber = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setLikeNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.likeNumber = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setShareNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.shareNumber = p2;
        return;
    }

    public final void setTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.time = p2;
        return;
    }

    public final void setUid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.uid = p2;
        return;
    }
}
