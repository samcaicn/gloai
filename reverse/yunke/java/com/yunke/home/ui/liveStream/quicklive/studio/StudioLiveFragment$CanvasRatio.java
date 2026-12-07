package com.yunke.home.ui.liveStream.quicklive.studio;
final enum class StudioLiveFragment$CanvasRatio extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio[] $VALUES;
    public static final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio$Companion Companion;
    public static final enum com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio RATIO_16_9;
    public static final enum com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio RATIO_4_3;
    public static final enum com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio RATIO_9_16;
    private final String displayName;

    private static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio[] $values()
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio[] {com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_9_16, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_16_9, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_4_3});
    }

    static StudioLiveFragment$CanvasRatio()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_9_16 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio("RATIO_9_16", 0, "9:16");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_16_9 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio("RATIO_16_9", 1, "16:9");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_4_3 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio("RATIO_4_3", 2, "4:3");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio$Companion v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.$values();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.$VALUES = v0_4;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.$ENTRIES = kotlin.enums.b.a(v0_4);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.Companion = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio$Companion(0);
        return;
    }

    private StudioLiveFragment$CanvasRatio(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.displayName = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.$ENTRIES;
    }

    public static com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio valueOf(String p1)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio) Enum.valueOf(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio, p1));
    }

    public static com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio[] values()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio[]) com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.$VALUES.clone());
    }

    public final String getDisplayName()
    {
        return this.displayName;
    }

    public final com.yunke.api.live.model.RatioType toRatioType()
    {
        kotlin.NoWhenBranchMatchedException v1_5 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio$a.a[this.ordinal()];
        if (v1_5 == 1) {
            return com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        } else {
            if (v1_5 == 2) {
                return com.yunke.api.live.model.RatioType.RATIO_16_9;
            } else {
                if (v1_5 != 3) {
                    kotlin.NoWhenBranchMatchedException v1_2 = new kotlin.NoWhenBranchMatchedException;
                    v1_2();
                    throw v1_2;
                } else {
                    return com.yunke.api.live.model.RatioType.RATIO_4_3;
                }
            }
        }
    }
}
