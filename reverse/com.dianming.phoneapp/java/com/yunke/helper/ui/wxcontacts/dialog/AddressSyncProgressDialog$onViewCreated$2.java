package com.yunke.helper.ui.wxcontacts.dialog;
final class AddressSyncProgressDialog$onViewCreated$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog a;

    AddressSyncProgressDialog$onViewCreated$2(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$onViewCreated$2.e(p0);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$onViewCreated$2.d(p0);
        return;
    }

    private static final void d(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$DialogCallBack v0_1 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.o(p1);
        if (v0_1 != null) {
            v0_1.a();
        }
        p1.dismiss();
        return;
    }

    private static final void e(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$DialogCallBack v0_1 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.o(p1);
        if (v0_1 != null) {
            v0_1.a();
        }
        p1.dismiss();
        return;
    }

    public final void c(Integer p17)
    {
        com.yunke.common.utils.b0.r("key_wechat_contacts_sync_time", new java.util.Date().getTime());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p17, "it");
        if ((p17.intValue() > 0) && (com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.q(this.a).d() > 0)) {
            com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog v2_18 = com.yunke.util.LogUtils.a;
            long v12_4 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.q(this.a).d();
            int v13_2 = ((p17.intValue() * 100) / com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.q(this.a).d());
            StringBuilder v15_4 = new StringBuilder();
            v15_4.append("----拉去数据 进度条");
            v15_4.append(p17);
            v15_4.append("  count ");
            v15_4.append(v12_4);
            v15_4.append("   ");
            v15_4.append(v13_2);
            v2_18.c(v15_4.toString());
            long v12_8 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.q(this.a).d();
            int v13_5 = ((p17.intValue() * 100) / com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.q(this.a).d());
            StringBuilder v15_9 = new StringBuilder();
            v15_9.append("----拉去数据 进度条");
            v15_9.append(p17);
            v15_9.append("  count ");
            v15_9.append(v12_8);
            v15_9.append("   ");
            v15_9.append(v13_5);
            com.yunke.util.j.c("wxz", v15_9.toString());
            com.yunke.helper.ui.wxcontacts.dialog.o v3_8 = ((p17.intValue() * 100) / com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.q(this.a).d());
            com.yunke.helper.ui.wxcontacts.dialog.n v4_9 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.n(this.a);
            if (v4_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_9 = 0;
            }
            v4_9.cpvProgress.c(v3_8, 100);
            com.yunke.helper.ui.wxcontacts.dialog.n v4_12 = new StringBuilder();
            v4_12.append("----拉去数据 进度条progress =");
            v4_12.append(v3_8);
            v2_18.c(v4_12.toString());
            if (v3_8 != 100) {
                com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog v2_1 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.n(this.a);
                if (v2_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_1 = 0;
                }
                v2_1.tvMessage.setText("正在同步好友...");
            } else {
                com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog v2_5 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.n(this.a);
                if (v2_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_5 = 0;
                }
                v2_5.tvMessage.setText("同步完成");
                com.yunke.common.utils.b0.r("key_phone_sync_time", 0);
                new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxcontacts.dialog.n(this.a), 500);
            }
        }
        if ((com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.p(this.a) > 0) && (p17.intValue() == 0)) {
            com.yunke.helper.ui.databinding.DialogAddressSyncBinding v10_0;
            com.yunke.util.LogUtils.a.c("-----没有数据，出错了");
            com.yunke.util.j.c("wxz", "-----没有数据，出错了");
            android.os.Handler v1_4 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.n(this.a);
            if (v1_4 != null) {
                v10_0 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_0 = 0;
            }
            v10_0.tvMessage.setText("同步完成");
            com.yunke.common.utils.b0.r("key_phone_sync_time", 0);
            new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxcontacts.dialog.o(this.a), 500);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.c(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
