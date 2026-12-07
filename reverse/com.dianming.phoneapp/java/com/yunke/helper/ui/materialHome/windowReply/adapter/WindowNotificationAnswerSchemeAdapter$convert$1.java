package com.yunke.helper.ui.materialHome.windowReply.adapter;
public final class WindowNotificationAnswerSchemeAdapter$convert$1 implements com.yunke.view.switchButton.SwitchChangeListener {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter a;
    final synthetic com.chad.library.adapter.base.viewholder.BaseViewHolder b;

    WindowNotificationAnswerSchemeAdapter$convert$1(com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter p1, com.chad.library.adapter.base.viewholder.BaseViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(boolean p3, com.yunke.view.switchButton.SwitchButton p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "button");
        Integer v0_6 = new StringBuilder();
        v0_6.append("---");
        v0_6.append(p3);
        v0_6.append("---");
        com.yunke.util.LogUtils.a.c(v0_6.toString());
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter.access$getOnSwChatting$p(this.a).invoke(Integer.valueOf(this.b.getLayoutPosition()), Boolean.valueOf(p3));
        return;
    }
}
