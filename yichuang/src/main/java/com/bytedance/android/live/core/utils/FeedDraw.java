package com.bytedance.android.live.core.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FeedDraw {

    @SerializedName("city_url")
    private String cityFeedUrl;

    @SerializedName("more_live_url")
    private String followDrawerUrl;

    @SerializedName("pk_url")
    private String pkUrl;

    @SerializedName("settings")
    private Map<String, Integer> settings = new HashMap();

    @SerializedName("url")
    private String url;

    public String getFollowDrawerUrl() {
        return this.followDrawerUrl;
    }

    public String getPkUrl() {
        return this.pkUrl;
    }

    public void setPkUrl(String str) {
        this.pkUrl = str;
    }

    public String getInnerUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.equals(PkFeedbackDialog.f4617b)) {
            return this.pkUrl;
        }
        if (str.equals("city_feed")) {
            return this.cityFeedUrl;
        }
        return this.url;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSupportedRequestFrom(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.settings.get(str), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            return true;
        }
        if (str.equals(PkFeedbackDialog.f4617b)) {
            return !TextUtils.isEmpty(this.pkUrl);
        }
        if (str.equals("city_feed")) {
            return !TextUtils.isEmpty(this.cityFeedUrl);
        }
        return false;
    }

    public Map<String, Integer> getSettings() {
        return this.settings;
    }

    public static FeedDraw defaultInstance(String str) {
        FeedDraw feedDraw = new FeedDraw();
        feedDraw.url = "https://" + str + "/webcast/feed/?content_type=0&channel_id=25&is_draw=1";
        return feedDraw;
    }

    public static String conventRequestFrom(String str, String str2, Bundle bundle) {
        return str == null ? "" : "live_merge".equals(str) ? "live_cover".equals(str2) ? "feed_draw" : "" : "live_merge_activity".equals(str) ? ("live_k_activity".equals(str2) || "live_d3_activity".equals(str2)) ? "feed_draw" : "" : str.equals("homepage_hot") ? "live_cell".equals(str2) ? "homepage_hot_draw" : "video_head".equals(str2) ? "homepage_hot_head" : "" : str.equals("homepage_fresh") ? "homepage_fresh_head" : str.equals("homepage_follow") ? (str2.equals("live_cell_cover") || str2.equals("live_cell")) ? "homepage_follow_stream" : "" : str.equals("others_homepage") ? str2 == null ? "" : str2.equals("others_photo") ? "others_homepage_photo" : str2.equals("video_head") ? "others_homepage_head" : "" : str.equals("general_search") ? str2 == null ? "" : str2.equals("others_photo") ? "general_search_photo" : str2.equals("video_head") ? "general_search_head" : str2.equals("drawer_cover") ? "feed_draw" : "" : str.equals("live_detail") ? "right_anchor".equals(str2) ? "live_detail_pk" : "top_message".equals(str2) ? "live_detail_top_message" : "live_detail_hourly_rank" : str.equals("live_end") ? "live_end_cover" : str.equals("push") ? "push" : str.equals("h5") ? "h5" : "";
    }

    public static boolean needCollectUnRead(String str) {
        return (StringUtils.isEmpty(str) || str.startsWith("homepage_follow_stream")) ? false : true;
    }
}
