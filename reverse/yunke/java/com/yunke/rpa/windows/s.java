package com.yunke.rpa.windows;
public abstract synthetic class s {
    public static final synthetic int[] a;

    static s()
    {
        int[] v0_2 = new int[com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.values().length];
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE.ordinal()[int v1_8] = 1;
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PLAYING.ordinal()[int v1_0] = 2;
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSE_PENDING.ordinal()[int v1_2] = 3;
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED.ordinal()[int v1_4] = 4;
        try {
            com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING.ordinal()[int v1_6] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.windows.s.a = v0_2;
        return;
    }
}
