package com.yunke.module_auxiliary.bean;
public final enum class SpeechEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.bean.SpeechEnum[] $VALUES;
    public static final enum com.yunke.module_auxiliary.bean.SpeechEnum START;
    public static final enum com.yunke.module_auxiliary.bean.SpeechEnum STOP;

    private static final synthetic com.yunke.module_auxiliary.bean.SpeechEnum[] $values()
    {
        com.yunke.module_auxiliary.bean.SpeechEnum[] v0_1 = new com.yunke.module_auxiliary.bean.SpeechEnum[2];
        v0_1[0] = com.yunke.module_auxiliary.bean.SpeechEnum.START;
        v0_1[1] = com.yunke.module_auxiliary.bean.SpeechEnum.STOP;
        return v0_1;
    }

    public static SpeechEnum()
    {
        com.yunke.module_auxiliary.bean.SpeechEnum.START = new com.yunke.module_auxiliary.bean.SpeechEnum("START", 0);
        com.yunke.module_auxiliary.bean.SpeechEnum.STOP = new com.yunke.module_auxiliary.bean.SpeechEnum("STOP", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_auxiliary.bean.SpeechEnum.$values();
        com.yunke.module_auxiliary.bean.SpeechEnum.$VALUES = v0_1;
        com.yunke.module_auxiliary.bean.SpeechEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private SpeechEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.bean.SpeechEnum.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.bean.SpeechEnum valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.bean.SpeechEnum) Enum.valueOf(com.yunke.module_auxiliary.bean.SpeechEnum, p1));
    }

    public static com.yunke.module_auxiliary.bean.SpeechEnum[] values()
    {
        return ((com.yunke.module_auxiliary.bean.SpeechEnum[]) com.yunke.module_auxiliary.bean.SpeechEnum.$VALUES.clone());
    }
}
