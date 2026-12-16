package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: CreateInfoResp.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/CreateInfoResp;", "Lcom/bytedance/android/openbroadcast/wrapper/model/BaseResponseWrapper;", "()V", "bannerSettings", "Lorg/json/JSONObject;", "getBannerSettings", "()Lorg/json/JSONObject;", "setBannerSettings", "(Lorg/json/JSONObject;)V", "blockStatus", "", "getBlockStatus", "()J", "setBlockStatus", "(J)V", LynxVideoManagerLite.COVER, "", "getCover", "()Ljava/lang/String;", "setCover", "(Ljava/lang/String;)V", "coverAuditStatus", "getCoverAuditStatus", "setCoverAuditStatus", "coverUri", "getCoverUri", "setCoverUri", AppConstants.BUNDLE_TITLE, "getTitle", "setTitle", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class CreateInfoResp extends BaseResponseWrapper {
    private JSONObject bannerSettings;
    private long blockStatus;
    private String cover;
    private long coverAuditStatus;
    private String coverUri;
    private String title;

    public final String getCover() {
        return this.cover;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final String getCoverUri() {
        return this.coverUri;
    }

    public final void setCoverUri(String str) {
        this.coverUri = str;
    }

    public final long getCoverAuditStatus() {
        return this.coverAuditStatus;
    }

    public final void setCoverAuditStatus(long j) {
        this.coverAuditStatus = j;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final long getBlockStatus() {
        return this.blockStatus;
    }

    public final void setBlockStatus(long j) {
        this.blockStatus = j;
    }

    public final JSONObject getBannerSettings() {
        return this.bannerSettings;
    }

    public final void setBannerSettings(JSONObject jSONObject) {
        this.bannerSettings = jSONObject;
    }
}
