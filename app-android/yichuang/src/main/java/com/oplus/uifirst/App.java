package com.oplus.uifirst;

import android.os.UserHandle;

/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
class App {
    final String mPackageName;
    final int mUserId;

    App(String packageName, int uid) {
        this.mPackageName = packageName;
        this.mUserId = UserHandle.getUserId(uid);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static App obtain(String packageName, int uid) {
        return new App(packageName, uid);
    }

    public boolean equals(Object o) {
        if (!(o instanceof App)) {
            return false;
        }
        App app = (App) o;
        return this.mPackageName == null ? app.mUserId == this.mUserId && app.mPackageName == null : app.mUserId == this.mUserId && this.mPackageName.equals(app.mPackageName);
    }

    public int hashCode() {
        if (this.mPackageName == null) {
            return this.mUserId;
        }
        return this.mPackageName.hashCode() ^ this.mUserId;
    }

    public String toString() {
        return "App{ pkg:" + this.mPackageName + ", userId: " + this.mUserId + "}";
    }
}
