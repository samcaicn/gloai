package com.bytedance.android.latch.internal;

import android.content.Context;
import com.bytedance.android.latch.Latch;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.vmsdk.worker.JsWorker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LatchImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchImpl;", "Lcom/bytedance/android/latch/Latch;", "options", "Lcom/bytedance/android/latch/LatchOptions;", "(Lcom/bytedance/android/latch/LatchOptions;)V", "attachPage", "Lcom/bytedance/android/latch/Latch$Process;", "context", "Landroid/content/Context;", "pageUrl", "", "dataHolder", "Lcom/bytedance/android/latch/Latch$DataHolder;", "Companion", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchImpl implements Latch {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2055b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private final LatchOptions f2056c;

    private LatchImpl(LatchOptions latchOptions) {
        this.f2056c = latchOptions;
    }

    public /* synthetic */ LatchImpl(LatchOptions latchOptions, g gVar) {
        this(latchOptions);
    }

    @Override // com.bytedance.android.latch.Latch
    public Latch.d a(Context context, String str, Latch.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Latch.b bVar2 = (Latch.b) ZeusTransformUtils.wrapperContextForParams(bVar, Latch.b.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "pageUrl");
        l.d(bVar2, "dataHolder");
        return (Latch.d) ZeusTransformUtils.preCheckCast(new LatchProcessImpl(context2, this.f2056c, str, bVar2), Latch.d.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LatchImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchImpl$Companion;", "Lcom/bytedance/android/latch/Latch$Creation;", "()V", "TAG", "", "create", "Lcom/bytedance/android/latch/Latch;", "scriptContentLoader", "Lcom/bytedance/android/latch/LatchOptions$ScriptContentLoader;", "configAction", "Lkotlin/Function1;", "Lcom/bytedance/android/latch/LatchOptions;", "", "Lkotlin/ExtensionFunctionType;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public Latch a(LatchOptions.d dVar, Function1<? super LatchOptions, ab> function1) {
            LatchOptions.d dVar2 = (LatchOptions.d) ZeusTransformUtils.wrapperContextForParams(dVar, LatchOptions.d.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(dVar2, "scriptContentLoader");
            l.d(function12, "configAction");
            LatchOptions latchOptions = new LatchOptions(dVar2);
            function12.invoke(latchOptions);
            return (Latch) ZeusTransformUtils.preCheckCast(new LatchImpl(latchOptions, null), Latch.class, "com.byted.broadcast.lite");
        }
    }

    static {
        JsWorker.initialize();
    }
}
