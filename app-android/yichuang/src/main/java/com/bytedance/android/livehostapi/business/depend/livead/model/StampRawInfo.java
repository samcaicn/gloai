package com.bytedance.android.livehostapi.business.depend.livead.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SaveStampModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampRawInfo;", "", "()V", "customizeCoverUri", "", "getCustomizeCoverUri", "()Ljava/lang/String;", "setCustomizeCoverUri", "(Ljava/lang/String;)V", "id", "getId", "setId", "screenShotUri", "getScreenShotUri", "setScreenShotUri", "startPageUrl", "getStartPageUrl", "setStartPageUrl", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", "type", "", "getType", "()J", "setType", "(J)V", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StampRawInfo {

    @SerializedName("type")
    private long type;

    @SerializedName("id")
    private String id = "";

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private String title = "";

    @SerializedName("screen_shot_uri")
    private String screenShotUri = "";

    @SerializedName("start_page_url")
    private String startPageUrl = "";

    @SerializedName("customized_cover_uri")
    private String customizeCoverUri = "";

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        l.d(str, "<set-?>");
        this.id = str;
    }

    public final long getType() {
        return this.type;
    }

    public final void setType(long j) {
        this.type = j;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        l.d(str, "<set-?>");
        this.title = str;
    }

    public final String getScreenShotUri() {
        return this.screenShotUri;
    }

    public final void setScreenShotUri(String str) {
        l.d(str, "<set-?>");
        this.screenShotUri = str;
    }

    public final String getStartPageUrl() {
        return this.startPageUrl;
    }

    public final void setStartPageUrl(String str) {
        l.d(str, "<set-?>");
        this.startPageUrl = str;
    }

    public final String getCustomizeCoverUri() {
        return this.customizeCoverUri;
    }

    public final void setCustomizeCoverUri(String str) {
        l.d(str, "<set-?>");
        this.customizeCoverUri = str;
    }
}
