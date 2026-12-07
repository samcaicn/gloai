package com.yunke.helper.ui.mine;
public final class UnsubscribeActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityUnsubscribeBinding a;

    static UnsubscribeActivity()
    {
        return;
    }

    public UnsubscribeActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.UnsubscribeActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.UnsubscribeActivity.L(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityUnsubscribeBinding K(com.yunke.helper.ui.mine.UnsubscribeActivity p0)
    {
        return p0.a;
    }

    private static final void L(com.yunke.helper.ui.mine.UnsubscribeActivity p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.mine.UnsubscribeActivity$initView$2$1 v5_6 = p4.a;
        String v0_0 = 0;
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_6 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v5_6.edit.getText().toString())) {
            com.yunke.helper.ui.mine.UnsubscribeActivity$initView$2$1 v5_9;
            com.yunke.helper.ui.mine.UnsubscribeActivity$initView$2$1 v5_5 = com.yunke.common.i.d().getName();
            if ((v5_5 != null) && (!kotlin.text.StringsKt.isBlank(v5_5))) {
                v5_9 = com.yunke.common.i.d().getName();
            } else {
                v5_9 = com.yunke.common.i.d().getPhone();
            }
            com.yunke.helper.ui.mine.UnsubscribeActivity$initView$2$1 v5_12 = new com.yunke.common.net.request.UnsubscribeBody().setPhone(com.yunke.common.i.d().getPhone()).setName(v5_9).setChannel(1);
            retrofit2.Call v4_1 = p4.a;
            if (v4_1 != null) {
                v0_0 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            retrofit2.Call v4_5 = v5_12.setOutReason(v0_0.edit.getText().toString());
            com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(v4_5));
            com.yunke.common.net.d.E().o(v4_5).enqueue(new com.yunke.helper.ui.mine.UnsubscribeActivity$initView$2$1());
            return;
        } else {
            com.yunke.helper.util.f.a("请输入注销原因！");
            return;
        }
    }

    protected void initView()
    {
        android.widget.Button v0_0 = this.a;
        com.yunke.helper.ui.mine.f v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "注销账号");
        android.widget.Button v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.edit.addTextChangedListener(new com.yunke.helper.ui.mine.UnsubscribeActivity$initView$1(this));
        android.widget.Button v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btn.setOnClickListener(new com.yunke.helper.ui.mine.f(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityUnsubscribeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…his@UnsubscribeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
