package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;
    final synthetic int b;

    AddAutoSendGroupActivity$onItemChildClickListener$1$1(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        int v0 = this.b;
        if (v0 > 0) {
            com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.c0(this.a, v0, -1);
        }
        return;
    }

    public void b()
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener$DefaultImpls.onEdit(this);
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity v0_0 = this.b;
        int v1_4 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.P(this.a);
        if (v1_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v1_4 = 0;
        }
        if (v0_0 < (v1_4.getData().size() - 1)) {
            com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.c0(this.a, this.b, 1);
        }
        return;
    }

    public void onDelete()
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.P(this.a);
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v0_5 = 0;
        }
        v0_5.removeAt(this.b);
        android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        android.widget.TextView v0_4 = v0_2.tvAddCount;
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v3_1 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.P(this.a);
        if (v3_1 != null) {
            v2 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
        }
        v0_4.setText(String.valueOf((5 - v2.getData().size())));
        return;
    }
}
