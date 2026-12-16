package com.oplus.app.backup;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRestoreParams {
    final int flags;
    final String packageName;
    final int restoreType;
    final List<String> srcDirs;
    final int userId;

    private OplusRestoreParams(Builder builder) {
        this.userId = builder.userId;
        this.srcDirs = new ArrayList(builder.srcDirs);
        this.packageName = builder.packageName;
        this.restoreType = builder.restoreType;
        this.flags = builder.flags;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private int flags;
        private String packageName;
        private int restoreType;
        private List<String> srcDirs;
        private int userId;

        public Builder setUserId(int userId) {
            this.userId = userId;
            return this;
        }

        public Builder setSrcDirs(List<String> srcDirs) {
            this.srcDirs = srcDirs;
            return this;
        }

        public Builder setPackageName(String packageName) {
            this.packageName = packageName;
            return this;
        }

        public Builder setRestoreType(int restoreType) {
            this.restoreType = restoreType;
            return this;
        }

        public Builder setFlags(int flags) {
            this.flags = flags;
            return this;
        }

        public OplusRestoreParams build() {
            if (this.srcDirs == null || this.packageName == null) {
                throw new IllegalStateException("srcDirs or packageName could not be null");
            }
            return new OplusRestoreParams(this);
        }
    }
}
