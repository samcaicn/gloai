package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final enum class GroupModeKind extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind a;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind b;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind d;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind[] e;

    static GroupModeKind()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.a = new com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind("ALL", 0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.b = new com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind("AT", 1);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.c = new com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind("QUOTE_REPLY", 2);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.d = new com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind("QUOTE_AT_REPLY", 3);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.e = com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.a();
        return;
    }

    private GroupModeKind(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind[] {com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.a, com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.b, com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.c, com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.d});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind[]) com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.e.clone());
    }
}
