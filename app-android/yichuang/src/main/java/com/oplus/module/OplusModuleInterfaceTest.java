package com.oplus.module;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OplusModuleInterfaceTest {
    public static final String TAG = OplusModuleInterfaceTest.class.getName();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Dummy implements OplusModuleInterfaceTest {
    }

    default void testOplusFrameworkIntf() {
        Log.d(TAG, "testOplusFrameworkIntf() default");
    }
}
