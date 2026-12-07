package com.yunke.helper.umeng;
public class PushService extends com.umeng.message.UmengMessageService {
    android.os.PowerManager$WakeLock b;

    public PushService()
    {
        this.b = 0;
        return;
    }

    private void a()
    {
        if (this.b == null) {
            android.os.PowerManager$WakeLock v0_4 = ((android.os.PowerManager) this.getSystemService("power")).newWakeLock(1, "CallLogService");
            this.b = v0_4;
            if (v0_4 != null) {
                v0_4.acquire();
            }
        }
        return;
    }

    private void b()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_0.release();
            this.b = 0;
        }
        return;
    }

    public void onCreate()
    {
        this.a();
        super.onCreate();
        return;
    }

    public void onDestroy()
    {
        this.b();
        super.onDestroy();
        return;
    }

    public void onMessage(android.content.Context p4, android.content.Intent p5)
    {
        try {
            com.umeng.message.UTrack v5_2 = p5.getStringExtra("body");
            String v1_2 = new StringBuilder();
            v1_2.append("received umeng message in PushService : ");
            v1_2.append(v5_2);
            com.yunke.util.j.c("wxz", v1_2.toString());
            com.yunke.helper.umeng.a.f(p4, v5_2);
            com.umeng.message.UTrack.getInstance(this.getApplicationContext()).trackMsgClick(new com.umeng.message.entity.UMessage(new org.json.JSONObject(v5_2)));
        } catch (Exception) {
        }
        return;
    }
}
