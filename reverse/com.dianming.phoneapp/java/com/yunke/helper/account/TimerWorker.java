package com.yunke.helper.account;
public final class TimerWorker extends androidx.work.Worker {
    public static final int b = 8;
    private final android.content.Context a;

    static TimerWorker()
    {
        return;
    }

    public TimerWorker(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workerParams");
        super(p2, p3);
        super.a = p2;
        return;
    }

    private final void a()
    {
        com.yunke.util.LogUtils v1_0 = "";
        String v0_4 = com.yunke.common.utils.b0.h("key_miui_imei", "");
        if (v0_4 != null) {
            v1_0 = v0_4;
        }
        if (!android.text.TextUtils.isEmpty(v1_0)) {
            String v0_1 = new com.yunke.common.net.entity.APPUser();
            int v6 = "COMPANY";
            String v8 = "PHONE";
            com.yunke.util.LogUtils v1_3 = this.a.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL"), new String[] {"ID", "HEAD_URL"}), 0, 0, 0);
            if (v1_3 != null) {
                if (v1_3.moveToFirst()) {
                    v0_1.setUserId(v1_3.getString(v1_3.getColumnIndex("ID")));
                    v0_1.setToken(v1_3.getString(v1_3.getColumnIndex("TOKEN")));
                    v0_1.setCompanyCode(v1_3.getString(v1_3.getColumnIndex("COMPANY")));
                    v0_1.setName(v1_3.getString(v1_3.getColumnIndex("NAME")));
                    v0_1.setPhone(v1_3.getString(v1_3.getColumnIndex("PHONE")));
                }
                v1_3.close();
            }
            if ((android.text.TextUtils.isEmpty(v0_1.getUserId())) || (android.text.TextUtils.isEmpty(v0_1.getToken()))) {
                com.yunke.util.LogUtils.a.c("管控助手 TimerWorker checkLocalAccount 获取账户失败... 并且退出 ");
                return;
            } else {
                com.yunke.util.LogUtils v1_9 = com.yunke.util.LogUtils.a;
                String v0_7 = com.yunke.util.GsonUtils.a.d(v0_1);
                StringBuilder v2_21 = new StringBuilder();
                v2_21.append("管控助手 TimerWorker checkLocalAccount 获取账户信息=");
                v2_21.append(v0_7);
                v2_21.append("...历史信息 ");
                v1_9.c(v2_21.toString());
                v1_9.c("管控助手 TimerWorker checkLocalAccount 顺带更新水印 ");
                return;
            }
        }
        return;
    }

    private final void b()
    {
        return;
    }

    public final android.content.Context c()
    {
        return this.a;
    }

    public androidx.work.ListenableWorker$Result doWork()
    {
        this.a();
        androidx.work.ListenableWorker$Result v0 = androidx.work.ListenableWorker$Result.success();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "success()");
        return v0;
    }
}
