package com.yunke.home.ui.main.quick;
final class MainQuickBroadcastingFragment$subscribeData$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment this$0;

    public MainQuickBroadcastingFragment$subscribeData$3(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Integer) p1));
        return kotlin.l.a;
    }

    public final void invoke(Integer p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
        if (p7.intValue() <= 0) {
            ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvTitleTextHint.setText(this.this$0.getString(com.yunke.home.R$string.bottom_quick_broadcasting_hint));
            android.widget.ImageView v6_4 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).ivPreArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "ivPreArrow");
            x.c.e(v6_4);
            return;
        } else {
            String v0_6 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvTitleTextHint;
            int v2_2 = new com.android.lib.base.utils.SpanUtils();
            int v3_1 = new StringBuilder();
            v3_1.append(p7);
            v3_1.append(" ");
            v0_6.setText(v2_2.a(v3_1.toString()).h(androidx.core.content.res.ResourcesCompat.getColor(this.this$0.getResources(), com.yunke.home.R$color.color_red_7586, 0)).e().g(14, 1).a("个新的直播任务待开始").h(androidx.core.content.res.ResourcesCompat.getColor(this.this$0.getResources(), com.yunke.base.R$color.text_black3, 0)).g(17, 1).d());
            android.widget.ImageView v6_8 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).ivPreArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_8, "ivPreArrow");
            x.c.r(v6_8);
            return;
        }
    }
}
