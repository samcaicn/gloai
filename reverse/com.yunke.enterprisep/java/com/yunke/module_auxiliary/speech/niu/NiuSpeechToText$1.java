package com.yunke.module_auxiliary.speech.niu;
synthetic class NiuSpeechToText$1 {
    static final synthetic int[] $SwitchMap$com$alibaba$idst$nui$Constants$AudioState;
    static final synthetic int[] $SwitchMap$com$alibaba$idst$nui$Constants$NuiEvent;

    public static NiuSpeechToText$1()
    {
        int[] v0_3 = new int[com.alibaba.idst.nui.Constants$AudioState.values().length];
        com.yunke.module_auxiliary.speech.niu.NiuSpeechToText$1.$SwitchMap$com$alibaba$idst$nui$Constants$AudioState = v0_3;
        com.alibaba.idst.nui.Constants$AudioState.STATE_OPEN.ordinal()[int v2_5] = 1;
        com.alibaba.idst.nui.Constants$AudioState.STATE_CLOSE.ordinal()[int v3_1] = 2;
        try {
            com.alibaba.idst.nui.Constants$AudioState.STATE_PAUSE.ordinal()[int v4_1] = 3;
        } catch (NoSuchFieldError) {
        }
        int v3_5 = new int[com.alibaba.idst.nui.Constants$NuiEvent.values().length];
        com.yunke.module_auxiliary.speech.niu.NiuSpeechToText$1.$SwitchMap$com$alibaba$idst$nui$Constants$NuiEvent = v3_5;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_TRANSCRIBER_COMPLETE.ordinal()[int v4_3] = 1;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_SENTENCE_END.ordinal()[int v3_7] = 2;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_PARTIAL_RESULT.ordinal()[int v1_2] = 3;
        com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_ERROR.ordinal()[int v1_4] = 4;
        try {
            com.alibaba.idst.nui.Constants$NuiEvent.EVENT_MIC_ERROR.ordinal()[int v1_7] = 5;
        } catch (NoSuchFieldError) {
        }
        return;
    }
}
