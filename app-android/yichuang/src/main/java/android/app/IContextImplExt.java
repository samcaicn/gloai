package android.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.storage.StorageManager;
import android.view.Display;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IContextImplExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface IStaticExt {
        default boolean hookStartServiceCommon(Context context, Intent service) {
            return false;
        }

        default void hookSetResources(Resources mResources, String mPackageName) {
        }

        default void checkExternalStorageStateMounted(String packageName) {
        }

        default void fixupDirIfNeed(File dir, StorageManager sm) {
        }

        default boolean checkUnregisterReceiver(Context context) {
            return false;
        }

        default void onRegisterReceiver() {
        }

        default void onBindService() {
        }

        default void onContentProvider() {
        }

        default Display getDisplayNoVerify(Context context) {
            return null;
        }
    }
}
