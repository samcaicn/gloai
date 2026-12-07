package com.yunke.home.model.request;
public final class HBStreamInfoRequest {
    private final Integer room_id;
    private final Integer script_id;

    public HBStreamInfoRequest()
    {
        this(0, 0, 3, 0);
        return;
    }

    public HBStreamInfoRequest(Integer p1, Integer p2)
    {
        this.script_id = p1;
        this.room_id = p2;
        if ((p1 == null) && (p2 == null)) {
            IllegalArgumentException v0_1 = new IllegalArgumentException;
            v0_1("script_id 和 room_id 至少一个不为空");
            throw v0_1;
        } else {
            return;
        }
    }

    public synthetic HBStreamInfoRequest(Integer p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public final Integer getRoom_id()
    {
        return this.room_id;
    }

    public final Integer getScript_id()
    {
        return this.script_id;
    }
}
