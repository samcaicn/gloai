package android.app;

import android.app.LoadedApk;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.content.pm.ApplicationInfo;
import android.content.res.IResourcesImplExt;
import android.os.Handler;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface ILoadedApkExt {
    default boolean checkUnregisterReceiver(Context context) {
        return false;
    }

    default void preMakePaths(ApplicationInfo aInfo, List<String> outZipPaths) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface IStaticExt {
        default void modifyResourcesInGetResources(IResourcesImplExt resourcesImplExt, String packageName) {
        }

        default void addPathInMakePaths(ActivityThread activityThread, ApplicationInfo aInfo, List<String> outZipPaths) {
        }

        default String innerReceiverToString(LoadedApk.ReceiverDispatcher receiverDispatcher) {
            return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
        }

        default boolean beforeOnReceiveInArgsRunnable(LoadedApk.ReceiverDispatcher.Args args, boolean ordered, Intent intent) {
            return ordered;
        }

        default void afterOnReceiveInArgsRunnable(LoadedApk.ReceiverDispatcher.Args args, boolean ordered, Intent intent, boolean hasOplusQueueFlag) {
        }

        default void inExceptionOnReceiveInArgsRunnable(LoadedApk.ReceiverDispatcher.Args args, Intent intent, boolean hasOplusQueueFlag) {
        }

        default void onPerformReceiveWithIntentNonNull(LoadedApk.ReceiverDispatcher.Args args, boolean ordered, Intent intent) {
        }

        default void activityThreadHandlerOnServiceDispatcherConnected(Handler activityThread, ComponentName name, Runnable runConnection) {
        }
    }
}
