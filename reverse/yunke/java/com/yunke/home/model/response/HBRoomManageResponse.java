package com.yunke.home.model.response;
public final class HBRoomManageResponse {
    private final String message;
    private final int op_type;
    private final Integer push_status;
    private final Integer room_id;
    private final int status;

    public HBRoomManageResponse(Integer p1, int p2, Integer p3, int p4, String p5)
    {
        this.room_id = p1;
        this.status = p2;
        this.push_status = p3;
        this.op_type = p4;
        this.message = p5;
        return;
    }

    public synthetic HBRoomManageResponse(Integer p2, int p3, Integer p4, int p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final int getOp_type()
    {
        return this.op_type;
    }

    public final Integer getPush_status()
    {
        return this.push_status;
    }

    public final Integer getRoom_id()
    {
        return this.room_id;
    }

    public final int getStatus()
    {
        return this.status;
    }
}
