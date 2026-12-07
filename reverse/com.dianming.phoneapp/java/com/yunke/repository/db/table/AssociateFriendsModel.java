package com.yunke.repository.db.table;
public final class AssociateFriendsModel {
    private java.util.Date createTime;
    private final int id;
    private int pushState;
    private String result;

    public AssociateFriendsModel()
    {
        this(0, 0, 0, 0, 14, 0);
        return;
    }

    public AssociateFriendsModel(int p2, String p3, int p4, java.util.Date p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "createTime");
        this.id = p2;
        this.result = p3;
        this.pushState = p4;
        this.createTime = p5;
        return;
    }

    public synthetic AssociateFriendsModel(int p2, String p3, int p4, java.util.Date p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = new java.util.Date();
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getPushState()
    {
        return this.pushState;
    }

    public final String getResult()
    {
        return this.result;
    }

    public final void setCreateTime(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setPushState(int p1)
    {
        this.pushState = p1;
        return;
    }

    public final void setResult(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.result = p2;
        return;
    }
}
