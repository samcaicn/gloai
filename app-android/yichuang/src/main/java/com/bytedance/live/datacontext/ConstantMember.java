package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;
import io.reactivex.functions.Action;
import io.reactivex.subjects.MaybeSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: Constant.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0017\u001a\u00020\u0018H$J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0015\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00028\u0000H$¢\u0006\u0002\u0010\fJ\u0016\u0010\u001c\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0016J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u0002H\"0!\"\u0004\b\u0001\u0010\"*\b\u0012\u0004\u0012\u0002H\"0#H\u0004R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0084\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00028\u00008VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\n\u0082\u0001\u0002$%¨\u0006&"}, d2 = {"Lcom/bytedance/live/datacontext/ConstantMember;", "T", "Lcom/bytedance/live/datacontext/IConstantMember;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "(Lcom/bytedance/live/datacontext/ConstantMemberConfig;)V", "_hasValue", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_value", "get_value", "()Ljava/lang/Object;", "set_value", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "hasValue", "", "hasValue$annotations", "()V", "()Z", "isAlive", "value", "value$annotations", "getValue", "completeValueSet", "", "onClear", "publishValueSet", "next", "setOnce", "creator", "Lkotlin/Function0;", "(Ljava/lang/Object;)Z", "asExternalMaybe", "Lio/reactivex/Maybe;", "X", "Lio/reactivex/subjects/MaybeSubject;", "Lcom/bytedance/live/datacontext/ConstantNonNull;", "Lcom/bytedance/live/datacontext/ConstantNullable;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
abstract class ConstantMember<T> implements IConstantMember<T> {
    private T a;
    private AtomicBoolean b;
    private boolean c;
    private final ConstantMemberConfig<T> d;

    public abstract void a(T t);

    public abstract void b();

    private ConstantMember(ConstantMemberConfig<T> constantMemberConfig) {
        this.d = constantMemberConfig;
        this.b = new AtomicBoolean(false);
        this.c = true;
        constantMemberConfig.getA().subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.c.a.b.1
            public final void run() {
                ConstantMember.this.e();
            }
        }, Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ ConstantMember(ConstantMemberConfig constantMemberConfig, g gVar) {
        this(constantMemberConfig);
    }

    public final T a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        this.c = false;
        this.d.c().invoke(this);
        b();
        this.b.set(false);
        this.a = null;
    }

    public final <X> Maybe<X> a(MaybeSubject<X> maybeSubject) {
        l.d(maybeSubject, "$this$asExternalMaybe");
        if (this.d.getC() != null) {
            Maybe<X> observeOn = maybeSubject.observeOn(this.d.getC());
            l.b(observeOn, "observeOn(config.observeOn)");
            return observeOn;
        }
        return (Maybe) ZeusTransformUtils.preCheckCast(maybeSubject, Maybe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.live.datacontext.IConstantMember
    public T c() {
        if (d()) {
            return this.a;
        }
        return (T) this.d.a().invoke();
    }

    @Override // com.bytedance.live.datacontext.IConstantMember
    public boolean d() {
        return this.b.get();
    }

    @Override // com.bytedance.live.datacontext.IConstantMember
    public boolean a(Function0<? extends T> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function02, "creator");
        if (this.c) {
            if (this.b.compareAndSet(false, true)) {
                T t = (T) function02.invoke();
                this.a = t;
                a((ConstantMember<T>) t);
                return true;
            }
        } else {
            DataContextPlugins.a.a().onNext(new IllegalStateException("member is not alive"));
        }
        return false;
    }

    /* compiled from: Constant.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<T> {
        final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj) {
            super(0);
            this.a = obj;
        }

        public final T invoke() {
            return (T) this.a;
        }
    }

    @Override // com.bytedance.live.datacontext.IConstantMember
    public boolean b(T t) {
        return a((Function0) ZeusTransformUtils.preCheckCast(new a(t), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
