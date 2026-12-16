package com.android.internal.os;

import com.oplus.reflect.MethodParams;
import com.oplus.reflect.RefClass;
import com.oplus.reflect.RefConstructor;
import com.oplus.reflect.RefStaticMethod;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class RuntimeInitExtPlugin {
    public static Class<?> TYPE = RefClass.load((Class<?>) RuntimeInitExtPlugin.class, "com.android.internal.os.RuntimeInitExtImpl");
    public static RefConstructor<IRuntimeInitExt> constructor;

    @MethodParams({ClassLoader.class})
    public static RefStaticMethod<Void> preload;
}
