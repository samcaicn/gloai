package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.live.datacontext.util.Optional;
import com.bytedance.live.datacontext.util.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.MaybeSubject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: Constant.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u0018H\u0016R&\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/live/datacontext/ConstantNullable;", "T", "", "Lcom/bytedance/live/datacontext/ConstantMember;", "Lcom/bytedance/live/datacontext/IConstantNullable;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "(Lcom/bytedance/live/datacontext/ConstantMemberConfig;)V", "onValueSet", "Lio/reactivex/Maybe;", "Lcom/bytedance/live/datacontext/util/Optional;", "onValueSet$annotations", "()V", "()Lio/reactivex/Maybe;", "valueSetMaybe", "valueSetSubject", "Lio/reactivex/subjects/MaybeSubject;", "completeValueSet", "", "publishValueSet", "next", "(Ljava/lang/Object;)V", "use", "action", "Lkotlin/Function1;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class ConstantNullable<T> extends ConstantMember<T> implements IConstantNullable<T> {
    private final MaybeSubject<Optional<T>> a;
    private final Maybe<Optional<T>> b;

    /* compiled from: Constant.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u0002H\u0002 \u0006*\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00050\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "T", "", "it", "Lcom/bytedance/live/datacontext/util/Optional;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> implements Consumer<Optional<? extends T>> {
        final /* synthetic */ Function1 a;

        a(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((Optional) ZeusTransformUtils.preCheckCast(obj, Optional.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Optional<? extends T> optional) {
            l.b(optional, "it");
            Function1 function1 = this.a;
            Object a = c.a((Optional<? extends Object>) optional);
            if (a != null) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstantNullable(ConstantMemberConfig<T> constantMemberConfig) {
        super(constantMemberConfig, null);
        l.d(constantMemberConfig, MetadataParser.ParserState.START_CONFIG);
        MaybeSubject maybeSubject = (MaybeSubject<Optional<T>>) MaybeSubject.create();
        l.b(maybeSubject, "MaybeSubject.create()");
        this.a = maybeSubject;
        this.b = (Maybe<Optional<T>>) a(maybeSubject);
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public void a(T t) {
        this.a.onSuccess(c.a(t));
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public void b() {
        this.a.onComplete();
    }

    @Override // com.bytedance.live.datacontext.IConstantNullable
    public Maybe<Optional<T>> e() {
        return this.b;
    }

    @Override // com.bytedance.live.datacontext.IConstantNullable
    public void a(Function1<? super T, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function12, "action");
        T a2 = a();
        if (d() && a2 != null) {
            function12.invoke(a2);
        } else {
            e().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(function12), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
