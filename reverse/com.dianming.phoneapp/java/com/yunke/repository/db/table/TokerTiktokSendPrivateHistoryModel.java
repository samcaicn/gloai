package com.yunke.repository.db.table;
public final class TokerTiktokSendPrivateHistoryModel {
    private int id;
    private String key;
    private String name;
    private String uid;

    public TokerTiktokSendPrivateHistoryModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public TokerTiktokSendPrivateHistoryModel(int p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "uid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        this.id = p2;
        this.uid = p3;
        this.key = p4;
        this.name = p5;
        return;
    }

    public synthetic TokerTiktokSendPrivateHistoryModel(int p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getUid()
    {
        return this.uid;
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

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setUid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.uid = p2;
        return;
    }
}
