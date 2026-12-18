package com.bytedance.android.livesdkapi.depend.model.live;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.d_;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.livesdk.chatroom.model.interact.e;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.TextScrollConfigUtils;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Room implements d {
    public static final int ROOM_FINISH = 4;
    public static final int ROOM_FINISH_REASON_FORCE_FINISH_OF_ILLEGAL = 8;
    public static final int ROOM_FINISH_REASON_NORMAL = 1;
    public static final int ROOM_FINISH_REASON_PAUSE_OVER = 7;
    public static final int ROOM_FINISH_REASON_STREAM_PUSH_FAILED = 6;
    public static final long ROOM_LAYOUT_MEDIA = 1;
    public static final int ROOM_MSG_FOLD_TYPE_AUDIENCE = 2;
    public static final int ROOM_MSG_FOLD_TYPE_AUDIENCE_HIDE = 3;
    public static final int ROOM_MSG_FOLD_TYPE_DEFAULT = 0;
    public static final int ROOM_MSG_INTERCEPTOR_TYPE = 1;
    public static final int ROOM_PAUSE = 3;
    public static final int ROOM_PLAYING = 2;
    public static final int ROOM_PREPARE = 1;
    public static final int ROOM_TOB_LITE_STATUS_ACTIVITY = 1;
    public static final int ROOM_TOB_LITE_STATUS_VIEW = 2;
    public static final long ROOM_TYPE_D3_ACTIVITY = 4;
    public static final long ROOM_TYPE_KOI_ACTIVITY = 3;
    public static final long ROOM_TYPE_NORMAL = 0;

    @Deprecated
    public static final long ROOM_TYPE_OFFICIAL_ACTIVITY = 1;
    public static final long ROOM_TYPE_STAR_ACTIVITY = 2;
    public static final String USER_FROM_FOLLOW = "2";
    public static final String USER_FROM_LIVE_FEED_FOLLOW = "2001";
    public static final String USER_FROM_PROFILE = "3";
    public static final String USER_FROM_PUSH = "4";
    public static final String USER_FROM_RECOMMEND = "1";
    public static final String USER_FROM_TIMELINE = "0";
    public static final String USER_FROM_WEB = "5";
    public String adRawString;

    @SerializedName("anchor_abmap")
    public AnchorABMap anchorAbMap;

    @SerializedName("anchor_scheduled_time_text")
    public String anchorScheduledTimeText;

    @SerializedName("anchor_share_text")
    String anchorShareText;

    @SerializedName("anchor_tab_type")
    public int anchorTabType;

    @SerializedName("app_id")
    public long appId;

    @SerializedName("assist_label")
    public LabelInfo assistLabel;

    @SerializedName("auto_cover")
    public long autoCover;

    @SerializedName("background")
    public ImageModel background;

    @SerializedName("border_info")
    public RoomBorderInfo borderInfo;

    @SerializedName("business_live")
    public int businessLive;
    private i cachedListPlayerInfoData;

    @SerializedName("client_version")
    String clientVersion;

    @SerializedName("comment_box")
    public CommentConfig commentConfig;

    @SerializedName("content_label")
    public ImageModel contentLabel;

    @SerializedName("content_tag")
    public String contentTag;

    @SerializedName(LynxVideoManagerLite.COVER)
    ImageModel cover;

    @SerializedName("create_time")
    long createTime;

    @SerializedName("deco_list")
    List<RoomDecoration> decorationList;

    @SerializedName("like_count")
    public int diggCount;

    @SerializedName("dynamic_cover")
    ImageModel dynamicCover;

    @SerializedName("dynamic_label")
    public LabelInfo dynamicLabel;

    @SerializedName("extra")
    public ExtraInfo extra;

    @SerializedName("fansclub_msg_style")
    public int fansMessageStyle;

    @SerializedName("finish_url")
    public String finish_url;

    @SerializedName("follow_msg_style")
    public int followMessageStyle;

    @SerializedName("game_category")
    public GameCategoryInfo gameCategoryInfo;

    @SerializedName("game_extra")
    public GameExtraInfo gameExtraInfo;

    @SerializedName("gift_msg_style")
    public int giftMessageStyle;

    @SerializedName("has_commerce_goods")
    public boolean hasCommerceGoods;

    @SerializedName("ranklist_audience_type")
    public int hideOnlineCountEnable;

    @SerializedName("id")
    long id;

    @SerializedName("id_str")
    String idStr;

    @SerializedName("introduction")
    public String introduction;
    public boolean isDouPlusPromotion;

    @SerializedName("live_type_screenshot")
    @Deprecated
    public boolean isScreenshot;

    @SerializedName("live_type_third_party")
    @Deprecated
    public boolean isThirdParty;

    @SerializedName("layout")
    public long layout;
    public e linkInitResult;

    @SerializedName("linker_map")
    public Map<String, Long> linkMap;

    @SerializedName(IPerformanceManager.MODULE_LINK_MIC)
    RoomLinkInfo linkMicInfoGson;
    public int linkMicScene;

    @SerializedName("linker_detail")
    public LinkerDetail linkerDetail;

    @SerializedName("challenge_info")
    public LiveHashTagInfo liveHashTagInfo;

    @SerializedName("hot_sentence_info")
    public LiveHotSpotInfo liveHotSpotInfo;
    private List<RoomStampInfo> liveRoomStampInfos;

    @SerializedName("stamps")
    public String liveRoomStampsJson;
    private String logPb;

    @SerializedName("guide_button")
    public ImageModel mGuideButton;

    @SerializedName("preview_copy")
    public String mPreviewCopy;
    private String mRequestId;

    @SerializedName("room_auth")
    public RoomAuthStatus mRoomAuthStatus;
    private String mUserFrom;

    @SerializedName("wait_copy")
    public String mWaitCopy;

    @SerializedName("message")
    public String message;

    @SerializedName("mosaic_status")
    int mosaicStatus;

    @SerializedName("mosaic_tip")
    String mosaicTip;
    public long nowTime;

    @SerializedName("official_channel")
    public OfficialChannelInfo officialChannelInfo;

    @SerializedName("operation_label")
    public ImageModel operationLabel;

    @SerializedName("originalRoomId")
    public String originalRoomId;

    @SerializedName("owner")
    User owner;

    @SerializedName("owner_open_id")
    public String ownerOpenId;

    @SerializedName("owner_union_id")
    String ownerUnionId;

    @SerializedName("paid_live_data")
    public PaidLiveData paidLiveData;

    @SerializedName("os_type")
    int platform;

    @SerializedName("prompts")
    public String prompts;

    @SerializedName("luckymoney_num")
    public int redEnvelopeNumber;

    @SerializedName("room_cart")
    public RoomCart roomCart;

    @SerializedName("room_layout")
    public int roomLayout;

    @SerializedName("scroll_config")
    public String scrollConfig;

    @SerializedName("share_msg_style")
    public int shareMessageStyle;

    @SerializedName("share_url")
    String shareUrl;

    @SerializedName("short_touch_area_config")
    public ShortTermIndicatorConfig shortTermIndicatorConfig;

    @SerializedName("short_title")
    public String shortTitle;

    @SerializedName("is_show_user_card_switch")
    public boolean showBanUserCardSwitch;

    @SerializedName("source_type")
    String sourceType;

    @SerializedName("stats")
    RoomStats stats;

    @SerializedName("status")
    int status;

    @SerializedName("stream_id")
    long streamId;

    @SerializedName("stream_url")
    StreamUrl streamUrl;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    String title;

    @SerializedName("toolbar_data")
    public LiveToolbarData toolbarData;

    @SerializedName("top_fans")
    List<TopFanTicket> topFanTickets;

    @SerializedName("use_filter")
    public boolean unusedEffect;

    @SerializedName("user_count")
    int userCount;

    @SerializedName("user_share_text")
    String userShareText;

    @SerializedName("video_feed_tag")
    public String videoFeedTag;

    @SerializedName("with_draw_something")
    public boolean withDrawSomething;

    @SerializedName("with_ktv")
    public boolean withKtv;

    @SerializedName("with_linkmic")
    boolean withLinkMic;
    private boolean isLiteTobBroadcast = false;
    private boolean isLiteTobBroadcastActivity = false;
    private boolean isLiteTobBroadcastView = false;
    private int tobLiteStatus = 0;

    @SerializedName("live_type_audio")
    @Deprecated
    boolean liveTypeAudio = false;
    public boolean isFromRecommendCard = false;
    public String liveReason = "";

    public List<Object> getDislikeReason() {
        return null;
    }

    public String getVideoUrl() {
        return "";
    }

    @Deprecated
    public boolean isOfficial() {
        return false;
    }

    public boolean isStar() {
        return false;
    }

    public boolean isSupportCamera() {
        return true;
    }

    public String subtitle() {
        return "";
    }

    public int getRoomLayout() {
        return this.roomLayout;
    }

    public void setRoomLayout(int i) {
        this.roomLayout = i;
    }

    public void setRoomAuthStatus(RoomAuthStatus roomAuthStatus) {
        this.mRoomAuthStatus = roomAuthStatus;
    }

    public RoomAuthStatus getRoomAuthStatus() {
        return this.mRoomAuthStatus;
    }

    public boolean getShowBanUserCardSwitch() {
        return this.showBanUserCardSwitch;
    }

    public void setShowBanUserCardSwitch(boolean z) {
        this.showBanUserCardSwitch = z;
    }

    public String getIdStr() {
        return this.idStr;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    public long getId() {
        return this.id;
    }

    public String getMixId() {
        return String.valueOf(this.id);
    }

    public h author() {
        return this.owner;
    }

    public String title() {
        return this.title;
    }

    public ImageModel cover() {
        return this.cover;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public long getStreamId() {
        return this.streamId;
    }

    public void setStreamId(long j) {
        this.streamId = j;
    }

    public User getOwner() {
        return this.owner;
    }

    public void setOwner(User user) {
        this.owner = user;
    }

    public StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    public StreamUrlExtra getStreamUrlExtra() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getExtra();
    }

    public StreamUrlExtra getStreamUrlExtraSafely() {
        StreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        return streamUrlExtra == null ? new StreamUrlExtra() : streamUrlExtra;
    }

    public StreamUrlExtra.SrConfig getStreamSrConfig() {
        StreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        if (streamUrlExtra == null) {
            return null;
        }
        return streamUrlExtra.getSrConfig();
    }

    @SerializedName("stream_url")
    public void setStreamUrl(StreamUrl streamUrl) {
        this.streamUrl = streamUrl;
    }

    public RoomLinkInfo getLinkMicInfo() {
        return this.linkMicInfoGson;
    }

    public void setLinkMicInfo(RoomLinkInfo roomLinkInfo) {
        this.linkMicInfoGson = roomLinkInfo;
    }

    public RoomStats getStats() {
        return this.stats;
    }

    public void setStats(RoomStats roomStats) {
        this.stats = roomStats;
    }

    public List<TopFanTicket> getTopFanTickets() {
        return this.topFanTickets;
    }

    public void setTopFanTickets(List<TopFanTicket> list) {
        this.topFanTickets = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public ImageModel getDynamicCover() {
        return this.dynamicCover;
    }

    public void setDynamicCover(ImageModel imageModel) {
        this.dynamicCover = imageModel;
    }

    public void setUserFrom(String str) {
        this.mUserFrom = str;
    }

    public String getUserFrom() {
        return this.mUserFrom;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public void setRequestId(String str) {
        this.mRequestId = str;
    }

    public int getMosaicStatus() {
        return this.mosaicStatus;
    }

    public void setMosaicStatus(int i) {
        this.mosaicStatus = i;
    }

    public String getMosaicTip() {
        return this.mosaicTip;
    }

    public void setMosaicTip(String str) {
        this.mosaicTip = str;
    }

    public List<RoomDecoration> getDecorationList() {
        return this.decorationList;
    }

    public void setDecorationList(List<RoomDecoration> list) {
        this.decorationList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getVideoFeedTag() {
        return this.videoFeedTag;
    }

    public void setVideoFeedTag(String str) {
        this.videoFeedTag = str;
    }

    public boolean isWithLinkMic() {
        return this.withLinkMic;
    }

    public void setWithLinkMic(boolean z) {
        this.withLinkMic = z;
    }

    public int getPlatform() {
        return this.platform;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    public void setClientVersion(String str) {
        this.clientVersion = str;
    }

    public boolean isLiveTypeAudio() {
        return this.liveTypeAudio;
    }

    public void setLiveTypeAudio(boolean z) {
        this.liveTypeAudio = z;
    }

    public ImageModel getCover() {
        return this.cover;
    }

    public void setSourceType(String str) {
        this.sourceType = str;
    }

    public String getSourceType() {
        return this.sourceType;
    }

    @SerializedName(LynxVideoManagerLite.COVER)
    public void setCover(ImageModel imageModel) {
        this.cover = imageModel;
    }

    public static boolean isValid(Room room) {
        return (room == null || room.getId() <= 0 || room.getOwner() == null) ? false : true;
    }

    public boolean isPullUrlValid() {
        StreamUrl streamUrl = this.streamUrl;
        return streamUrl != null && streamUrl.isPullUrlValid();
    }

    public boolean isMultiPullDataValid() {
        StreamUrl streamUrl = this.streamUrl;
        return streamUrl != null && streamUrl.isMultiPullDataValid();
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
        urlBuilder.addParam("anchor_id", this.ownerOpenId);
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
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getMultiStreamData();
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl == null) {
            return null;
        }
        return streamUrl.getMultiStreamDefaultQualitySdkKey();
    }

    public boolean hasCommerceGoods() {
        return this.hasCommerceGoods;
    }

    public void init() {
        StreamUrl streamUrl = this.streamUrl;
        if (streamUrl != null) {
            streamUrl.validatePullUrl();
            if (this.streamUrl.getLiveCoreSDKData() != null) {
                this.streamUrl.validateMultiPullData();
            }
        }
    }

    public String getLog_pb() {
        return this.logPb;
    }

    public void setLog_pb(String str) {
        this.logPb = str;
    }

    public LiveMode getStreamType() {
        if (this.roomLayout == 1) {
            return LiveMode.MEDIA;
        }
        if (this.layout == 1) {
            return LiveMode.MEDIA;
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

    public boolean isKoiRoom() {
        return this.layout == 3;
    }

    public boolean isD3Room() {
        return this.layout == 4;
    }

    public boolean isMediaRoom() {
        return this.roomLayout == 1 || this.layout == 1;
    }

    public boolean hasMicRoomField() {
        return this.roomLayout == 2;
    }

    public String getUserShareText() {
        return this.userShareText;
    }

    public void setUserShareText(String str) {
        this.userShareText = str;
    }

    public String getAnchorShareText() {
        return this.anchorShareText;
    }

    public void setAnchorShareText(String str) {
        this.anchorShareText = str;
    }

    public boolean isUnusedEffect() {
        return this.unusedEffect;
    }

    public void setUnusedEffect(boolean z) {
        this.unusedEffect = z;
    }

    public ShortTermIndicatorConfig getShortTermIndicatorConfig() {
        return this.shortTermIndicatorConfig;
    }

    public void setShortTermIndicatorConfig(ShortTermIndicatorConfig shortTermIndicatorConfig) {
        this.shortTermIndicatorConfig = shortTermIndicatorConfig;
    }

    public LiveHashTagInfo getLiveHashTagInfo() {
        return this.liveHashTagInfo;
    }

    public void setLiveHashTagInfo(LiveHashTagInfo liveHashTagInfo) {
        this.liveHashTagInfo = liveHashTagInfo;
    }

    public String getLiveHashTagJsonStr() {
        return GsonHelper.get().toJson(this.liveHashTagInfo);
    }

    public LiveHotSpotInfo getLiveHotSpotInfo() {
        return this.liveHotSpotInfo;
    }

    public void setLiveHotSpotInfo(String str) {
        try {
            this.liveHotSpotInfo = (LiveHotSpotInfo) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, LiveHotSpotInfo.class), LiveHotSpotInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            Log.e("hot_spot_info", "gson hot spot failure, json: " + str + ", error: " + e.toString());
        }
    }

    public i getCachedListPlayerInfoData() {
        return this.cachedListPlayerInfoData;
    }

    public void setCachedListPlayerInfoData(i iVar) {
        this.cachedListPlayerInfoData = iVar;
    }

    public TextScrollConfigUtils.TextSpeed getTextSpeed() {
        if (TextUtils.isEmpty(this.scrollConfig)) {
            return null;
        }
        return TextScrollConfigUtils.getTextSpeed(this.scrollConfig);
    }

    public long getAutoCover() {
        return this.autoCover;
    }

    public boolean allowGift() {
        RoomAuthStatus roomAuthStatus = this.mRoomAuthStatus;
        return roomAuthStatus == null || roomAuthStatus.enableGift;
    }

    public boolean isHideOnlineCount() {
        return this.hideOnlineCountEnable == 1;
    }

    public String getOwnerUserId() {
        return this.ownerOpenId;
    }

    public void setOwnerUserId(String str) {
        this.ownerOpenId = str;
    }

    public String getOwnerUnionId() {
        return this.ownerUnionId;
    }

    public void setOwnerUnionId(String str) {
        this.ownerUnionId = str;
    }

    public int getAudienceCount() {
        RoomStats roomStats;
        int i = this.userCount;
        return (!isMediaRoom() || (roomStats = this.stats) == null) ? i : roomStats.getTotalUser();
    }

    public String getRoomTag() {
        String str = this.originalRoomId;
        return str != null ? str : this.idStr;
    }

    public List<RoomStampInfo> getRoomStamps() {
        try {
            if (this.liveRoomStampInfos == null) {
                this.liveRoomStampInfos = (List) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(this.liveRoomStampsJson, new TypeToken<List<RoomStampInfo>>() { // from class: com.bytedance.android.livesdkapi.depend.model.live.Room.1
                }.getType()), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return this.liveRoomStampInfos;
        } catch (Exception e) {
            Log.e("stamp", "gson hot spot failure, json: " + this.liveRoomStampsJson + ", error: " + e.toString());
            return null;
        }
    }

    public boolean isPaidLive() {
        PaidLiveData paidLiveData = this.paidLiveData;
        return (paidLiveData == null || paidLiveData.paidType == 0) ? false : true;
    }

    public String getAudienceLinkOpt() {
        AnchorABMap anchorABMap = this.anchorAbMap;
        if (anchorABMap == null) {
            return null;
        }
        return String.valueOf(anchorABMap.audienceOpt);
    }

    public int getPcOpenCamera() {
        AnchorABMap anchorABMap = this.anchorAbMap;
        if (anchorABMap == null) {
            return 0;
        }
        return anchorABMap.pcNewLayout;
    }

    public long getRoomId() {
        return this.id;
    }

    public boolean isLiteTobBroadcast() {
        return this.isLiteTobBroadcast;
    }

    public void setLiteTobBroadcast(boolean z) {
        this.isLiteTobBroadcast = z;
    }

    public int getTobLiteStatus() {
        return this.tobLiteStatus;
    }

    public void setTobLiteStatus(int i) {
        this.tobLiteStatus = i;
    }
}
