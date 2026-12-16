package com.bytedance.android.dy.saas.process.provider;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.dy.saas.process.callback.ProcessDataCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: ProcessDataProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0006J\u001a\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0006J\u001a\u0010\u001e\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u001dJ\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005R'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR'\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\bR'\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0012\u0010\b¨\u0006!"}, d2 = {"Lcom/bytedance/android/dy/saas/process/provider/ProcessDataProvider;", "", "()V", "mainProviderMap", "", "", "Lcom/bytedance/android/dy/saas/process/callback/ProcessDataCallback;", "getMainProviderMap", "()Ljava/util/Map;", "mainProviderMap$delegate", "Lkotlin/Lazy;", "mainValueMap", "getMainValueMap", "mainValueMap$delegate", "subProviderMap", "getSubProviderMap", "subProviderMap$delegate", "subValueMap", "getSubValueMap", "subValueMap$delegate", "getMainDataFromProvider", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "getSubDataFromProvider", "registerMainDataProvider", "", "type", "callback", "map", "", "registerSubDataProvider", "unregisterMainDataProvider", "unregisterSubDataProvider", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.process.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ProcessDataProvider {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ h[] f2035a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(ProcessDataProvider.class), "mainProviderMap", "getMainProviderMap()Ljava/util/Map;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(ProcessDataProvider.class), "mainValueMap", "getMainValueMap()Ljava/util/Map;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(ProcessDataProvider.class), "subProviderMap", "getSubProviderMap()Ljava/util/Map;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(ProcessDataProvider.class), "subValueMap", "getSubValueMap()Ljava/util/Map;")), h.class, "com.byted.broadcast.lite")};

    /* renamed from: b, reason: collision with root package name */
    public static final ProcessDataProvider f2036b = new ProcessDataProvider();

    /* renamed from: c, reason: collision with root package name */
    private static final g f2037c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f2038a, Function0.class, "com.byted.broadcast.lite"));
    private static final g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.f2039a, Function0.class, "com.byted.broadcast.lite"));
    private static final g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.f2040a, Function0.class, "com.byted.broadcast.lite"));
    private static final g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.f2041a, Function0.class, "com.byted.broadcast.lite"));

    private final Map<Integer, ProcessDataCallback> a() {
        g gVar = f2037c;
        h hVar = f2035a[0];
        return (Map) ZeusTransformUtils.preCheckCast(gVar.a(), Map.class, "com.byted.broadcast.lite");
    }

    private ProcessDataProvider() {
    }

    /* compiled from: ProcessDataProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/bytedance/android/dy/saas/process/callback/ProcessDataCallback;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.process.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<Map<Integer, ProcessDataCallback>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2038a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, ProcessDataCallback> invoke() {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ProcessDataProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.process.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<Map<Integer, Object>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2039a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, Object> invoke() {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ProcessDataProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/bytedance/android/dy/saas/process/callback/ProcessDataCallback;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.process.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<Map<Integer, ProcessDataCallback>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f2040a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, ProcessDataCallback> invoke() {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ProcessDataProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.process.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function0<Map<Integer, Object>> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f2041a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, Object> invoke() {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }

    public final Message a(Message message) {
        l.d(message, NotificationCompat.CATEGORY_MESSAGE);
        ProcessDataCallback processDataCallback = (ProcessDataCallback) ZeusTransformUtils.preCheckCast(a().get(Integer.valueOf(message.what)), ProcessDataCallback.class, "com.byted.broadcast.lite");
        if (processDataCallback != null) {
            return processDataCallback.a(message);
        }
        Message obtain = Message.obtain();
        l.b(obtain, "Message.obtain()");
        return obtain;
    }
}
