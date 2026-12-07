package com.yunke.home.ui.main.mine;
final class MineFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$subscribeData$1(com.yunke.home.ui.main.mine.MineFragment p1)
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
        if (!(p3 instanceof p.b)) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) && ((p3 instanceof p.a))) {
                int v0_3;
                int v3_2 = ((com.yunke.home.model.vo.PostInsertNumber) ((p.a) p3).c());
                if (!android.text.TextUtils.isEmpty(v3_2.getLogo())) {
                    v0_3 = v3_2.getLogo();
                } else {
                    v0_3 = "";
                }
                if (!android.text.TextUtils.isEmpty(v0_3)) {
                    com.bumptech.glide.Glide.with(this.this$0.requireContext()).load(v0_3).into(((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).ivMinePhoto);
                } else {
                    com.bumptech.glide.Glide.with(this.this$0.requireContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_szyg_ai_tx)).into(((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).ivMinePhoto);
                }
                com.yunke.home.ui.main.mine.MineFragment.L(this.this$0, v3_2.getRobotId());
                int v0_12 = 1;
                if (v3_2.getPersonCreate() != 1) {
                    v0_12 = 0;
                }
                com.yunke.home.ui.main.mine.MineFragment.K(this.this$0, v0_12);
            }
            return;
        } else {
            com.yunke.home.ui.main.mine.MineFragment v2_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
            int v3_6 = ((p.b) p3).a().getMessage();
            if (v3_6 == 0) {
                v3_6 = "获取数智人信息失败";
            }
            com.android.lib.base.utils.l.a.d(v2_3, v3_6);
            return;
        }
    }
}
