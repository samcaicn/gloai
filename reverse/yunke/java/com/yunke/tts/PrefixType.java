package com.yunke.tts;
public final enum class PrefixType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.PrefixType[] $VALUES;
    public static final enum com.yunke.tts.PrefixType ANSWER_QUESTION;
    public static final enum com.yunke.tts.PrefixType CUSTOM;
    public static final enum com.yunke.tts.PrefixType GOOD_QUESTION;
    public static final enum com.yunke.tts.PrefixType GREETING;
    public static final enum com.yunke.tts.PrefixType RECEIVED;
    public static final enum com.yunke.tts.PrefixType THANK_USER;
    public static final enum com.yunke.tts.PrefixType WAIT_A_MOMENT;

    private static final synthetic com.yunke.tts.PrefixType[] $values()
    {
        com.yunke.tts.PrefixType v2 = com.yunke.tts.PrefixType.ANSWER_QUESTION;
        com.yunke.tts.PrefixType v4 = com.yunke.tts.PrefixType.GREETING;
        return new com.yunke.tts.PrefixType[] {com.yunke.tts.PrefixType.CUSTOM, com.yunke.tts.PrefixType.GOOD_QUESTION});
    }

    static PrefixType()
    {
        com.yunke.tts.PrefixType.CUSTOM = new com.yunke.tts.PrefixType("CUSTOM", 0);
        com.yunke.tts.PrefixType.THANK_USER = new com.yunke.tts.PrefixType("THANK_USER", 1);
        com.yunke.tts.PrefixType.ANSWER_QUESTION = new com.yunke.tts.PrefixType("ANSWER_QUESTION", 2);
        com.yunke.tts.PrefixType.WAIT_A_MOMENT = new com.yunke.tts.PrefixType("WAIT_A_MOMENT", 3);
        com.yunke.tts.PrefixType.GREETING = new com.yunke.tts.PrefixType("GREETING", 4);
        com.yunke.tts.PrefixType.RECEIVED = new com.yunke.tts.PrefixType("RECEIVED", 5);
        com.yunke.tts.PrefixType.GOOD_QUESTION = new com.yunke.tts.PrefixType("GOOD_QUESTION", 6);
        kotlin.enums.a v0_12 = com.yunke.tts.PrefixType.$values();
        com.yunke.tts.PrefixType.$VALUES = v0_12;
        com.yunke.tts.PrefixType.$ENTRIES = kotlin.enums.b.a(v0_12);
        return;
    }

    private PrefixType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.PrefixType.$ENTRIES;
    }

    public static com.yunke.tts.PrefixType valueOf(String p1)
    {
        return ((com.yunke.tts.PrefixType) Enum.valueOf(com.yunke.tts.PrefixType, p1));
    }

    public static com.yunke.tts.PrefixType[] values()
    {
        return ((com.yunke.tts.PrefixType[]) com.yunke.tts.PrefixType.$VALUES.clone());
    }
}
