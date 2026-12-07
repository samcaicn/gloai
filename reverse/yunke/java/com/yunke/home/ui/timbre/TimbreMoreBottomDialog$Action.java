package com.yunke.home.ui.timbre;
public final enum class TimbreMoreBottomDialog$Action extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action[] $VALUES;
    public static final enum com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action CLONE;
    public static final enum com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action MODIFY_NAME;

    private static final synthetic com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action[] $values()
    {
        return new com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action[] {com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.MODIFY_NAME, com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.CLONE});
    }

    static TimbreMoreBottomDialog$Action()
    {
        com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.MODIFY_NAME = new com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action("MODIFY_NAME", 0);
        com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.CLONE = new com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action("CLONE", 1);
        kotlin.enums.a v0_1 = com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.$values();
        com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.$VALUES = v0_1;
        com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private TimbreMoreBottomDialog$Action(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.$ENTRIES;
    }

    public static com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action valueOf(String p1)
    {
        return ((com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action) Enum.valueOf(com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action, p1));
    }

    public static com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action[] values()
    {
        return ((com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action[]) com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.$VALUES.clone());
    }
}
