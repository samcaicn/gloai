package com.lynx.devtoolwrapper;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxInspectorManager {
    private WeakReference<a> a;

    private native long nativeCreateInspectorManager(LynxInspectorManager lynxInspectorManager);

    private native void nativeDestroy(long j);

    private native long nativeGetFirstPerfContainer(long j);

    private native long nativeGetTemplateApiDefaultProcessor(long j);

    private native long nativeGetTemplateApiProcessorMap(long j);

    private native void nativeOnTASMCreated(long j, long j2);

    private native void nativeRunJavaTaskOnJsLoop(long j, Runnable runnable, int i);

    private native void nativeRunOnJSThread(long j, long j2);

    private native void nativeSetLynxEnv(long j, String str, boolean z);

    public void call(String str, String str2) {
        if (this.a.get() != null) {
            ((a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).call(str, str2);
        }
    }

    public void sendConsoleMessage(String str, int i, long j) {
        if (this.a.get() != null) {
            ((a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, i, j);
        }
    }

    public static void onJavaTaskCalled(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    public long getJavascriptDebugger() {
        if (this.a.get() != null) {
            return ((a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
        }
        return 0L;
    }

    public long getLepusDebugger(String str) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            return aVar.b(str);
        }
        return 0L;
    }

    public long createInspectorRuntimeManager() {
        if (LynxEnv.e().l() && LynxEnv.e().m() && this.a.get() != null) {
            return ((a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
        }
        return 0L;
    }

    public long getLynxDevtoolFunction(int i) {
        if (this.a.get() != null) {
            return ((a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i);
        }
        return 0L;
    }
}
