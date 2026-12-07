package com.yunke.helper.ui.function.fragment;
public final class FunctionClearNonFriendFragment$initData$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment a;

    FunctionClearNonFriendFragment$initData$1(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "s");
        android.widget.TextView v6_11 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding v1 = 0;
        if (v6_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_11 = 0;
        }
        android.widget.TextView v6_3 = v6_11.etCommentMessage.getText().toString();
        if ((!android.text.TextUtils.isEmpty(v6_3)) && ((kotlin.text.StringsKt.contains$default(v6_3, "{备注}", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v6_3, "{特殊备注}", 0, 2, 0)))) {
            return;
        } else {
            android.widget.TextView v6_7 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
            if (v6_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_7 = 0;
            }
            v6_7.tvNot.setSelected(0);
            android.widget.TextView v6_10 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
            if (v6_10 != null) {
                v1 = v6_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.tvLoveNot.setSelected(0);
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }
}
