package com.bytedance.android.livesdkapi.depend.model.live;

import android.text.TextUtils;
import com.bytedance.android.live.base.f.a_;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StreamUrl implements Serializable {
    public static final int PROVIDER_CHINANETCENTER = 2;
    public static final int PROVIDER_KINGSOFT = 1;
    private String bindNodeRtmpUrl;

    @SerializedName("candidate_resolution")
    List<String> candidateResolution;

    @SerializedName("rtmp_pull_url_params")
    String defaultPullSdkParams;

    @SerializedName("default_resolution")
    String defaultResolution;

    @SerializedName("extra")
    StreamUrlExtra extra;

    @SerializedName("flv_pull_url")
    Map<String, String> flvPullUrl;

    @SerializedName("id")
    long id;

    @SerializedName("id_str")
    String idStr;

    @SerializedName("live_core_sdk_data")
    LiveCoreSDKData liveCoreSDKData;
    private String ngbRTMPUrl;

    @SerializedName("flv_pull_url_params")
    Map<String, String> pullSdkParams;

    @SerializedName("rtmp_push_url_params")
    String pushSdkParams;

    @SerializedName("push_urls")
    List<String> pushUrlList;

    @SerializedName("resolution_name")
    Map<String, String> resolutionName;

    @SerializedName("rtmp_pull_url")
    String rtmpPullUrl;

    @SerializedName("rtmp_push_url")
    String rtmpPushUrl;

    @SerializedName("stream_control_type")
    public int streamControlType = 0;
    public final LinkedHashMap<String, String> qualityMap = new LinkedHashMap<>();
    public final LinkedHashMap<String, String> sdkParamsMap = new LinkedHashMap<>();
    final LinkedList<LiveCoreSDKData.Quality> qualityList = new LinkedList<>();
    public String defaultQualityName = null;
    private String lowestQualityName = null;
    public LiveCoreSDKData.Quality multiDefaultQuality = null;
    private LiveCoreSDKData.Quality multiLowestQuality = null;

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getRtmpPushUrl() {
        return a.a(this.ngbRTMPUrl) ? this.rtmpPushUrl : this.ngbRTMPUrl;
    }

    public String getPullSdkParams() {
        Map<String, String> map = this.pullSdkParams;
        if (map != null) {
            return (String) ZeusTransformUtils.preCheckCast(map.get("ORIGIN"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public void setRtmpPushUrl(String str) {
        this.rtmpPushUrl = str;
    }

    public List<String> getPushUrlList() {
        return this.pushUrlList;
    }

    @SerializedName("push_urls")
    public void setPushUrlList(List<String> list) {
        this.pushUrlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setFlvPullUrl(Map<String, String> map) {
        this.flvPullUrl = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setResolutionName(Map<String, String> map) {
        this.resolutionName = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setCandidateResolution(List<String> list) {
        this.candidateResolution = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setDefaultResolution(String str) {
        this.defaultResolution = str;
    }

    public void setRtmpPullUrl(String str) {
        this.rtmpPullUrl = str;
    }

    public StreamUrlExtra getExtra() {
        return this.extra;
    }

    public void setExtra(StreamUrlExtra streamUrlExtra) {
        this.extra = streamUrlExtra;
    }

    public void setNgbRTMPUrl(String str) {
        this.ngbRTMPUrl = str;
    }

    public void validatePullUrl() {
        String str;
        this.qualityMap.clear();
        this.sdkParamsMap.clear();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        List<String> list = this.candidateResolution;
        if (list != null && this.resolutionName != null && this.flvPullUrl != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str3 = (String) ZeusTransformUtils.preCheckCast(this.resolutionName.get(str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str3 != null && (str = (String) ZeusTransformUtils.preCheckCast(this.flvPullUrl.get(str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    Map<String, String> map = this.pullSdkParams;
                    String str4 = map == null ? null : (String) ZeusTransformUtils.preCheckCast(map.get(str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.qualityMap.put(str3, str);
                    this.sdkParamsMap.put(str3, str4);
                    if (str2.equals(this.defaultResolution)) {
                        this.defaultQualityName = str3;
                    } else if (this.defaultQualityName == null) {
                        this.defaultQualityName = str3;
                    }
                    if (this.lowestQualityName == null) {
                        this.lowestQualityName = str3;
                    }
                }
            }
        }
        Map<String, String> map2 = this.resolutionName;
        if (map2 != null && map2.size() > 0 && !TextUtils.isEmpty(this.defaultResolution)) {
            String str5 = (String) ZeusTransformUtils.preCheckCast(this.resolutionName.get(this.defaultResolution), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.defaultQualityName = str5;
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(this.rtmpPullUrl)) {
                if (this.qualityMap.isEmpty()) {
                    this.lowestQualityName = this.defaultQualityName;
                }
                this.qualityMap.put(this.defaultQualityName, this.rtmpPullUrl);
                this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
            }
        }
        if (!this.qualityMap.isEmpty() || TextUtils.isEmpty(this.rtmpPullUrl)) {
            return;
        }
        this.defaultQualityName = Constants.DEFAULT_GROUP;
        this.lowestQualityName = Constants.DEFAULT_GROUP;
        this.qualityMap.put(Constants.DEFAULT_GROUP, this.rtmpPullUrl);
        this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
    }

    public void validateMultiPullData() {
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
        this.qualityList.clear();
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData == null) {
            return;
        }
        if (liveCoreSDKData.getQualityList() != null && this.liveCoreSDKData.getQualityList().size() >= 0) {
            Iterator<LiveCoreSDKData.Quality> it = this.liveCoreSDKData.getQualityList().iterator();
            while (it.hasNext()) {
                LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(it.next(), LiveCoreSDKData.Quality.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.qualityList.add(quality);
                if (this.multiLowestQuality == null) {
                    this.multiLowestQuality = quality;
                }
            }
        }
        this.multiDefaultQuality = this.liveCoreSDKData.getDefaultQuality();
        if (this.qualityList.isEmpty()) {
            LiveCoreSDKData.Quality quality2 = this.multiDefaultQuality;
            this.multiLowestQuality = quality2;
            this.qualityList.add(quality2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isPullUrlValid() {
        validatePullUrl();
        return !this.qualityMap.isEmpty();
    }

    public String getDefaultQuality() {
        return this.defaultQualityName;
    }

    public String getLowestQuality() {
        return this.lowestQualityName;
    }

    public Set<String> getQualities() {
        return this.qualityMap.keySet();
    }

    public boolean isMultiPullDataValid() {
        if (this.liveCoreSDKData == null) {
            return false;
        }
        validateMultiPullData();
        return !this.qualityList.isEmpty();
    }

    public String getMultiStreamDefaultQualityName() {
        LiveCoreSDKData.Quality quality = this.multiDefaultQuality;
        return quality == null ? "" : quality.name;
    }

    public String getMultiStreamLowestQualityName() {
        LiveCoreSDKData.Quality quality = this.multiLowestQuality;
        return quality == null ? "" : quality.name;
    }

    public List<LiveCoreSDKData.Quality> getQualityList() {
        return this.qualityList;
    }

    public String getBindNodeRtmpUrl() {
        return this.bindNodeRtmpUrl;
    }

    public void setBindNodeRtmpUrl(String str) {
        this.bindNodeRtmpUrl = str;
    }

    public String getRtmpPullUrl() {
        return this.rtmpPullUrl;
    }

    public String getIdStr() {
        return this.idStr;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    public String getPushSdkParams() {
        return this.pushSdkParams;
    }

    @SerializedName("rtmp_push_url_params")
    public void setPushSdkParams(String str) {
        this.pushSdkParams = str;
    }

    public LiveCoreSDKData getLiveCoreSDKData() {
        return this.liveCoreSDKData;
    }

    @SerializedName("live_core_sdk_data")
    public void setLiveCoreSDKData(LiveCoreSDKData liveCoreSDKData) {
        this.liveCoreSDKData = liveCoreSDKData;
    }

    public String getMultiStreamData() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData == null || liveCoreSDKData.getPullData() == null) {
            return null;
        }
        return this.liveCoreSDKData.getPullData().getStreamData();
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData == null || liveCoreSDKData.getDefaultQuality() == null) {
            return null;
        }
        return this.liveCoreSDKData.getDefaultQuality().sdkKey;
    }
}
