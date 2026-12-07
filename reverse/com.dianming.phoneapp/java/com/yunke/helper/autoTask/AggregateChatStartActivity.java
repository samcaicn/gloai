package com.yunke.helper.autoTask;
public final class AggregateChatStartActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityAiTaskStartBinding a;

    static AggregateChatStartActivity()
    {
        return;
    }

    public AggregateChatStartActivity()
    {
        return;
    }

    public final void J(android.content.Intent p8)
    {
        kotlinx.coroutines.CoroutineScope v1_3;
        com.yunke.helper.mqtt.AggregateChatManager.d.b(this).g();
        if (p8 == null) {
            v1_3 = 0;
        } else {
            v1_3 = p8.getStringExtra("type");
        }
        com.yunke.repository.db.table.AggregateChatModel v8_1;
        if (p8 == null) {
            v8_1 = 0;
        } else {
            v8_1 = p8.getStringExtra("data");
        }
        if ((!android.text.TextUtils.isEmpty(v1_3)) && (!android.text.TextUtils.isEmpty(v8_1))) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_3, "WXZ_WGK_TASK")) {
                com.yunke.repository.db.table.AggregateChatModel v8_3 = ((com.yunke.repository.db.table.AggregateChatModel) com.yunke.util.GsonUtils.a.a(v8_1, com.yunke.repository.db.table.AggregateChatModel));
                if (v8_3 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AggregateChatStartActivity$a(this, v8_3, 0), 3, 0);
                }
            }
        } else {
            com.yunke.util.j.c("AggregateChatStartActivity", "----TextUtils.isEmpty(extraType)---extraData");
        }
        this.finish();
        return;
    }

    protected void initView()
    {
        com.yunke.util.j.c("AggregateChatStartActivity", "----AggregateChatStartActivity---initView");
        this.J(this.getIntent());
        return;
    }

    protected void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        com.yunke.util.j.c("AggregateChatStartActivity", "----AggregateChatStartActivity---onNewIntent");
        this.J(p3);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAiTaskStartBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…regateChatStartActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
