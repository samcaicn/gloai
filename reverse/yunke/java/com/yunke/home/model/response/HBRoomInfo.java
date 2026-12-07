package com.yunke.home.model.response;
public final class HBRoomInfo {
    private final int qa_status;
    private final int room_id;
    private final int status;

    public HBRoomInfo(int p1, int p2, int p3)
    {
        this.status = p1;
        this.room_id = p2;
        this.qa_status = p3;
        return;
    }

    public final int getQa_status()
    {
        return this.qa_status;
    }

    public final int getRoom_id()
    {
        return this.room_id;
    }

    public final int getStatus()
    {
        return this.status;
    }
}
