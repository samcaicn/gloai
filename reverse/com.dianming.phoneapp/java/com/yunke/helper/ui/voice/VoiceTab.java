package com.yunke.helper.ui.voice;
public final enum class VoiceTab extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.voice.VoiceTab b;
    public static final enum com.yunke.helper.ui.voice.VoiceTab c;
    private static final synthetic com.yunke.helper.ui.voice.VoiceTab[] d;
    private final String a;

    static VoiceTab()
    {
        com.yunke.helper.ui.voice.VoiceTab.b = new com.yunke.helper.ui.voice.VoiceTab("MY", 0, "我的语音");
        com.yunke.helper.ui.voice.VoiceTab.c = new com.yunke.helper.ui.voice.VoiceTab("COLLECT", 1, "收藏语音");
        com.yunke.helper.ui.voice.VoiceTab.d = com.yunke.helper.ui.voice.VoiceTab.a();
        return;
    }

    private VoiceTab(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.voice.VoiceTab[] a()
    {
        return new com.yunke.helper.ui.voice.VoiceTab[] {com.yunke.helper.ui.voice.VoiceTab.b, com.yunke.helper.ui.voice.VoiceTab.c});
    }

    public static com.yunke.helper.ui.voice.VoiceTab valueOf(String p1)
    {
        return ((com.yunke.helper.ui.voice.VoiceTab) Enum.valueOf(com.yunke.helper.ui.voice.VoiceTab, p1));
    }

    public static com.yunke.helper.ui.voice.VoiceTab[] values()
    {
        return ((com.yunke.helper.ui.voice.VoiceTab[]) com.yunke.helper.ui.voice.VoiceTab.d.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
