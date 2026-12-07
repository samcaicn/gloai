package com.yunke.home.ui.main.live;
public final enum class LiveAssistantEntry extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.main.live.LiveAssistantEntry[] $VALUES;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry BG_MUSIC;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry GOODS;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry INTERACTION;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry KEYWORD;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry PASTER;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry SCRIPT;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry TIMBRE;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry VIDEO;
    public static final enum com.yunke.home.ui.main.live.LiveAssistantEntry VOICE;
    private final int iconRes;
    private final boolean requiresScriptLive;
    private final Integer titleRes;
    private final String titleText;

    private static final synthetic com.yunke.home.ui.main.live.LiveAssistantEntry[] $values()
    {
        com.yunke.home.ui.main.live.LiveAssistantEntry v2 = com.yunke.home.ui.main.live.LiveAssistantEntry.GOODS;
        com.yunke.home.ui.main.live.LiveAssistantEntry v4 = com.yunke.home.ui.main.live.LiveAssistantEntry.VOICE;
        com.yunke.home.ui.main.live.LiveAssistantEntry v6 = com.yunke.home.ui.main.live.LiveAssistantEntry.TIMBRE;
        return new com.yunke.home.ui.main.live.LiveAssistantEntry[] {com.yunke.home.ui.main.live.LiveAssistantEntry.PASTER, com.yunke.home.ui.main.live.LiveAssistantEntry.KEYWORD});
    }

    static LiveAssistantEntry()
    {
        com.yunke.home.ui.main.live.LiveAssistantEntry.PASTER = new com.yunke.home.ui.main.live.LiveAssistantEntry("PASTER", 0, com.yunke.home.R$drawable.layer_paster_assistant, Integer.valueOf(com.yunke.home.R$string.text_live_patch), 0, 0, 12, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.SCRIPT = new com.yunke.home.ui.main.live.LiveAssistantEntry("SCRIPT", 1, com.yunke.home.R$drawable.layer_script_assistant, 0, "剧本库", 1, 2, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.GOODS = new com.yunke.home.ui.main.live.LiveAssistantEntry("GOODS", 2, com.yunke.home.R$drawable.layer_goods_lib, 0, "商品库", 1, 2, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.VIDEO = new com.yunke.home.ui.main.live.LiveAssistantEntry("VIDEO", 3, com.yunke.home.R$drawable.layer_video_assistant, Integer.valueOf(com.yunke.home.R$string.text_live_video_library), 0, 0, 12, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.VOICE = new com.yunke.home.ui.main.live.LiveAssistantEntry("VOICE", 4, com.yunke.home.R$drawable.layer_voice_assistant, Integer.valueOf(com.yunke.home.R$string.text_live_voice_library), 0, 0, 12, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.INTERACTION = new com.yunke.home.ui.main.live.LiveAssistantEntry("INTERACTION", 5, com.yunke.home.R$drawable.layer_interaction_assistant, Integer.valueOf(com.yunke.home.R$string.text_live_interaction), 0, 0, 12, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.TIMBRE = new com.yunke.home.ui.main.live.LiveAssistantEntry("TIMBRE", 6, com.yunke.home.R$drawable.layer_speaker_assistant, 0, "音色库", 1, 2, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.BG_MUSIC = new com.yunke.home.ui.main.live.LiveAssistantEntry("BG_MUSIC", 7, com.yunke.home.R$drawable.icon_bgmussic_assistant, 0, "背景音乐", 0, 10, 0);
        com.yunke.home.ui.main.live.LiveAssistantEntry.KEYWORD = new com.yunke.home.ui.main.live.LiveAssistantEntry("KEYWORD", 8, com.yunke.home.R$drawable.icon_keyword_assistant, Integer.valueOf(com.yunke.home.R$string.home_quick_live_local_keyword), 0, 1, 4, 0);
        kotlin.enums.a v0_1 = com.yunke.home.ui.main.live.LiveAssistantEntry.$values();
        com.yunke.home.ui.main.live.LiveAssistantEntry.$VALUES = v0_1;
        com.yunke.home.ui.main.live.LiveAssistantEntry.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private LiveAssistantEntry(String p1, int p2, int p3, Integer p4, String p5, boolean p6)
    {
        super(p1, p2);
        super.iconRes = p3;
        super.titleRes = p4;
        super.titleText = p5;
        super.requiresScriptLive = p6;
        return;
    }

    public synthetic LiveAssistantEntry(String p2, int p3, int p4, Integer p5, String p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 2) != 0) {
            p5 = 0;
        }
        if ((p8 & 4) != 0) {
            p6 = 0;
        }
        if ((p8 & 8) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.main.live.LiveAssistantEntry.$ENTRIES;
    }

    public static com.yunke.home.ui.main.live.LiveAssistantEntry valueOf(String p1)
    {
        return ((com.yunke.home.ui.main.live.LiveAssistantEntry) Enum.valueOf(com.yunke.home.ui.main.live.LiveAssistantEntry, p1));
    }

    public static com.yunke.home.ui.main.live.LiveAssistantEntry[] values()
    {
        return ((com.yunke.home.ui.main.live.LiveAssistantEntry[]) com.yunke.home.ui.main.live.LiveAssistantEntry.$VALUES.clone());
    }

    public final int getIconRes()
    {
        return this.iconRes;
    }

    public final boolean getRequiresScriptLive()
    {
        return this.requiresScriptLive;
    }

    public final Integer getTitleRes()
    {
        return this.titleRes;
    }

    public final String getTitleText()
    {
        return this.titleText;
    }
}
