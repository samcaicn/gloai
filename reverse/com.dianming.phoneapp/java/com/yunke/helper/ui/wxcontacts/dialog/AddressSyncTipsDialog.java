package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressSyncTipsDialog extends androidx.fragment.app.DialogFragment {
    public static final com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$Companion c;
    public static final int d;
    private com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding a;
    private com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$DialogCallBack b;

    static AddressSyncTipsDialog()
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog.c = new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$Companion(0);
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog.d = 8;
        return;
    }

    public AddressSyncTipsDialog()
    {
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog.p(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog.o(p0, p1);
        return;
    }

    private static final void o(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$DialogCallBack v1_1 = p0.b;
        if (v1_1 != null) {
            v1_1.cancel();
        }
        p0.dismiss();
        return;
    }

    private static final void p(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.util.LogUtils v4_3 = p3.b;
        if (v4_3 != null) {
            v4_3.a();
        }
        com.yunke.common.utils.b0.s("key_wechat_contacts_pull_cloud_data", com.yunke.common.utils.e.K(new java.util.Date().getTime()));
        String v0_4 = com.yunke.common.utils.e.K(new java.util.Date().getTime());
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("-----同步 云数据拉取 ");
        v1_1.append(v0_4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        p3.dismiss();
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p6)
    {
        android.app.Dialog v6_1 = super.onCreateDialog(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v6_1.getWindow();
        if (v0_5 != null) {
            v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v2_0 = 0;
        v6_1.addContentView(android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559079, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_4 = v6_1.getWindow();
        if (v0_4 != null) {
            v2_0 = v0_4.getAttributes();
        }
        if (v2_0 != null) {
            v2_0.width = -1;
        }
        if (v2_0 != null) {
            v2_0.height = -2;
        }
        if (v0_4 != null) {
            v0_4.setAttributes(v2_0);
        }
        if (v0_4 != null) {
            v0_4.setGravity(17);
        }
        return v6_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.DialogAddressSyncTipsBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        android.widget.TextView v3_3 = this.a;
        com.yunke.helper.ui.wxcontacts.dialog.q v4_1 = 0;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.tvCancel.setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.p(this));
        android.widget.TextView v3_1 = this.a;
        if (v3_1 != null) {
            v4_1 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.tvSync.setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.q(this));
        return;
    }

    public final void q(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$DialogCallBack p1)
    {
        this.b = p1;
        return;
    }
}
