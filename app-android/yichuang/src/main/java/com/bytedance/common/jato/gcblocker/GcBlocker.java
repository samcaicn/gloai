package com.bytedance.common.jato.gcblocker;

import android.os.Build;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GcBlocker extends a {
    private static long a = 209715200;
    private static long b = 536870912;
    private final HashMap<String, Integer> c = new HashMap<>();

    private static native int nativeCreateToken(boolean z);

    private static native void nativeReleaseToken(int i);

    private static native void nativeRequestBlockGc(long j);

    private static native int nativeStartBlockGc(int i);

    private static native void nativeStopBlockGc(int i);

    @Override // com.bytedance.common.jato.gcblocker.a
    public void a(long j) {
        if (!a() || j <= 0 || j > 5000) {
            return;
        }
        nativeRequestBlockGc(j);
    }

    @Override // com.bytedance.common.jato.gcblocker.a
    public void a(String str) {
        if (a()) {
            synchronized (this.c) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.c.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (num == null) {
                    num = Integer.valueOf(nativeCreateToken(false));
                    this.c.put(str, num);
                }
                if (num != null && num.intValue() >= 0) {
                    nativeStartBlockGc(num.intValue());
                }
            }
        }
    }

    @Override // com.bytedance.common.jato.gcblocker.a
    public void b(String str) {
        synchronized (this.c) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.c.remove(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num != null && num.intValue() >= 0) {
                nativeStopBlockGc(num.intValue());
                nativeReleaseToken(num.intValue());
            }
        }
    }

    private static boolean a() {
        long j = Runtime.getRuntime().totalMemory();
        if (Build.VERSION.SDK_INT >= 29 && j >= b) {
            return true;
        }
        boolean z = j < a;
        if (!z) {
            Log.e("GcBlocker", "total memory over heap size limit: " + j);
        }
        return z;
    }
}
