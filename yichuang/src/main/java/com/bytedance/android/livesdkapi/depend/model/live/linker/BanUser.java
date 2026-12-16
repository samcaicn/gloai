package com.bytedance.android.livesdkapi.depend.model.live.linker;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BanUser {

    @SerializedName("anchor_explain")
    public String anchorExplain;

    @SerializedName("audience_explain")
    public String audienceExplain;

    @SerializedName("reason")
    public String reason;

    @SerializedName("url")
    public String url;

    @SerializedName("open_id")
    public String userId;

    public boolean isValidAudienceLinkBan(boolean z) {
        if (z) {
            return !TextUtils.isEmpty(this.anchorExplain);
        }
        return !TextUtils.isEmpty(this.audienceExplain);
    }

    public String toString() {
        return "BanUser{userId=" + this.userId + ", reason='" + this.reason + "', url='" + this.url + "', anchorExplain='" + this.anchorExplain + "', audienceExplain='" + this.audienceExplain + "'}";
    }
}
