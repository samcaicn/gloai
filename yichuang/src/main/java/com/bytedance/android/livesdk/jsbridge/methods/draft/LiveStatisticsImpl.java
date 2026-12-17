package com.bytedance.android.livesdk.jsbridge.methods.draft;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveStatisticsImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/LiveStatisticsImpl;", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Statistics;", "eventName", "", "params", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getEventName", "()Ljava/lang/String;", "getParams", "()Ljava/util/Map;", "send", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveStatisticsImpl implements Statistics {
    private final String a;
    private final Map<String, String> b;

    public LiveStatisticsImpl(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "eventName");
        l.d(map2, "params");
        this.a = str;
        this.b = map2;
    }

    /* renamed from: b, reason: from getter */
    public String getA() {
        return this.a;
    }

    public Map<String, String> c() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Statistics
    public void a() {
        h.a().a(getA(), c(), new Object[0]);
    }
}
