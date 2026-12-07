package com.yunke.helper.ui.function.fragment;
public final class FunctionSendChattingCardFragment$onClick$1 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment a;

    FunctionSendChattingCardFragment$onClick$1(com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        return;
    }

    public void b()
    {
        try {
            androidx.fragment.app.FragmentActivity v0_1 = com.yunke.helper.ui.function.FunctionUiHelper.a.g("key_card_send_friend");
            kotlin.Unit v1_2 = 0;
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v0_1 != null) {
            int v7;
            com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment v2 = this.a;
            int v3_4 = v0_1.getLabelType();
            String v4_0 = 0;
            if (v3_4 == 0) {
                v7 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "labelType");
                int v3_0 = kotlin.text.StringsKt.toIntOrNull(v3_4);
                if (v3_0 == 0) {
                } else {
                    v7 = v3_0.intValue();
                }
            }
            String v8 = v0_1.getSplit();
            androidx.fragment.app.FragmentActivity v5_1 = v2.requireActivity();
            int v3_2 = v0_1.getMessage();
            if (v3_2 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "operationCacheEntity.message?:\"\"");
            } else {
                v3_2 = "";
            }
            String v6_1 = v3_2;
            int v3_3 = 3;
            if (v7 == 3) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "labelText");
                v1_2 = com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment.q(v2, v8);
            }
            java.util.ArrayList v9 = v1_2;
            kotlin.Unit v1_3 = v0_1.getAddStartIndex();
            if (v1_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "addStartIndex");
                kotlin.Unit v1_4 = kotlin.text.StringsKt.toIntOrNull(v1_3);
                if (v1_4 != null) {
                    v4_0 = v1_4.intValue();
                }
            }
            int v10_1 = v4_0;
            kotlin.Unit v1_5 = v0_1.getIntervalTime();
            if (v1_5 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "intervalTime");
                kotlin.Unit v1_6 = kotlin.text.StringsKt.toIntOrNull(v1_5);
                if (v1_6 != null) {
                    v3_3 = v1_6.intValue();
                }
            }
            if (com.yunke.helper.task.m4.M2(v5_1, v6_1, v7, v8, v9, v10_1, v3_3, v0_1.getmSendList())) {
                v2.requireActivity().finish();
            }
            v1_2 = kotlin.Unit.INSTANCE;
        }
        if (v1_2 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
