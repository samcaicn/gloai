package com.bytedance.android.livehostapi.business.depend.share;

import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.share.LiveWebShareMode;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveWebShareParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011R&\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R&\u00101\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001e\u00104\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0006\"\u0004\b6\u0010\bR \u00107\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u0010\bR \u0010:\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0006\"\u0004\b<\u0010\b¨\u0006="}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/share/LiveWebShareParams;", "", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "desc", "getDesc", "setDesc", "hideContacts", "", "getHideContacts", "()I", "setHideContacts", "(I)V", "hideShareItems", "getHideShareItems", "setHideShareItems", "image", "getImage", "setImage", "image_url", "getImage_url", "setImage_url", "innerUrl", "getInnerUrl", "setInnerUrl", "needLogin", "", "getNeedLogin", "()Z", "setNeedLogin", "(Z)V", "platform", "getPlatform", "setPlatform", "qrCode", "getQrCode", "setQrCode", "shareChannels", "", "Lcom/bytedance/android/livesdkapi/depend/model/share/LiveWebShareMode;", "getShareChannels", "()Ljava/util/List;", "setShareChannels", "(Ljava/util/List;)V", "shareItems", "getShareItems", "setShareItems", "tips", "getTips", "setTips", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", IHostAction.BUNDLE_URL, "getUrl", "setUrl", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveWebShareParams {

    @SerializedName("content")
    private String content;

    @SerializedName("desc")
    private String desc;

    @SerializedName("hideContacts")
    private int hideContacts;

    @SerializedName("hideShareItems")
    private int hideShareItems;

    @SerializedName("image")
    private String image;

    @SerializedName("image_url")
    private String image_url;

    @SerializedName("needLogin")
    private boolean needLogin;

    @SerializedName("platform")
    private String platform;

    @SerializedName(FileUtils.QRCODE)
    private int qrCode;

    @SerializedName("shareChannels")
    private List<LiveWebShareMode> shareChannels;

    @SerializedName("shareitems")
    private List<String> shareItems;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private String title;

    @SerializedName(IHostAction.BUNDLE_URL)
    private String url;

    @SerializedName("tips")
    private String tips = "";

    @SerializedName("innerUrl")
    private String innerUrl = "";

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final String getImage_url() {
        return this.image_url;
    }

    public final void setImage_url(String str) {
        this.image_url = str;
    }

    public final String getContent() {
        return this.content;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final String getImage() {
        return this.image;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final List<LiveWebShareMode> getShareChannels() {
        return this.shareChannels;
    }

    public final void setShareChannels(List<LiveWebShareMode> list) {
        this.shareChannels = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final int getHideContacts() {
        return this.hideContacts;
    }

    public final void setHideContacts(int i) {
        this.hideContacts = i;
    }

    public final int getHideShareItems() {
        return this.hideShareItems;
    }

    public final void setHideShareItems(int i) {
        this.hideShareItems = i;
    }

    public final List<String> getShareItems() {
        return this.shareItems;
    }

    public final void setShareItems(List<String> list) {
        this.shareItems = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final String getTips() {
        return this.tips;
    }

    public final void setTips(String str) {
        l.d(str, "<set-?>");
        this.tips = str;
    }

    public final String getInnerUrl() {
        return this.innerUrl;
    }

    public final void setInnerUrl(String str) {
        l.d(str, "<set-?>");
        this.innerUrl = str;
    }

    public final int getQrCode() {
        return this.qrCode;
    }

    public final void setQrCode(int i) {
        this.qrCode = i;
    }

    public final boolean getNeedLogin() {
        return this.needLogin;
    }

    public final void setNeedLogin(boolean z) {
        this.needLogin = z;
    }
}
