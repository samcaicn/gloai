package com.yunke.helper.assistreply.session;
public final enum class AssistSessionState extends java.lang.Enum {
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState a;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState b;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState c;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState d;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState e;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState f;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState g;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState h;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState i;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState j;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState k;
    public static final enum com.yunke.helper.assistreply.session.AssistSessionState l;
    private static final synthetic com.yunke.helper.assistreply.session.AssistSessionState[] m;

    static AssistSessionState()
    {
        com.yunke.helper.assistreply.session.AssistSessionState.a = new com.yunke.helper.assistreply.session.AssistSessionState("IDLE", 0);
        com.yunke.helper.assistreply.session.AssistSessionState.b = new com.yunke.helper.assistreply.session.AssistSessionState("AUTHORIZATION", 1);
        com.yunke.helper.assistreply.session.AssistSessionState.c = new com.yunke.helper.assistreply.session.AssistSessionState("CHECKING", 2);
        com.yunke.helper.assistreply.session.AssistSessionState.d = new com.yunke.helper.assistreply.session.AssistSessionState("WAIT_FOR_BOTTOM", 3);
        com.yunke.helper.assistreply.session.AssistSessionState.e = new com.yunke.helper.assistreply.session.AssistSessionState("WAITING", 4);
        com.yunke.helper.assistreply.session.AssistSessionState.f = new com.yunke.helper.assistreply.session.AssistSessionState("READY", 5);
        com.yunke.helper.assistreply.session.AssistSessionState.g = new com.yunke.helper.assistreply.session.AssistSessionState("AGGREGATING", 6);
        com.yunke.helper.assistreply.session.AssistSessionState.h = new com.yunke.helper.assistreply.session.AssistSessionState("GENERATING", 7);
        com.yunke.helper.assistreply.session.AssistSessionState.i = new com.yunke.helper.assistreply.session.AssistSessionState("SUSPENDED", 8);
        com.yunke.helper.assistreply.session.AssistSessionState.j = new com.yunke.helper.assistreply.session.AssistSessionState("CROSS_SESSION", 9);
        com.yunke.helper.assistreply.session.AssistSessionState.k = new com.yunke.helper.assistreply.session.AssistSessionState("AUTO_PAUSED", 10);
        com.yunke.helper.assistreply.session.AssistSessionState.l = new com.yunke.helper.assistreply.session.AssistSessionState("ENDED", 11);
        com.yunke.helper.assistreply.session.AssistSessionState.m = com.yunke.helper.assistreply.session.AssistSessionState.a();
        return;
    }

    private AssistSessionState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.assistreply.session.AssistSessionState[] a()
    {
        com.yunke.helper.assistreply.session.AssistSessionState v2 = com.yunke.helper.assistreply.session.AssistSessionState.c;
        com.yunke.helper.assistreply.session.AssistSessionState v4 = com.yunke.helper.assistreply.session.AssistSessionState.e;
        com.yunke.helper.assistreply.session.AssistSessionState v6 = com.yunke.helper.assistreply.session.AssistSessionState.g;
        com.yunke.helper.assistreply.session.AssistSessionState v8 = com.yunke.helper.assistreply.session.AssistSessionState.i;
        com.yunke.helper.assistreply.session.AssistSessionState v10 = com.yunke.helper.assistreply.session.AssistSessionState.k;
        return new com.yunke.helper.assistreply.session.AssistSessionState[] {com.yunke.helper.assistreply.session.AssistSessionState.a, com.yunke.helper.assistreply.session.AssistSessionState.l});
    }

    public static com.yunke.helper.assistreply.session.AssistSessionState valueOf(String p1)
    {
        return ((com.yunke.helper.assistreply.session.AssistSessionState) Enum.valueOf(com.yunke.helper.assistreply.session.AssistSessionState, p1));
    }

    public static com.yunke.helper.assistreply.session.AssistSessionState[] values()
    {
        return ((com.yunke.helper.assistreply.session.AssistSessionState[]) com.yunke.helper.assistreply.session.AssistSessionState.m.clone());
    }
}
