package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment$onBottomItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$onBottomItemClickListener$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p10, android.view.View p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "view");
        androidx.fragment.app.FragmentActivity v10_1 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.r(this.a);
        if (v10_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
            v10_1 = 0;
        }
        androidx.fragment.app.FragmentActivity v10_5 = ((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v10_1.getData().get(p12)).b();
        switch (v10_5.hashCode()) {
            case 641296310:
                if (!v10_5.equals("关于我们")) {
                } else {
                    com.yunke.helper.ui.mine.AboutUsActivity.P(this.a.requireActivity());
                }
                break;
            case 696631938:
                if (v10_5.equals("在线客服")) {
                    com.yunke.helper.task.m4.l2(this.a.requireActivity(), com.yunke.helper.ui.materialHome.frag.HomeMineFragment.s(this.a).J(), "", "", com.yunke.helper.utils.k.c(), -1, 1, 1, 1);
                    return;
                } else {
                }
            case 868374761:
                if (v10_5.equals("注销账户")) {
                    this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.mine.UnsubscribeActivity));
                    return;
                } else {
                }
            case 1178914608:
                if (v10_5.equals("隐私协议")) {
                    com.yunke.common.module.web.WebActivity.O(this.a.requireActivity(), com.yunke.common.net.d.e(), "隐私政策");
                    return;
                } else {
                }
            default:
        }
        return;
    }
}
