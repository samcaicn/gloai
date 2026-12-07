package com.yunke.home.model.vo;
public final enum class SelectionState extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.vo.SelectionState[] $VALUES;
    public static final enum com.yunke.home.model.vo.SelectionState PARTIAL;
    public static final enum com.yunke.home.model.vo.SelectionState SELECTED;
    public static final enum com.yunke.home.model.vo.SelectionState UNSELECTED;

    private static final synthetic com.yunke.home.model.vo.SelectionState[] $values()
    {
        return new com.yunke.home.model.vo.SelectionState[] {com.yunke.home.model.vo.SelectionState.UNSELECTED, com.yunke.home.model.vo.SelectionState.SELECTED, com.yunke.home.model.vo.SelectionState.PARTIAL});
    }

    static SelectionState()
    {
        com.yunke.home.model.vo.SelectionState.UNSELECTED = new com.yunke.home.model.vo.SelectionState("UNSELECTED", 0);
        com.yunke.home.model.vo.SelectionState.SELECTED = new com.yunke.home.model.vo.SelectionState("SELECTED", 1);
        com.yunke.home.model.vo.SelectionState.PARTIAL = new com.yunke.home.model.vo.SelectionState("PARTIAL", 2);
        kotlin.enums.a v0_3 = com.yunke.home.model.vo.SelectionState.$values();
        com.yunke.home.model.vo.SelectionState.$VALUES = v0_3;
        com.yunke.home.model.vo.SelectionState.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private SelectionState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.vo.SelectionState.$ENTRIES;
    }

    public static com.yunke.home.model.vo.SelectionState valueOf(String p1)
    {
        return ((com.yunke.home.model.vo.SelectionState) Enum.valueOf(com.yunke.home.model.vo.SelectionState, p1));
    }

    public static com.yunke.home.model.vo.SelectionState[] values()
    {
        return ((com.yunke.home.model.vo.SelectionState[]) com.yunke.home.model.vo.SelectionState.$VALUES.clone());
    }
}
