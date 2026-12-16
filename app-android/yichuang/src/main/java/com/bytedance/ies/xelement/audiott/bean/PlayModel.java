package com.bytedance.ies.xelement.audiott.bean;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PlayModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\f\u0010\u001d\u001a\u00020\u0012*\u00020\u001eH\u0002R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;", "", "quality", "", "encryptType", "videoModelJsonObj", "Lcom/google/gson/JsonObject;", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getEncryptType", "()Ljava/lang/String;", "getQuality", "getVideoModelJsonObj", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "getResolution", "Lcom/ss/ttvideoengine/Resolution;", "getVideoModel", "Lcom/ss/ttvideoengine/model/VideoModel;", "hashCode", "", "makeVideoModel", "jsonObj", "toString", "isValid", "Lcom/ss/ttvideoengine/model/VideoRef;", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class PlayModel {

    @SerializedName("type")
    private final String encryptType;

    @SerializedName("quality")
    private final String quality;

    @SerializedName("video_model")
    private final JsonObject videoModelJsonObj;

    public PlayModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PlayModel copy$default(PlayModel playModel, String str, String str2, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playModel.quality;
        }
        if ((i & 2) != 0) {
            str2 = playModel.encryptType;
        }
        if ((i & 4) != 0) {
            jsonObject = playModel.videoModelJsonObj;
        }
        return playModel.copy(str, str2, jsonObject);
    }

    /* renamed from: component1, reason: from getter */
    public final String getQuality() {
        return this.quality;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEncryptType() {
        return this.encryptType;
    }

    /* renamed from: component3, reason: from getter */
    public final JsonObject getVideoModelJsonObj() {
        return this.videoModelJsonObj;
    }

    public final PlayModel copy(String quality, String encryptType, JsonObject videoModelJsonObj) {
        return new PlayModel(quality, encryptType, videoModelJsonObj);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PlayModel.class)) {
            return false;
        }
        PlayModel playModel = (PlayModel) ZeusTransformUtils.preCheckCast(other, PlayModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.quality, playModel.quality) && l.a(this.encryptType, playModel.encryptType) && l.a(this.videoModelJsonObj, playModel.videoModelJsonObj);
    }

    public int hashCode() {
        String str = this.quality;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.encryptType;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        JsonObject jsonObject = this.videoModelJsonObj;
        return hashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "PlayModel(quality=" + this.quality + ", encryptType=" + this.encryptType + ", videoModelJsonObj=" + this.videoModelJsonObj + ")";
    }

    public PlayModel(String str, String str2, JsonObject jsonObject) {
        this.quality = str;
        this.encryptType = str2;
        this.videoModelJsonObj = jsonObject;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getEncryptType() {
        return this.encryptType;
    }

    public /* synthetic */ PlayModel(String str, String str2, JsonObject jsonObject, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? (JsonObject) ZeusTransformUtils.preCheckCast((Object) null, JsonObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : jsonObject);
    }

    public final JsonObject getVideoModelJsonObj() {
        return this.videoModelJsonObj;
    }

    public final Resolution getResolution() {
        String str = this.quality;
        return l.a(str, Quality.EXCELLENT.getE()) ? Resolution.SuperHigh : l.a(str, Quality.GOOD.getE()) ? Resolution.H_High : l.a(str, Quality.REGULAR.getE()) ? Resolution.Standard : Resolution.Standard;
    }

    public final VideoModel getVideoModel() {
        JsonObject jsonObject = this.videoModelJsonObj;
        if (jsonObject != null) {
            return makeVideoModel(jsonObject);
        }
        return null;
    }

    private final VideoModel makeVideoModel(JsonObject jsonObj) {
        try {
            VideoModel videoModel = new VideoModel();
            VideoRef videoRef = new VideoRef();
            videoRef.extractFields(new JSONObject(jsonObj.toString()));
            if (!isValid(videoRef)) {
                return null;
            }
            videoModel.setVideoRef(videoRef);
            return videoModel;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final boolean isValid(VideoRef videoRef) {
        return ((VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mStatus == 10;
    }
}
