package com.yunke.home.model.response;
public final enum class MergeWaitPhase extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.response.MergeWaitPhase[] $VALUES;
    public static final enum com.yunke.home.model.response.MergeWaitPhase ALREADY_PUSHING;
    public static final enum com.yunke.home.model.response.MergeWaitPhase COMPOSING;
    public static final enum com.yunke.home.model.response.MergeWaitPhase FAILED;
    public static final enum com.yunke.home.model.response.MergeWaitPhase READY_TO_PUSH;

    private static final synthetic com.yunke.home.model.response.MergeWaitPhase[] $values()
    {
        return new com.yunke.home.model.response.MergeWaitPhase[] {com.yunke.home.model.response.MergeWaitPhase.COMPOSING, com.yunke.home.model.response.MergeWaitPhase.READY_TO_PUSH, com.yunke.home.model.response.MergeWaitPhase.ALREADY_PUSHING, com.yunke.home.model.response.MergeWaitPhase.FAILED});
    }

    static MergeWaitPhase()
    {
        com.yunke.home.model.response.MergeWaitPhase.COMPOSING = new com.yunke.home.model.response.MergeWaitPhase("COMPOSING", 0);
        com.yunke.home.model.response.MergeWaitPhase.READY_TO_PUSH = new com.yunke.home.model.response.MergeWaitPhase("READY_TO_PUSH", 1);
        com.yunke.home.model.response.MergeWaitPhase.ALREADY_PUSHING = new com.yunke.home.model.response.MergeWaitPhase("ALREADY_PUSHING", 2);
        com.yunke.home.model.response.MergeWaitPhase.FAILED = new com.yunke.home.model.response.MergeWaitPhase("FAILED", 3);
        kotlin.enums.a v0_5 = com.yunke.home.model.response.MergeWaitPhase.$values();
        com.yunke.home.model.response.MergeWaitPhase.$VALUES = v0_5;
        com.yunke.home.model.response.MergeWaitPhase.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private MergeWaitPhase(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.response.MergeWaitPhase.$ENTRIES;
    }

    public static com.yunke.home.model.response.MergeWaitPhase valueOf(String p1)
    {
        return ((com.yunke.home.model.response.MergeWaitPhase) Enum.valueOf(com.yunke.home.model.response.MergeWaitPhase, p1));
    }

    public static com.yunke.home.model.response.MergeWaitPhase[] values()
    {
        return ((com.yunke.home.model.response.MergeWaitPhase[]) com.yunke.home.model.response.MergeWaitPhase.$VALUES.clone());
    }
}
