package com.bytedance.android.annie.service.latch;

import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService;
import com.bytedance.android.latch.LatchOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: LatchMonitorImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000fH\u0016J4\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140\u0013H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchMonitorImpl;", "Lcom/bytedance/android/latch/LatchOptions$Monitor;", "()V", "monitor", "Lcom/bytedance/android/annie/service/monitor/ICustomMonitor;", "getMonitor", "()Lcom/bytedance/android/annie/service/monitor/ICustomMonitor;", "monitor$delegate", "Lkotlin/Lazy;", "duration", "", "pageUrl", "", "occasion", "", "", "error", "message", "extra", "", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchMonitorImpl implements LatchOptions.c {

    /* renamed from: a, reason: collision with root package name */
    public static final LatchMonitorImpl f1819a = new LatchMonitorImpl();

    /* renamed from: b, reason: collision with root package name */
    private static final kotlin.g f1820b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1821a, Function0.class, "com.byted.broadcast.lite"));

    private final ICustomMonitor a() {
        return (ICustomMonitor) ZeusTransformUtils.preCheckCast(f1820b.a(), ICustomMonitor.class, "com.byted.broadcast.lite");
    }

    private LatchMonitorImpl() {
    }

    /* compiled from: LatchMonitorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/monitor/ICustomMonitor;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.latch.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<ICustomMonitor> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1821a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ICustomMonitor invoke() {
            return ((IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite")).c();
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.c
    public void a(String str, int i, long j) {
        l.d(str, "pageUrl");
        if (i < 4) {
            ICustomMonitor a2 = a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stage", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
            a2.a(null, "latch_ng_duration", str, jSONObject, jSONObject2, null, jSONObject3, 0);
            return;
        }
        if (i == 5) {
            ICustomMonitor a3 = a();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("optimize_type", 1);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("duration", j);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
            a3.a(null, "latch_ng_callback", str, jSONObject4, jSONObject5, null, jSONObject6, 0);
        }
    }

    @Override // com.bytedance.android.latch.LatchOptions.c
    public void a(String str, int i, String str2, Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "pageUrl");
        l.d(str2, "message");
        l.d(map2, "extra");
        ICustomMonitor a2 = a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stage", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("message", str2);
        jSONObject2.put("extra", new JSONObject(map2));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
        a2.a(null, "latch_ng_error", str, jSONObject, null, jSONObject2, jSONObject3, 0);
    }
}
