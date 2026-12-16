package com.oplus.module.testsuite;

import android.os.Bundle;
import android.util.Log;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface TestInterface {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Dummy implements TestInterface {
    }

    default List<String> testIntf() {
        Log.d("TestInterface", "TestInterface() default");
        return Collections.emptyList();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public interface Inner {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        public static class Dummy implements Inner {
        }

        default Bundle testInner(Bundle bundle) {
            Log.d("TestInterface", "TestInterface.Inner.test_inner()");
            return new Bundle();
        }
    }
}
