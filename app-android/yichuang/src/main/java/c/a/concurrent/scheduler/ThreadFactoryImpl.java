package c.a.concurrent.scheduler;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ThreadFactoryImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ThreadFactoryImpl;", "Ljava/util/concurrent/ThreadFactory;", "namePrefix", "", "(Ljava/lang/String;)V", "newThread", "Ljava/lang/Thread;", "runnable", "Ljava/lang/Runnable;", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.d.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ThreadFactoryImpl implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final a f224a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final g f225c = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f227a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: b, reason: collision with root package name */
    private final String f226b;

    public ThreadFactoryImpl(String str) {
        l.d(str, "namePrefix");
        this.f226b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(runnable2, "runnable");
        Thread newThread = f224a.a().newThread(runnable2);
        newThread.setName(this.f226b + ", " + newThread.getName());
        newThread.setDaemon(true);
        l.b(newThread, "factory\n            .new…emon = true\n            }");
        return newThread;
    }

    /* compiled from: ThreadFactoryImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ThreadFactoryImpl$Companion;", "", "()V", "factory", "Ljava/util/concurrent/ThreadFactory;", "kotlin.jvm.PlatformType", "getFactory", "()Ljava/util/concurrent/ThreadFactory;", "factory$delegate", "Lkotlin/Lazy;", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public final ThreadFactory a() {
            g gVar = ThreadFactoryImpl.f225c;
            a unused = ThreadFactoryImpl.f224a;
            return (ThreadFactory) ZeusTransformUtils.preCheckCast(gVar.a(), ThreadFactory.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: ThreadFactoryImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ThreadFactory;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<ThreadFactory> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f227a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadFactory invoke() {
            return Executors.defaultThreadFactory();
        }
    }
}
