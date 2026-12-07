package com.yunke.helper.ui.materialHome.aiWork;
final class AutoSendGroupSyncProgressDialog$onViewCreated$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog a;

    AutoSendGroupSyncProgressDialog$onViewCreated$2(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p10)
    {
        com.yunke.common.utils.b0.r("key_wechat_contacts_sync_time", new java.util.Date().getTime());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "it");
        com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding v3 = 0;
        if ((p10.intValue() > 0) && (com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.p(this.a).g() > 0)) {
            android.widget.TextView v0_7 = com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.p(this.a).g();
            String v5_2 = ((p10.intValue() * 100) / com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.p(this.a).g());
            String v7_4 = new StringBuilder();
            v7_4.append("----拉去数据 进度条");
            v7_4.append(p10);
            v7_4.append("  count ");
            v7_4.append(v0_7);
            v7_4.append("   ");
            v7_4.append(v5_2);
            com.yunke.util.j.c("wxz", v7_4.toString());
            android.widget.TextView v0_13 = ((p10.intValue() * 100) / com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.p(this.a).g());
            String v5_7 = com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.o(this.a);
            if (v5_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_7 = 0;
            }
            v5_7.cpvProgress.c(v0_13, 100);
            String v7_7 = new StringBuilder();
            v7_7.append("----拉去数据 进度条progress =");
            v7_7.append(v0_13);
            com.yunke.util.LogUtils.a.c(v7_7.toString());
            if (v0_13 != 100) {
                android.widget.TextView v0_16 = com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.o(this.a);
                if (v0_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_16 = 0;
                }
                v0_16.tvMessage.setText("正在同步数据...");
            } else {
                android.widget.TextView v0_19 = com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.o(this.a);
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_19 = 0;
                }
                v0_19.tvMessage.setText("同步完成");
                this.a.q();
            }
        }
        if (p10.intValue() == 0) {
            com.yunke.util.j.c("wxz", "-----没有数据，出错了");
            com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog v10_3 = com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.o(this.a);
            if (v10_3 != null) {
                v3 = v10_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.tvMessage.setText("同步完成");
            this.a.q();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
