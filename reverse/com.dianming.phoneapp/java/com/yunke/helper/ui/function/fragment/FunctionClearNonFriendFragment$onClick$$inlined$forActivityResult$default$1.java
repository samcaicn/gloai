package com.yunke.helper.ui.function.fragment;
public final class FunctionClearNonFriendFragment$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment a;

    public FunctionClearNonFriendFragment$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p11)
    {
        com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding v1_2;
        android.widget.TextView v11_1 = p11.getData();
        String v0_0 = 0;
        if (v11_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v11_1.getStringArrayListExtra("labels");
        }
        if ((v1_2 == null) || (v1_2.size() <= 0)) {
            com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding v1_1 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
            if (v1_1 != null) {
                v0_0 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.tvLabelContent.setText("");
            return;
        } else {
            String v2_2 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
            if (v2_2 != null) {
                v0_0 = v2_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.tvLabelContent.setText(kotlin.collections.CollectionsKt.joinToString$default(v1_2, ",", 0, 0, 0, 0, 0, 62, 0));
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
