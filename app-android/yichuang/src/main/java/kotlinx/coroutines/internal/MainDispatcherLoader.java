package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: MainDispatchers.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/internal/MainDispatcherLoader;", "", "()V", "FAST_SERVICE_LOADER_ENABLED", "", "dispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "loadMainDispatcher", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.internal.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MainDispatcherLoader {
    public static final MainCoroutineDispatcher a;
    public static final MainDispatcherLoader b;
    private static final boolean c;

    static {
        MainDispatcherLoader mainDispatcherLoader = new MainDispatcherLoader();
        b = mainDispatcherLoader;
        c = t.a("kotlinx.coroutines.fast.service.loader", true);
        a = mainDispatcherLoader.a();
    }

    private MainDispatcherLoader() {
    }

    private final MainCoroutineDispatcher a() {
        Object next;
        MainCoroutineDispatcher a2;
        try {
            List<MainDispatcherFactory> a3 = c ? FastServiceLoader.a.a() : kotlin.sequences.h.g(kotlin.sequences.h.a(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) ZeusTransformUtils.preCheckCast(next, MainDispatcherFactory.class, "com.byted.broadcast.lite")).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((MainDispatcherFactory) ZeusTransformUtils.preCheckCast(next2, MainDispatcherFactory.class, "com.byted.broadcast.lite")).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) ZeusTransformUtils.preCheckCast(next, MainDispatcherFactory.class, "com.byted.broadcast.lite");
            return (mainDispatcherFactory == null || (a2 = m.a(mainDispatcherFactory, a3)) == null) ? (MainCoroutineDispatcher) ZeusTransformUtils.preCheckCast(m.a(null, null, 3, null), MainCoroutineDispatcher.class, "com.byted.broadcast.lite") : a2;
        } catch (Throwable th) {
            return (MainCoroutineDispatcher) ZeusTransformUtils.preCheckCast(m.a(th, null, 2, null), MainCoroutineDispatcher.class, "com.byted.broadcast.lite");
        }
    }
}
