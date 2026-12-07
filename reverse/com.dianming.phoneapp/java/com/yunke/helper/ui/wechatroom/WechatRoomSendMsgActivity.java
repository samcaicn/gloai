package com.yunke.helper.ui.wechatroom;
public final class WechatRoomSendMsgActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding a;
    private com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter b;

    static WechatRoomSendMsgActivity()
    {
        return;
    }

    public WechatRoomSendMsgActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wechatroom.WechatRoomSendMsgActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wechatroom.WechatRoomSendMsgActivity.L(p0, p1, p2, p3);
        return;
    }

    private final void K(java.util.List p5)
    {
        this.b = new com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter();
        String v0_6 = this.a;
        com.yunke.helper.ui.wechatroom.adapter.WechatRoomMsgAdapter v2 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        String v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        String v0_3 = v0_2.recyclerView;
        String v1_0 = this.b;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        String v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v0_4 = 0;
        }
        v0_4.setList(p5);
        String v0_5 = this.b;
        if (v0_5 != null) {
            v2 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        v2.setOnItemClickListener(new com.yunke.helper.ui.wechatroom.a(this));
        String v5_1 = p5.size();
        String v0_10 = new StringBuilder();
        v0_10.append("RecyclerView初始化完成，数据量: ");
        v0_10.append(v5_1);
        com.yunke.util.j.a("WechatRoomSendMsgActivity", v0_10.toString());
        return;
    }

    private static final void L(com.yunke.helper.ui.wechatroom.WechatRoomSendMsgActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.repository.db.table.WechatRoomMsgModel v3_2 = p3.getItem(p5);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2, "null cannot be cast to non-null type com.yunke.repository.db.table.WechatRoomMsgModel");
        com.yunke.repository.db.table.WechatRoomMsgModel v3_1 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3_2);
        String v4_1 = v3_1.getContent();
        String v0_2 = new StringBuilder();
        v0_2.append("点击了消息: ");
        v0_2.append(v4_1);
        com.yunke.util.j.a("WechatRoomSendMsgActivity", v0_2.toString());
        p2.M(v3_1, p5);
        return;
    }

    private final void M(com.yunke.repository.db.table.WechatRoomMsgModel p3, int p4)
    {
        com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.wechatroom.WechatRoomSendMsgActivity$sendMessage$1(p3, 0), "微信群@消息", com.yunke.helper.ui.wechatroom.WechatRoomSendMsgActivity$sendMessage$2.a);
        return;
    }

    protected void initView()
    {
        java.util.List v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        boolean v1_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
        java.util.List v0_4 = com.yunke.repository.db.AppDB.Companion.get(v1_2).getWechatRoomMsgDao().getAccountsAll();
        if ((v0_4 != null) && (!v0_4.isEmpty())) {
            this.K(v0_4);
        }
        return;
    }

    public void onClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…chatRoomSendMsgActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
