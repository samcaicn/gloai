package android.app;

import android.app.IOplusAppOpsResourcesManager;
import android.os.IBinder;
import android.os.PackageTagsList;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Singleton;
import android.util.Slog;
import com.android.internal.app.IAppOpsService;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAppOpsResourcesManager {
    private static final Singleton<IOplusAppOpsResourcesManager> IOplusAppOpsResourcesManagerSingleton = new Singleton<IOplusAppOpsResourcesManager>() { // from class: android.app.OplusAppOpsResourcesManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusAppOpsResourcesManager m13create() {
            try {
                IAppOpsService aos = IAppOpsService.Stub.asInterface(ServiceManager.getService("appops"));
                IBinder b = aos.asBinder().getExtension();
                Slog.d(OplusAppOpsResourcesManager.TAG, "get aos extension: " + b);
                return IOplusAppOpsResourcesManager.Stub.asInterface(b);
            } catch (Exception e) {
                Slog.e(OplusAppOpsResourcesManager.TAG, "create OplusAppOpsManagerServiceEnhance singleton failed: " + e.getMessage());
                return null;
            }
        }
    };
    private static final String TAG = "OplusAppOpsResourcesManager";

    private static IOplusAppOpsResourcesManager getService() {
        return (IOplusAppOpsResourcesManager) IOplusAppOpsResourcesManagerSingleton.get();
    }

    public List<String> readCustomizedAppOps(int opcode) throws RemoteException {
        if (getService() != null) {
            return getService().readCustomizedAppOps(opcode);
        }
        Slog.w(TAG, "readCustomizedAppOps failed because service has not been created");
        return null;
    }

    public void setUserRestriction(int code, boolean restricted, IBinder token, Map<String, ? extends Set<String>> exceptionPackages) {
        if (getService() != null) {
            try {
                PackageTagsList list = new PackageTagsList.Builder().add(exceptionPackages).build();
                getService().setUserRestriction(code, restricted, token, list);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "setUserRestriction failed because service has not been created");
    }

    public void setUidMode(String appOp, int uid, int mode) {
        if (getService() != null) {
            try {
                getService().setUidMode(appOp, uid, mode);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "setUidMode failed because service has not been created");
    }

    public void setMode(int code, int uid, String packageName, int mode) {
        if (getService() != null) {
            try {
                getService().setMode(code, uid, packageName, mode);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "setMode failed because service has not been created");
    }
}
