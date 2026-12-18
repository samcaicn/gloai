package com.bytedance.android.livesdkapi.depend.model.live;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.d_;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HotsoonAd implements d {
    public static final int DISPLAY_PICTURE = 1;
    public static final int DISPLAY_POSITION_INVALID = 0;
    public static final int DISPLAY_POSITION_LIVE_FEED = 1;
    public static final int DISPLAY_VIDEO = 0;

    @SerializedName("allow_comment")
    private boolean allowComment;

    @SerializedName("allow_dislike")
    private boolean allowDislike;

    @SerializedName("allow_share")
    private boolean allowShare;

    @SerializedName("app_name")
    private String appName;

    @SerializedName("appleid")
    private String appleId;

    @SerializedName("author")
    private AuthorInfo author;

    @SerializedName("auto_open")
    private int autoOpen;

    @SerializedName("button_text")
    private String buttonText;

    @SerializedName("click_track_url_list")
    private List<String> clickTrackUrlList;

    @SerializedName("digg_count")
    private long diggCount;

    @SerializedName("display_type")
    private int displayType = 0;

    @SerializedName("download_url")
    private String downloadUrl;

    @SerializedName("effective_play_time")
    private int effectivePlayTime;

    @SerializedName("effective_play_track_url_list")
    private List<String> effectivePlayTrackUrlList;

    @SerializedName("filter_words")
    private List<FilterWord> filterWords;

    @SerializedName("hide_if_exists")
    private int hideIfExists;

    @SerializedName("id")
    private long id;

    @SerializedName("image_list")
    private List<SimpleImage> imageList;

    @SerializedName(Api.COL_LABEL)
    private String label;

    @SerializedName("learn_more_bg_color")
    private String learnMoreBgColor;

    @SerializedName("log_extra")
    private String logExtra;
    private String log_pb;

    @SerializedName(AppConstants.KEY_OPEN_URL)
    private String openUrl;

    @SerializedName("package")
    private String packages;

    @SerializedName("play_track_url_list")
    private List<String> playTrackUrlList;

    @SerializedName("playover_track_url_list")
    private List<String> playover_track_url_list;
    private String requestId;

    @SerializedName("show_button_seconds")
    private int showButtonSeconds;

    @SerializedName("show_mask_times")
    private int showMaskTimes;
    private long subId;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    private String title;

    @SerializedName("track_url_list")
    private List<String> trackUrlList;

    @SerializedName("type")
    private String type;

    @SerializedName("use_compound_land_page")
    private boolean useCompoundLandPage;

    @SerializedName("video_info")
    private VideoInfo videoInfo;

    @SerializedName("web_title")
    private String webTitle;

    @SerializedName("web_url")
    private String webUrl;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ActionType {
        public static final int CONVERT_CLICK = 4;
        public static final int OPEN_LANDING_PAGE = 3;
        public static final int OPEN_VIDEO_DETAIL = 2;
        public static final int OPEN_WEB = 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class AdType {
        public static final String TYPE_APP = "app";
        public static final String TYPE_COUNSEL = "counsel";
        public static final String TYPE_DIAL = "dial";
        public static final String TYPE_FORM = "form";
        public static final String TYPE_SDK = "sdk";
        public static final String TYPE_WEB = "web";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface HotsoonAdDisplayPosition {
    }

    public h author() {
        return null;
    }

    public ImageModel cover() {
        return null;
    }

    public List<Object> getDislikeReason() {
        return null;
    }

    public String getVideoUrl() {
        return null;
    }

    public String subtitle() {
        return null;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public long getSubId() {
        return this.subId;
    }

    public void setSubId(long j) {
        this.subId = j;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public String getLog_pb() {
        return this.log_pb;
    }

    public void setLog_pb(String str) {
        this.log_pb = str;
    }

    public long getId() {
        return this.id;
    }

    public String getMixId() {
        return String.valueOf(this.id);
    }

    public String getHostMixId() {
        return String.valueOf(this.id) + "_" + String.valueOf(this.subId);
    }

    public String getTrackMixId(int i) {
        return String.valueOf(this.id) + "_" + String.valueOf(this.subId) + "_" + String.valueOf(i);
    }

    public String title() {
        return this.title;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public void setLogExtra(String str) {
        this.logExtra = str;
    }

    public List<SimpleImage> getImageList() {
        return this.imageList;
    }

    public void setImageList(List<SimpleImage> list) {
        this.imageList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public AuthorInfo getAuthor() {
        return this.author;
    }

    public void setAuthor(AuthorInfo authorInfo) {
        this.author = authorInfo;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public String getWebTitle() {
        return this.webTitle;
    }

    public void setWebTitle(String str) {
        this.webTitle = str;
    }

    public String getAppleId() {
        return this.appleId;
    }

    public void setAppleId(String str) {
        this.appleId = str;
    }

    public String getPackages() {
        return this.packages;
    }

    public void setPackages(String str) {
        this.packages = str;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public int getHideIfExists() {
        return this.hideIfExists;
    }

    public void setHideIfExists(int i) {
        this.hideIfExists = i;
    }

    public int getAutoOpen() {
        return this.autoOpen;
    }

    public void setAutoOpen(int i) {
        this.autoOpen = i;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public List<String> getTrackUrlList() {
        return this.trackUrlList;
    }

    public void setTrackUrlList(List<String> list) {
        this.trackUrlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<String> getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public void setClickTrackUrlList(List<String> list) {
        this.clickTrackUrlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean isAllowComment() {
        return this.allowComment;
    }

    public void setAllowComment(boolean z) {
        this.allowComment = z;
    }

    public boolean isAllowDislike() {
        return this.allowDislike;
    }

    public void setAllowDislike(boolean z) {
        this.allowDislike = z;
    }

    public boolean isAllowShare() {
        return this.allowShare;
    }

    public void setAllowShare(boolean z) {
        this.allowShare = z;
    }

    public long getDiggCount() {
        return this.diggCount;
    }

    public void setDiggCount(long j) {
        this.diggCount = j;
    }

    public VideoInfo getVideoInfo() {
        return this.videoInfo;
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.videoInfo = videoInfo;
    }

    public List<FilterWord> getFilterWords() {
        return this.filterWords;
    }

    public void setFilterWords(List<FilterWord> list) {
        this.filterWords = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public int getShowButtonSeconds() {
        return this.showButtonSeconds;
    }

    public void setShowButtonSeconds(int i) {
        this.showButtonSeconds = i;
    }

    public String getLearnMoreBgColor() {
        return this.learnMoreBgColor;
    }

    public void setLearnMoreBgColor(String str) {
        this.learnMoreBgColor = str;
    }

    public int getShowMaskTimes() {
        return this.showMaskTimes;
    }

    public void setShowMaskTimes(int i) {
        this.showMaskTimes = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public List<String> getPlayTrackUrlList() {
        return this.playTrackUrlList;
    }

    public void setPlayTrackUrlList(List<String> list) {
        this.playTrackUrlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<String> getPlayover_track_url_list() {
        return this.playover_track_url_list;
    }

    public void setPlayover_track_url_list(List<String> list) {
        this.playover_track_url_list = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<String> getEffectivePlayTrackUrlList() {
        return this.effectivePlayTrackUrlList;
    }

    public void setEffectivePlayTrackUrlList(List<String> list) {
        this.effectivePlayTrackUrlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public int getEffectivePlayTime() {
        return this.effectivePlayTime;
    }

    public void setEffectivePlayTime(int i) {
        this.effectivePlayTime = i;
    }

    public boolean isUseCompoundLandPage() {
        return this.useCompoundLandPage;
    }

    public void setUseCompoundLandPage(boolean z) {
        this.useCompoundLandPage = z;
    }

    public JSONObject buildEventCommonParams() {
        return buildEventCommonParams("", 0L);
    }

    public JSONObject buildEventCommonParams(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_ad_event", 1);
            jSONObject.put("log_extra", getLogExtra());
            if (j > 0) {
                jSONObject.put(Api.KEY_DURATION, j);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("refer", str);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SimpleImage {

        @SerializedName("height")
        private int height;

        @SerializedName(AppConstants.BUNDLE_URI)
        private String uri;

        @SerializedName("url_list")
        private List<String> urlList;

        @SerializedName("width")
        private int width;

        public int getWidth() {
            return this.width;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setUrlList(List<String> list) {
            this.urlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public String getUri() {
            return this.uri;
        }

        public void setUri(String str) {
            this.uri = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FilterWord {

        @SerializedName("id")
        public String id;

        @SerializedName("is_selected")
        public boolean isSelected;

        @SerializedName("name")
        public String name;

        public String getId() {
            return this.id;
        }

        public void setId(String str) {
            this.id = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public boolean isSelected() {
            return this.isSelected;
        }

        public void setSelected(boolean z) {
            this.isSelected = z;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class VideoInfo {

        @SerializedName("url_list")
        private List<String> stringList;

        @SerializedName("thumb_height")
        private int thumbHeight;

        @SerializedName("thumb_width")
        private int thumbWidth;

        @SerializedName("video_duration")
        private int videoDuration;

        @SerializedName(ILiveRoomPlayFragment.EXTRA_ENTER_VIDEO_ID)
        private String videoId;

        @SerializedName("video_transpose")
        private int videoTranspose;

        public int getVideoDuration() {
            return this.videoDuration;
        }

        public void setVideoDuration(int i) {
            this.videoDuration = i;
        }

        public int getVideoTranspose() {
            return this.videoTranspose;
        }

        public void setVideoTranspose(int i) {
            this.videoTranspose = i;
        }

        public int getThumbWidth() {
            return this.thumbWidth;
        }

        public void setThumbWidth(int i) {
            this.thumbWidth = i;
        }

        public int getThumbHeight() {
            return this.thumbHeight;
        }

        public void setThumbHeight(int i) {
            this.thumbHeight = i;
        }

        public List<String> getStringList() {
            return this.stringList;
        }

        public void setStringList(List<String> list) {
            this.stringList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public String getVideoId() {
            return this.videoId;
        }

        public void setVideoId(String str) {
            this.videoId = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class AuthorInfo {

        @SerializedName("avatar")
        private SimpleImage avatar;

        @SerializedName("nickname")
        private String nickname;

        public String getNickname() {
            return this.nickname;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public SimpleImage getAvatar() {
            return this.avatar;
        }

        public void setAvatar(SimpleImage simpleImage) {
            this.avatar = simpleImage;
        }
    }
}
