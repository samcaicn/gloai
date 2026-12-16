package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AdDataParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/live/AdDataParams;", "", Api.KEY_AID, "", "cid", "log_extra", "", "liveSDKInfoExtra", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getAid", "()Ljava/lang/Long;", "setAid", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCid", "setCid", "getLiveSDKInfoExtra", "()Ljava/lang/String;", "getLog_extra", "setLog_extra", "(Ljava/lang/String;)V", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AdDataParams {

    @SerializedName(alternate = {AppConstants.BUNDLE_AD_ID}, value = Api.KEY_AID)
    private Long aid;

    @SerializedName(alternate = {"creative_id"}, value = "cid")
    private Long cid;

    @SerializedName("live_sdk_info_extra")
    private final String liveSDKInfoExtra;

    @SerializedName("log_extra")
    private String log_extra;

    public AdDataParams(Long l, Long l2, String str, String str2) {
        this.aid = l;
        this.cid = l2;
        this.log_extra = str;
        this.liveSDKInfoExtra = str2;
    }

    public final Long getAid() {
        return this.aid;
    }

    public final void setAid(Long l) {
        this.aid = l;
    }

    public final Long getCid() {
        return this.cid;
    }

    public final void setCid(Long l) {
        this.cid = l;
    }

    public final String getLog_extra() {
        return this.log_extra;
    }

    public final void setLog_extra(String str) {
        this.log_extra = str;
    }

    public final String getLiveSDKInfoExtra() {
        return this.liveSDKInfoExtra;
    }
}
