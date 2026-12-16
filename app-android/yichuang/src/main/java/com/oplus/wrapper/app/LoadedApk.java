package com.oplus.wrapper.app;

import android.content.pm.ApplicationInfo;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LoadedApk {
    private LoadedApk() {
    }

    @Deprecated
    public static void makePaths(android.app.ActivityThread activityThread, boolean isBundledApp, ApplicationInfo aInfo, List<String> outZipPaths, List<String> outLibPaths) {
        android.app.LoadedApk.makePaths(activityThread, isBundledApp, aInfo, outZipPaths, outLibPaths);
    }

    public static void makePathsNew(ActivityThread activityThread, boolean isBundledApp, ApplicationInfo aInfo, List<String> outZipPaths, List<String> outLibPaths) {
        android.app.LoadedApk.makePaths(activityThread.getActivityThread(), isBundledApp, aInfo, outZipPaths, outLibPaths);
    }
}
