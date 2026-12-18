package com.bytedance.android.livesdk;

import com.bytedance.android.live.m.a_.a;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ComponentInitHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static <T> void a(Class<T> cls, final String str) {
        if (LiveSdkInitHelper.isEnableServiceOpt()) {
            com.bytedance.android.live.m.a_.a.a(cls, new a.InterfaceC0015a() { // from class: com.bytedance.android.livesdk.-$$Lambda$a$MG8F6I4WHDFI4xYAVDFNVHT9bio
                @Override // com.bytedance.android.live.m.a_.a.InterfaceC0015a
                public final a.InterfaceC0015a.C0016a setup(a.InterfaceC0015a.C0016a c0016a) {
                    a.InterfaceC0015a.C0016a a;
                    a = a.a(str, c0016a);
                    return a;
                }
            });
        } else {
            a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a.InterfaceC0015a.C0016a a(String str, a.InterfaceC0015a.C0016a c0016a) {
        return c0016a.a(a(str));
    }

    private static <T> T a(String str) {
        try {
            return (T) JavaCalls.newEmptyInstanceOrThrow(ZeusTransformUtils.forName(str, "com.byted.broadcast.lite"));
        } catch (Exception e) {
            a("safeNewEmptyInstance " + str, e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Throwable] */
    private static void a(String str, Exception exc) {
        boolean instanceOf = ZeusTransformUtils.instanceOf(exc, InvocationTargetException.class);
        Exception exc2 = exc;
        if (instanceOf) {
            exc2 = ((InvocationTargetException) ZeusTransformUtils.preCheckCast(exc, InvocationTargetException.class, "com.byted.broadcast.lite")).getTargetException();
        }
        com.bytedance.android.live.core.b_.a.b("TTLiveSDKContext", str, exc2);
        com.bytedance.android.live.core.monitor.f.a(exc2, "TTLiveSDKContext" + str);
    }
}
