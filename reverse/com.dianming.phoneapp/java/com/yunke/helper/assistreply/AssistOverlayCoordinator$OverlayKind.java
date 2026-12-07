package com.yunke.helper.assistreply;
public final enum class AssistOverlayCoordinator$OverlayKind extends java.lang.Enum {
    public static final enum com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind a;
    public static final enum com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind b;
    public static final enum com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind c;
    public static final enum com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind d;
    private static final synthetic com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind[] e;

    static AssistOverlayCoordinator$OverlayKind()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.a = new com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind("NONE", 0);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.b = new com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind("ASSIST_REPLY", 1);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.c = new com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind("MATERIAL_LIB", 2);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.d = new com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind("MATCH_RESULT", 3);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.e = com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.a();
        return;
    }

    private AssistOverlayCoordinator$OverlayKind(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind[] a()
    {
        return new com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind[] {com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.a, com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.b, com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.c, com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.d});
    }

    public static com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind valueOf(String p1)
    {
        return ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind) Enum.valueOf(com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind, p1));
    }

    public static com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind[] values()
    {
        return ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind[]) com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.e.clone());
    }
}
