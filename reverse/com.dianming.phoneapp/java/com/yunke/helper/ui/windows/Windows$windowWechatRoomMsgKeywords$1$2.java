package com.yunke.helper.ui.windows;
public final class Windows$windowWechatRoomMsgKeywords$1$2 implements com.hjq.window.n$d {
    final synthetic java.util.List a;
    final synthetic com.hjq.window.n b;

    Windows$windowWechatRoomMsgKeywords$1$2(java.util.List p1, com.hjq.window.n p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter p0, com.hjq.window.n p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2.g(p0, p1, p2, p3, p4);
        return;
    }

    private static final void g(com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter p6, com.hjq.window.n p7, com.chad.library.adapter.base.BaseQuickAdapter p8, android.view.View p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$mAdapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        com.yunke.repository.db.table.WechatRoomMsgModel v6_1 = ((com.yunke.repository.db.table.WechatRoomMsgModel) p6.getData().get(p10));
        if (p9.getId() == 2131365434) {
            com.yunke.util.j.a("WechatRoomSendMsgActivity", "点击发送");
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1(p7, v6_1, 0), 3, 0);
        }
        return;
    }

    public void d(com.hjq.window.n p5)
    {
        super.d(p5);
        if ((p5 != null) && (this.a != null)) {
            androidx.recyclerview.widget.RecyclerView v0_3 = ((androidx.recyclerview.widget.RecyclerView) p5.n(2131364322));
            com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter v1_1 = new com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter();
            v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.b.p()));
            com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", "显示数据");
            v1_1.addChildClickViewIds(new int[] {2131365434}));
            v1_1.setOnItemChildClickListener(new com.yunke.helper.ui.windows.u(v1_1, p5));
            java.util.List v5_1 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.db.table.WechatRoomMsgModel>");
            v1_1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v5_1));
            v0_3.setAdapter(v1_1);
        }
        return;
    }
}
