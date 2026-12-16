package WV;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0587Wq {
    public static Object a(Future future) {
        future.isDone();
        return KW.a(future);
    }

    public static C2147wv b(Object obj) {
        if (obj == null) {
            return C2147wv.b;
        }
        return new C2147wv(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.q, WV.pz, java.lang.Object, java.lang.Runnable] */
    public static InterfaceFutureC1704pz c(InterfaceFutureC1704pz interfaceFutureC1704pz) {
        if (interfaceFutureC1704pz.isDone()) {
            return interfaceFutureC1704pz;
        }
        ?? obj = new Object();
        obj.e = interfaceFutureC1704pz;
        interfaceFutureC1704pz.a(obj, EnumC0295Lj.a);
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.p, WV.H, java.lang.Runnable, WV.F] */
    public static F d(InterfaceFutureC1704pz interfaceFutureC1704pz, InterfaceC0940e4 interfaceC0940e4, Executor executor) {
        int i = H.g;
        ?? h = new H(interfaceFutureC1704pz, interfaceC0940e4);
        if (executor != EnumC0295Lj.a) {
            executor = new XD(executor, h);
        }
        interfaceFutureC1704pz.a(h, executor);
        return h;
    }
}
