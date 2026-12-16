package com.bytedance.android.livesdk.jsbridge.methods.draft;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: DownloadListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001Bm\u0012'\b\u0002\u0010\u0002\u001a!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u000bj\u0002`\f\u0012)\b\u0002\u0010\r\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\u0010¢\u0006\u0002\u0010\u0011R;\u0010\r\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u000bj\u0002`\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R9\u0010\u0002\u001a!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RealDownloadListener;", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DownloadListener;", "onProgress", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "progress", "", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/OnProgress;", "onFinish", "Lkotlin/Function0;", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/OnFinish;", "onFail", "", "e", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/OnFail;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getOnFail", "()Lkotlin/jvm/functions/Function1;", "setOnFail", "(Lkotlin/jvm/functions/Function1;)V", "getOnFinish", "()Lkotlin/jvm/functions/Function0;", "setOnFinish", "(Lkotlin/jvm/functions/Function0;)V", "getOnProgress", "setOnProgress", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RealDownloadListener implements DownloadListener {
    private Function1<? super Integer, ab> a;
    private Function0<ab> b;
    private Function1<? super Throwable, ab> c;

    public RealDownloadListener() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadListener.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.g$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass1 extends m implements Function1<Integer, ab> {
        public static final AnonymousClass1 a = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        public final void a(int i) {
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadListener.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.g$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass2 extends m implements Function0<ab> {
        public static final AnonymousClass2 a = new AnonymousClass2();

        AnonymousClass2() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadListener.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.g$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass3 extends m implements Function1<Throwable, ab> {
        public static final AnonymousClass3 a = new AnonymousClass3();

        AnonymousClass3() {
            super(1);
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    public RealDownloadListener(Function1<? super Integer, ab> function1, Function0<ab> function0, Function1<? super Throwable, ab> function12) {
        Function1<? super Integer, ab> function13 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function1<? super Throwable, ab> function14 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
        l.d(function13, "onProgress");
        l.d(function02, "onFinish");
        l.d(function14, "onFail");
        this.a = function13;
        this.b = function02;
        this.c = function14;
    }

    public /* synthetic */ RealDownloadListener(Function1 function1, Function0 function0, Function1 function12, int i, g gVar) {
        this((i & 1) != 0 ? (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite") : (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (Function0) ZeusTransformUtils.preCheckCast(AnonymousClass2.a, Function0.class, "com.byted.broadcast.lite") : (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), (i & 4) != 0 ? (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass3.a, Function1.class, "com.byted.broadcast.lite") : (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite"));
    }

    public Function1<Integer, ab> a() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.DownloadListener
    public void a(Function1<? super Integer, ab> function1) {
        Function1<? super Integer, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "<set-?>");
        this.a = function12;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.DownloadListener
    public void a(Function0<ab> function0) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(function02, "<set-?>");
        this.b = function02;
    }

    public Function0<ab> b() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.DownloadListener
    public void b(Function1<? super Throwable, ab> function1) {
        Function1<? super Throwable, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "<set-?>");
        this.c = function12;
    }

    public Function1<Throwable, ab> c() {
        return this.c;
    }
}
