package com.bytedance.android.livesdkapi.depend.model.feed;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VideoModel {
    private static final CoverType DEFAULT_COVER_TYPE = CoverType.LARGE;

    @SerializedName("allow_cache")
    private boolean allowCache;

    @SerializedName("avg_color")
    private int avgColor;

    @SerializedName("cover_medium")
    private ImageModel coverMediumModel;

    @SerializedName(LynxVideoManagerLite.COVER)
    private ImageModel coverModel;

    @SerializedName("cover_thumb")
    private ImageModel coverThumbModel;

    @SerializedName("download_url")
    private List<String> downloadList;

    @SerializedName(Api.KEY_DURATION)
    private double duration;

    @SerializedName("dynamic_cover")
    private ImageModel dynamicCoverModel;

    @SerializedName("height")
    private int height;

    @SerializedName("quality_info")
    private List<Object> qualityInfo;

    @SerializedName(AppConstants.BUNDLE_URI)
    private String uri;

    @SerializedName("url_list")
    private List<String> urlList;

    @SerializedName("width")
    private int width;

    @SerializedName("preload_size")
    private int preloadSize = 512000;
    private CoverType mCoverType = DEFAULT_COVER_TYPE;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum CoverType {
        LARGE,
        MEDIUM,
        THUMB;

        public static CoverType valueOf(String str) {
            return (CoverType) ZeusTransformUtils.preCheckCast(Enum.valueOf(CoverType.class, str), CoverType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public CoverType getCoverType() {
        return this.mCoverType;
    }

    public void setCoverType(CoverType coverType) {
        this.mCoverType = coverType;
    }

    public boolean isAllowCache() {
        return this.allowCache;
    }

    public void setAllowCache(boolean z) {
        this.allowCache = z;
    }

    public String getUri() {
        return this.uri;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public List<String> getDownloadList() {
        return this.downloadList;
    }

    public void setDownloadList(List<String> list) {
        this.downloadList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setUrlList(List<String> list) {
        this.urlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public double getDuration() {
        return this.duration;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    public ImageModel getCoverModel() {
        return this.coverModel;
    }

    public void setCoverModel(ImageModel imageModel) {
        this.coverModel = imageModel;
    }

    public ImageModel getDynamicCoverModel() {
        return this.dynamicCoverModel;
    }

    public void setDynamicCoverModel(ImageModel imageModel) {
        this.dynamicCoverModel = imageModel;
    }

    public ImageModel getCoverMediumModel() {
        return this.coverMediumModel;
    }

    public void setCoverMediumModel(ImageModel imageModel) {
        this.coverMediumModel = imageModel;
    }

    public ImageModel getCoverThumbModel() {
        return this.coverThumbModel;
    }

    public void setCoverThumbModel(ImageModel imageModel) {
        this.coverThumbModel = imageModel;
    }

    public List<Object> getQualityInfo() {
        return this.qualityInfo;
    }

    public void setQualityInfo(List<Object> list) {
        this.qualityInfo = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getUnbitratedUri() {
        return TextUtils.isEmpty(getUri()) ? "" : getUri();
    }

    public List<Object> getBitRate() {
        return this.qualityInfo;
    }

    public int getPreloadSize() {
        return this.preloadSize;
    }

    public void setPreloadSize(int i) {
        this.preloadSize = i;
    }
}
