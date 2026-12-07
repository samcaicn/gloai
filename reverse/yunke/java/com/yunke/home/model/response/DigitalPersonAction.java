package com.yunke.home.model.response;
public final enum class DigitalPersonAction extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.response.DigitalPersonAction[] $VALUES;
    public static final enum com.yunke.home.model.response.DigitalPersonAction CANCEL_MERGE;
    public static final enum com.yunke.home.model.response.DigitalPersonAction START_MERGE;
    public static final enum com.yunke.home.model.response.DigitalPersonAction START_PUSH;
    public static final enum com.yunke.home.model.response.DigitalPersonAction STOP_LIVE;

    private static final synthetic com.yunke.home.model.response.DigitalPersonAction[] $values()
    {
        return new com.yunke.home.model.response.DigitalPersonAction[] {com.yunke.home.model.response.DigitalPersonAction.START_MERGE, com.yunke.home.model.response.DigitalPersonAction.START_PUSH, com.yunke.home.model.response.DigitalPersonAction.STOP_LIVE, com.yunke.home.model.response.DigitalPersonAction.CANCEL_MERGE});
    }

    static DigitalPersonAction()
    {
        com.yunke.home.model.response.DigitalPersonAction.START_MERGE = new com.yunke.home.model.response.DigitalPersonAction("START_MERGE", 0);
        com.yunke.home.model.response.DigitalPersonAction.START_PUSH = new com.yunke.home.model.response.DigitalPersonAction("START_PUSH", 1);
        com.yunke.home.model.response.DigitalPersonAction.STOP_LIVE = new com.yunke.home.model.response.DigitalPersonAction("STOP_LIVE", 2);
        com.yunke.home.model.response.DigitalPersonAction.CANCEL_MERGE = new com.yunke.home.model.response.DigitalPersonAction("CANCEL_MERGE", 3);
        kotlin.enums.a v0_5 = com.yunke.home.model.response.DigitalPersonAction.$values();
        com.yunke.home.model.response.DigitalPersonAction.$VALUES = v0_5;
        com.yunke.home.model.response.DigitalPersonAction.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private DigitalPersonAction(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.response.DigitalPersonAction.$ENTRIES;
    }

    public static com.yunke.home.model.response.DigitalPersonAction valueOf(String p1)
    {
        return ((com.yunke.home.model.response.DigitalPersonAction) Enum.valueOf(com.yunke.home.model.response.DigitalPersonAction, p1));
    }

    public static com.yunke.home.model.response.DigitalPersonAction[] values()
    {
        return ((com.yunke.home.model.response.DigitalPersonAction[]) com.yunke.home.model.response.DigitalPersonAction.$VALUES.clone());
    }
}
