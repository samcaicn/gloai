package com.bytedance.android.annie.service.latch;

import android.content.Context;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.service.prefetch.PrefetchService;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;

/* compiled from: LatchJsBridgeHolderImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchJsBridgeHolderImpl;", "Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "context", "Landroid/content/Context;", "bridgeImpl", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "(Landroid/content/Context;Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;)V", "component", "Lcom/bytedance/android/annie/service/latch/LatchMockHybridComponent;", "instance", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "getInstance", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "jsBridgeManager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "release", "", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchJsBridgeHolderImpl implements LatchOptions.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1814a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final LatchMockHybridComponent f1815b;

    /* renamed from: c, reason: collision with root package name */
    private final JSBridgeManager f1816c;
    private final y d;

    public LatchJsBridgeHolderImpl(Context context, com.bytedance.ies.web.jsbridge2.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(bVar, "bridgeImpl");
        LatchMockHybridComponent latchMockHybridComponent = new LatchMockHybridComponent();
        this.f1815b = latchMockHybridComponent;
        JSBridgeManager jSBridgeManager = new JSBridgeManager();
        latchMockHybridComponent.a(jSBridgeManager);
        JSBridgeManager.a(jSBridgeManager, (IHybridComponent) ZeusTransformUtils.preCheckCast(latchMockHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite"), context2, bVar, s.a(), (String) null, 16, (Object) null);
        PrefetchService.f1797a.a((IHybridComponent) ZeusTransformUtils.preCheckCast(latchMockHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite"));
        this.f1816c = jSBridgeManager;
        this.d = jSBridgeManager.b();
    }

    @Override // com.bytedance.android.latch.LatchOptions.a
    public void a() {
        this.f1815b.b_();
    }

    /* compiled from: LatchJsBridgeHolderImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0096\u0002¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchJsBridgeHolderImpl$Companion;", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "()V", "invoke", "context", "bridge", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.latch.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Function2<Context, com.bytedance.ies.web.jsbridge2.b, LatchOptions.a> {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.b) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.ies.web.jsbridge2.b.class, "com.byted.broadcast.lite"));
        }

        public LatchOptions.a a(Context context, com.bytedance.ies.web.jsbridge2.b bVar) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(bVar, "bridge");
            return (LatchOptions.a) ZeusTransformUtils.preCheckCast(new LatchJsBridgeHolderImpl(context2, bVar), LatchOptions.a.class, "com.byted.broadcast.lite");
        }
    }
}
