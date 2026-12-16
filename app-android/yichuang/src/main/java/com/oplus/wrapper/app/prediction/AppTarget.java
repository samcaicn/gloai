package com.oplus.wrapper.app.prediction;

import android.app.prediction.AppTarget;
import android.content.pm.ShortcutInfo;
import android.os.Parcelable;
import android.os.UserHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppTarget {
    private final android.app.prediction.AppTarget mAppTarget;

    public AppTarget(android.app.prediction.AppTarget appTarget) {
        this.mAppTarget = appTarget;
    }

    public android.app.prediction.AppTarget getAppTarget() {
        return this.mAppTarget;
    }

    public ShortcutInfo getShortcutInfo() {
        return this.mAppTarget.getShortcutInfo();
    }

    public String getClassName() {
        return this.mAppTarget.getClassName();
    }

    public String getPackageName() {
        return this.mAppTarget.getPackageName();
    }

    public UserHandle getUser() {
        return this.mAppTarget.getUser();
    }

    public Parcelable getParcelable() {
        return this.mAppTarget;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private final AppTarget.Builder mAppTargetBuilder;

        public Builder(AppTargetId id, String packageName, UserHandle user) {
            this.mAppTargetBuilder = new AppTarget.Builder(id.getAppTargetId(), packageName, user);
        }

        public AppTarget build() {
            return new AppTarget(this.mAppTargetBuilder.build());
        }

        public Builder setClassName(String className) {
            this.mAppTargetBuilder.setClassName(className);
            return this;
        }
    }
}
