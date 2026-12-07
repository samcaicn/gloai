package com.yunke.rpa.model;
public final class HBPushRequest {
    private final String content;
    private final int kind;
    private final int reply_kind;
    private final int room_id;
    private final String user_id;
    private final String user_name;

    public HBPushRequest(String p2, String p3, int p4, int p5, String p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "user_id");
        this.user_name = p2;
        this.user_id = p3;
        this.kind = p4;
        this.reply_kind = p5;
        this.content = p6;
        this.room_id = p7;
        return;
    }

    public synthetic HBPushRequest(String p2, String p3, int p4, int p5, String p6, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = 1;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getKind()
    {
        return this.kind;
    }

    public final int getReply_kind()
    {
        return this.reply_kind;
    }

    public final int getRoom_id()
    {
        return this.room_id;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public final String getUser_name()
    {
        return this.user_name;
    }
}
