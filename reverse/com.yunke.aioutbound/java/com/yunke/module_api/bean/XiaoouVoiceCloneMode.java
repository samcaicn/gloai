package com.yunke.module_api.bean;
public final enum class XiaoouVoiceCloneMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.XiaoouVoiceCloneMode[] $VALUES;
    public static final enum com.yunke.module_api.bean.XiaoouVoiceCloneMode CROSS_LINGUAL;
    public static final com.yunke.module_api.bean.XiaoouVoiceCloneMode$Companion Companion;
    public static final enum com.yunke.module_api.bean.XiaoouVoiceCloneMode DIALECT;
    public static final enum com.yunke.module_api.bean.XiaoouVoiceCloneMode NORMAL;
    private final String apiValue;

    private static final synthetic com.yunke.module_api.bean.XiaoouVoiceCloneMode[] $values()
    {
        return new com.yunke.module_api.bean.XiaoouVoiceCloneMode[] {com.yunke.module_api.bean.XiaoouVoiceCloneMode.NORMAL, com.yunke.module_api.bean.XiaoouVoiceCloneMode.DIALECT, com.yunke.module_api.bean.XiaoouVoiceCloneMode.CROSS_LINGUAL});
    }

    static XiaoouVoiceCloneMode()
    {
        com.yunke.module_api.bean.XiaoouVoiceCloneMode.NORMAL = new com.yunke.module_api.bean.XiaoouVoiceCloneMode("NORMAL", 0, "normal");
        com.yunke.module_api.bean.XiaoouVoiceCloneMode.DIALECT = new com.yunke.module_api.bean.XiaoouVoiceCloneMode("DIALECT", 1, "dialect");
        com.yunke.module_api.bean.XiaoouVoiceCloneMode.CROSS_LINGUAL = new com.yunke.module_api.bean.XiaoouVoiceCloneMode("CROSS_LINGUAL", 2, "crosslingual");
        com.yunke.module_api.bean.XiaoouVoiceCloneMode$Companion v0_4 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.$values();
        com.yunke.module_api.bean.XiaoouVoiceCloneMode.$VALUES = v0_4;
        com.yunke.module_api.bean.XiaoouVoiceCloneMode.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_4);
        com.yunke.module_api.bean.XiaoouVoiceCloneMode.Companion = new com.yunke.module_api.bean.XiaoouVoiceCloneMode$Companion(0);
        return;
    }

    private XiaoouVoiceCloneMode(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.apiValue = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.XiaoouVoiceCloneMode.$ENTRIES;
    }

    public static com.yunke.module_api.bean.XiaoouVoiceCloneMode valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.XiaoouVoiceCloneMode) Enum.valueOf(com.yunke.module_api.bean.XiaoouVoiceCloneMode, p1));
    }

    public static com.yunke.module_api.bean.XiaoouVoiceCloneMode[] values()
    {
        return ((com.yunke.module_api.bean.XiaoouVoiceCloneMode[]) com.yunke.module_api.bean.XiaoouVoiceCloneMode.$VALUES.clone());
    }

    public final String getApiValue()
    {
        return this.apiValue;
    }
}
