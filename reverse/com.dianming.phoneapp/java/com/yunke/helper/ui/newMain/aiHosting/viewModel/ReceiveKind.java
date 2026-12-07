package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final enum class ReceiveKind extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind a;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind b;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind d;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind e;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind[] f;

    static ReceiveKind()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.a = new com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind("TEXT", 0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.b = new com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind("IMAGE", 1);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.c = new com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind("VOICE_TEXT", 2);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.d = new com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind("VIDEO", 3);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.e = new com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind("FILE", 4);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.f = com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.a();
        return;
    }

    private ReceiveKind(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind[] {com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.a, com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.b, com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.c, com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.d, com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.e});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind[]) com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind.f.clone());
    }
}
