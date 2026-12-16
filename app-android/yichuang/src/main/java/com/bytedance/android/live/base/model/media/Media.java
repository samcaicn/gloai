package com.bytedance.android.live.base.model.media;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.media.VideoModel;
import com.bytedance.android.live.base.model.share.ShareSourceInfo;
import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class Media implements IPlayable {
    public static final int CELL_STYLE_A = 1;
    public static final int CELL_STYLE_B = 2;
    public static final int CELL_STYLE_C = 3;
    public static final int MEDIA_DETAIL_TYPE_AD = 1;
    public static final int MEDIA_DETAIL_TYPE_MEDIA = 0;

    @SerializedName("ad_info")
    private MediaAdInfo adInfo;

    @SerializedName("at_users")
    private List<TextExtraStruct> aiteUserItems;

    @SerializedName("allow_comment")
    private boolean allowComment;

    @SerializedName("allow_dislike")
    private boolean allowDislike;

    @SerializedName("allow_share")
    private boolean allowShare;
    private long apiTime;

    @SerializedName("author")
    private User author;

    @SerializedName("auto_play")
    private int autoPlay;

    @SerializedName("cell_height")
    private int cellHeight;

    @SerializedName("cell_style")
    private int cellStyle;

    @SerializedName("cell_width")
    private int cellWidth;

    @SerializedName("comment_delay")
    private int commentDelay;

    @SerializedName("comment_prompts")
    private String commentPrompts;

    @SerializedName("commerce")
    private a commerce;

    @SerializedName("create_time")
    private long createTime;
    private long danmakuShowTime;

    @SerializedName("private_info")
    private MediaDebugInfo debugInfo;

    @SerializedName("description")
    private String description;

    @SerializedName("display_style")
    private int displayStyle;

    @SerializedName("enable_send_flame")
    private boolean enableSendFlame;

    @SerializedName("feed_tips")
    private String feedTips;

    @SerializedName("feed_tips_type")
    private int feedTipsType;

    @SerializedName("guide_card_id")
    private int guideCardId;

    @SerializedName("has_free_flame")
    private boolean hasFreeFlame;

    @SerializedName("has_sync_aweme")
    private boolean hasSyncAweme;

    @SerializedName("hashtag")
    private c hashTag;

    @SerializedName("hide_nickname")
    private boolean hideNickName;

    @SerializedName("id")
    private long id;
    private boolean isDeleted;

    @SerializedName("is_rich")
    private int isRich;

    @SerializedName("stats")
    private MediaItemStats itemStats;

    @SerializedName("location")
    private String location;

    @SerializedName("mark")
    private VideoMark mark;

    @SerializedName("recommend_reason")
    private MediaRecommendReason mediaRecommendReason;

    @SerializedName("media_type")
    private int mediaType;

    @SerializedName("song")
    private d music;

    @SerializedName("new_cell_style")
    private int newCellStyle;
    private boolean noNeedQuery;

    @SerializedName("position")
    private String position;

    @SerializedName("share_description")
    private String shareDesc;

    @SerializedName("share_enable")
    private boolean shareEnable;

    @SerializedName("share_prompts")
    private String sharePrompts;

    @SerializedName("share_source_info")
    private ShareSourceInfo shareSourceInfo;

    @SerializedName("share_strong_guide")
    private int shareStrongGuide;

    @SerializedName("share_text")
    private String shareText;

    @SerializedName("share_tips")
    private String shareTips;

    @SerializedName("share_title")
    private String shareTitle;

    @SerializedName("share_url")
    private String shareUrl;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    private int status;

    @SerializedName("title")
    private String text;

    @SerializedName("tips")
    private String tips;

    @SerializedName("tips_url")
    private String tipsUrl;

    @SerializedName("user_bury")
    private int userBury;

    @SerializedName("user_digg")
    private int userDigg;

    @SerializedName("video")
    private VideoModel videoModel;

    @SerializedName("video_pic_num")
    private int videoPicNum;

    @SerializedName("weibo_share_title")
    private String weiboShareTitle;
    private int mDetailType = 0;

    @SerializedName("from_ad")
    private boolean fromAd = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public @interface MediaDetailType {
    }

    public String getPlayKey() {
        return null;
    }

    public boolean isNativeAd() {
        return false;
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public void setDetailType(int i) {
        this.mDetailType = i;
    }

    public c getHashTag() {
        return this.hashTag;
    }

    public void setHashTag(c cVar) {
        this.hashTag = cVar;
    }

    public int getShareStrongGuide() {
        return this.shareStrongGuide;
    }

    public void setShareStrongGuide(int i) {
        this.shareStrongGuide = i;
    }

    public boolean isFromAd() {
        return this.fromAd;
    }

    public void setFromAd(boolean z) {
        this.fromAd = z;
    }

    public long getDanmakuShowTime() {
        return this.danmakuShowTime;
    }

    public void setDanmakuShowTime(long j) {
        this.danmakuShowTime = j;
    }

    public int getNewCellStyle() {
        return this.newCellStyle;
    }

    public void setNewCellStyle(int i) {
        this.newCellStyle = i;
    }

    public MediaRecommendReason getMediaRecommendReason() {
        return this.mediaRecommendReason;
    }

    public void setMediaRecommendReason(MediaRecommendReason mediaRecommendReason) {
        this.mediaRecommendReason = mediaRecommendReason;
    }

    public String getPosition() {
        return this.position;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public ShareSourceInfo getShareSourceInfo() {
        return this.shareSourceInfo;
    }

    public void setShareSourceInfo(ShareSourceInfo shareSourceInfo) {
        this.shareSourceInfo = shareSourceInfo;
    }

    public List<TextExtraStruct> getAiteUserItems() {
        return this.aiteUserItems;
    }

    public void setAiteUserItems(List<TextExtraStruct> list) {
        this.aiteUserItems = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public String getSharePrompts() {
        return this.sharePrompts;
    }

    public void setSharePrompts(String str) {
        this.sharePrompts = str;
    }

    public String getCommentPrompts() {
        return this.commentPrompts;
    }

    public void setCommentPrompts(String str) {
        this.commentPrompts = str;
    }

    public String getWeiboShareTitle() {
        return this.weiboShareTitle;
    }

    public void setWeiboShareTitle(String str) {
        this.weiboShareTitle = str;
    }

    public int getCommentDelay() {
        return this.commentDelay;
    }

    public void setCommentDelay(int i) {
        this.commentDelay = i;
    }

    public long getApiTime() {
        return this.apiTime;
    }

    public void setApiTime(long j) {
        this.apiTime = j;
    }

    public int getDisplayStyle() {
        return this.displayStyle;
    }

    public void setDisplayStyle(int i) {
        this.displayStyle = i;
    }

    public boolean getShareEnable() {
        return this.shareEnable;
    }

    public void setShareEnable(boolean z) {
        this.shareEnable = z;
    }

    public String getShareText() {
        return this.shareText;
    }

    public void setShareText(String str) {
        this.shareText = str;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getShareTitle() {
        return this.shareTitle;
    }

    public void setShareTitle(String str) {
        this.shareTitle = str;
    }

    public String getShareDesc() {
        return this.shareDesc;
    }

    public void setShareDesc(String str) {
        this.shareDesc = str;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public long getId() {
        return this.id;
    }

    public ImageModel getVideoCoverImage() {
        VideoModel videoModel = this.videoModel;
        if (videoModel != null) {
            return videoModel.getCoverType() != VideoModel.a.MEDIUM ? this.videoModel.getCoverModel() : this.videoModel.getCoverMediumModel();
        }
        return null;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public int getUserDigg() {
        return this.userDigg;
    }

    public void setUserDigg(int i) {
        this.userDigg = i;
    }

    public int getUserBury() {
        return this.userBury;
    }

    public void setUserBury(int i) {
        this.userBury = i;
    }

    public boolean isShareEnable() {
        return this.shareEnable;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public void setMediaType(int i) {
        this.mediaType = i;
    }

    public MediaItemStats getItemStats() {
        return this.itemStats;
    }

    public void setItemStats(MediaItemStats mediaItemStats) {
        this.itemStats = mediaItemStats;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public User getAuthor() {
        return this.author;
    }

    public void setAuthor(User user) {
        this.author = user;
    }

    @Override // com.bytedance.android.live.base.model.media.IPlayable
    public VideoModel getVideoModel() {
        return this.videoModel;
    }

    public void setVideoModel(VideoModel videoModel) {
        this.videoModel = videoModel;
    }

    public int getCellStyle() {
        return this.cellStyle;
    }

    public void setCellStyle(int i) {
        if (i != 1 && i != 2 && i != 3) {
            i = 1;
        }
        this.cellStyle = i;
    }

    public String getTipsUrl() {
        return this.tipsUrl;
    }

    public void setTipsUrl(String str) {
        this.tipsUrl = str;
    }

    public VideoMark getMark() {
        return this.mark;
    }

    public void setMark(VideoMark videoMark) {
        this.mark = videoMark;
    }

    public void update(Media media) {
        if (media != null && media.getId() == this.id) {
            this.text = media.text;
            this.createTime = media.createTime;
            this.userDigg = media.userDigg;
            this.userBury = media.userBury;
            this.mediaType = media.mediaType;
            this.status = media.status;
            updateItemStats(media.itemStats);
            User user = media.author;
            if (user != null) {
                this.author = user;
            }
            VideoModel videoModel = media.videoModel;
            if (videoModel != null) {
                this.videoModel = videoModel;
            }
            this.shareUrl = media.shareUrl;
            this.shareTitle = media.shareTitle;
            this.shareDesc = media.shareDesc;
            this.shareEnable = media.shareEnable;
            this.allowShare = media.allowShare;
            this.allowComment = media.allowComment;
            this.allowDislike = media.allowDislike;
            this.cellStyle = media.cellStyle;
            this.tips = media.tips;
            this.tipsUrl = media.tipsUrl;
            MediaDebugInfo mediaDebugInfo = media.debugInfo;
            if (mediaDebugInfo != null) {
                this.debugInfo = mediaDebugInfo;
            }
            VideoMark videoMark = media.mark;
            if (videoMark != null) {
                this.mark = videoMark;
            }
            this.shareText = media.shareText;
            this.cellHeight = media.cellHeight;
            this.cellWidth = media.cellWidth;
            this.feedTipsType = media.feedTipsType;
            this.feedTips = media.feedTips;
            this.location = media.location;
            this.displayStyle = media.displayStyle;
            this.commentDelay = media.commentDelay;
            this.guideCardId = media.guideCardId;
            this.sharePrompts = media.sharePrompts;
            this.commentPrompts = media.commentPrompts;
            this.weiboShareTitle = media.weiboShareTitle;
            this.shareTips = media.shareTips;
            this.enableSendFlame = media.enableSendFlame;
            this.hideNickName = media.hideNickName;
            this.music = media.music;
            this.videoPicNum = media.videoPicNum;
            this.apiTime = media.getApiTime();
            this.noNeedQuery = media.noNeedQuery;
            a aVar = media.commerce;
            if (aVar != null) {
                this.commerce = aVar;
            }
        }
    }

    public void updateItemStats(MediaItemStats mediaItemStats) {
        if (mediaItemStats == null) {
            return;
        }
        MediaItemStats mediaItemStats2 = this.itemStats;
        if (mediaItemStats2 == null) {
            this.itemStats = mediaItemStats;
            return;
        }
        mediaItemStats2.setCommentCount(mediaItemStats.getCommentCount());
        this.itemStats.setDiggCount(Math.max(mediaItemStats.getDiggCount(), this.itemStats.getDiggCount()));
        this.itemStats.setPlayCount(Math.max(mediaItemStats.getPlayCount(), this.itemStats.getPlayCount()));
        this.itemStats.setShareCount(Math.max(mediaItemStats.getShareCount(), this.itemStats.getShareCount()));
    }

    public boolean isDeleted() {
        return this.isDeleted;
    }

    public void setDeleted(boolean z) {
        this.isDeleted = z;
    }

    public boolean isAllowShare() {
        return this.allowShare;
    }

    public void setAllowShare(boolean z) {
        this.allowShare = z;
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

    public String getTips() {
        return this.tips;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public MediaDebugInfo getDebugInfo() {
        return this.debugInfo;
    }

    public void setDebugInfo(MediaDebugInfo mediaDebugInfo) {
        this.debugInfo = mediaDebugInfo;
    }

    public int getCellHeight() {
        return this.cellHeight;
    }

    public void setCellHeight(int i) {
        this.cellHeight = i;
    }

    public int getCellWidth() {
        return this.cellWidth;
    }

    public void setCellWidth(int i) {
        this.cellWidth = i;
    }

    public int getFeedTipsType() {
        return this.feedTipsType;
    }

    public void setFeedTipsType(int i) {
        this.feedTipsType = i;
    }

    public String getFeedTips() {
        return this.feedTips;
    }

    public void setFeedTips(String str) {
        this.feedTips = str;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public int getGuideCardId() {
        return this.guideCardId;
    }

    public void setGuideCardId(int i) {
        this.guideCardId = i;
    }

    public String getShareTips() {
        return this.shareTips;
    }

    public void setShareTips(String str) {
        this.shareTips = str;
    }

    public boolean isEnableSendFlame() {
        return this.enableSendFlame;
    }

    public void setEnableSendFlame(boolean z) {
        this.enableSendFlame = z;
    }

    public MediaAdInfo getAdInfo() {
        return this.adInfo;
    }

    public void setAdInfo(MediaAdInfo mediaAdInfo) {
        this.adInfo = mediaAdInfo;
    }

    public boolean isBitRate() {
        return (getVideoModel() == null || getVideoModel().getQualityInfo() == null || getVideoModel().getQualityInfo().size() <= 1) ? false : true;
    }

    public boolean isHasFreeFlame() {
        return this.hasFreeFlame;
    }

    public void setHasFreeFlame(boolean z) {
        this.hasFreeFlame = z;
    }

    public boolean isHideNickName() {
        return this.hideNickName;
    }

    public void setHideNickName(boolean z) {
        this.hideNickName = z;
    }

    public int getAutoPlay() {
        return this.autoPlay;
    }

    public void setAutoPlay(int i) {
        this.autoPlay = i;
    }

    public d getMusic() {
        return this.music;
    }

    public void setMusic(d dVar) {
        this.music = dVar;
    }

    public a getCommerce() {
        return this.commerce;
    }

    public void setCommerce(a aVar) {
        this.commerce = aVar;
    }

    public int getVideoPicNum() {
        return this.videoPicNum;
    }

    public void setVideoPicNum(int i) {
        this.videoPicNum = i;
    }

    public int getIsRich() {
        return this.isRich;
    }

    public void setIsRich(int i) {
        this.isRich = i;
    }

    public boolean isHasSyncAweme() {
        return this.hasSyncAweme;
    }

    public void setHasSyncAweme(boolean z) {
        this.hasSyncAweme = z;
    }

    public String getAdStatus() {
        return isNativeAd() ? "ad" : isFromAd() ? "normal" : "";
    }

    public boolean isNoNeedQuery() {
        return this.noNeedQuery;
    }

    public void setNoNeedQuery(boolean z) {
        this.noNeedQuery = z;
    }
}
