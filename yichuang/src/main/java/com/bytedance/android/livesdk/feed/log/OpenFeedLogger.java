package com.bytedance.android.livesdk.feed.log;

import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.depend.model.open.OpenUser;
import com.bytedance.android.livesdkapi.feed.EnterParams;
import com.bytedance.android.livesdkapi.feed.IOpenFeedLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J6\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/feed/log/OpenFeedLogger;", "Lcom/bytedance/android/livesdkapi/feed/IOpenFeedLogger;", "()V", "logShow", "", "openRoom", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "enterParams", "Lcom/bytedance/android/livesdkapi/feed/EnterParams;", "extra", "", "", "logWindowDuration", "duration", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.j.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedLogger implements IOpenFeedLogger {
    public static final OpenFeedLogger a = new OpenFeedLogger();

    private OpenFeedLogger() {
    }

    public void logShow(OpenRoom openRoom) {
        String str;
        l.d(openRoom, "openRoom");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        i a2 = h.a().a(s.class);
        l.b(a2, FileUtils.FILTER);
        String str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
        if (str2 == null) {
            str2 = "";
        }
        map.put("enter_from_merge", str2);
        String str3 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
        if (str3 == null) {
            str3 = "";
        }
        map.put("enter_method", str3);
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(openRoom.getId()));
        OpenUser owner = openRoom.getOwner();
        if (owner == null || (str = owner.getOpenId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        map.put("action_type", "click");
        String resId = openRoom.getResId();
        if (resId == null) {
            resId = "";
        }
        map.put("request_id", resId);
        String logPb = openRoom.getLogPb();
        map.put(DefaultLivePlayerActivity.LOG_PB, logPb != null ? logPb : "");
        h.a().a("livesdk_live_show", map, new Object[0]);
    }

    public void logShow(OpenRoom openRoom, EnterParams enterParams, Map<String, String> extra) {
        String str;
        String str2;
        String str3;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        l.d(openRoom, "openRoom");
        l.d(enterParams, "enterParams");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        i a2 = h.a().a(s.class);
        if (((CharSequence) ZeusTransformUtils.preCheckCast(enterParams.getEnterFromMerge(), CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            str = enterParams.getEnterFromMerge();
        } else {
            l.b(a2, FileUtils.FILTER);
            str = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(enterParams.getEnterMethod(), CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            str2 = enterParams.getEnterMethod();
        } else {
            l.b(a2, FileUtils.FILTER);
            str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = "";
            }
        }
        map2.put("enter_from_merge", str);
        map2.put("enter_method", str2);
        map2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(openRoom.getId()));
        OpenUser owner = openRoom.getOwner();
        if (owner == null || (str3 = owner.getOpenId()) == null) {
            str3 = "";
        }
        map2.put("anchor_id", str3);
        map2.put("action_type", "click");
        String resId = openRoom.getResId();
        if (resId == null) {
            resId = "";
        }
        map2.put("request_id", resId);
        String logPb = openRoom.getLogPb();
        map2.put(DefaultLivePlayerActivity.LOG_PB, logPb != null ? logPb : "");
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        h.a().a("livesdk_live_show", map2, new Object[0]);
    }

    public void logWindowDuration(OpenRoom openRoom, long duration) {
        String str;
        l.d(openRoom, "openRoom");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        i a2 = h.a().a(s.class);
        l.b(a2, FileUtils.FILTER);
        String str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
        if (str2 == null) {
            str2 = "";
        }
        map.put("enter_from_merge", str2);
        String str3 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
        if (str3 == null) {
            str3 = "";
        }
        map.put("enter_method", str3);
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(openRoom.getId()));
        OpenUser owner = openRoom.getOwner();
        if (owner == null || (str = owner.getOpenId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        map.put("action_type", "click");
        String resId = openRoom.getResId();
        if (resId == null) {
            resId = "";
        }
        map.put("request_id", resId);
        String logPb = openRoom.getLogPb();
        map.put(DefaultLivePlayerActivity.LOG_PB, logPb != null ? logPb : "");
        map.put("duration", String.valueOf(duration));
        h.a().a("livesdk_live_window_duration_v2", map, new Object[0]);
    }

    public void logWindowDuration(OpenRoom openRoom, long duration, EnterParams enterParams, Map<String, String> extra) {
        String str;
        String str2;
        String str3;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        l.d(openRoom, "openRoom");
        l.d(enterParams, "enterParams");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        i a2 = h.a().a(s.class);
        if (((CharSequence) ZeusTransformUtils.preCheckCast(enterParams.getEnterFromMerge(), CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            str = enterParams.getEnterFromMerge();
        } else {
            l.b(a2, FileUtils.FILTER);
            str = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(enterParams.getEnterMethod(), CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            str2 = enterParams.getEnterMethod();
        } else {
            l.b(a2, FileUtils.FILTER);
            str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = "";
            }
        }
        map2.put("enter_from_merge", str);
        map2.put("enter_method", str2);
        map2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(openRoom.getId()));
        OpenUser owner = openRoom.getOwner();
        if (owner == null || (str3 = owner.getOpenId()) == null) {
            str3 = "";
        }
        map2.put("anchor_id", str3);
        map2.put("action_type", "click");
        String resId = openRoom.getResId();
        if (resId == null) {
            resId = "";
        }
        map2.put("request_id", resId);
        String logPb = openRoom.getLogPb();
        map2.put(DefaultLivePlayerActivity.LOG_PB, logPb != null ? logPb : "");
        map2.put("duration", String.valueOf(duration));
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        h.a().a("livesdk_live_window_duration_v2", map2, new Object[0]);
    }
}
