package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Mutable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0014R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t8WX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/live/datacontext/MutableNonNull;", "T", "", "Lcom/bytedance/live/datacontext/MutableMember;", "Lcom/bytedance/live/datacontext/IMutableNonNull;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "(Lcom/bytedance/live/datacontext/MutableMemberConfig;)V", "onValueChanged", "Lio/reactivex/Observable;", "onValueChanged$annotations", "()V", "()Lio/reactivex/Observable;", "valueChangeObservable", "valueChangeSubject", "Lio/reactivex/subjects/Subject;", "completeValueChange", "", "publishValueChange", "next", "(Ljava/lang/Object;)V", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.ae, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class MutableNonNull<T> extends MutableMember<T> implements IMutableNonNull<T> {
    private final Subject<T> a;
    private final Observable<T> b;
    private final Observable<T> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableNonNull(MutableMemberConfig<T> mutableMemberConfig) {
        super(mutableMemberConfig, null);
        l.d(mutableMemberConfig, MetadataParser.ParserState.START_CONFIG);
        PublishSubject create = PublishSubject.create();
        l.b(create, "PublishSubject.create()");
        Subject subject = (Subject<T>) ((Subject) ZeusTransformUtils.preCheckCast(create, Subject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = subject;
        Observable<T> observable = (Observable<T>) a(subject);
        this.b = observable;
        this.c = observable;
    }

    @Override // com.bytedance.live.datacontext.MutableMember
    public void b(T t) {
        l.d(t, "next");
        this.a.onNext(t);
    }

    @Override // com.bytedance.live.datacontext.MutableMember
    public void c() {
        this.a.onComplete();
    }

    @Override // com.bytedance.live.datacontext.IMutableNonNull
    public Observable<T> b() {
        return this.c;
    }
}
