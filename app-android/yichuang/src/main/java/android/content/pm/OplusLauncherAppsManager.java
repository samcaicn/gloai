package android.content.pm;

import android.content.pm.ILauncherApps;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.util.Log;
import android.util.Singleton;
import android.util.Slog;
import com.android.server.pm.IOplusLauncherAppsManager;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusLauncherAppsManager {
    private static final Singleton<IOplusLauncherAppsManager> IOplusAudioManagerSingleton = new Singleton<IOplusLauncherAppsManager>() { // from class: android.content.pm.OplusLauncherAppsManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusLauncherAppsManager m64create() {
            try {
                ILauncherApps launcherApps = ILauncherApps.Stub.asInterface(ServiceManager.getService("launcherapps"));
                IBinder extbinder = launcherApps.asBinder().getExtension();
                return IOplusLauncherAppsManager.Stub.asInterface(extbinder);
            } catch (Exception e) {
                Slog.e(OplusLauncherAppsManager.TAG, "create IOplusLauncherAppsManager singleton failed: " + e.getMessage());
                return null;
            }
        }
    };
    private static final String TAG = "OplusLauncherAppsManager";

    private OplusLauncherAppsManager() {
    }

    private static IOplusLauncherAppsManager getService() {
        return (IOplusLauncherAppsManager) IOplusAudioManagerSingleton.get();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final OplusLauncherAppsManager INSTANCE = new OplusLauncherAppsManager();

        private LazyHolder() {
        }
    }

    public static OplusLauncherAppsManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void startShortcut(String packageName, String shortcutId, Rect sourceBounds, Bundle startActivityOptions, UserHandle user) {
        if (packageName == null || shortcutId == null || user == null) {
            Slog.e(TAG, "some params are null, return");
            return;
        }
        if (getService() == null) {
            Slog.w(TAG, "startShortcut failed because service has not been created");
            return;
        }
        try {
            getService().startShortcut(packageName, shortcutId, sourceBounds, startActivityOptions, user);
        } catch (RemoteException e) {
            Log.e(TAG, "startShortcut failed " + e.getMessage());
        }
    }

    public ShortcutInfo getShortcuts(String packageName, ArrayList<String> shortcutIds, UserHandle user) {
        if (getService() != null) {
            try {
                return getService().getShortcuts(packageName, shortcutIds, user);
            } catch (RemoteException e) {
                Log.e(TAG, "getShortcuts failed " + e.getMessage());
                return null;
            }
        }
        Slog.w(TAG, "getShortcuts failed because service has not been created");
        return null;
    }
}
