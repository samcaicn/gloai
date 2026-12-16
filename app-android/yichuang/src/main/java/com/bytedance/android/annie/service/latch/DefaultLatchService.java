package com.bytedance.android.annie.service.latch;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService;
import com.bytedance.android.latch.Latch;
import com.bytedance.android.latch.LatchOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: LatchService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0007H\u0016R&\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/annie/service/latch/DefaultLatchService;", "Lcom/bytedance/android/annie/service/latch/ILatchService;", "()V", "durationMap", "", "", "Lkotlin/Pair;", "", "", "latch", "Lcom/bytedance/android/latch/Latch;", "getLatch", "()Lcom/bytedance/android/latch/Latch;", "latch$delegate", "Lkotlin/Lazy;", "attachPage", "Lcom/bytedance/android/latch/Latch$Process;", "context", "Landroid/content/Context;", "pageUrl", "dataHolder", "Lcom/bytedance/android/latch/Latch$DataHolder;", "contextToActivity", "Landroid/app/Activity;", "reportComponentDuration", "", "url", "reportComponentStart", "isLatch", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultLatchService implements ILatchService {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.g f1806a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1808a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, n<Boolean, Long>> f1807b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    private final Latch a() {
        return (Latch) ZeusTransformUtils.preCheckCast(this.f1806a.a(), Latch.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LatchService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/latch/Latch;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.latch.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<Latch> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1808a = new a();

        a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LatchService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/latch/LatchOptions;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.latch.a$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<LatchOptions, ab> {

            /* renamed from: a, reason: collision with root package name */
            public static final AnonymousClass1 f1809a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((LatchOptions) ZeusTransformUtils.preCheckCast(obj, LatchOptions.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(LatchOptions latchOptions) {
                l.d(latchOptions, "$receiver");
                latchOptions.a((Function2<? super Context, ? super com.bytedance.ies.web.jsbridge2.b, ? extends LatchOptions.a>) ZeusTransformUtils.preCheckCast(LatchJsBridgeHolderImpl.f1814a, Function2.class, "com.byted.broadcast.lite"));
                latchOptions.a((LatchOptions.c) ZeusTransformUtils.preCheckCast(LatchMonitorImpl.f1819a, LatchOptions.c.class, "com.byted.broadcast.lite"));
                latchOptions.a(SetsKt.setOf(new String[]{"__prefetch", "fetch"}));
                latchOptions.a((LatchOptions.b) ZeusTransformUtils.preCheckCast(LatchLogger.f1817a, LatchOptions.b.class, "com.byted.broadcast.lite"));
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Latch invoke() {
            return Latch.f2046a.a((LatchOptions.d) ZeusTransformUtils.preCheckCast(new LatchScriptContentLoader(), LatchOptions.d.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.f1809a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public Latch.d a(Context context, String str, Latch.b bVar) {
        Activity activity;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Latch.b bVar2 = (Latch.b) ZeusTransformUtils.wrapperContextForParams(bVar, Latch.b.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "pageUrl");
        l.d(bVar2, "dataHolder");
        if (!AnnieEnv.f1249c.d().getF982a() || (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return a().a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), str, bVar2);
    }

    public final Activity a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public void a(String str, boolean z) {
        Object f;
        l.d(str, "url");
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "Uri.parse(url)");
            f = o.f(parse.getPath());
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
        if (str2 != null) {
            this.f1807b.put(str2, new n<>(Boolean.valueOf(z), Long.valueOf(SystemClock.elapsedRealtime())));
        }
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public void a(String str) {
        Object f;
        n nVar;
        l.d(str, "url");
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "Uri.parse(url)");
            f = o.f(parse.getPath());
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
        if (str2 == null || (nVar = (n) ZeusTransformUtils.preCheckCast(this.f1807b.remove(str2), n.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(nVar.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        long longValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.d(), Number.class, "com.byted.broadcast.lite")).longValue();
        ICustomMonitor c2 = ((IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite")).c();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("optimize_type", booleanValue ? 3 : 4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", SystemClock.elapsedRealtime() - longValue);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
        c2.a(null, "latch_ng_callback", str, jSONObject, jSONObject2, null, jSONObject3, 0);
    }
}
