package com.yunke.versioncontrol.receiver;
public class BootReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "BootReceiver";

    public BootReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if ((p3 != null) && ("android.intent.action.BOOT_COMPLETED".equals(p3.getAction()))) {
            com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.receiver.BootReceiver.TAG, "boot completed, watch periodic work");
            com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.watchAsync(p2);
        }
        return;
    }
}
