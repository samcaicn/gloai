package com.bytedance.android.latch.internal.defaultImpl;

import android.content.Context;
import android.view.View;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.internal.jsb.WorkerBridgeImpl;
import com.bytedance.ies.web.jsbridge2.o;
import com.bytedance.ies.web.jsbridge2.y;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DefaultJsBridgeHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/latch/internal/defaultImpl/DefaultJsBridgeHolder;", "Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "context", "Landroid/content/Context;", "bridgeImpl", "Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;", "(Landroid/content/Context;Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;)V", "instance", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "getInstance", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "release", "", "Companion", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultJsBridgeHolder implements LatchOptions.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2057a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final y f2058b;

    public DefaultJsBridgeHolder(Context context, WorkerBridgeImpl workerBridgeImpl) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(workerBridgeImpl, "bridgeImpl");
        y b2 = y.a((com.bytedance.ies.web.jsbridge2.a) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.ies.web.jsbridge2.a.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.web.jsbridge2.b) ZeusTransformUtils.preCheckCast(workerBridgeImpl, com.bytedance.ies.web.jsbridge2.b.class, "com.byted.broadcast.lite")).a(context2).c(true).a("ToutiaoJSBridge").a().a((o) ZeusTransformUtils.preCheckCast(new c(), o.class, "com.byted.broadcast.lite")).b();
        l.b(b2, "JsBridge2\n        .creat…      })\n        .build()");
        this.f2058b = b2;
    }

    /* compiled from: DefaultJsBridgeHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014¨\u0006\u0004"}, d2 = {"com/bytedance/android/latch/internal/defaultImpl/DefaultJsBridgeHolder$instance$1", "Lcom/bytedance/ies/web/jsbridge2/AbsHybridViewLazy;", "getViewOnce", "Landroid/view/View;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends com.bytedance.ies.web.jsbridge2.a {
        public View a() {
            return null;
        }

        b() {
        }
    }

    /* renamed from: b, reason: from getter */
    public y getF2058b() {
        return this.f2058b;
    }

    /* compiled from: DefaultJsBridgeHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00052\u0006\u0010\f\u001a\u0002H\u0005H\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"com/bytedance/android/latch/internal/defaultImpl/DefaultJsBridgeHolder$instance$2", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "gson", "Lcom/google/gson/Gson;", "fromRawData", "T", "data", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toRawData", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements o {

        /* renamed from: a, reason: collision with root package name */
        private final Gson f2059a = new Gson();

        c() {
        }

        public <T> T a(String str, Type type) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            l.d(str, "data");
            l.d(type2, "type");
            return (T) this.f2059a.fromJson(str, type2);
        }

        public <T> String a(T t) {
            String json = this.f2059a.toJson(t);
            l.b(json, "gson.toJson(value)");
            return json;
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.a
    public void a() {
        getF2058b().b();
    }

    /* compiled from: DefaultJsBridgeHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0096\u0002¨\u0006\t"}, d2 = {"Lcom/bytedance/android/latch/internal/defaultImpl/DefaultJsBridgeHolder$Companion;", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "()V", "invoke", "context", "bridge", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Function2<Context, com.bytedance.ies.web.jsbridge2.b, LatchOptions.a> {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.b) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.ies.web.jsbridge2.b.class, "com.byted.broadcast.lite"));
        }

        public LatchOptions.a a(Context context, com.bytedance.ies.web.jsbridge2.b bVar) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(bVar, "bridge");
            return (LatchOptions.a) ZeusTransformUtils.preCheckCast(new DefaultJsBridgeHolder(context2, (WorkerBridgeImpl) ZeusTransformUtils.preCheckCast(bVar, WorkerBridgeImpl.class, "com.byted.broadcast.lite")), LatchOptions.a.class, "com.byted.broadcast.lite");
        }
    }
}
