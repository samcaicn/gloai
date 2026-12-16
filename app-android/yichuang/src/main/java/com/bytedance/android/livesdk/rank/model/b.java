package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: DailyRankResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {

    @SerializedName("ranks")
    public List<i> a;

    @SerializedName("anchor_info")
    public i b;

    @SerializedName("seats")
    public List<i> c;

    @SerializedName("charts_description")
    public String d;

    @SerializedName("subtitle")
    public String e;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    public String f;

    @SerializedName("begin_time")
    public long g;

    @SerializedName("direction")
    public String h;

    @SerializedName("region_name")
    public String i;

    @SerializedName("is_hide_entrance")
    public boolean j;

    @SerializedName("top_img_url")
    public String k;

    @SerializedName("delta_time")
    public long l;

    @SerializedName("last_hour_description")
    public String m;

    @SerializedName("rules_url")
    public String n;

    @SerializedName("rules_url_v2")
    public String o;

    @SerializedName("highlight_content")
    public String p;

    @SerializedName("anchor_region_info")
    public i q;

    @SerializedName("anchor_shop_info")
    public i r;

    @SerializedName("currency")
    public String s;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DailyRankResult{subtitle='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.f);
        sb.append('\'');
        sb.append(", regionName='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", anchorInfo='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", item size='");
        List<i> list = this.a;
        sb.append(list == null ? -1 : list.size());
        sb.append('\'');
        sb.append('}');
        return sb.toString();
    }
}
