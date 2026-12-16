package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.os.IBinder;
import android.os.ServiceManager;
import com.android.net.module.util.PermissionUtils;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class NetworkStack {

    @SystemApi
    public static final String PERMISSION_MAINLINE_NETWORK_STACK = "android.permission.MAINLINE_NETWORK_STACK";
    private static volatile IBinder sMockService;

    @SystemApi
    public static IBinder getService() {
        IBinder mockService = sMockService;
        return mockService != null ? mockService : ServiceManager.getService("network_stack");
    }

    public static void setServiceForTest(IBinder mockService) {
        sMockService = mockService;
    }

    private NetworkStack() {
    }

    @Deprecated
    public static void checkNetworkStackPermission(Context context) {
        PermissionUtils.enforceNetworkStackPermission(context);
    }

    @Deprecated
    public static void checkNetworkStackPermissionOr(Context context, String... otherPermissions) {
        PermissionUtils.enforceNetworkStackPermissionOr(context, otherPermissions);
    }
}
