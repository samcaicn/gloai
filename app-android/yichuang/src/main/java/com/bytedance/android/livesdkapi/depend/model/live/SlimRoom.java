package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SlimRoom {

    @SerializedName("client_version")
    String clientVersion;

    @SerializedName("id")
    long id;

    @SerializedName("is_official_channel_room")
    public boolean isOfficialChannelRoom;

    @SerializedName("common_label_list")
    String labels;

    @SerializedName("layout")
    public long layout;

    @SerializedName("orientation")
    int orientation;

    @SerializedName("owner_user_id")
    long ownerUserId;

    @SerializedName("os_type")
    int platform;

    @SerializedName("private_info")
    String privateInfo;

    @SerializedName("stream_url")
    StreamUrl streamUrl;

    @SerializedName("live_type_third_party")
    @Deprecated
    public boolean isThirdParty = false;

    @SerializedName("live_type_screenshot")
    @Deprecated
    public boolean isScreenshot = false;

    @SerializedName("live_type_audio")
    @Deprecated
    boolean liveTypeAudio = false;

    public void init() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            streamUrl.validatePullUrl();
            if (this.streamUrl.getLiveCoreSDKData() != null) {
                this.streamUrl.validateMultiPullData();
            }
        }
    }

    public String buildPullUrl() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return buildPullUrl(streamUrl.defaultQualityName);
    }

    public String buildPullUrl(String str) {
        String str2;
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null || (str2 = (String) ZeusTransformUtils.preCheckCast(streamUrl.qualityMap.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        UrlBuilder urlBuilder = new UrlBuilder(str2);
        urlBuilder.addParam("anchor_device_platform", this.platform);
        urlBuilder.addParam("anchor_version", this.clientVersion);
        urlBuilder.addParam(IPerformanceManager.Params.room_id, this.id);
        urlBuilder.addParam("anchor_id", this.ownerUserId);
        return urlBuilder.build();
    }

    public String getSdkParams() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return getSdkParams(streamUrl.defaultQualityName);
    }

    public String getSdkParams(String str) {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(streamUrl.sdkParamsMap.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getMultiStreamData() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null || streamUrl.getLiveCoreSDKData() == null || this.streamUrl.getLiveCoreSDKData().getPullData() == null) {
            return null;
        }
        return this.streamUrl.getLiveCoreSDKData().getPullData().getStreamData();
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null || streamUrl.getLiveCoreSDKData() == null || this.streamUrl.getLiveCoreSDKData().getDefaultQuality() == null) {
            return null;
        }
        return this.streamUrl.getLiveCoreSDKData().getDefaultQuality().sdkKey;
    }

    public StreamUrlExtra getStreamUrlExtra() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getExtra();
    }

    public LiveMode getStreamType() {
        if (this.layout == 1) {
            return LiveMode.OFFICIAL_ACTIVITY;
        }
        if (this.isScreenshot) {
            return LiveMode.SCREEN_RECORD;
        }
        if (this.isThirdParty) {
            return LiveMode.THIRD_PARTY;
        }
        if (this.liveTypeAudio) {
            return LiveMode.AUDIO;
        }
        return LiveMode.VIDEO;
    }

    public StreamUrlExtra getStreamUrlExtraSafely() {
        StreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        return streamUrlExtra == null ? new StreamUrlExtra() : streamUrlExtra;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public long getLayout() {
        return this.layout;
    }

    public void setLayout(long j) {
        this.layout = j;
    }

    public long getOwnerUserId() {
        return this.ownerUserId;
    }

    public void setOwnerUserId(long j) {
        this.ownerUserId = j;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    public void setClientVersion(String str) {
        this.clientVersion = str;
    }

    public int getPlatform() {
        return this.platform;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public String getLabels() {
        return this.labels;
    }

    public void setLabels(String str) {
        this.labels = str;
    }

    public String getPrivateInfo() {
        return this.privateInfo;
    }

    public void setPrivateInfo(String str) {
        this.privateInfo = str;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    public void setStreamUrl(StreamUrl streamUrl) {
        this.streamUrl = streamUrl;
    }
}
