package com.yunke.helper.ui.newMain.screen;
public final enum class NewMainTab extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.screen.NewMainTab d;
    public static final enum com.yunke.helper.ui.newMain.screen.NewMainTab e;
    public static final enum com.yunke.helper.ui.newMain.screen.NewMainTab f;
    public static final enum com.yunke.helper.ui.newMain.screen.NewMainTab g;
    public static final enum com.yunke.helper.ui.newMain.screen.NewMainTab h;
    private static final synthetic com.yunke.helper.ui.newMain.screen.NewMainTab[] i;
    private final String a;
    private final int b;
    private final int c;

    static NewMainTab()
    {
        com.yunke.helper.ui.newMain.screen.NewMainTab.d = new com.yunke.helper.ui.newMain.screen.NewMainTab("HOME", 0, "首页", 2131231814, 2131231815);
        com.yunke.helper.ui.newMain.screen.NewMainTab.e = new com.yunke.helper.ui.newMain.screen.NewMainTab("TASK", 1, "任务", 2131231820, 2131231821);
        com.yunke.helper.ui.newMain.screen.NewMainTab.f = new com.yunke.helper.ui.newMain.screen.NewMainTab("HOSTING", 2, "托管", 2131231820, 2131231821);
        com.yunke.helper.ui.newMain.screen.NewMainTab.g = new com.yunke.helper.ui.newMain.screen.NewMainTab("TOOL", 3, "工具", 2131231822, 2131231823);
        com.yunke.helper.ui.newMain.screen.NewMainTab.h = new com.yunke.helper.ui.newMain.screen.NewMainTab("MINE", 4, "我的", 2131231818, 2131231819);
        com.yunke.helper.ui.newMain.screen.NewMainTab.i = com.yunke.helper.ui.newMain.screen.NewMainTab.a();
        return;
    }

    private NewMainTab(String p1, int p2, String p3, int p4, int p5)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.screen.NewMainTab[] a()
    {
        return new com.yunke.helper.ui.newMain.screen.NewMainTab[] {com.yunke.helper.ui.newMain.screen.NewMainTab.d, com.yunke.helper.ui.newMain.screen.NewMainTab.e, com.yunke.helper.ui.newMain.screen.NewMainTab.f, com.yunke.helper.ui.newMain.screen.NewMainTab.g, com.yunke.helper.ui.newMain.screen.NewMainTab.h});
    }

    public static com.yunke.helper.ui.newMain.screen.NewMainTab valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.screen.NewMainTab) Enum.valueOf(com.yunke.helper.ui.newMain.screen.NewMainTab, p1));
    }

    public static com.yunke.helper.ui.newMain.screen.NewMainTab[] values()
    {
        return ((com.yunke.helper.ui.newMain.screen.NewMainTab[]) com.yunke.helper.ui.newMain.screen.NewMainTab.i.clone());
    }

    public final androidx.fragment.app.Fragment b()
    {
        kotlin.NoWhenBranchMatchedException v0_10 = com.yunke.helper.ui.newMain.screen.NewMainTab$WhenMappings.a[this.ordinal()];
        if (v0_10 == 1) {
            return new com.yunke.helper.ui.newMain.frag.NewHomeFragment();
        } else {
            if (v0_10 == 2) {
                return new com.yunke.helper.ui.newMain.frag.NewTaskFragment();
            } else {
                if (v0_10 == 3) {
                    return new com.yunke.helper.ui.newMain.frag.NewHostingFragment();
                } else {
                    if (v0_10 == 4) {
                        return new com.yunke.helper.ui.newMain.frag.NewToolFragment();
                    } else {
                        if (v0_10 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            return new com.yunke.helper.ui.newMain.frag.NewMineFragment();
                        }
                    }
                }
            }
        }
    }

    public final int c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.b;
    }

    public final String e()
    {
        return this.a;
    }
}
