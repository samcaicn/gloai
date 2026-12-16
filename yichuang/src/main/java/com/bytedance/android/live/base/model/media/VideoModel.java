package com.bytedance.android.live.base.model.media;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class VideoModel {
    private static final a DEFAULT_COVER_TYPE = a.LARGE;
    public static final int GIF_TYPE = 0;
    public static final int WEBP_TYPE = 1;

    @SerializedName("allow_cache")
    private boolean allowCache;

    @SerializedName("avg_color")
    private int avgColor;

    @SerializedName("cover_medium")
    private ImageModel coverMediumModel;

    @SerializedName("cover")
    private ImageModel coverModel;

    @SerializedName("cover_thumb")
    private ImageModel coverThumbModel;

    @SerializedName("download_url")
    private List<String> downloadList;

    @SerializedName("duration")
    private double duration;

    @SerializedName(alternate = {"dynamic_cover"}, value = "cover_animated")
    private ImageModel dynamicCoverModel;

    @SerializedName("first_frame")
    private ImageModel firstFrame;

    @SerializedName("gif_type")
    private int gifType;

    @SerializedName("gif_url_list")
    private List<String> gifUrlList;

    @SerializedName("height")
    private int height;

    @SerializedName("long_duration")
    private float longDuration;

    @SerializedName("long_uri")
    private String longUri;

    @SerializedName("long_url")
    private List<String> longUrls;

    @SerializedName("quality_info")
    private List<Object> qualityInfo;

    @SerializedName("uri")
    private String uri;

    @SerializedName("url_list")
    private List<String> urlList;

    @SerializedName("videoLocalPath")
    private String videoLocalPath;

    @SerializedName("watermark")
    private boolean waterMark;

    @SerializedName("width")
    private int width;

    @SerializedName("preload_size")
    private int preloadSize = 512000;
    private a mCoverType = DEFAULT_COVER_TYPE;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        LARGE,
        MEDIUM,
        THUMB;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public int getGifType() {
        return this.gifType;
    }

    public void setGifType(int i) {
        this.gifType = i;
    }

    public List<String> getGifUrlList() {
        return this.gifUrlList;
    }

    public void setGifUrlList(List<String> list) {
        this.gifUrlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public boolean isWaterMark() {
        return this.waterMark;
    }

    public void setWaterMark(boolean z) {
        this.waterMark = z;
    }

    public a getCoverType() {
        return this.mCoverType;
    }

    public void setCoverType(a aVar) {
        this.mCoverType = aVar;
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

    public String getLongUri() {
        return this.longUri;
    }

    public void setLongUri(String str) {
        this.longUri = str;
    }

    public List<String> getLongUrls() {
        return this.longUrls;
    }

    public void setLongUrls(List<String> list) {
        this.longUrls = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public List<String> getDownloadList() {
        return this.downloadList;
    }

    public void setDownloadList(List<String> list) {
        this.downloadList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public void setUrlList(List<String> list) {
        this.urlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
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

    public float getLongDuration() {
        return this.longDuration;
    }

    public void setLongDuration(float f) {
        this.longDuration = f;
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
        this.qualityInfo = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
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

    public ImageModel getFirstFrame() {
        return this.firstFrame;
    }

    public void setFirstFrame(ImageModel imageModel) {
        this.firstFrame = imageModel;
    }

    public String getVideoLocalPath() {
        return this.videoLocalPath;
    }

    public void setVideoLocalPath(String str) {
        this.videoLocalPath = str;
    }
}
