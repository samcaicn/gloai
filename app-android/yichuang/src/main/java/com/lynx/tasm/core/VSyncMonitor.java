package com.lynx.tasm.core;

import android.view.Choreographer;
import android.view.WindowManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VSyncMonitor {
    private static WeakReference<WindowManager> a;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnVSync(long j, long j2, long j3);

    public static void a(WindowManager windowManager) {
        a = new WeakReference<>((WindowManager) ZeusTransformUtils.wrapperContextForParams(windowManager, WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void request(final long j) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.lynx.tasm.core.VSyncMonitor.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j2) {
                VSyncMonitor.nativeOnVSync(j, j2, j2 + (VSyncMonitor.a.get() != null ? (long) (1.0E9d / ((WindowManager) ZeusTransformUtils.preCheckCast(VSyncMonitor.a.get(), WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDefaultDisplay().getRefreshRate()) : 16666666L));
            }
        });
    }
}
