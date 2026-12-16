package com.lynx.component.svg.a;

import android.graphics.Canvas;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: CanvasLegacy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class b {
    static final int a;
    private static final Method b;

    static {
        try {
            a = ((Integer) ZeusTransformUtils.preCheckCast(Canvas.class.getField("MATRIX_SAVE_FLAG").get(null), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            b = Canvas.class.getMethod("save", Integer.TYPE);
        } catch (Throwable th) {
            throw a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Canvas canvas, int i) {
        try {
            b.invoke(canvas, Integer.valueOf(i));
        } catch (Throwable th) {
            throw a(th);
        }
    }

    private static RuntimeException a(Throwable th) {
        Objects.requireNonNull(th, "t");
        return (RuntimeException) ZeusTransformUtils.preCheckCast(b(th), RuntimeException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private static <T extends Throwable> T b(Throwable th) throws Throwable {
        throw th;
    }
}
