package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ThreadedRenderer {
    public static final int EGL_CONTEXT_PRIORITY_HIGH_IMG = getEglContextPriorityHighImg();

    private ThreadedRenderer() {
    }

    private static int getEglContextPriorityHighImg() {
        return android.view.ThreadedRenderer.EGL_CONTEXT_PRIORITY_HIGH_IMG;
    }

    public static void setContextPriority(int priority) {
        android.view.ThreadedRenderer.setContextPriority(priority);
    }
}
