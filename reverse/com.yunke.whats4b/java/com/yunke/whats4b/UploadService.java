package com.yunke.whats4b;
public class UploadService {
    private static final String TAG = "UploadService";
    private static com.yunke.whats4b.UploadService instance;
    String callerTag;

    private UploadService()
    {
        this.callerTag = 0;
        return;
    }

    public static declared_synchronized com.yunke.whats4b.UploadService getInstance()
    {
        try {
            if (com.yunke.whats4b.UploadService.instance == null) {
                com.yunke.whats4b.UploadService.instance = new com.yunke.whats4b.UploadService();
            }
        } catch (com.yunke.whats4b.UploadService v1_3) {
            throw v1_3;
        }
        return com.yunke.whats4b.UploadService.instance;
    }

    public void onStart(android.content.Intent p5)
    {
        if (p5 == null) {
            com.yunke.util.YunkeLog.e("UploadService", "sip call intercept UploadService.onStartCommand: invalid intent.");
        } else {
            String v1 = p5.getAction();
            com.yunke.util.YunkeLog.i("UploadService", new StringBuilder().append("sip call intercept UploadService.onStartCommand: action=").append(v1).toString());
            if (!android.text.TextUtils.isEmpty(v1)) {
                android.os.Bundle v5_2 = p5.getBundleExtra("mydb.upload.para");
                v1.hashCode();
                if ((v1.equals("mydb.upload.yunyin_record")) || (v1.equals("mydb.compress.yunyin_record"))) {
                    this.callerTag = "MyDBCall";
                } else {
                    this.callerTag = "Weixin";
                }
                new com.yunke.whats4b.UploadService$1(this, v1, v5_2).start();
            }
        }
        return;
    }
}
