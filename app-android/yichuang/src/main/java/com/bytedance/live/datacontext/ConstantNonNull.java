package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;
import io.reactivex.subjects.MaybeSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Constant.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u0017H\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/live/datacontext/ConstantNonNull;", "T", "", "Lcom/bytedance/live/datacontext/ConstantMember;", "Lcom/bytedance/live/datacontext/IConstantNonNull;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "(Lcom/bytedance/live/datacontext/ConstantMemberConfig;)V", "onValueSet", "Lio/reactivex/Maybe;", "onValueSet$annotations", "()V", "()Lio/reactivex/Maybe;", "valueSetMaybe", "valueSetSubject", "Lio/reactivex/subjects/MaybeSubject;", "completeValueSet", "", "publishValueSet", "next", "(Ljava/lang/Object;)V", "use", "action", "Lkotlin/Function1;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class ConstantNonNull<T> extends ConstantMember<T> implements IConstantNonNull<T> {
    private MaybeSubject<T> a;
    private Maybe<T> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstantNonNull(ConstantMemberConfig<T> constantMemberConfig) {
        super(constantMemberConfig, null);
        l.d(constantMemberConfig, MetadataParser.ParserState.START_CONFIG);
        Maybe<T> maybe = null;
        MaybeSubject maybeSubject = (MaybeSubject<T>) MaybeSubject.create();
        this.a = maybeSubject;
        this.b = maybeSubject != null ? (Maybe<T>) a(maybeSubject) : maybe;
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public void a(T t) {
        l.d(t, "next");
        MaybeSubject<T> maybeSubject = this.a;
        if (maybeSubject != null) {
            maybeSubject.onSuccess(t);
        }
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public void b() {
        MaybeSubject<T> maybeSubject = this.a;
        if (maybeSubject != null) {
            maybeSubject.onComplete();
        }
        this.a = (MaybeSubject) ZeusTransformUtils.preCheckCast((Object) null, MaybeSubject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (Maybe) ZeusTransformUtils.preCheckCast((Object) null, Maybe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.live.datacontext.IConstantNonNull
    public Maybe<T> e() {
        Maybe<T> maybe = this.b;
        if (maybe != null) {
            return maybe;
        }
        Maybe<T> empty = Maybe.empty();
        l.b(empty, "Maybe.empty()");
        return empty;
    }
}
