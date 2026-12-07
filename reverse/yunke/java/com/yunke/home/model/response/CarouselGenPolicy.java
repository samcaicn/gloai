package com.yunke.home.model.response;
public final class CarouselGenPolicy {
    public static final com.yunke.home.model.response.CarouselGenPolicy INSTANCE;

    static CarouselGenPolicy()
    {
        com.yunke.home.model.response.CarouselGenPolicy.INSTANCE = new com.yunke.home.model.response.CarouselGenPolicy();
        return;
    }

    private CarouselGenPolicy()
    {
        return;
    }

    public final boolean isCarouselEnabled(com.yunke.home.model.response.HBCarouselInfo p2)
    {
        if (p2 != 0) {
            int v2_1 = p2.getConfig_enable();
            if ((v2_1 != 0) && (v2_1.intValue() == 1)) {
                return 1;
            }
        }
        return 0;
    }

    public final com.yunke.home.model.response.CarouselGenPhase resolve(com.yunke.home.model.response.HBCarouselState p4, int p5)
    {
        com.yunke.home.model.response.CarouselGenPhase v3_0;
        if (p4 == 0) {
            v3_0 = 0;
        } else {
            v3_0 = p4.getTask_status();
        }
        if (((v3_0 == null) || (v3_0.intValue() != -2)) && ((v3_0 == null) || (v3_0.intValue() != -3))) {
            if (p4 != 0) {
                int v4_1 = p4.getGen_status();
                if ((v4_1 != 0) && (v4_1.intValue() == -2)) {
                    return com.yunke.home.model.response.CarouselGenPhase.FAILED;
                }
            }
            if (((v3_0 == null) || (v3_0.intValue() != 3)) && (((v3_0 == null) || (v3_0.intValue() != 4)) && ((v3_0 == null) || (v3_0.intValue() != 6)))) {
                if ((v3_0 == null) || ((v3_0.intValue() != 2) || (p5 == 0))) {
                    return com.yunke.home.model.response.CarouselGenPhase.GENERATING;
                } else {
                    return com.yunke.home.model.response.CarouselGenPhase.ENTERED_MERGE;
                }
            } else {
                return com.yunke.home.model.response.CarouselGenPhase.ENTERED_MERGE;
            }
        }
        return com.yunke.home.model.response.CarouselGenPhase.FAILED;
    }
}
