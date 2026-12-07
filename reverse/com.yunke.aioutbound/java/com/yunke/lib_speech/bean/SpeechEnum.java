package com.yunke.lib_speech.bean;
public final enum class SpeechEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_speech.bean.SpeechEnum[] $VALUES;
    public static final enum com.yunke.lib_speech.bean.SpeechEnum START;
    public static final enum com.yunke.lib_speech.bean.SpeechEnum STOP;

    private static final synthetic com.yunke.lib_speech.bean.SpeechEnum[] $values()
    {
        return new com.yunke.lib_speech.bean.SpeechEnum[] {com.yunke.lib_speech.bean.SpeechEnum.START, com.yunke.lib_speech.bean.SpeechEnum.STOP});
    }

    static SpeechEnum()
    {
        com.yunke.lib_speech.bean.SpeechEnum.START = new com.yunke.lib_speech.bean.SpeechEnum("START", 0);
        com.yunke.lib_speech.bean.SpeechEnum.STOP = new com.yunke.lib_speech.bean.SpeechEnum("STOP", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.lib_speech.bean.SpeechEnum.$values();
        com.yunke.lib_speech.bean.SpeechEnum.$VALUES = v0_1;
        com.yunke.lib_speech.bean.SpeechEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private SpeechEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_speech.bean.SpeechEnum.$ENTRIES;
    }

    public static com.yunke.lib_speech.bean.SpeechEnum valueOf(String p1)
    {
        return ((com.yunke.lib_speech.bean.SpeechEnum) Enum.valueOf(com.yunke.lib_speech.bean.SpeechEnum, p1));
    }

    public static com.yunke.lib_speech.bean.SpeechEnum[] values()
    {
        return ((com.yunke.lib_speech.bean.SpeechEnum[]) com.yunke.lib_speech.bean.SpeechEnum.$VALUES.clone());
    }
}
