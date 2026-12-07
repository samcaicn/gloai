package com.yunke.auxiliary.bean;
public final enum class SpeechEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.bean.SpeechEnum[] $VALUES;
    public static final enum com.yunke.auxiliary.bean.SpeechEnum START;
    public static final enum com.yunke.auxiliary.bean.SpeechEnum STOP;

    private static final synthetic com.yunke.auxiliary.bean.SpeechEnum[] $values()
    {
        return new com.yunke.auxiliary.bean.SpeechEnum[] {com.yunke.auxiliary.bean.SpeechEnum.START, com.yunke.auxiliary.bean.SpeechEnum.STOP});
    }

    static SpeechEnum()
    {
        com.yunke.auxiliary.bean.SpeechEnum.START = new com.yunke.auxiliary.bean.SpeechEnum("START", 0);
        com.yunke.auxiliary.bean.SpeechEnum.STOP = new com.yunke.auxiliary.bean.SpeechEnum("STOP", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.auxiliary.bean.SpeechEnum.$values();
        com.yunke.auxiliary.bean.SpeechEnum.$VALUES = v0_1;
        com.yunke.auxiliary.bean.SpeechEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_1));
        return;
    }

    private SpeechEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.auxiliary.bean.SpeechEnum.$ENTRIES;
    }

    public static com.yunke.auxiliary.bean.SpeechEnum valueOf(String p1)
    {
        return ((com.yunke.auxiliary.bean.SpeechEnum) Enum.valueOf(com.yunke.auxiliary.bean.SpeechEnum, p1));
    }

    public static com.yunke.auxiliary.bean.SpeechEnum[] values()
    {
        return ((com.yunke.auxiliary.bean.SpeechEnum[]) com.yunke.auxiliary.bean.SpeechEnum.$VALUES.clone());
    }
}
