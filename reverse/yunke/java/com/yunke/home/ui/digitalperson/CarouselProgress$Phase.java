package com.yunke.home.ui.digitalperson;
public final enum class CarouselProgress$Phase extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.digitalperson.CarouselProgress$Phase[] $VALUES;
    public static final enum com.yunke.home.ui.digitalperson.CarouselProgress$Phase ENTERED_MERGE;
    public static final enum com.yunke.home.ui.digitalperson.CarouselProgress$Phase FAILED;
    public static final enum com.yunke.home.ui.digitalperson.CarouselProgress$Phase GENERATING;

    private static final synthetic com.yunke.home.ui.digitalperson.CarouselProgress$Phase[] $values()
    {
        return new com.yunke.home.ui.digitalperson.CarouselProgress$Phase[] {com.yunke.home.ui.digitalperson.CarouselProgress$Phase.GENERATING, com.yunke.home.ui.digitalperson.CarouselProgress$Phase.FAILED, com.yunke.home.ui.digitalperson.CarouselProgress$Phase.ENTERED_MERGE});
    }

    static CarouselProgress$Phase()
    {
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase.GENERATING = new com.yunke.home.ui.digitalperson.CarouselProgress$Phase("GENERATING", 0);
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase.FAILED = new com.yunke.home.ui.digitalperson.CarouselProgress$Phase("FAILED", 1);
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase.ENTERED_MERGE = new com.yunke.home.ui.digitalperson.CarouselProgress$Phase("ENTERED_MERGE", 2);
        kotlin.enums.a v0_3 = com.yunke.home.ui.digitalperson.CarouselProgress$Phase.$values();
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase.$VALUES = v0_3;
        com.yunke.home.ui.digitalperson.CarouselProgress$Phase.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private CarouselProgress$Phase(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.digitalperson.CarouselProgress$Phase.$ENTRIES;
    }

    public static com.yunke.home.ui.digitalperson.CarouselProgress$Phase valueOf(String p1)
    {
        return ((com.yunke.home.ui.digitalperson.CarouselProgress$Phase) Enum.valueOf(com.yunke.home.ui.digitalperson.CarouselProgress$Phase, p1));
    }

    public static com.yunke.home.ui.digitalperson.CarouselProgress$Phase[] values()
    {
        return ((com.yunke.home.ui.digitalperson.CarouselProgress$Phase[]) com.yunke.home.ui.digitalperson.CarouselProgress$Phase.$VALUES.clone());
    }
}
