package com.yunke.home.ui.dialog;
public final enum class DigitalPersonConfigDialog$ScanField extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField[] $VALUES;
    public static final enum com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField UK;

    private static final synthetic com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField[] $values()
    {
        return new com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField[] {com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.UK});
    }

    static DigitalPersonConfigDialog$ScanField()
    {
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.UK = new com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField("UK", 0);
        kotlin.enums.a v0_2 = com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.$values();
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.$VALUES = v0_2;
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.$ENTRIES = kotlin.enums.b.a(v0_2);
        return;
    }

    private DigitalPersonConfigDialog$ScanField(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.$ENTRIES;
    }

    public static com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField valueOf(String p1)
    {
        return ((com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField) Enum.valueOf(com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField, p1));
    }

    public static com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField[] values()
    {
        return ((com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField[]) com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField.$VALUES.clone());
    }
}
