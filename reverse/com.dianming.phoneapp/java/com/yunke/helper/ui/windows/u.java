package com.yunke.helper.ui.windows;
public final synthetic class u implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    public final synthetic com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter a;
    public final synthetic com.hjq.window.n b;

    public synthetic u(com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter p1, com.hjq.window.n p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2.f(this.a, this.b, p3, p4, p5);
        return;
    }
}
