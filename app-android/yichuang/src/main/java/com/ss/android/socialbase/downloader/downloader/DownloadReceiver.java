package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationService;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadReceiver extends PluginBroadcastReceiver {
    private static final String TAG = "DownloadReceiver";

    public void onReceive(Context context, Intent intent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (Logger.debug()) {
                Logger.v(TAG, "Received broadcast intent for android.net.conn.CONNECTIVITY_CHANGE");
            }
            autoRefreshUnsuccessDownloadTask(context2, action);
        } else if (action.equals("android.intent.action.MEDIA_UNMOUNTED") || action.equals("android.intent.action.MEDIA_REMOVED") || action.equals("android.intent.action.MEDIA_BAD_REMOVAL") || action.equals("android.intent.action.MEDIA_EJECT")) {
            forceStopAllDownloadTask(context2, action);
        }
    }

    private void autoRefreshUnsuccessDownloadTask(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (DownloadComponentManager.needAutoRefreshUnSuccessTask()) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable(this, context2, str) { // from class: com.ss.android.socialbase.downloader.downloader.DownloadReceiver.1
                final /* synthetic */ DownloadReceiver this$0;
                final /* synthetic */ String val$action;
                final /* synthetic */ Context val$context;

                {
                    Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$context = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                    this.val$action = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent(this.val$context, (Class<?>) DownloadNotificationService.class);
                        intent.setAction(this.val$action);
                        ZeusTransformUtils.startService(this.val$context, intent, "com.byted.broadcast.lite");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }, 2000L);
        }
    }

    private void forceStopAllDownloadTask(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent(context2, (Class<?>) DownloadNotificationService.class);
            intent.setAction(str);
            ZeusTransformUtils.startService(context2, intent, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
