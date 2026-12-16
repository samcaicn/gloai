package com.oplus.module.testsuite;

import android.os.Bundle;
import com.oplus.module.loader.Module;
import com.oplus.module.testsuite.TestInterface;
import java.util.Collections;
import java.util.List;
import system.ext.module.loader.ModuleLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class TestSuite {
    public List<String> call() {
        TestInterface testsuite = (TestInterface) ModuleLoader.type(TestInterface.class).module(Module.TEST_BASE).base(this).create();
        if (testsuite != null) {
            return testsuite.testIntf();
        }
        return Collections.emptyList();
    }

    public Bundle callInner(Bundle bundle) {
        TestInterface.Inner testsuite = (TestInterface.Inner) ModuleLoader.type(TestInterface.Inner.class).module(Module.TEST_BASE).base(this).create();
        if (testsuite != null) {
            return testsuite.testInner(bundle);
        }
        return new Bundle();
    }
}
