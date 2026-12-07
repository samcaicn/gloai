package com.yunke.helper.ui.function.fragment;
public final class FunctionForwardNineFragment$onClick$3 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment a;

    FunctionForwardNineFragment$onClick$3(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p1)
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
            androidx.fragment.app.FragmentActivity v1_7;
            androidx.fragment.app.FragmentActivity v1_15 = com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment.u(this.a).e(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment.q(this.a));
            String v2_9 = 0;
            java.util.ArrayList v3_0 = 0;
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v1_15 == null) {
            v1_7 = 0;
        } else {
            androidx.fragment.app.FragmentActivity v1_4 = v1_15.getTabText();
            if (v1_4 == null) {
            } else {
                v1_7 = Boolean.valueOf(kotlin.text.StringsKt.contains$default(v1_4, "好友", 0, 2, 0));
            }
        }
        com.yunke.common.net.entity.OperationCacheEntity v5_2;
        String v4_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, v4_1)) {
            v5_2 = "key_chatting_send_group";
        } else {
            v5_2 = "key_group_to_nine_friend_cache";
        }
        String v6_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        com.yunke.common.net.entity.OperationCacheEntity v5_3 = v6_1.g(v5_2);
        if (v5_3 != null) {
            com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment v7 = this.a;
            int v8_1 = v5_3.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "cacheEntity.message");
            if (v8_1.length() != 0) {
                int v14;
                int v8_3 = v5_3.getAddStartIndex();
                if (v8_3 == 0) {
                    v14 = 0;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "addStartIndex");
                    int v8_4 = kotlin.text.StringsKt.toIntOrNull(v8_3);
                    if (v8_4 == 0) {
                    } else {
                        v14 = v8_4.intValue();
                    }
                }
                int v8_6 = v5_3.getIntervalTime();
                if (v8_6 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "intervalTime");
                    int v8_7 = kotlin.text.StringsKt.toIntOrNull(v8_6);
                    if (v8_7 != 0) {
                        v2_9 = v8_7.intValue();
                    }
                }
                java.util.List v15_1 = v2_9;
                String v2_10 = v5_3.getLabelType();
                androidx.fragment.app.FragmentActivity v9_5 = "0";
                if (v2_10 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "cacheEntity.labelType?:\"0\"");
                } else {
                    v2_10 = "0";
                }
                String v11_1 = v6_1.l(v2_10);
                String v2_11 = v5_3.getLabelType();
                if (v2_11 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "cacheEntity.labelType?:\"0\"");
                    v9_5 = v2_11;
                } else {
                }
                String v2_12 = v6_1.k(v9_5);
                String v6_0 = "";
                int v8_0 = 1;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, v4_1)) {
                    androidx.fragment.app.FragmentActivity v1_17 = v7.requireActivity();
                    java.util.ArrayList v3_2 = v5_3.getMessage();
                    if (v3_2 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "message");
                        java.util.ArrayList v3_3 = kotlin.text.StringsKt.toIntOrNull(v3_2);
                        if (v3_3 != null) {
                            v8_0 = v3_3.intValue();
                        }
                    }
                    String v12_0;
                    int v10_1 = v8_0;
                    java.util.ArrayList v3_4 = v5_3.getSplit();
                    if (v3_4 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "cacheEntity.split?:\"\"");
                        v12_0 = v3_4;
                    } else {
                        v12_0 = "";
                    }
                    if (com.yunke.helper.task.m4.P2(v1_17, v10_1, v2_12, v12_0, v15_1, v14, v5_3.getmSendList())) {
                        v7.requireActivity().finish();
                    }
                } else {
                    androidx.fragment.app.FragmentActivity v1_3 = v7.requireActivity();
                    String v2_0 = v5_3.getMessage();
                    if (v2_0 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "message");
                        String v2_1 = kotlin.text.StringsKt.toIntOrNull(v2_0);
                        if (v2_1 != null) {
                            v8_0 = v2_1.intValue();
                        }
                    }
                    int v10_0 = v8_0;
                    String v12_1 = v5_3.getSplit();
                    if (v11_1 == 3) {
                        String v2_3 = v5_3.getSplit();
                        if (v2_3 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "cacheEntity.split?:\"\"");
                            v6_0 = v2_3;
                        } else {
                        }
                        v3_0 = com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment.t(v7, v6_0);
                    }
                    if (com.yunke.helper.task.m4.N2(v1_3, v10_0, v11_1, v12_1, v3_0, v14, v15_1, v5_3.getmSendList())) {
                        v7.requireActivity().finish();
                    }
                }
                v3_0 = kotlin.Unit.INSTANCE;
            } else {
                com.yunke.common.util.a.b(v7.requireContext(), "数据异常，发送数量为空");
                return;
            }
        }
        if (v3_0 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
