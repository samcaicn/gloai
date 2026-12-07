package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseRemoteAudioTabForStudioFragment$a extends w4.a {
    public final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment b;

    public ChooseRemoteAudioTabForStudioFragment$a(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$a.i(p0, p1, p2);
        return;
    }

    public static final void i(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) p0.getVb()).vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment.A(this.b).size();
    }

    public w4.c b(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p4);
        v0_2.setMode(2);
        Integer v4_10 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "requireContext(...)");
        v0_2.setLineWidth(com.android.lib.base.utils.j.a(v4_10, 1095761920));
        Integer v4_3 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireContext(...)");
        v0_2.setLineHeight(com.android.lib.base.utils.j.a(v4_3, 1077936128));
        Integer[] v3_2 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
        v0_2.setRoundRadius(com.android.lib.base.utils.j.a(v3_2, 1077936128));
        v0_2.setColors(new Integer[] {Integer.valueOf(android.graphics.Color.parseColor("#07ADFF")), Integer.valueOf(android.graphics.Color.parseColor("#0375FF"))}));
        return v0_2;
    }

    public w4.d c(android.content.Context p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView(this.b.requireContext());
        v0_2.setPadding(a3.b.a(p5, 15), 0, a3.b.a(p5, 15), 0);
        com.yunke.home.ui.liveStream.audio.studio.f v5_4 = android.view.LayoutInflater.from(this.b.requireContext()).inflate(com.yunke.home.R$layout.main_table_layout, 0);
        android.widget.TextView v1_4 = ((android.widget.TextView) v5_4.findViewById(com.yunke.home.R$id.tv_title));
        android.widget.ImageView v2_3 = ((android.widget.ImageView) v5_4.findViewById(com.yunke.home.R$id.iv_bg));
        v1_4.setText(((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment.A(this.b).get(p6)).getName());
        v0_2.setContentView(v5_4);
        v0_2.setOnPagerTitleChangeListener(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$a$a(v1_4, v2_3));
        v0_2.setOnClickListener(new com.yunke.home.ui.liveStream.audio.studio.f(this.b, p6));
        return v0_2;
    }
}
