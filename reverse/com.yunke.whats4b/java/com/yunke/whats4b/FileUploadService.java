package com.yunke.whats4b;
public class FileUploadService extends android.app.IntentService {

    public FileUploadService()
    {
        super("FileUploadService");
        return;
    }

    public static void start(android.content.Context p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.whats4b.FileUploadService);
        if (android.os.Build$VERSION.SDK_INT < 26) {
            p3.startService(v0_1);
        } else {
            p3.startForegroundService(v0_1);
        }
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        return;
    }

    protected void onHandleIntent(android.content.Intent p1)
    {
        return;
    }
}
