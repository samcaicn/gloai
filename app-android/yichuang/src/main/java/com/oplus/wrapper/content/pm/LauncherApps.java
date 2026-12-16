package com.oplus.wrapper.content.pm;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.pm.LauncherApps;
import android.os.Bundle;
import android.os.UserHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LauncherApps {
    private final android.content.pm.LauncherApps mTarget;

    public LauncherApps(android.content.pm.LauncherApps target) {
        this.mTarget = target;
    }

    public PendingIntent getMainActivityLaunchIntent(ComponentName component, Bundle startActivityOptions, UserHandle user) {
        return this.mTarget.getMainActivityLaunchIntent(component, startActivityOptions, user);
    }

    public AppUsageLimit getAppUsageLimit(String packageName, UserHandle user) {
        return new AppUsageLimit(this.mTarget.getAppUsageLimit(packageName, user));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class AppUsageLimit {
        private final LauncherApps.AppUsageLimit mTarget;

        public AppUsageLimit(LauncherApps.AppUsageLimit target) {
            this.mTarget = target;
        }

        public long getTotalUsageLimit() {
            return this.mTarget.getTotalUsageLimit();
        }

        public long getUsageRemaining() {
            return this.mTarget.getUsageRemaining();
        }
    }
}
