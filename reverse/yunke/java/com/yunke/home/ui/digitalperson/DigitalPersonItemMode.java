package com.yunke.home.ui.digitalperson;
public final enum class DigitalPersonItemMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.digitalperson.DigitalPersonItemMode[] $VALUES;
    public static final enum com.yunke.home.ui.digitalperson.DigitalPersonItemMode CHOOSE;
    public static final enum com.yunke.home.ui.digitalperson.DigitalPersonItemMode MANAGE;

    private static final synthetic com.yunke.home.ui.digitalperson.DigitalPersonItemMode[] $values()
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonItemMode[] {com.yunke.home.ui.digitalperson.DigitalPersonItemMode.MANAGE, com.yunke.home.ui.digitalperson.DigitalPersonItemMode.CHOOSE});
    }

    static DigitalPersonItemMode()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonItemMode.MANAGE = new com.yunke.home.ui.digitalperson.DigitalPersonItemMode("MANAGE", 0);
        com.yunke.home.ui.digitalperson.DigitalPersonItemMode.CHOOSE = new com.yunke.home.ui.digitalperson.DigitalPersonItemMode("CHOOSE", 1);
        kotlin.enums.a v0_1 = com.yunke.home.ui.digitalperson.DigitalPersonItemMode.$values();
        com.yunke.home.ui.digitalperson.DigitalPersonItemMode.$VALUES = v0_1;
        com.yunke.home.ui.digitalperson.DigitalPersonItemMode.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private DigitalPersonItemMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.digitalperson.DigitalPersonItemMode.$ENTRIES;
    }

    public static com.yunke.home.ui.digitalperson.DigitalPersonItemMode valueOf(String p1)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonItemMode) Enum.valueOf(com.yunke.home.ui.digitalperson.DigitalPersonItemMode, p1));
    }

    public static com.yunke.home.ui.digitalperson.DigitalPersonItemMode[] values()
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonItemMode[]) com.yunke.home.ui.digitalperson.DigitalPersonItemMode.$VALUES.clone());
    }
}
