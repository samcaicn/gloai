package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.live.datacontext.util.Optional;
import com.bytedance.live.datacontext.util.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Mutable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0002\u0010\u0015R(\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t8WX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/live/datacontext/MutableNullable;", "T", "", "Lcom/bytedance/live/datacontext/MutableMember;", "Lcom/bytedance/live/datacontext/IMutableNullable;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "(Lcom/bytedance/live/datacontext/MutableMemberConfig;)V", "onValueChanged", "Lio/reactivex/Observable;", "Lcom/bytedance/live/datacontext/util/Optional;", "onValueChanged$annotations", "()V", "()Lio/reactivex/Observable;", "valueChangeObservable", "valueChangeSubject", "Lio/reactivex/subjects/Subject;", "completeValueChange", "", "publishValueChange", "next", "(Ljava/lang/Object;)V", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.af, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class MutableNullable<T> extends MutableMember<T> implements IMutableNullable<T> {
    private final Subject<Optional<T>> a;
    private final Observable<Optional<T>> b;
    private final Observable<Optional<T>> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableNullable(MutableMemberConfig<T> mutableMemberConfig) {
        super(mutableMemberConfig, null);
        l.d(mutableMemberConfig, MetadataParser.ParserState.START_CONFIG);
        PublishSubject create = PublishSubject.create();
        l.b(create, "PublishSubject.create()");
        Subject subject = (Subject<Optional<T>>) ((Subject) ZeusTransformUtils.preCheckCast(create, Subject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = subject;
        Observable<Optional<T>> observable = (Observable<Optional<T>>) a(subject);
        this.b = observable;
        this.c = observable;
    }

    @Override // com.bytedance.live.datacontext.MutableMember
    public void b(T t) {
        this.a.onNext(c.a(t));
    }

    @Override // com.bytedance.live.datacontext.MutableMember
    public void c() {
        this.a.onComplete();
    }

    @Override // com.bytedance.live.datacontext.IMutableNullable
    public Observable<Optional<T>> b() {
        return this.c;
    }
}
