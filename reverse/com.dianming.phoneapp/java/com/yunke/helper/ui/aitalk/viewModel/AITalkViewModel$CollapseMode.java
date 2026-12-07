package com.yunke.helper.ui.aitalk.viewModel;
public final enum class AITalkViewModel$CollapseMode extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode a;
    public static final enum com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode b;
    public static final enum com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode c;
    private static final synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode[] d;

    static AITalkViewModel$CollapseMode()
    {
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.a = new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode("HEADER_ONLY", 0);
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.b = new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode("BALL", 1);
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.c = new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode("HIDE", 2);
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.d = com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.a();
        return;
    }

    private AITalkViewModel$CollapseMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode[] a()
    {
        return new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode[] {com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.a, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.b, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.c});
    }

    public static com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode valueOf(String p1)
    {
        return ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode) Enum.valueOf(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode, p1));
    }

    public static com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode[] values()
    {
        return ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode[]) com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.d.clone());
    }
}
