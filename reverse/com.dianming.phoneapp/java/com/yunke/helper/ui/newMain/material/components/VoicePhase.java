package com.yunke.helper.ui.newMain.material.components;
final enum class VoicePhase extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.components.VoicePhase a;
    public static final enum com.yunke.helper.ui.newMain.material.components.VoicePhase b;
    public static final enum com.yunke.helper.ui.newMain.material.components.VoicePhase c;
    private static final synthetic com.yunke.helper.ui.newMain.material.components.VoicePhase[] d;

    static VoicePhase()
    {
        com.yunke.helper.ui.newMain.material.components.VoicePhase.a = new com.yunke.helper.ui.newMain.material.components.VoicePhase("IDLE", 0);
        com.yunke.helper.ui.newMain.material.components.VoicePhase.b = new com.yunke.helper.ui.newMain.material.components.VoicePhase("RECORDING", 1);
        com.yunke.helper.ui.newMain.material.components.VoicePhase.c = new com.yunke.helper.ui.newMain.material.components.VoicePhase("DONE", 2);
        com.yunke.helper.ui.newMain.material.components.VoicePhase.d = com.yunke.helper.ui.newMain.material.components.VoicePhase.a();
        return;
    }

    private VoicePhase(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.components.VoicePhase[] a()
    {
        return new com.yunke.helper.ui.newMain.material.components.VoicePhase[] {com.yunke.helper.ui.newMain.material.components.VoicePhase.a, com.yunke.helper.ui.newMain.material.components.VoicePhase.b, com.yunke.helper.ui.newMain.material.components.VoicePhase.c});
    }

    public static com.yunke.helper.ui.newMain.material.components.VoicePhase valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.components.VoicePhase) Enum.valueOf(com.yunke.helper.ui.newMain.material.components.VoicePhase, p1));
    }

    public static com.yunke.helper.ui.newMain.material.components.VoicePhase[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.components.VoicePhase[]) com.yunke.helper.ui.newMain.material.components.VoicePhase.d.clone());
    }
}
