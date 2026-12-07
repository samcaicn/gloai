package com.yunke.home.model.request;
public final class HBRoomManageRequest {
    private final int need_qa;
    private final int op_type;
    private final String open_id;
    private final int platform;
    private final String push_code;
    private final String push_server;
    private final Integer push_type;
    private final int script_id;

    public HBRoomManageRequest(int p1, Integer p2, int p3, String p4, int p5, String p6, String p7, int p8)
    {
        this.script_id = p1;
        this.push_type = p2;
        this.need_qa = p3;
        this.open_id = p4;
        this.platform = p5;
        this.push_code = p6;
        this.push_server = p7;
        this.op_type = p8;
        return;
    }

    public synthetic HBRoomManageRequest(int p2, Integer p3, int p4, String p5, int p6, String p7, String p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 2) != 0) {
            p3 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public final int getNeed_qa()
    {
        return this.need_qa;
    }

    public final int getOp_type()
    {
        return this.op_type;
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

    public final Integer getPush_type()
    {
        return this.push_type;
    }

    public final int getScript_id()
    {
        return this.script_id;
    }
}
