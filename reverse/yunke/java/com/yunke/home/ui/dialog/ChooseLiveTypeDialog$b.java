package com.yunke.home.ui.dialog;
public final class ChooseLiveTypeDialog$b extends w4.a {
    public final synthetic com.yunke.home.ui.dialog.ChooseLiveTypeDialog b;

    public ChooseLiveTypeDialog$b(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.ChooseLiveTypeDialog$b.i(p0, p1, p2);
        return;
    }

    public static final void i(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.ui.dialog.ChooseLiveTypeDialog.T(p0, p1);
        return;
    }

    public int a()
    {
        return com.yunke.home.ui.dialog.ChooseLiveTypeDialog.O(this.b).size();
    }

    public w4.c b(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        return 0;
    }

    public w4.d c(android.content.Context p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView(p5);
        android.widget.TextView v1_5 = a3.b.a(p5, 2);
        x.c.q(v0_2, ((com.android.lib.base.utils.i.b(p5) - com.android.lib.base.utils.j.b(p5, 30)) / com.yunke.home.ui.dialog.ChooseLiveTypeDialog.O(this.b).size()));
        v0_2.setPadding(0, v1_5, 0, v1_5);
        com.yunke.home.ui.dialog.k v5_2 = android.view.LayoutInflater.from(p5).inflate(com.yunke.home.R$layout.layout_live_type_tab, 0);
        android.widget.TextView v1_3 = ((android.widget.TextView) v5_2.findViewById(com.yunke.home.R$id.tv_title));
        v1_3.setText(((CharSequence) com.yunke.home.ui.dialog.ChooseLiveTypeDialog.O(this.b).get(p6)));
        v0_2.setContentView(v5_2);
        v0_2.setOnPagerTitleChangeListener(new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$b$a(v1_3, v5_2));
        v0_2.setOnClickListener(new com.yunke.home.ui.dialog.k(this.b, p6));
        return v0_2;
    }
}
