package com.yunke.home.ui.timbre;
public final enum class ChooseSpeakerSource extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerSource[] $VALUES;
    public static final enum com.yunke.home.ui.timbre.ChooseSpeakerSource MINE;
    public static final enum com.yunke.home.ui.timbre.ChooseSpeakerSource SYSTEM;

    private static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerSource[] $values()
    {
        return new com.yunke.home.ui.timbre.ChooseSpeakerSource[] {com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE, com.yunke.home.ui.timbre.ChooseSpeakerSource.SYSTEM});
    }

    static ChooseSpeakerSource()
    {
        com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE = new com.yunke.home.ui.timbre.ChooseSpeakerSource("MINE", 0);
        com.yunke.home.ui.timbre.ChooseSpeakerSource.SYSTEM = new com.yunke.home.ui.timbre.ChooseSpeakerSource("SYSTEM", 1);
        kotlin.enums.a v0_1 = com.yunke.home.ui.timbre.ChooseSpeakerSource.$values();
        com.yunke.home.ui.timbre.ChooseSpeakerSource.$VALUES = v0_1;
        com.yunke.home.ui.timbre.ChooseSpeakerSource.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private ChooseSpeakerSource(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.timbre.ChooseSpeakerSource.$ENTRIES;
    }

    public static com.yunke.home.ui.timbre.ChooseSpeakerSource valueOf(String p1)
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerSource) Enum.valueOf(com.yunke.home.ui.timbre.ChooseSpeakerSource, p1));
    }

    public static com.yunke.home.ui.timbre.ChooseSpeakerSource[] values()
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerSource[]) com.yunke.home.ui.timbre.ChooseSpeakerSource.$VALUES.clone());
    }
}
