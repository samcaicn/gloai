package com.bytedance.android.annie.service.latch;

import android.os.SystemClock;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LatchUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0005R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchUtils;", "", "()V", "pageRecords", "", "", "Ljava/util/LinkedList;", "", "getPrefetchStrategyAndReport", "Lcom/bytedance/android/annie/service/latch/LatchUtils$PrefetchStrategy;", "uri", "Landroid/net/Uri;", "url", "reportPrefetchCallback", "", "PrefetchStrategy", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final LatchUtils f1824a = new LatchUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, LinkedList<Long>> f1825b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    /* compiled from: LatchUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchUtils$PrefetchStrategy;", "", "(Ljava/lang/String;I)V", "Prefetch", "Latch", "Nothing", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.latch.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        Prefetch,
        Latch,
        Nothing;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    private LatchUtils() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003c A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:6:0x0019, B:8:0x002f, B:14:0x0047, B:47:0x003c), top: B:5:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.latch.LatchUtils.a a(android.net.Uri r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.latch.LatchUtils.a(android.net.Uri, java.lang.String):com.bytedance.android.annie.service.latch.i$a");
    }

    public final void a(String str) {
        l.d(str, "url");
        LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(f1825b.get(str), LinkedList.class, "com.byted.broadcast.lite");
        if (linkedList != null) {
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(linkedList, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                linkedList = null;
            }
            if (linkedList != null) {
                ICustomMonitor c2 = ((IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite")).c();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("optimize_type", 2);
                JSONObject jSONObject2 = new JSONObject();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Object removeFirst = linkedList.removeFirst();
                l.b(removeFirst, "linkedList.removeFirst()");
                jSONObject2.put("duration", elapsedRealtime - ((Number) ZeusTransformUtils.preCheckCast(removeFirst, Number.class, "com.byted.broadcast.lite")).longValue());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
                c2.a(null, "latch_ng_callback", str, jSONObject, jSONObject2, null, jSONObject3, 0);
            }
        }
    }
}
