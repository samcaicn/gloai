package com.yunke.enterprisep.module_phone.service;
public class AWeiTaService extends android.app.Service {

    public AWeiTaService()
    {
        return;
    }

    private static void startCallresult(android.content.Context p2, String p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunkelib.modulephone.activity.PCallResultActivity);
        int v3_2 = androidx.work.impl.f.d("customerurl", p3);
        String v1_4 = new StringBuilder();
        v1_4.append(p4);
        v1_4.append("");
        v3_2.putString("existClue", v1_4.toString());
        v0_1.putExtra("content", v3_2);
        v0_1.setFlags(805306368);
        p2.startActivity(v0_1);
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        com.yunkelib.common.utils.YunKeLog.e("企业服务 -- 调用服务 -- AWeiTaService");
        if (p4 == 0) {
            p4 = new android.content.Intent();
        }
        com.yunkelib.push.NotificationUtil.startNotification(this);
        try {
            p4.getStringExtra("number");
            Exception v0_2 = p4.getStringExtra("message").split("e0aa92d");
        } catch (Exception v0_4) {
            com.yunkelib.third.ExceptionUtils.printStackTrace(v0_4);
            com.yunkelib.push.NotificationUtil.stopNotioncation(this);
            return super.onStartCommand(p4, p5, p6);
        }
        if ((v0_2 == null) || (v0_2.length < 16)) {
            com.yunkelib.push.NotificationUtil.stopNotioncation(this);
            return super.onStartCommand(p4, p5, p6);
        } else {
            Exception v1_3 = v0_2[15];
            Exception v0_3 = v0_2[11];
            if ((android.text.TextUtils.isEmpty(v1_3)) || ((v0_3 == null) || (!v0_3.equals("1")))) {
                com.yunkelib.push.NotificationUtil.stopNotioncation(this);
                return super.onStartCommand(p4, p5, p6);
            } else {
                com.yunke.enterprisep.module_phone.service.AWeiTaService.startCallresult(this.getApplicationContext(), v1_3, v0_3);
                com.yunkelib.push.NotificationUtil.stopNotioncation(this);
                return super.onStartCommand(p4, p5, p6);
            }
        }
    }
}
