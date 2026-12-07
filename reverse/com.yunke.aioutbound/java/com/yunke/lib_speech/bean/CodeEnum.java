package com.yunke.lib_speech.bean;
public final enum class CodeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_speech.bean.CodeEnum[] $VALUES;
    public static final enum com.yunke.lib_speech.bean.CodeEnum ASR_ERROR;
    public static final enum com.yunke.lib_speech.bean.CodeEnum ASR_FAIL_TO_START;
    public static final enum com.yunke.lib_speech.bean.CodeEnum ASR_MIC_ERROR;
    public static final enum com.yunke.lib_speech.bean.CodeEnum ASR_TOKEN_ERROR;
    public static final com.yunke.lib_speech.bean.CodeEnum$Companion Companion;
    public static final enum com.yunke.lib_speech.bean.CodeEnum INITIALIZATION_FAILED;

    private static final synthetic com.yunke.lib_speech.bean.CodeEnum[] $values()
    {
        return new com.yunke.lib_speech.bean.CodeEnum[] {com.yunke.lib_speech.bean.CodeEnum.INITIALIZATION_FAILED, com.yunke.lib_speech.bean.CodeEnum.ASR_TOKEN_ERROR, com.yunke.lib_speech.bean.CodeEnum.ASR_FAIL_TO_START, com.yunke.lib_speech.bean.CodeEnum.ASR_MIC_ERROR, com.yunke.lib_speech.bean.CodeEnum.ASR_ERROR});
    }

    static CodeEnum()
    {
        com.yunke.lib_speech.bean.CodeEnum.INITIALIZATION_FAILED = new com.yunke.lib_speech.bean.CodeEnum("INITIALIZATION_FAILED", 0);
        com.yunke.lib_speech.bean.CodeEnum.ASR_TOKEN_ERROR = new com.yunke.lib_speech.bean.CodeEnum("ASR_TOKEN_ERROR", 1);
        com.yunke.lib_speech.bean.CodeEnum.ASR_FAIL_TO_START = new com.yunke.lib_speech.bean.CodeEnum("ASR_FAIL_TO_START", 2);
        com.yunke.lib_speech.bean.CodeEnum.ASR_MIC_ERROR = new com.yunke.lib_speech.bean.CodeEnum("ASR_MIC_ERROR", 3);
        com.yunke.lib_speech.bean.CodeEnum.ASR_ERROR = new com.yunke.lib_speech.bean.CodeEnum("ASR_ERROR", 4);
        com.yunke.lib_speech.bean.CodeEnum$Companion v0_7 = com.yunke.lib_speech.bean.CodeEnum.$values();
        com.yunke.lib_speech.bean.CodeEnum.$VALUES = v0_7;
        com.yunke.lib_speech.bean.CodeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_7);
        com.yunke.lib_speech.bean.CodeEnum.Companion = new com.yunke.lib_speech.bean.CodeEnum$Companion(0);
        return;
    }

    private CodeEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_speech.bean.CodeEnum.$ENTRIES;
    }

    public static com.yunke.lib_speech.bean.CodeEnum valueOf(String p1)
    {
        return ((com.yunke.lib_speech.bean.CodeEnum) Enum.valueOf(com.yunke.lib_speech.bean.CodeEnum, p1));
    }

    public static com.yunke.lib_speech.bean.CodeEnum[] values()
    {
        return ((com.yunke.lib_speech.bean.CodeEnum[]) com.yunke.lib_speech.bean.CodeEnum.$VALUES.clone());
    }
}
