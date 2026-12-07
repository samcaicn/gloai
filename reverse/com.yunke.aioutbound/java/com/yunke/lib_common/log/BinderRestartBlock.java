package com.yunke.lib_common.log;
public final enum class BinderRestartBlock extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_common.log.BinderRestartBlock[] $VALUES;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock ASSISTANT_BUSY;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock CANNOT_RELAUNCH;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock DIAL_PENDING;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock HANGUP_POPUP;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock IN_CALL;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock JUST_CHANGED;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock LINE_BUSY;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock NONE;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock REMOTE_TAKEOVER;
    public static final enum com.yunke.lib_common.log.BinderRestartBlock REPORTING;

    private static final synthetic com.yunke.lib_common.log.BinderRestartBlock[] $values()
    {
        com.yunke.lib_common.log.BinderRestartBlock v2 = com.yunke.lib_common.log.BinderRestartBlock.REMOTE_TAKEOVER;
        com.yunke.lib_common.log.BinderRestartBlock v4 = com.yunke.lib_common.log.BinderRestartBlock.HANGUP_POPUP;
        com.yunke.lib_common.log.BinderRestartBlock v6 = com.yunke.lib_common.log.BinderRestartBlock.ASSISTANT_BUSY;
        com.yunke.lib_common.log.BinderRestartBlock v8 = com.yunke.lib_common.log.BinderRestartBlock.LINE_BUSY;
        return new com.yunke.lib_common.log.BinderRestartBlock[] {com.yunke.lib_common.log.BinderRestartBlock.NONE, com.yunke.lib_common.log.BinderRestartBlock.CANNOT_RELAUNCH});
    }

    static BinderRestartBlock()
    {
        com.yunke.lib_common.log.BinderRestartBlock.NONE = new com.yunke.lib_common.log.BinderRestartBlock("NONE", 0);
        com.yunke.lib_common.log.BinderRestartBlock.IN_CALL = new com.yunke.lib_common.log.BinderRestartBlock("IN_CALL", 1);
        com.yunke.lib_common.log.BinderRestartBlock.REMOTE_TAKEOVER = new com.yunke.lib_common.log.BinderRestartBlock("REMOTE_TAKEOVER", 2);
        com.yunke.lib_common.log.BinderRestartBlock.JUST_CHANGED = new com.yunke.lib_common.log.BinderRestartBlock("JUST_CHANGED", 3);
        com.yunke.lib_common.log.BinderRestartBlock.HANGUP_POPUP = new com.yunke.lib_common.log.BinderRestartBlock("HANGUP_POPUP", 4);
        com.yunke.lib_common.log.BinderRestartBlock.REPORTING = new com.yunke.lib_common.log.BinderRestartBlock("REPORTING", 5);
        com.yunke.lib_common.log.BinderRestartBlock.ASSISTANT_BUSY = new com.yunke.lib_common.log.BinderRestartBlock("ASSISTANT_BUSY", 6);
        com.yunke.lib_common.log.BinderRestartBlock.DIAL_PENDING = new com.yunke.lib_common.log.BinderRestartBlock("DIAL_PENDING", 7);
        com.yunke.lib_common.log.BinderRestartBlock.LINE_BUSY = new com.yunke.lib_common.log.BinderRestartBlock("LINE_BUSY", 8);
        com.yunke.lib_common.log.BinderRestartBlock.CANNOT_RELAUNCH = new com.yunke.lib_common.log.BinderRestartBlock("CANNOT_RELAUNCH", 9);
        kotlin.enums.EnumEntries v0_19 = com.yunke.lib_common.log.BinderRestartBlock.$values();
        com.yunke.lib_common.log.BinderRestartBlock.$VALUES = v0_19;
        com.yunke.lib_common.log.BinderRestartBlock.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_19);
        return;
    }

    private BinderRestartBlock(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_common.log.BinderRestartBlock.$ENTRIES;
    }

    public static com.yunke.lib_common.log.BinderRestartBlock valueOf(String p1)
    {
        return ((com.yunke.lib_common.log.BinderRestartBlock) Enum.valueOf(com.yunke.lib_common.log.BinderRestartBlock, p1));
    }

    public static com.yunke.lib_common.log.BinderRestartBlock[] values()
    {
        return ((com.yunke.lib_common.log.BinderRestartBlock[]) com.yunke.lib_common.log.BinderRestartBlock.$VALUES.clone());
    }
}
