package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/live/datacontext/MemberConfig;", "M", "", "onCleared", "Lio/reactivex/Completable;", "onDestroy", "Lkotlin/Function1;", "", "observeOn", "Lio/reactivex/Scheduler;", "(Lio/reactivex/Completable;Lkotlin/jvm/functions/Function1;Lio/reactivex/Scheduler;)V", "getObserveOn", "()Lio/reactivex/Scheduler;", "setObserveOn", "(Lio/reactivex/Scheduler;)V", "getOnCleared", "()Lio/reactivex/Completable;", "getOnDestroy", "()Lkotlin/jvm/functions/Function1;", "setOnDestroy", "(Lkotlin/jvm/functions/Function1;)V", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.y, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MemberConfig<M> {
    private final Completable a;
    private Function1<? super M, ab> b;
    private Scheduler c;

    public MemberConfig(Completable completable, Function1<? super M, ab> function1, Scheduler scheduler) {
        Function1<? super M, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(completable, "onCleared");
        l.d(function12, "onDestroy");
        this.a = completable;
        this.b = function12;
        this.c = scheduler;
    }

    /* renamed from: b, reason: from getter */
    public final Completable getA() {
        return this.a;
    }

    public final void a(Function1<? super M, ab> function1) {
        Function1<? super M, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function12, "<set-?>");
        this.b = function12;
    }

    public final Function1<M, ab> c() {
        return this.b;
    }

    public /* synthetic */ MemberConfig(Completable completable, Function1 function1, Scheduler scheduler, int i, g gVar) {
        this(completable, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i & 4) != 0 ? AndroidSchedulers.mainThread() : scheduler);
    }

    public final void a(Scheduler scheduler) {
        this.c = scheduler;
    }

    /* renamed from: d, reason: from getter */
    public final Scheduler getC() {
        return this.c;
    }
}
