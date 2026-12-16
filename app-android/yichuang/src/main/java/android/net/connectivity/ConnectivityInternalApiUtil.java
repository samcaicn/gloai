package android.net.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.RoutingCoordinatorManager;
import android.os.IBinder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ConnectivityInternalApiUtil {
    public static IBinder getCompanionDeviceManagerProxyService(Context ctx) {
        ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(ConnectivityManager.class);
        return cm.getCompanionDeviceManagerProxyService();
    }

    public static RoutingCoordinatorManager getRoutingCoordinatorManager(Context ctx) {
        ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(ConnectivityManager.class);
        return cm.getRoutingCoordinatorManager();
    }
}
