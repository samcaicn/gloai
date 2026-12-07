package com.yunke.home.ui.main.quick;
final class MainQuickBroadcastingFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment this$0;

    public MainQuickBroadcastingFragment$subscribeData$1(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.a)) {
            if ((p3 instanceof p.c)) {
                com.android.lib.base.widget.CircleImageView v2_8 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).layoutLivingTask;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "layoutLivingTask");
                x.c.e(v2_8);
            }
            return;
        } else {
            int v0_4 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).layoutLivingTask;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "layoutLivingTask");
            x.c.r(v0_4);
            com.bumptech.glide.RequestBuilder v3_3 = ((com.yunke.home.model.vo.LivingVO) ((p.a) p3).c());
            ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvLiveTime.setText(v3_3.getLiveTime());
            int v0_12 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvLiveTitle;
            String v1_4 = v3_3.getLiveInfo().getTaskInfo().getLiveTitle();
            if (v1_4 == null) {
                v1_4 = "暂无标题";
            }
            v0_12.setText(v1_4);
            ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.this$0).load(v3_3.getLiveInfo().getTaskInfo().getLiveUrl()).error(com.yunke.home.R$drawable.icon_live_spzb)).into(((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).ivCover);
            return;
        }
    }
}
