package com.yunke.tingwuasr;
public final synthetic class TingwuAsrManager$WhenMappings {
    public static final synthetic int[] $EnumSwitchMapping$0;
    public static final synthetic int[] $EnumSwitchMapping$1;

    public static TingwuAsrManager$WhenMappings()
    {
        int[] v0_2 = new int[com.alibaba.idst.nui.Constants$NuiEvent.values().length];
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_TRANSCRIBER_STARTED.ordinal()[int v2_1] = 1;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_TRANSCRIBER_COMPLETE.ordinal()[int v3_1] = 2;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_SENTENCE_START.ordinal()[int v4_1] = 3;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_PARTIAL_RESULT.ordinal()[int v4_3] = 4;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_SENTENCE_END.ordinal()[int v4_5] = 5;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_ERROR.ordinal()[int v4_7] = 6;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_MIC_ERROR.ordinal()[int v4_9] = 7;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_WARN.ordinal()[int v4_11] = 8;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_VAD_START.ordinal()[int v4_13] = 9;
        try {
            com.alibaba.idst.nui.Constants$NuiEvent.EVENT_VAD_END.ordinal()[int v4_15] = 10;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tingwuasr.TingwuAsrManager$WhenMappings.$EnumSwitchMapping$0 = v0_2;
        int[] v0_5 = new int[com.alibaba.idst.nui.Constants$AudioState.values().length];
        com.alibaba.idst.nui.Constants$AudioState.STATE_OPEN.ordinal()[int v4_17] = 1;
        com.alibaba.idst.nui.Constants$AudioState.STATE_CLOSE.ordinal()[int v1_2] = 2;
        try {
            com.alibaba.idst.nui.Constants$AudioState.STATE_PAUSE.ordinal()[int v1_4] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tingwuasr.TingwuAsrManager$WhenMappings.$EnumSwitchMapping$1 = v0_5;
        return;
    }
}
