package com.yunke.home.model.response;
public final class HBExternalRoomInfo {
    private final boolean is_exist;
    private final int need_qa;
    private final String open_id;
    private final int platform;
    private final String push_code;
    private final String push_server;
    private int push_status;
    private final int push_type;
    private int room_id;

    public HBExternalRoomInfo(boolean p2, int p3, String p4, int p5, String p6, String p7, int p8, int p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "open_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "push_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "push_server");
        this.is_exist = p2;
        this.need_qa = p3;
        this.open_id = p4;
        this.platform = p5;
        this.push_code = p6;
        this.push_server = p7;
        this.push_status = p8;
        this.push_type = p9;
        this.room_id = p10;
        return;
    }

    public final int getNeed_qa()
    {
        return this.need_qa;
    }

    public final String getOpen_id()
    {
        return this.open_id;
    }

    public final int getPlatform()
    {
        return this.platform;
    }

    public final String getPush_code()
    {
        return this.push_code;
    }

    public final String getPush_server()
    {
        return this.push_server;
    }

    public final int getPush_status()
    {
        return this.push_status;
    }

    public final int getPush_type()
    {
        return this.push_type;
    }

    public final int getRoom_id()
    {
        return this.room_id;
    }

    public final boolean is_exist()
    {
        return this.is_exist;
    }

    public final void setPush_status(int p1)
    {
        this.push_status = p1;
        return;
    }

    public final void setRoom_id(int p1)
    {
        this.room_id = p1;
        return;
    }
}
