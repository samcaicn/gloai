package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SyncTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0016J\u0006\u0010\f\u001a\u00020\u0005J\u001e\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J&\u0010\u0012\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J#\u0010\u0017\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0014\u0010\u001b\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/ss/ugc/effectplatform/task/SyncTask;", "T", "", "()V", "mCanceled", "", "syncTaskListener", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/task/SyncTaskListener;", "cancel", "", "execute", "isCanceled", "onFailed", "syncTask", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onFinally", "onProgress", "progress", "", "totalSize", "", "onResponse", "response", "(Lcom/ss/ugc/effectplatform/task/SyncTask;Ljava/lang/Object;)V", "onStart", "setListener", "listener", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SyncTask<T> {
    private c.a.b.b<SyncTaskListener<T>> a = new c.a.b.b<>((Object) null);
    private boolean b;

    public void a() {
    }

    public final void a(SyncTask<T> syncTask) {
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        SyncTaskListener syncTaskListener = (SyncTaskListener) ZeusTransformUtils.preCheckCast(this.a.a(), SyncTaskListener.class, "com.byted.broadcast.lite");
        if (syncTaskListener != null) {
            syncTaskListener.a(syncTask);
        }
    }

    public final void b(SyncTask<T> syncTask) {
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        SyncTaskListener syncTaskListener = (SyncTaskListener) ZeusTransformUtils.preCheckCast(this.a.a(), SyncTaskListener.class, "com.byted.broadcast.lite");
        if (syncTaskListener != null) {
            syncTaskListener.b(syncTask);
        }
    }

    public void a(SyncTask<T> syncTask, T t) {
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        SyncTaskListener syncTaskListener = (SyncTaskListener) ZeusTransformUtils.preCheckCast(this.a.a(), SyncTaskListener.class, "com.byted.broadcast.lite");
        if (syncTaskListener != null) {
            syncTaskListener.a((SyncTask<SyncTask<T>>) syncTask, (SyncTask<T>) t);
        }
    }

    public void a(SyncTask<T> syncTask, ExceptionResult e2) {
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        kotlin.jvm.internal.l.d(e2, "e");
        SyncTaskListener syncTaskListener = (SyncTaskListener) ZeusTransformUtils.preCheckCast(this.a.a(), SyncTaskListener.class, "com.byted.broadcast.lite");
        if (syncTaskListener != null) {
            syncTaskListener.a((SyncTask) syncTask, e2);
        }
    }

    public void a(SyncTask<T> syncTask, int i, long j) {
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        SyncTaskListener syncTaskListener = (SyncTaskListener) ZeusTransformUtils.preCheckCast(this.a.a(), SyncTaskListener.class, "com.byted.broadcast.lite");
        if (syncTaskListener != null) {
            syncTaskListener.a(syncTask, i, j);
        }
    }

    public final void a(SyncTaskListener<T> syncTaskListener) {
        SyncTaskListener listener = (SyncTaskListener) ZeusTransformUtils.wrapperContextForParams(syncTaskListener, SyncTaskListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(listener, "listener");
        this.a.a(listener);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }
}
