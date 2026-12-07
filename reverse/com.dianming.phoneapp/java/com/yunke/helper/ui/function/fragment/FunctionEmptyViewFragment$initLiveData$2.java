package com.yunke.helper.ui.function.fragment;
final class FunctionEmptyViewFragment$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment a;

    FunctionEmptyViewFragment$initLiveData$2(com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TabItem p6)
    {
        String v0_8;
        String v0_1 = this.a.getActivity();
        String v2_0 = 0;
        if (!(v0_1 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v0_8 = 0;
        } else {
            v0_8 = ((com.yunke.helper.ui.function.FunctionActivity) v0_1);
        }
        String v1_1 = "";
        if (v0_8 != null) {
            com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment v3_0;
            if (p6 == null) {
                v3_0 = "";
            } else {
                v3_0 = p6.getTopText();
                if (v3_0 == null) {
                }
            }
            String v4;
            if (p6 == null) {
                v4 = "";
            } else {
                v4 = p6.getTopTextHint();
                if (v4 == null) {
                }
            }
            v0_8.M(v3_0, v4);
        }
        String v0_3 = com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment.q(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v6_1;
        String v0_6 = v0_3.layoutBottom.tvBtn;
        com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment v3_1 = this.a;
        if (p6 == null) {
            v6_1 = -1;
        } else {
            v6_1 = p6.getId();
        }
        v0_6.setText(v3_1.s(v6_1));
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v6_7 = ((com.yunke.repository.model.TabItem) com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment.r(this.a).q().getValue());
        if (v6_7 != null) {
            v2_0 = Integer.valueOf(v6_7.getId());
        }
        if ((v2_0 == null) || (v2_0.intValue() != 21)) {
            if ((v2_0 != null) && (v2_0.intValue() == 68)) {
                v1_1 = "1、进入聊天对话框后，请手动将“开始”按钮和转发内容对齐，点击开始按钮。\n2、目前支持转发图片、视频类型，其他类型敬请期待。";
            }
        } else {
            v1_1 = "将微信首页未读消息标记为已读状态。";
        }
        String v0_11 = new StringBuilder();
        v0_11.append("--message--");
        v0_11.append(v1_1);
        com.yunke.util.LogUtils.a.c(v0_11.toString());
        com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment.r(this.a).I(v1_1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TabItem) p1));
        return kotlin.Unit.INSTANCE;
    }
}
