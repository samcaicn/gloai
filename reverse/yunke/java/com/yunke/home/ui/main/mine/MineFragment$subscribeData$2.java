package com.yunke.home.ui.main.mine;
final class MineFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$subscribeData$2(com.yunke.home.ui.main.mine.MineFragment p1)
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
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) && ((p5 instanceof p.a))) {
                com.bumptech.glide.RequestBuilder v5_3 = ((com.yunke.base.model.UserInfo) ((p.a) p5).c());
                int v0_8 = v5_3.getCompanyName();
                String v1_1 = "";
                if (v0_8 == 0) {
                    v0_8 = "";
                }
                int v0_11 = kotlin.text.StringsKt__StringsKt.T0(v0_8).toString();
                StringBuilder v2_0 = v5_3.getCompany();
                if (v2_0 == null) {
                    v2_0 = "";
                }
                StringBuilder v2_2 = kotlin.text.StringsKt__StringsKt.T0(v2_0).toString();
                if ((kotlin.text.StringsKt__StringsKt.W(v0_11)) || (kotlin.text.StringsKt__StringsKt.W(v2_2))) {
                    if (kotlin.text.StringsKt__StringsKt.W(v0_11)) {
                        if (!kotlin.text.StringsKt__StringsKt.W(v2_2)) {
                            v1_1 = v2_2;
                        }
                    } else {
                        v1_1 = v0_11;
                    }
                } else {
                    String v1_3 = new StringBuilder();
                    v1_3.append(v0_11);
                    v1_3.append("（");
                    v1_3.append(v2_2);
                    v1_3.append("）");
                    v1_1 = v1_3.toString();
                }
                ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvCompany.setText(v1_1);
                int v0_24 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvCompany;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_24, "tvCompany");
                x.c.s(v0_24, (kotlin.text.StringsKt__StringsKt.W(v1_1) ^ 1));
                int v0_28 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvUserName;
                String v1_6 = v5_3.getUserName();
                StringBuilder v2_4 = "-";
                if (v1_6 == null) {
                    v1_6 = "-";
                }
                v0_28.setText(v1_6);
                int v0_32 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvUserPhone;
                String v3_3 = v5_3.getPhone();
                if (v3_3 != null) {
                    v2_4 = v3_3;
                }
                String v1_8 = a3.h.a.a(v2_4);
                StringBuilder v2_6 = new StringBuilder();
                v2_6.append("手机号：");
                v2_6.append(v1_8);
                v0_32.setText(v2_6.toString());
                ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).ivUserHeader).load(v5_3.getHeadUrl()).error(com.yunke.home.R$drawable.ic_mine_default_avatar)).into(((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).ivUserHeader);
            }
            return;
        } else {
            com.android.lib.base.widget.CircleImageView v4_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "requireContext(...)");
            com.bumptech.glide.RequestBuilder v5_9 = ((p.b) p5).a().getMessage();
            if (v5_9 == null) {
                v5_9 = "获取用户信息失败";
            }
            com.android.lib.base.utils.l.a.d(v4_6, v5_9);
            return;
        }
    }
}
