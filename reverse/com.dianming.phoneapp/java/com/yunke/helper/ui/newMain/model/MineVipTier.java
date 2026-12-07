package com.yunke.helper.ui.newMain.model;
public final enum class MineVipTier extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.MineVipTier f;
    public static final enum com.yunke.helper.ui.newMain.model.MineVipTier g;
    public static final enum com.yunke.helper.ui.newMain.model.MineVipTier h;
    private static final synthetic com.yunke.helper.ui.newMain.model.MineVipTier[] i;
    private final int a;
    private final int b;
    private final int c;
    private final java.util.List d;
    private final long e;

    static MineVipTier()
    {
        com.yunke.helper.compose.theme.AppColors v9 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.model.MineVipTier.f = new com.yunke.helper.ui.newMain.model.MineVipTier("STANDARD", 0, 2131230931, 2131231671, 2131231668, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v9.R2()), androidx.compose.ui.graphics.Color.box-impl(v9.Q2())})), v9.L2());
        com.yunke.helper.ui.newMain.model.MineVipTier.g = new com.yunke.helper.ui.newMain.model.MineVipTier("SENIOR", 1, 2131230932, 2131231672, 2131231669, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v9.P2()), androidx.compose.ui.graphics.Color.box-impl(v9.O2())})), v9.K2());
        com.yunke.helper.ui.newMain.model.MineVipTier.h = new com.yunke.helper.ui.newMain.model.MineVipTier("SMART_HOSTING", 2, 2131230933, 2131231673, 2131231670, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v9.N2()), androidx.compose.ui.graphics.Color.box-impl(v9.M2())})), v9.J2());
        com.yunke.helper.ui.newMain.model.MineVipTier.i = com.yunke.helper.ui.newMain.model.MineVipTier.a();
        return;
    }

    private MineVipTier(String p1, int p2, int p3, int p4, int p5, java.util.List p6, long p7)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        super.e = p7;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.MineVipTier[] a()
    {
        return new com.yunke.helper.ui.newMain.model.MineVipTier[] {com.yunke.helper.ui.newMain.model.MineVipTier.f, com.yunke.helper.ui.newMain.model.MineVipTier.g, com.yunke.helper.ui.newMain.model.MineVipTier.h});
    }

    public static com.yunke.helper.ui.newMain.model.MineVipTier valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.MineVipTier) Enum.valueOf(com.yunke.helper.ui.newMain.model.MineVipTier, p1));
    }

    public static com.yunke.helper.ui.newMain.model.MineVipTier[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.MineVipTier[]) com.yunke.helper.ui.newMain.model.MineVipTier.i.clone());
    }

    public final int b()
    {
        return this.a;
    }

    public final int c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.b;
    }

    public final long e()
    {
        return this.e;
    }

    public final java.util.List f()
    {
        return this.d;
    }
}
