package com.yunke.home.model.response;
public final class HBCarouselState {
    private final String gen_progress;
    private final Integer gen_status;
    private final Boolean is_in_progress;
    private final Integer push_status;
    private final Integer task_status;

    public HBCarouselState()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public HBCarouselState(Integer p1, Boolean p2, Integer p3, String p4, Integer p5)
    {
        this.task_status = p1;
        this.is_in_progress = p2;
        this.gen_status = p3;
        this.gen_progress = p4;
        this.push_status = p5;
        return;
    }

    public synthetic HBCarouselState(Integer p2, Boolean p3, Integer p4, String p5, Integer p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public final String getGen_progress()
    {
        return this.gen_progress;
    }

    public final Integer getGen_status()
    {
        return this.gen_status;
    }

    public final Integer getPush_status()
    {
        return this.push_status;
    }

    public final Integer getTask_status()
    {
        return this.task_status;
    }

    public final Boolean is_in_progress()
    {
        return this.is_in_progress;
    }
}
