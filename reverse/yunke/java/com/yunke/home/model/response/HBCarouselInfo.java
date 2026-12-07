package com.yunke.home.model.response;
public final class HBCarouselInfo {
    private final Integer config_enable;
    private final Integer config_rounds;
    private com.yunke.home.model.response.HBCarouselState state;

    public HBCarouselInfo()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public HBCarouselInfo(Integer p1, Integer p2, com.yunke.home.model.response.HBCarouselState p3)
    {
        this.config_enable = p1;
        this.config_rounds = p2;
        this.state = p3;
        return;
    }

    public synthetic HBCarouselInfo(Integer p2, Integer p3, com.yunke.home.model.response.HBCarouselState p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public final Integer getConfig_enable()
    {
        return this.config_enable;
    }

    public final Integer getConfig_rounds()
    {
        return this.config_rounds;
    }

    public final com.yunke.home.model.response.HBCarouselState getState()
    {
        return this.state;
    }

    public final void setState(com.yunke.home.model.response.HBCarouselState p1)
    {
        this.state = p1;
        return;
    }
}
