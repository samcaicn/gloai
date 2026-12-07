package com.yunke.helper.ui.function.fragment;
public final class FunctionSendFriendCardFragment$initData$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment a;

    FunctionSendFriendCardFragment$initData$1(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "s");
        android.widget.TextView v6_12 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v1 = 0;
        if (v6_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_12 = 0;
        }
        android.widget.TextView v6_4 = v6_12.layoutComment.etCommentMessage.getText().toString();
        if ((!android.text.TextUtils.isEmpty(v6_4)) && ((kotlin.text.StringsKt.contains$default(v6_4, "{备注}", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v6_4, "{特殊备注}", 0, 2, 0)))) {
            return;
        } else {
            android.widget.TextView v6_8 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
            if (v6_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_8 = 0;
            }
            v6_8.layoutComment.tvNot.setSelected(0);
            android.widget.TextView v6_13 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
            if (v6_13 != null) {
                v1 = v6_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.layoutComment.tvLoveNot.setSelected(0);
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
