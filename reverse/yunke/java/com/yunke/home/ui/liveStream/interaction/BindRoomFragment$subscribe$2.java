package com.yunke.home.ui.liveStream.interaction;
final class BindRoomFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomFragment this$0;

    public BindRoomFragment$subscribe$2(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p1)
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
                    boolean v5_27 = ((com.yunke.home.model.response.DYRoomInfo) ((p.a) p5).c());
                    String v0_12 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).layoutResult;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "layoutResult");
                    x.c.r(v0_12);
                    String v0_16 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivCoverMask;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "ivCoverMask");
                    x.c.s(v0_16, v5_27.isLiving());
                    ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivCover).load(v5_27.getRoom_cover()).error(com.yunke.home.R$drawable.icon_live_spzb)).placeholder(com.yunke.home.R$drawable.icon_live_spzb)).into(((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivCover);
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).tvLiveTitle.setText(v5_27.getRoom_title());
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).tvTitle.setText("绑定成功");
                    String v0_40 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_40, "ivBindStatus");
                    x.c.r(v0_40);
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus.setImageResource(com.yunke.home.R$drawable.icon_bind_success);
                    ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindBg.setImageResource(com.yunke.home.R$drawable.bg_bind_success);
                    com.yunke.home.ui.liveStream.interaction.BindRoomFragment.H(this.this$0, v5_27.getRoom_code());
                    com.yunke.home.ui.liveStream.interaction.BindRoomFragment v4_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v4_2, "解析成功");
                    return;
                }
            } else {
                com.yunke.home.ui.liveStream.interaction.BindRoomFragment.H(this.this$0, 0);
                boolean v5_8 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).layoutResult;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "layoutResult");
                x.c.e(v5_8);
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            String v3_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            boolean v5_11 = ((p.b) p5).a().getMessage();
            if (!v5_11) {
                v5_11 = "该直播未公开，无法自动解析";
            }
            com.android.lib.base.utils.l.a.d(v3_1, v5_11);
            ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).tvTitle.setText("绑定失败");
            boolean v5_19 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_19, "ivBindStatus");
            x.c.r(v5_19);
            ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindStatus.setImageResource(com.yunke.home.R$drawable.icon_bind_failed);
            ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).ivBindBg.setImageResource(com.yunke.home.R$drawable.bg_bind_failed);
            return;
        }
    }
}
