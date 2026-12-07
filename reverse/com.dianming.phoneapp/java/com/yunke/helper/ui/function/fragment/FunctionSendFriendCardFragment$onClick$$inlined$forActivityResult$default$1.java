package com.yunke.helper.ui.function.fragment;
public final class FunctionSendFriendCardFragment$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment a;

    public FunctionSendFriendCardFragment$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p12)
    {
        StringBuilder v1_4;
        com.yunke.util.LogUtils v12_1 = p12.getData();
        String v0_0 = 0;
        if (v12_1 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v12_1.getStringArrayListExtra("labels");
        }
        if ((v1_4 == null) || (v1_4.size() <= 0)) {
            StringBuilder v1_1 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            v1_1.layoutLabel.tvLabelContent.setText("");
        } else {
            String v2_3 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v2_3.layoutLabel.tvLabelContent.setText(kotlin.collections.CollectionsKt.joinToString$default(v1_4, ",", 0, 0, 0, 0, 0, 62, 0));
        }
        StringBuilder v1_7 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.s(this.a);
        String v2_7 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v2_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_7 = 0;
        }
        String v2_11;
        if (!v2_7.layoutLabel.clLabelCenter.isSelected()) {
            v2_11 = "right";
        } else {
            v2_11 = "center";
        }
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v3_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v3_2 != null) {
            v0_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_7.put(v2_11, v0_0.layoutLabel.tvLabelContent.getText().toString());
        String v0_2 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.s(this.a));
        StringBuilder v1_12 = new StringBuilder();
        v1_12.append("---设置后的--");
        v1_12.append(v0_2);
        com.yunke.util.LogUtils.a.c(v1_12.toString());
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
