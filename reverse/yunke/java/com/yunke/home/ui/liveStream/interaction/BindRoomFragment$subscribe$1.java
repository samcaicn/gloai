package com.yunke.home.ui.liveStream.interaction;
final class BindRoomFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomFragment this$0;

    public BindRoomFragment$subscribe$1(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) {
                if (!(p5 instanceof p.a)) {
                    if ((p5 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    String v0_7 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).layoutResult;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutResult");
                    x.c.e(v0_7);
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).tvTitle.setText("绑定成功");
                    String v0_15 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "ivBindStatus");
                    x.c.r(v0_15);
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus.setImageResource(com.yunke.home.R$drawable.icon_bind_success);
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindBg.setImageResource(com.yunke.home.R$drawable.bg_bind_success);
                    com.yunke.home.ui.liveStream.interaction.BindRoomFragment.H(this.this$0, ((String) ((p.a) p5).c()));
                    com.yunke.home.ui.liveStream.interaction.BindRoomFragment v4_7 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v4_7, "解析成功");
                    return;
                }
            } else {
                com.yunke.home.ui.liveStream.interaction.BindRoomFragment.H(this.this$0, 0);
                boolean v5_19 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).layoutResult;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_19, "layoutResult");
                x.c.e(v5_19);
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            String v3_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
            boolean v5_22 = ((p.b) p5).a().getMessage();
            if (!v5_22) {
                v5_22 = "解析失败";
            }
            com.android.lib.base.utils.l.a.d(v3_3, v5_22);
            ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).tvTitle.setText("绑定失败");
            boolean v5_4 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "ivBindStatus");
            x.c.r(v5_4);
            ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus.setImageResource(com.yunke.home.R$drawable.icon_bind_failed);
            ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindBg.setImageResource(com.yunke.home.R$drawable.bg_bind_failed);
            return;
        }
    }
}
