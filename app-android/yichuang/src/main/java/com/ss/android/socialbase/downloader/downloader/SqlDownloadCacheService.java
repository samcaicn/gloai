package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.volcengine.zeus.service.PluginService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SqlDownloadCacheService extends PluginService {
    private static final String TAG = "SqlDownloadCacheService";

    public static void startServiceAndBind(Context context, ServiceConnection serviceConnection) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ServiceConnection serviceConnection2 = (ServiceConnection) ZeusTransformUtils.wrapperContextForParams(serviceConnection, ServiceConnection.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            try {
                Intent intent = new Intent(context2, (Class<?>) SqlDownloadCacheService.class);
                if (serviceConnection2 != null) {
                    ZeusTransformUtils.bindService(context2, intent, serviceConnection2, 1, "com.byted.broadcast.lite");
                }
                ZeusTransformUtils.startService(context2, intent, "com.byted.broadcast.lite");
            } catch (Throwable th) {
                Logger.w(TAG, "startServiceAndBind fail", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        DownloadComponentManager.setAppContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public IBinder onBind(Intent intent) {
        ISqlDownloadCache iSqlDownloadCache;
        IDownloadCache downloadCache = DownloadComponentManager.getDownloadCache();
        if (ZeusTransformUtils.instanceOf(downloadCache, DefaultDownloadCache.class)) {
            iSqlDownloadCache = ((DefaultDownloadCache) ZeusTransformUtils.preCheckCast(downloadCache, DefaultDownloadCache.class, "com.byted.broadcast.lite")).getSqlDownloadCache();
        } else {
            iSqlDownloadCache = ZeusTransformUtils.instanceOf(downloadCache, ISqlDownloadCache.class) ? (ISqlDownloadCache) ZeusTransformUtils.preCheckCast(downloadCache, ISqlDownloadCache.class, "com.byted.broadcast.lite") : null;
        }
        if (ZeusTransformUtils.instanceOf(iSqlDownloadCache, IBinder.class)) {
            return (IBinder) ZeusTransformUtils.preCheckCast(iSqlDownloadCache, IBinder.class, "com.byted.broadcast.lite");
        }
        return new Binder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int onStartCommand(Intent intent, int i, int i2) {
        int onStartCommand = super/*android.app.Service*/.onStartCommand(intent, i, i2);
        if (DownloadComponentManager.notAutoRebootService()) {
            return 2;
        }
        return onStartCommand;
    }
}
