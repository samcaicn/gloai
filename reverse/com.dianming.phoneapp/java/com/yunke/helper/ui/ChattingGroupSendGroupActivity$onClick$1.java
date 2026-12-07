package com.yunke.helper.ui;
public final class ChattingGroupSendGroupActivity$onClick$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.ChattingGroupSendGroupActivity a;

    ChattingGroupSendGroupActivity$onClick$1(com.yunke.helper.ui.ChattingGroupSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        android.widget.TextView v0_6 = com.yunke.helper.ui.ChattingGroupSendGroupActivity.L(this.a);
        com.yunke.helper.ui.databinding.ActivityChattingGroupSendGroupBinding v1 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.editText.setSelected(1);
        android.widget.TextView v0_3 = com.yunke.helper.ui.ChattingGroupSendGroupActivity.L(this.a);
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.editText.setText(p5);
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
