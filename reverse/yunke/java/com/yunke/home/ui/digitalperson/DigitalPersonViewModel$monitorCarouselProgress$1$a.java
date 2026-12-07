package com.yunke.home.ui.digitalperson;
public abstract synthetic class DigitalPersonViewModel$monitorCarouselProgress$1$a {
    public static final synthetic int[] a;

    static DigitalPersonViewModel$monitorCarouselProgress$1$a()
    {
        int[] v0_2 = new int[com.yunke.home.model.response.CarouselGenPhase.values().length];
        com.yunke.home.model.response.CarouselGenPhase.FAILED.ordinal()[int v1_4] = 1;
        com.yunke.home.model.response.CarouselGenPhase.ENTERED_MERGE.ordinal()[int v1_0] = 2;
        try {
            com.yunke.home.model.response.CarouselGenPhase.GENERATING.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorCarouselProgress$1$a.a = v0_2;
        return;
    }
}
