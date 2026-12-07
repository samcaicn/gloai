package com.yunke.home.view;
public final enum class MaterialState extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.view.MaterialState[] $VALUES;
    public static final enum com.yunke.home.view.MaterialState DOWNLOAD;
    public static final enum com.yunke.home.view.MaterialState DOWNLOADING;
    public static final enum com.yunke.home.view.MaterialState INIT;
    public static final enum com.yunke.home.view.MaterialState TRANSLATED;
    public static final enum com.yunke.home.view.MaterialState TRANSLATING;

    private static final synthetic com.yunke.home.view.MaterialState[] $values()
    {
        return new com.yunke.home.view.MaterialState[] {com.yunke.home.view.MaterialState.INIT, com.yunke.home.view.MaterialState.TRANSLATING, com.yunke.home.view.MaterialState.TRANSLATED, com.yunke.home.view.MaterialState.DOWNLOADING, com.yunke.home.view.MaterialState.DOWNLOAD});
    }

    static MaterialState()
    {
        com.yunke.home.view.MaterialState.INIT = new com.yunke.home.view.MaterialState("INIT", 0);
        com.yunke.home.view.MaterialState.TRANSLATING = new com.yunke.home.view.MaterialState("TRANSLATING", 1);
        com.yunke.home.view.MaterialState.TRANSLATED = new com.yunke.home.view.MaterialState("TRANSLATED", 2);
        com.yunke.home.view.MaterialState.DOWNLOADING = new com.yunke.home.view.MaterialState("DOWNLOADING", 3);
        com.yunke.home.view.MaterialState.DOWNLOAD = new com.yunke.home.view.MaterialState("DOWNLOAD", 4);
        kotlin.enums.a v0_7 = com.yunke.home.view.MaterialState.$values();
        com.yunke.home.view.MaterialState.$VALUES = v0_7;
        com.yunke.home.view.MaterialState.$ENTRIES = kotlin.enums.b.a(v0_7);
        return;
    }

    private MaterialState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.view.MaterialState.$ENTRIES;
    }

    public static com.yunke.home.view.MaterialState valueOf(String p1)
    {
        return ((com.yunke.home.view.MaterialState) Enum.valueOf(com.yunke.home.view.MaterialState, p1));
    }

    public static com.yunke.home.view.MaterialState[] values()
    {
        return ((com.yunke.home.view.MaterialState[]) com.yunke.home.view.MaterialState.$VALUES.clone());
    }
}
