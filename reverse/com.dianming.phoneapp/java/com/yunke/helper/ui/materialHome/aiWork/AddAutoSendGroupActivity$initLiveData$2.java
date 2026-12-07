package com.yunke.helper.ui.materialHome.aiWork;
final class AddAutoSendGroupActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p4)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("mMessageList: ");
        v1_2.append(p4);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        android.widget.TextView v0_1 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.P(this.a);
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v0_1 = 0;
        }
        v0_1.setNewInstance(p4);
        android.widget.TextView v0_3 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvAddCount.setText(String.valueOf((5 - p4.size())));
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v4_5 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.P(this.a);
        if (v4_5 != null) {
            v2_0 = v4_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
        }
        v2_0.notifyDataSetChanged();
        return;
    }
}
