package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationReplyActivity$initView$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity a;

    WindowNotificationReplyActivity$initView$1(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p4)
    {
        this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity));
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
