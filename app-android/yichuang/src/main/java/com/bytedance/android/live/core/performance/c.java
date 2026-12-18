package com.bytedance.android.live.core.performance;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TimeCostUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f3393a = false;

    /* renamed from: b, reason: collision with root package name */
    private static String f3394b = "ttlive_feed_base_performance_monitor_all";

    /* renamed from: c, reason: collision with root package name */
    private static String f3395c = "ttlive_create_room_base_performance_monitor_all";
    private static String d = "ttlive_enter_room_base_performance_monitor_all";
    private static String e = "ttlive_pk_watch_room_base_performance_monitor_all";
    private static ConcurrentHashMap<String, Long> f = new ConcurrentHashMap<>(200);
    private static ConcurrentHashMap<String, Long> g = new ConcurrentHashMap<>(200);

    public static HashMap<String, String> a(String str, String str2) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(str, str2);
        return hashMap;
    }

    public static void a(boolean z) {
        f3393a = z;
    }

    /* compiled from: TimeCostUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        LiveFeedInit,
        LiveFeedPreview,
        LiveFeedScroll,
        StartLivePlay,
        ScrollWatchLivePlay,
        CreateStartLivePreview,
        CreateLive,
        ShowBInteractionFirstWidget,
        ShowVideoGift,
        ShowBarrage,
        ShowCInteractionFirstWidget,
        LivePk;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public static void a(a aVar) {
        if (f3393a) {
            glide.put(aVar.name(), Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public static void b(a aVar) {
        if (f3393a) {
            a(aVar, (HashMap<String, String>) null);
        }
    }

    public static void a(a aVar, HashMap<String, String> hashMap) {
        if (f3393a && glide.containsKey(aVar.name())) {
            g.put(aVar.name(), Long.valueOf(SystemClock.elapsedRealtime()));
            a(aVar.name(), hashMap);
        }
    }

    private static void a(String str, HashMap<String, String> hashMap) {
        if (g.containsKey(str) && glide.containsKey(str)) {
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(g.get(str), Long.class, "com.byted.broadcast.lite")).longValue() - ((Long) ZeusTransformUtils.preCheckCast(glide.get(str), Long.class, "com.byted.broadcast.lite")).longValue();
            String json = hashMap != null ? GsonHelper.get().toJson(hashMap) : "";
            Logger.d("TimeCostUtil", str + "->" + longValue + ":" + json);
            g.remove(str);
            glide.remove(str);
            a(str, longValue, json);
        }
    }

    private static void a(String str, long j, String str2) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "biz", str);
        a(jSONObject, "duration", j);
        if (!TextUtils.isEmpty(str2)) {
            a(jSONObject, "extra", str2);
        }
        glide.b(a(str), 0, jSONObject);
    }

    public static String a(String str) {
        String str2 = f3394b;
        if (TextUtils.equals(str, a.LiveFeedInit.name()) || TextUtils.equals(str, a.LiveFeedPreview.name()) || TextUtils.equals(str, a.LiveFeedScroll.name())) {
            return f3394b;
        }
        if (TextUtils.equals(str, a.CreateStartLivePreview.name()) || TextUtils.equals(str, a.CreateLive.name()) || TextUtils.equals(str, a.CreateStartLivePreview.name()) || TextUtils.equals(str, a.ShowBInteractionFirstWidget.name())) {
            return f3395c;
        }
        if (TextUtils.equals(str, a.StartLivePlay.name()) || TextUtils.equals(str, a.ScrollWatchLivePlay.name()) || TextUtils.equals(str, a.ShowCInteractionFirstWidget.name()) || TextUtils.equals(str, a.ShowBarrage.name()) || TextUtils.equals(str, a.ShowVideoGift.name())) {
            return d;
        }
        return TextUtils.equals(str, a.LivePk.name()) ? e : str2;
    }

    public static void a(JSONObject jSONObject, String str, long j) {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e2) {
            Logger.e("TimeCostUtil", "", e2);
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e2) {
            Logger.e("TimeCostUtil", "", e2);
        }
    }

    public static void a(JSONObject jSONObject, String str, double d2) {
        try {
            jSONObject.put(str, d2);
        } catch (JSONException e2) {
            Logger.e("TimeCostUtil", "", e2);
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e2) {
            Logger.e("TimeCostUtil", "", e2);
        }
    }
}
