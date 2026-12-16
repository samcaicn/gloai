package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: TaskManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0003\u0018\u0000 )2\u00020\u0001:\u0002()B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0010JC\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182%\u0010\u0019\u001a!\u0012\u0017\u0012\u00150\u001bj\u0002`\u001c¢\u0006\f\b\u001d\u0012\b\b\u0013\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00120\u001aJ\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tJ\u000e\u0010\"\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010#\u001a\u00020\u0012J\u0016\u0010$\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0003J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100'R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/ss/ugc/effectplatform/task/TaskManager;", "", "needShutDown", "", "executor", "Lbytekn/foundation/concurrent/executor/ExecutorService;", "(ZLbytekn/foundation/concurrent/executor/ExecutorService;)V", "executingTask", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Lbytekn/foundation/task/ITask;", "getExecutor", "()Lbytekn/foundation/concurrent/executor/ExecutorService;", "setExecutor", "(Lbytekn/foundation/concurrent/executor/ExecutorService;)V", "interceptions", "Lbytekn/foundation/task/BaseInterceptor;", "addInterception", "", "name", "interceptor", "callInExecutor", "task", "onFinish", "Lkotlin/Function0;", "onException", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "exception", "cancelAllTask", "cancelTask", DBDefinition.TASK_ID, "commit", "destroy", "enableInterception", "isEnable", "getInterceptions", "", "Builder", "Companion", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class TaskManager {
    public static final b a = new b(null);
    private final c.a.a.b<String, c.a.f.a> b;
    private final c.a.a.b<String, c.a.f.c> c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1187d;

    /* renamed from: e, reason: collision with root package name */
    private c.a.b.b.b f1188e;

    private TaskManager(boolean z, c.a.b.b.b bVar) {
        c.a.b.b.b bVar2 = (c.a.b.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.a.b.b.b.class, "com.byted.broadcast.lite");
        this.f1187d = z;
        this.f1188e = bVar2;
        this.b = new c.a.a.b<>(false, 1, (kotlin.jvm.internal.g) null);
        this.c = new c.a.a.b<>(true);
    }

    public /* synthetic */ TaskManager(boolean z, c.a.b.b.b bVar, kotlin.jvm.internal.g gVar) {
        this(z, (c.a.b.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.a.b.b.b.class, "com.byted.broadcast.lite"));
    }

    public final void a(c.a.f.c cVar) {
        c.a.f.c task = (c.a.f.c) ZeusTransformUtils.wrapperContextForParams(cVar, c.a.f.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(task, "task");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.b.values(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((c.a.f.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.f.a.class, "com.byted.broadcast.lite")).a(task)) {
                z = true;
            }
        }
        if (ZeusTransformUtils.instanceOf(task, BaseTask.class)) {
            ((BaseTask) ZeusTransformUtils.preCheckCast(task, BaseTask.class, "com.byted.broadcast.lite")).h();
        }
        if (z) {
            return;
        }
        this.f1188e.execute((Runnable) ZeusTransformUtils.preCheckCast(new c(this, task), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: TaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"com/ss/ugc/effectplatform/task/TaskManager$commit$2", "Ljava/lang/Runnable;", "Lbytekn/foundation/concurrent/Runnable;", "run", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.r$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ TaskManager a;
        final /* synthetic */ c.a.f.c b;

        c(TaskManager taskManager, c.a.f.c cVar) {
            c.a.f.c cVar2 = (c.a.f.c) ZeusTransformUtils.wrapperContextForParams(cVar, c.a.f.c.class, "com.byted.broadcast.lite");
            this.a = taskManager;
            this.b = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((Map) ZeusTransformUtils.preCheckCast(this.a.c, Map.class, "com.byted.broadcast.lite")).put(this.b.a(), this.b);
            this.b.b();
            this.a.c.remove(this.b.a());
        }
    }

    /* compiled from: TaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/ss/ugc/effectplatform/task/TaskManager$Builder;", "", "()V", "executor", "Lbytekn/foundation/concurrent/executor/ExecutorService;", "getExecutor", "()Lbytekn/foundation/concurrent/executor/ExecutorService;", "setExecutor", "(Lbytekn/foundation/concurrent/executor/ExecutorService;)V", "needShutDown", "", "getNeedShutDown", "()Z", "setNeedShutDown", "(Z)V", "build", "Lcom/ss/ugc/effectplatform/task/TaskManager;", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.r$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private boolean a;
        private c.a.b.b.b b = (c.a.b.b.b) ZeusTransformUtils.preCheckCast(new c.a.b.b.a(), c.a.b.b.b.class, "com.byted.broadcast.lite");

        public final a a(c.a.b.b.b bVar) {
            c.a.b.b.b executor = (c.a.b.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.a.b.b.b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(executor, "executor");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b = executor;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final TaskManager a() {
            return new TaskManager(this.a, this.b, null);
        }
    }

    /* compiled from: TaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/TaskManager$Companion;", "", "()V", "getDefault", "Lcom/ss/ugc/effectplatform/task/TaskManager;", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.r$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
