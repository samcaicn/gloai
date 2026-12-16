package com.bytedance.android.live.recharge;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseWalletFlavorManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private static final ConcurrentHashMap<Class, InterfaceC0020a> a;

    /* compiled from: BaseWalletFlavorManager.java */
    /* renamed from: com.bytedance.android.live.recharge.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0020a<T> {
        T a();
    }

    static {
        ConcurrentHashMap<Class, InterfaceC0020a> concurrentHashMap = new ConcurrentHashMap<>();
        a = concurrentHashMap;
        new b().a(concurrentHashMap);
    }

    public static <T> T a(Class<T> cls) {
        InterfaceC0020a interfaceC0020a = (InterfaceC0020a) ZeusTransformUtils.preCheckCast(a.get(cls), InterfaceC0020a.class, "com.byted.broadcast.lite");
        if (interfaceC0020a != null) {
            return (T) interfaceC0020a.a();
        }
        return null;
    }
}
