package com.yunke.helper.script.aiimg;
public final synthetic class ByAi$WhenMappings {
    public static final synthetic int[] $EnumSwitchMapping$0;
    public static final synthetic int[] $EnumSwitchMapping$1;
    public static final synthetic int[] $EnumSwitchMapping$2;

    static ByAi$WhenMappings()
    {
        int[] v0_2 = new int[com.yunke.repository.model.ScreenQueryRegion.values().length];
        com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN.ordinal()[int v2_1] = 1;
        com.yunke.repository.model.ScreenQueryRegion.TOP_HALF.ordinal()[int v3_1] = 2;
        com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF.ordinal()[int v4_1] = 3;
        com.yunke.repository.model.ScreenQueryRegion.LEFT_HALF.ordinal()[int v5_1] = 4;
        try {
            com.yunke.repository.model.ScreenQueryRegion.RIGHT_HALF.ordinal()[int v6_1] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$0 = v0_2;
        int[] v0_5 = new int[com.yunke.helper.ui.UiTestActivity$ClickStrategy.values().length];
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.b.ordinal()[int v6_3] = 1;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.c.ordinal()[int v6_5] = 2;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.d.ordinal()[int v6_7] = 3;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.e.ordinal()[int v6_9] = 4;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.f.ordinal()[int v6_11] = 5;
        try {
            com.yunke.helper.ui.UiTestActivity$ClickStrategy.g.ordinal()[int v6_13] = 6;
        } catch (NoSuchFieldError) {
        }
        com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$1 = v0_5;
        int[] v0_8 = new int[com.yunke.rpa.ai.TextMatchMode.values().length];
        com.yunke.rpa.ai.TextMatchMode.EQUALS.ordinal()[int v6_15] = 1;
        com.yunke.rpa.ai.TextMatchMode.CONTAINS.ordinal()[int v1_2] = 2;
        com.yunke.rpa.ai.TextMatchMode.STARTS_WITH.ordinal()[int v1_4] = 3;
        com.yunke.rpa.ai.TextMatchMode.ENDS_WITH.ordinal()[int v1_6] = 4;
        try {
            com.yunke.rpa.ai.TextMatchMode.MATCHES.ordinal()[int v1_8] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$2 = v0_8;
        return;
    }
}
