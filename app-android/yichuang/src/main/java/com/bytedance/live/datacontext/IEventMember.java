package com.bytedance.live.datacontext;

import com.bytedance.applog.server.Api;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: Event.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0013R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8gX¦\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/bytedance/live/datacontext/IEventMember;", "T", "", "interceptors", "Lcom/bytedance/live/datacontext/IInterceptorSet;", "getInterceptors", "()Lcom/bytedance/live/datacontext/IInterceptorSet;", "onEvent", "Lio/reactivex/Observable;", "onEvent$annotations", "()V", "()Lio/reactivex/Observable;", "relayObserver", "Lio/reactivex/Observer;", "getRelayObserver", "()Lio/reactivex/Observer;", UGCMonitor.TYPE_POST, "", Api.KEY_V1, "(Ljava/lang/Object;)V", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.IEventMember, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IEventMember<T> {
    void a(T t);

    IInterceptorSet<T> b();

    Observable<T> c();
}
