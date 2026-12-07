package com.yunke.common;
public class ExcLogService extends android.app.IntentService {
    private static final String a = "extra_log";

    public ExcLogService()
    {
        super("ExcLogService");
        return;
    }

    private String a()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
        String v1_2 = java.io.File.separator;
        v0_1.append(v1_2);
        v0_1.append("Android");
        v0_1.append(v1_2);
        v0_1.append("yunke");
        v0_1.append(v1_2);
        v0_1.append("com.yunke.info");
        v0_1.append(v1_2);
        v0_1.append("yunke_helper_execute");
        v0_1.append(v1_2);
        return v0_1.toString();
    }

    private String b(String p5)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.w(com.yunke.common.net.d.h(), "jd.com")) {
            String v0_8 = new StringBuilder();
            v0_8.append(com.yunke.common.utils.encryption.a.e().c(p5.getBytes()));
            v0_8.append("\r\n\r\n");
            p5 = v0_8.toString();
        }
        String v0_3 = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        String v1_6 = new StringBuilder();
        v1_6.append("yunke-helper-exc-");
        v1_6.append(v0_3);
        v1_6.append(".log");
        String v0_5 = v1_6.toString();
        if (android.os.Environment.getExternalStorageState().equals("mounted")) {
            String v1_9 = this.a();
            java.io.FileOutputStream v2_4 = new java.io.File(v1_9);
            if (!v2_4.exists()) {
                v2_4.mkdirs();
            }
            int v3_2 = new StringBuilder();
            v3_2.append(v1_9);
            v3_2.append(v0_5);
            java.io.FileOutputStream v2_6 = new java.io.FileOutputStream(v3_2.toString(), 1);
            v2_6.write(p5.getBytes());
            v2_6.flush();
            v2_6.close();
        }
        return v0_5;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.common.utils.x.d(this);
        return;
    }

    protected void onHandleIntent(android.content.Intent p4)
    {
        try {
            if (p4 != null) {
                String v4_2 = p4.getStringExtra("extra_log");
                if (!android.text.TextUtils.isEmpty(v4_2)) {
                    String v1_1 = new java.text.SimpleDateFormat("MM-dd HH:mm:ss").format(new java.util.Date());
                    StringBuilder v2_3 = new StringBuilder();
                    v2_3.append("\n");
                    v2_3.append(v1_1);
                    v2_3.append("\n");
                    v2_3.append(v4_2);
                    v2_3.append("\n");
                    this.b(v2_3.toString());
                }
            }
        } catch (Exception) {
        }
        return;
    }
}
