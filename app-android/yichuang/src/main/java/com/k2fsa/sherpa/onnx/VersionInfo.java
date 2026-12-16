package com.k2fsa.sherpa.onnx;

import l.m.b.d;

/* compiled from: VersionInfo.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class VersionInfo {
    public static final Companion Companion = new Companion(null);

    /* compiled from: VersionInfo.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(d dVar) {
            this();
        }

        public final String getGitDate() {
            return getGitDate2();
        }

        public final native String getGitDate2();

        public final String getGitSha1() {
            return getGitSha12();
        }

        public final native String getGitSha12();

        public final String getVersion() {
            return getVersionStr2();
        }

        public final native String getVersionStr2();
    }

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }
}
