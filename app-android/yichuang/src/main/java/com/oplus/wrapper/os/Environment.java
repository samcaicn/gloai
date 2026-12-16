package com.oplus.wrapper.os;

import android.os.Environment;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Environment {
    public static File getVendorDirectory() {
        return android.os.Environment.getVendorDirectory();
    }

    public static File getDataMiscDirectory() {
        return android.os.Environment.getDataMiscDirectory();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class UserEnvironment {
        private final Environment.UserEnvironment mUserEnvironment;

        public UserEnvironment(int userId) {
            this.mUserEnvironment = new Environment.UserEnvironment(userId);
        }

        public File getExternalStorageDirectory() {
            return this.mUserEnvironment.getExternalStorageDirectory();
        }

        public static String getDataDirectoryPath() {
            return android.os.Environment.getDataDirectoryPath();
        }
    }
}
