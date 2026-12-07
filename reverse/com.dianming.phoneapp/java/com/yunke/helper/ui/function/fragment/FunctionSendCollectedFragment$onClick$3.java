package com.yunke.helper.ui.function.fragment;
public final class FunctionSendCollectedFragment$onClick$3 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment a;

    FunctionSendCollectedFragment$onClick$3(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p1)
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
            String v4_1;
            androidx.fragment.app.FragmentActivity v1_12 = com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment.t(this.a).e(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment.q(this.a));
            kotlin.Unit v2_0 = 0;
            String v3_0 = 0;
        } catch (Exception) {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常，请重新设置");
            return;
        }
        if (v1_12 == null) {
            v4_1 = 0;
        } else {
            androidx.fragment.app.FragmentActivity v1_7 = v1_12.getTabText();
            if (v1_7 == null) {
            } else {
                v4_1 = 1;
                if (kotlin.text.StringsKt.contains$default(v1_7, "好友", 0, 2, 0) != 1) {
                } else {
                }
            }
        }
        Integer v5_1;
        if (v4_1 == null) {
            v5_1 = "key_collection_send_group_cache_setting";
        } else {
            v5_1 = "key_collection_to_friend_cache";
        }
        androidx.fragment.app.FragmentActivity v1_10 = com.yunke.helper.ui.function.FunctionUiHelper.a.g(v5_1);
        if (v1_10 != null) {
            String v9;
            kotlin.Unit v2_3 = this.a;
            Integer v5_2 = v1_10.getKey();
            String v6 = "";
            if (v5_2 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "operationCacheEntity.key ?: \"\"");
                v9 = v5_2;
            } else {
                v9 = "";
            }
            String v10;
            Integer v5_3 = v1_10.getSplit();
            if (v5_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "operationCacheEntity.split ?: \"\"");
                v10 = v5_3;
            } else {
                v10 = "";
            }
            Integer v5_4 = v1_10.getLabelType();
            if (v5_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "operationCacheEntity.labelType ?: \"0\"");
            } else {
                v5_4 = "0";
            }
            int v11_1 = v5_4;
            Integer v5_7;
            Integer v5_5 = v1_10.getIntervalTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "operationCacheEntity.intervalTime");
            Integer v5_6 = kotlin.text.StringsKt.toIntOrNull(v5_5);
            if (v5_6 == null) {
                v5_7 = 3;
            } else {
                v5_7 = v5_6.intValue();
            }
            String v12_1 = v5_7;
            Integer v5_8 = v1_10.getAddStartIndex();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "operationCacheEntity.addStartIndex");
            Integer v5_9 = kotlin.text.StringsKt.toIntOrNull(v5_8);
            if (v5_9 != null) {
                v3_0 = v5_9.intValue();
            }
            String v14_1 = v3_0;
            if (v4_1 == null) {
                int v13_1;
                androidx.fragment.app.FragmentActivity v8_0 = v2_3.requireActivity();
                String v4_2 = v1_10.getMessage();
                if (v4_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "operationCacheEntity.message ?: \"\"");
                    v13_1 = v4_2;
                } else {
                    v13_1 = "";
                }
                if (com.yunke.helper.task.m4.X2(v8_0, v9, v10, v11_1, v12_1, v13_1, v14_1, v1_10.isFirstPhoto(), 0, v1_10.getmSendList())) {
                    v2_3.requireActivity().finish();
                }
            } else {
                androidx.fragment.app.FragmentActivity v8_1 = v2_3.requireActivity();
                String v4_3 = v1_10.getMessage();
                if (v4_3 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "operationCacheEntity.message ?: \"\"");
                    v6 = v4_3;
                } else {
                }
                if (com.yunke.helper.task.m4.V2(v8_1, v9, v10, v14_1, v11_1, v12_1, v6, v1_10.isFirstPhoto(), 0, v1_10.getmSendList())) {
                    v2_3.requireActivity().finish();
                }
            }
            v2_0 = kotlin.Unit.INSTANCE;
        }
        if (v2_0 != null) {
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), "数据异常");
            return;
        }
    }
}
