package com.lynx.tasm.provider;

import android.content.Context;
import com.lynx.tasm.core.JSProxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class CanvasProvider {
    public abstract long a(String str, Long l, boolean z, JSProxy jSProxy, int i);

    public abstract void a(Context context);

    public abstract void a(Long l);

    public abstract boolean a(boolean z);

    public abstract void b(Long l);

    public abstract void executeRunnableCalledOnJSThread(Runnable runnable);

    public native void nativeCallRunnableInstanceOnJSThread(Runnable runnable, int i);

    public native boolean nativeInit(boolean z);

    public native void nativeRunOnJSThread(Runnable runnable);

    public abstract void onJSException(String str);

    public abstract String onPreloadEffectModuleFromJS();

    public abstract boolean onValidateEffectFromJS();

    public abstract boolean setupHeliumApp(long j, long[] jArr);
}
