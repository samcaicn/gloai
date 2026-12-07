package com.yunke.home.model.response;
public final enum class CarouselGenPhase extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.response.CarouselGenPhase[] $VALUES;
    public static final enum com.yunke.home.model.response.CarouselGenPhase ENTERED_MERGE;
    public static final enum com.yunke.home.model.response.CarouselGenPhase FAILED;
    public static final enum com.yunke.home.model.response.CarouselGenPhase GENERATING;

    private static final synthetic com.yunke.home.model.response.CarouselGenPhase[] $values()
    {
        return new com.yunke.home.model.response.CarouselGenPhase[] {com.yunke.home.model.response.CarouselGenPhase.GENERATING, com.yunke.home.model.response.CarouselGenPhase.FAILED, com.yunke.home.model.response.CarouselGenPhase.ENTERED_MERGE});
    }

    static CarouselGenPhase()
    {
        com.yunke.home.model.response.CarouselGenPhase.GENERATING = new com.yunke.home.model.response.CarouselGenPhase("GENERATING", 0);
        com.yunke.home.model.response.CarouselGenPhase.FAILED = new com.yunke.home.model.response.CarouselGenPhase("FAILED", 1);
        com.yunke.home.model.response.CarouselGenPhase.ENTERED_MERGE = new com.yunke.home.model.response.CarouselGenPhase("ENTERED_MERGE", 2);
        kotlin.enums.a v0_3 = com.yunke.home.model.response.CarouselGenPhase.$values();
        com.yunke.home.model.response.CarouselGenPhase.$VALUES = v0_3;
        com.yunke.home.model.response.CarouselGenPhase.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private CarouselGenPhase(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.response.CarouselGenPhase.$ENTRIES;
    }

    public static com.yunke.home.model.response.CarouselGenPhase valueOf(String p1)
    {
        return ((com.yunke.home.model.response.CarouselGenPhase) Enum.valueOf(com.yunke.home.model.response.CarouselGenPhase, p1));
    }

    public static com.yunke.home.model.response.CarouselGenPhase[] values()
    {
        return ((com.yunke.home.model.response.CarouselGenPhase[]) com.yunke.home.model.response.CarouselGenPhase.$VALUES.clone());
    }
}
