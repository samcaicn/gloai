package com.bytedance.ugc.glue.monitor;

import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UGCMonitor {

    @Deprecated
    public static final String EVENT_COMMENT = "comment";

    @Deprecated
    public static final String EVENT_PUBLISH = "ugc_publish";

    @Deprecated
    public static final int STATUS_CLICK = 1;

    @Deprecated
    public static final int STATUS_FINISH = 4;

    @Deprecated
    public static final int STATUS_REQUEST = 2;

    @Deprecated
    public static final int STATUS_RESPONSE = 3;

    @Deprecated
    public static final String TYPE_ARTICLE = "article";

    @Deprecated
    public static final String TYPE_BAOLIAO = "baoliao";

    @Deprecated
    public static final String TYPE_COMMENT_REPOST = "comment_repost";

    @Deprecated
    public static final String TYPE_FEED_COMMENTL = "feed_comment";

    @Deprecated
    public static final String TYPE_FM_AUDIO = "fm_audio";

    @Deprecated
    public static final String TYPE_PAID_COLUMN = "paid_column";

    @Deprecated
    public static final String TYPE_PHOTO = "photo";

    @Deprecated
    public static final String TYPE_POST = "post";

    @Deprecated
    public static final String TYPE_POST_DETAIL = "post_detail";

    @Deprecated
    public static final String TYPE_REPOST = "repost";

    @Deprecated
    public static final String TYPE_SHORT_VIDEO = "short_video";

    @Deprecated
    public static final String TYPE_VIDEO = "video";

    @Deprecated
    public static final String TYPE_WENDA = "wenda";

    @Deprecated
    public static final String TYPE_WENDA_ANSWER = "wenda_answer";

    @Deprecated
    public static final String TYPE_WENDA_ANSWER2 = "wenda_answer2";

    @Deprecated
    public static final String TYPE_WENDA_QUESTION = "wenda_question";
    public static final String UGC_DEBUGGER = "ugc_debugger";
    public static final String UGC_TYPE = "ugc_type";

    private UGCMonitor() {
    }

    public static void debug(int i, Object... objArr) {
        monitor(UGC_DEBUGGER, (String) null, i, objArr);
    }

    public static void monitor(String str, int i, Object... objArr) {
        monitor(str, (String) null, i, objArr);
    }

    public static void monitor(String str, int i, JSONObject jSONObject) {
        monitor(str, (String) null, i, jSONObject);
    }

    public static void monitor(String str, String str2, int i, Object... objArr) {
        UGCMonitorService.monitor(str, str2, i, objArr);
    }

    public static void monitor(String str, String str2, int i, JSONObject jSONObject) {
        UGCMonitorService.monitor(str, str2, i, jSONObject);
    }

    public static void metric(String str, int i, Object... objArr) {
        metric(str, (String) null, i, objArr);
    }

    public static void metric(String str, int i, JSONObject jSONObject) {
        metric(str, (String) null, i, jSONObject);
    }

    public static void metric(String str, String str2, int i, Object... objArr) {
        UGCMonitorService.metric(str, str2, i, objArr);
    }

    public static void metric(String str, String str2, int i, JSONObject jSONObject) {
        UGCMonitorService.metric(str, str2, i, jSONObject);
    }

    public static void send(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        UGCMonitorService.send(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void event(String str, JSONObject jSONObject) {
        UGCMonitorService.event(str, jSONObject);
    }

    public static void event(String str, Bundle bundle) {
        UGCMonitorService.event(str, bundle);
    }
}
