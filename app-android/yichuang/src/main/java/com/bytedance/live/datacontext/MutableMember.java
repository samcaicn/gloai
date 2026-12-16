package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import io.reactivex.subjects.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Mutable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H$J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0015\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u0016*\b\u0012\u0004\u0012\u0002H\u00160\u0017H\u0004R\u0010\u0010\u0006\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/bytedance/live/datacontext/MutableMember;", "T", "Lcom/bytedance/live/datacontext/IMutableMember;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "(Lcom/bytedance/live/datacontext/MutableMemberConfig;)V", "_value", "Ljava/lang/Object;", "isAlive", "", "value", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "completeValueChange", "", "onClear", "publishValueChange", "next", "asExternalObservable", "Lio/reactivex/Observable;", "X", "Lio/reactivex/subjects/Subject;", "Lcom/bytedance/live/datacontext/MutableNonNull;", "Lcom/bytedance/live/datacontext/MutableNullable;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.ab, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
abstract class MutableMember<T> implements IMutableMember<T> {
    private T a;
    private boolean b;
    private final MutableMemberConfig<T> c;

    public abstract void b(T t);

    public abstract void c();

    private MutableMember(MutableMemberConfig<T> mutableMemberConfig) {
        this.c = mutableMemberConfig;
        this.a = mutableMemberConfig.a();
        this.b = true;
        mutableMemberConfig.getA().subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.c.a.ab.1
            public final void run() {
                MutableMember.this.b();
            }
        }, Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ MutableMember(MutableMemberConfig mutableMemberConfig, g gVar) {
        this(mutableMemberConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.b = false;
        this.c.c().invoke(this);
        c();
        this.a = this.c.a();
    }

    public final <X> Observable<X> a(Subject<X> subject) {
        l.d(subject, "$this$asExternalObservable");
        if (this.c.getC() != null) {
            Observable<X> observeOn = subject.observeOn(this.c.getC());
            l.b(observeOn, "observeOn(config.observeOn)");
            return observeOn;
        }
        return (Observable) ZeusTransformUtils.preCheckCast(subject, Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.live.datacontext.IMutableMember
    public T a() {
        return this.a;
    }

    @Override // com.bytedance.live.datacontext.IMutableMember
    public void a(T t) {
        if (this.b) {
            this.a = t;
            b(t);
        } else {
            DataContextPlugins.a.a().onNext(new IllegalStateException("member is not alive"));
        }
    }
}
