package com.bytedance.android.livesdk.jsbridge.methods.draft;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DraftEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\tB\u001b\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DraftEvent;", "", "params", "", "", "(Ljava/util/Map;)V", "with", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Statistics;", "event", "Builder", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DraftEvent {
    private final Map<String, String> a;

    private DraftEvent(Map<String, String> map) {
        this.a = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ DraftEvent(Map map, g gVar) {
        this((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public final Statistics a(String str) {
        l.d(str, "event");
        return (Statistics) ZeusTransformUtils.preCheckCast(new LiveStatisticsImpl(str, this.a), Statistics.class, "com.byted.broadcast.lite");
    }

    /* compiled from: DraftEvent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DraftEvent$Builder;", "", "()V", "params", "", "", "anchorId", "build", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DraftEvent;", "commodityId", "commodityType", "ecom", "isECom", "pageName", "roomId", "sourcePage", "videoId", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private final Map<String, String> a = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");

        public final a a(String str) {
            l.d(str, "anchorId");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("anchor_id", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a b(String str) {
            l.d(str, "roomId");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put(DefaultLivePlayerActivity.ROOM_ID, str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a c(String str) {
            l.d(str, "videoId");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("video_id", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a d(String str) {
            l.d(str, "commodityId");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("commodity_id", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a e(String str) {
            l.d(str, "commodityType");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("commodity_type", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a f(String str) {
            l.d(str, "isECom");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("is_ecom", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a g(String str) {
            l.d(str, "pageName");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("page_name", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a h(String str) {
            l.d(str, "sourcePage");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a.put("source_page", str);
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final DraftEvent a() {
            return new DraftEvent(this.a, null);
        }
    }
}
