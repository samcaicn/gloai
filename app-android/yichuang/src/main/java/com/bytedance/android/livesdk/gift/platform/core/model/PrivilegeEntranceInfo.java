package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PrivilegeEntranceInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u0006\u0010%\u001a\u00020&J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\u0095\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00104\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\fHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019¨\u00068"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/model/PrivilegeEntranceInfo;", "", "content", "", IHostAction.BUNDLE_URL, "text", "Lcom/bytedance/android/livesdkapi/message/Text;", "defaultPrompt", "bubbleBackgroundImage", "Lcom/bytedance/android/live/base/model/FlexImageModel;", "bubbleText", "entranceType", "", "bubbleInfo", "taskId", "bubbleUrl", "awardTips", "lightInfo", "Lcom/bytedance/android/livesdk/gift/platform/core/model/LightInfo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/message/Text;Ljava/lang/String;Lcom/bytedance/android/live/base/model/FlexImageModel;Lcom/bytedance/android/livesdkapi/message/Text;ILjava/lang/String;ILjava/lang/String;Lcom/bytedance/android/livesdkapi/message/Text;Lcom/bytedance/android/livesdk/gift/platform/core/model/LightInfo;)V", "getAwardTips", "()Lcom/bytedance/android/livesdkapi/message/Text;", "getBubbleBackgroundImage", "()Lcom/bytedance/android/live/base/model/FlexImageModel;", "getBubbleInfo", "()Ljava/lang/String;", "getBubbleText", "getBubbleUrl", "getContent", "getDefaultPrompt", "getEntranceType", "()I", "getLightInfo", "()Lcom/bytedance/android/livesdk/gift/platform/core/model/LightInfo;", "getTaskId", "getText", "getUrl", "canShowBgPop", "", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.c.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PrivilegeEntranceInfo {

    /* renamed from: a, reason: from toString */
    @SerializedName("content")
    private final String content;

    /* renamed from: b, reason: from toString */
    @SerializedName(IHostAction.BUNDLE_URL)
    private final String url;

    /* renamed from: c, reason: from toString */
    @SerializedName("text")
    private final Text text;

    /* renamed from: d, reason: from toString */
    @SerializedName("default_prompt")
    private final String defaultPrompt;

    /* renamed from: e, reason: from toString */
    @SerializedName("bubble_background_image")
    private final FlexImageModel bubbleBackgroundImage;

    /* renamed from: f, reason: from toString */
    @SerializedName("bubble_text")
    private final Text bubbleText;

    /* renamed from: g, reason: from toString */
    @SerializedName("entrance_type")
    private final int entranceType;

    /* renamed from: h, reason: from toString */
    @SerializedName("bubble_info")
    private final String bubbleInfo;

    /* renamed from: i, reason: from toString */
    @SerializedName("task_id")
    private final int taskId;

    /* renamed from: j, reason: from toString */
    @SerializedName("bubble_url")
    private final String bubbleUrl;

    /* renamed from: k, reason: from toString */
    @SerializedName("award_tips")
    private final Text awardTips;

    /* renamed from: l, reason: from toString */
    @SerializedName("light_info")
    private final LightInfo lightInfo;

    public PrivilegeEntranceInfo() {
        this(null, null, null, null, null, null, 0, null, 0, null, null, null, 4095, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PrivilegeEntranceInfo.class)) {
            return false;
        }
        PrivilegeEntranceInfo privilegeEntranceInfo = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast(other, PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
        return l.a(this.content, privilegeEntranceInfo.content) && l.a(this.url, privilegeEntranceInfo.url) && l.a(this.text, privilegeEntranceInfo.text) && l.a(this.defaultPrompt, privilegeEntranceInfo.defaultPrompt) && l.a(this.bubbleBackgroundImage, privilegeEntranceInfo.bubbleBackgroundImage) && l.a(this.bubbleText, privilegeEntranceInfo.bubbleText) && this.entranceType == privilegeEntranceInfo.entranceType && l.a(this.bubbleInfo, privilegeEntranceInfo.bubbleInfo) && this.taskId == privilegeEntranceInfo.taskId && l.a(this.bubbleUrl, privilegeEntranceInfo.bubbleUrl) && l.a(this.awardTips, privilegeEntranceInfo.awardTips) && l.a(this.lightInfo, privilegeEntranceInfo.lightInfo);
    }

    public int hashCode() {
        String str = this.content;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.url;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Text text = this.text;
        int hashCode3 = (hashCode2 + (text != null ? text.hashCode() : 0)) * 31;
        String str3 = this.defaultPrompt;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        FlexImageModel flexImageModel = this.bubbleBackgroundImage;
        int hashCode5 = (hashCode4 + (flexImageModel != null ? flexImageModel.hashCode() : 0)) * 31;
        Text text2 = this.bubbleText;
        int hashCode6 = (((hashCode5 + (text2 != null ? text2.hashCode() : 0)) * 31) + this.entranceType) * 31;
        String str4 = this.bubbleInfo;
        int hashCode7 = (((hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.taskId) * 31;
        String str5 = this.bubbleUrl;
        int hashCode8 = (hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Text text3 = this.awardTips;
        int hashCode9 = (hashCode8 + (text3 != null ? text3.hashCode() : 0)) * 31;
        LightInfo lightInfo = this.lightInfo;
        return hashCode9 + (lightInfo != null ? lightInfo.hashCode() : 0);
    }

    public String toString() {
        return "PrivilegeEntranceInfo(content=" + this.content + ", url=" + this.url + ", text=" + this.text + ", defaultPrompt=" + this.defaultPrompt + ", bubbleBackgroundImage=" + this.bubbleBackgroundImage + ", bubbleText=" + this.bubbleText + ", entranceType=" + this.entranceType + ", bubbleInfo=" + this.bubbleInfo + ", taskId=" + this.taskId + ", bubbleUrl=" + this.bubbleUrl + ", awardTips=" + this.awardTips + ", lightInfo=" + this.lightInfo + ")";
    }

    public PrivilegeEntranceInfo(String str, String str2, Text text, String str3, FlexImageModel flexImageModel, Text text2, int i, String str4, int i2, String str5, Text text3, LightInfo lightInfo) {
        this.content = str;
        this.url = str2;
        this.text = text;
        this.defaultPrompt = str3;
        this.bubbleBackgroundImage = flexImageModel;
        this.bubbleText = text2;
        this.entranceType = i;
        this.bubbleInfo = str4;
        this.taskId = i2;
        this.bubbleUrl = str5;
        this.awardTips = text3;
        this.lightInfo = lightInfo;
    }

    public /* synthetic */ PrivilegeEntranceInfo(String str, String str2, Text text, String str3, FlexImageModel flexImageModel, Text text2, int i, String str4, int i2, String str5, Text text3, LightInfo lightInfo, int i3, g gVar) {
        this((i3 & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i3 & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2, (i3 & 4) != 0 ? (Text) ZeusTransformUtils.preCheckCast((Object) null, Text.class, "com.byted.broadcast.lite") : text, (i3 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (i3 & 16) != 0 ? (FlexImageModel) ZeusTransformUtils.preCheckCast((Object) null, FlexImageModel.class, "com.byted.broadcast.lite") : flexImageModel, (i3 & 32) != 0 ? (Text) ZeusTransformUtils.preCheckCast((Object) null, Text.class, "com.byted.broadcast.lite") : text2, (i3 & 64) != 0 ? 1 : i, (i3 & 128) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str4, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str5, (i3 & 1024) != 0 ? (Text) ZeusTransformUtils.preCheckCast((Object) null, Text.class, "com.byted.broadcast.lite") : text3, (i3 & 2048) != 0 ? (LightInfo) ZeusTransformUtils.preCheckCast((Object) null, LightInfo.class, "com.byted.broadcast.lite") : lightInfo);
    }

    /* renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: c, reason: from getter */
    public final Text getText() {
        return this.text;
    }

    /* renamed from: d, reason: from getter */
    public final FlexImageModel getBubbleBackgroundImage() {
        return this.bubbleBackgroundImage;
    }

    /* renamed from: e, reason: from getter */
    public final Text getBubbleText() {
        return this.bubbleText;
    }

    /* renamed from: f, reason: from getter */
    public final int getEntranceType() {
        return this.entranceType;
    }

    /* renamed from: g, reason: from getter */
    public final String getBubbleInfo() {
        return this.bubbleInfo;
    }

    /* renamed from: h, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    /* renamed from: i, reason: from getter */
    public final String getBubbleUrl() {
        return this.bubbleUrl;
    }

    /* renamed from: j, reason: from getter */
    public final Text getAwardTips() {
        return this.awardTips;
    }

    /* renamed from: k, reason: from getter */
    public final LightInfo getLightInfo() {
        return this.lightInfo;
    }

    public final boolean a() {
        FlexImageModel flexImageModel = this.bubbleBackgroundImage;
        return (flexImageModel == null || flexImageModel.getUrls() == null || this.bubbleBackgroundImage.getUrls().size() <= 0) ? false : true;
    }
}
