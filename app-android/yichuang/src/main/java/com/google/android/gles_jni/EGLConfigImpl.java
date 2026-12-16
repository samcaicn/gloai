package com.google.android.gles_jni;

import javax.microedition.khronos.egl.EGLConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class EGLConfigImpl extends EGLConfig {
    private long mEGLConfig;

    EGLConfigImpl(long config) {
        this.mEGLConfig = config;
    }

    long get() {
        return this.mEGLConfig;
    }
}
