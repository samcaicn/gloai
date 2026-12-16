package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.build.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ResettersForTesting {
    private static final LinkedHashSet<Runnable> sClassResetters;
    private static boolean sMethodMode;
    private static final LinkedHashSet<Runnable> sMethodResetters;

    static {
        sClassResetters = BuildConfig.IS_FOR_TEST ? new LinkedHashSet<>() : null;
        sMethodResetters = BuildConfig.IS_FOR_TEST ? new LinkedHashSet<>() : null;
    }

    public static void register(Runnable runnable) {
        if (!BuildConfig.IS_FOR_TEST) {
            return;
        }
        if (sMethodMode) {
            sMethodResetters.add(runnable);
        } else {
            sClassResetters.add(runnable);
        }
    }

    private static void flushResetters(LinkedHashSet activeSet) {
        ArrayList<Runnable> resetters = new ArrayList<>(activeSet);
        activeSet.clear();
        Collections.reverse(resetters);
        Iterator<Runnable> it = resetters.iterator();
        while (it.hasNext()) {
            Runnable resetter = it.next();
            resetter.run();
        }
    }

    public static void onAfterMethod() {
        flushResetters(sMethodResetters);
    }

    public static void onAfterClass() {
        flushResetters(sClassResetters);
        sMethodMode = false;
    }

    public static void setMethodMode() {
        sMethodMode = true;
    }
}
