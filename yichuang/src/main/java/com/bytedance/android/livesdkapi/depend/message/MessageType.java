package com.bytedance.android.livesdkapi.depend.message;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum MessageType {
    HELLO(0, "Hello"),
    SETTING(0, "Setting"),
    GET_SETTING(0, "GetSettting"),
    REQUEST_RECONNECT(0, "RequestReconnect"),
    TOOLBAR_CONTROL_MESSAGE(0, "WebcastOpenToolBarControlMessage"),
    DEFAULT(0, "--default--"),
    DIGG(0, "WebcastOpenDiggMessage"),
    GIFT(0, "WebcastOpenGiftMessage"),
    GIFT_GROUP(0, "GiftGroupMessage"),
    SYSTEM(0, "SystemMessage"),
    CHAT(0, "WebcastOpenChatMessage"),
    AUDIO_CHAT(0, "WebcastOpenAudioChatMessage"),
    AUDIO_CHAT_UPDATE(0, "WebcastAudioChatUpdateMessage"),
    PRIVILEGE_BARRAGE(0, "WebcastOpenPriScreenChatMessage"),
    CONTROL(0, "WebcastOpenControlMessage"),
    MEMBER(0, "WebcastOpenMemberMessage"),
    ENTER(0, "WebcastOpenEnterMessage"),
    ROOM(0, "WebcastOpenRoomMessage"),
    SOCIAL(0, "WebcastOpenSocialMessage"),
    SCREEN(0, "WebcastOpenScreenChatMessage"),
    ROOM_NOTIFY(0, "WebcastOpenRoomNotifyMessage"),
    REMIND(0, "WebcastOpenNoticeMessage"),
    DAILY_RANK(0, "WebcastOpenSunDailyRankMessage"),
    RANK_ENTRANCE(0, "WebcastOpenRankListHourEnterMessage"),
    ROOM_PUSH(0, "WebcastOpenRoomBottomMessage"),
    DOODLE_GIFT(0, "WebcastDoodleGiftMessage"),
    MODIFY_DECORATION(0, "WebcastOpenDecorationModifyMethod"),
    USER_STATS(0, "WebcastUserStatsMessage"),
    USER_PRIVILEGE_CHANGE(0, "WebcastOpenUserPrivilegeChangeMessage"),
    IN_ROOM_BANNER_MESSAGE(0, "WebcastOpenInRoomBannerMessage"),
    ROOM_RICH_CHAT_MESSAGE(0, "WebcastSpecialPushMessage"),
    LINK_MIC(0, "WebcastOpenLinkMicMethod"),
    LINKER(0, "WebcastOpenLinkMessage"),
    LINK_MIC_SIGNAL(0, "WebcastOpenLinkMicSignalingMethod"),
    ROOM_IMG_MESSAGE(0, "WebcastRoomImgMessage"),
    BATTLE_MODE(0, "WebcastBattleModeMessage"),
    GAME_QUIZ(0, "WebcastGamblingStatusChangedMessage"),
    LINK_MIC_ARMIES(0, "WebcastOpenLinkMicArmiesMethod"),
    LINK_MIC_BATTLE(0, "WebcastOpenLinkMicBattleMethod"),
    PIX_ACTIVITY_MESSAGE(0, "WebcastPixActivityMessage"),
    LINK_MIC_BATTLE_FINISH(0, "WebcastOpenLinkMicBattleFinishMethod"),
    LINK_MIC_BATTLE_TEAM_TASK(0, "WebcastOpenBattleTeamTaskMessage"),
    LINK_MIC_BATTLE_FRONT_RANK(0, "WebcastOpenBattleFrontRankMessage"),
    LINK_MIC_BATTLE_TASK(0, "WebcastOpenLinkMicBattleTaskMessage"),
    LINK_MIC_BATTLE_INVITE(0, "WebcastOpenBattleInviteMessage"),
    LINK_MIC_BATTLE_PUNISH(0, "WebcastOpenLinkMicBattlePunishMethod"),
    LOTTERY_V2_EVENT(0, "WebcastOpenLotteryEventNewMessage"),
    LINK_MIC_BATTLE_REJECT(0, "WebcastOpenBattleRejectMessage"),
    LINK_MIC_BATTLE_CANCEL(0, "WebcastOpenBattleCancelMessage"),
    TURN_TABLE_BURST_V2(0, "WebcastLotteryBurstMessage"),
    COMMON_TOAST(0, "WebcastOpenCommonToastMessage"),
    COMMON_GUIDE(0, "WebcastCommonGuideMessage"),
    GIFT_UPDATE(0, "WebcastGiftUpdateMessage"),
    LUCKY_BOX(0, "WebcastOpenLuckyBoxMessage"),
    LUCKY_BOX_END(0, "WebcastOpenLuckyBoxEndMessage"),
    COMMENT_IMAGE(0, "WebcastCommentsMessage"),
    FANS_CLUB_STATISTICS(0, "WebcastFansclubStatisticsMessage"),
    USER_SEQ(0, "WebcastOpenRoomUserSeqMessage"),
    ROOM_STATS(0, "WebcastOpenRoomStatsMessage"),
    LIVE_SHOPPING(0, "WebcastLiveShoppingMessage"),
    FANS_CLUB(0, "WebcastOpenFansclubMessage"),
    CREATE_RED_PACKET(0, "WebcastCreateRedPacketMessage"),
    RECOMMEND_GOODS(0, "WebcastVideoLiveGoodsRcmdMessage"),
    RECOMMEND_COUPON(0, "WebcastVideoLiveCouponRcmdMessage"),
    GOODS_ORDER(0, "WebcastVideoLiveGoodsOrderMessage"),
    FANS_CLUB_REVIEW(0, "WebcastFansclubReviewMessage"),
    FANS_CLUB_GUIDE(0, "WebcastFansclubGuideMessage"),
    ROOM_VERIFY(0, "WebcastOpenRoomVerifyMessage"),
    MEDIA_REPLAY(0, "WebcastMediaLiveReplayVidMessage"),
    COMMERCE_SALE_MESSAGE(0, "CommerceSaleMessage"),
    FOLLOW_GUIDE(0, "WebcastOpenFollowGuideMessage"),
    GUIDE_MESSAGE(0, "WebcastOpenGuideMessage"),
    FREE_CELL_GIFT_MESSAGE(0, "WebcastFreeCellGiftMessage"),
    LINK_MIC_BATTLE_PRECISION_MATCH(0, "WebcastOpenPrecisionMatchMessage"),
    DUTY_GIFT_MESSAGE(0, "WebcastDutyGiftMessage"),
    ASSET_MESSAGE(0, "WebcastAssetMessage"),
    DAILY_REGION_RANK(0, "WebcastOpenSunDailyRegionRankMessage"),
    IM_DELETE(0, "WebcastOpenImDeleteMessage"),
    DOU_PLUS_MESSAGE(0, "WebcastDouplusMessage"),
    LIVE_ECOM_MESSAGE(0, "WebcastLiveEcomMessage"),
    FRATERNITY_MESSAGE(0, "WebcastBrotherhoodMessage"),
    DOUYIN_OFFICIAL_TASK_INFO(0, "WebcastProjectDTaskInfo"),
    CEREMONY_MESSAGE(0, "WebcastCeremonyMessage"),
    RECOMMEND_USER_MESSAGE(0, "WebcastOpenRecommendUsersMessage"),
    D_H5_MESSAGE(0, "WebcastProjectDModifyH5"),
    GAME_GIFT_MESSAGE(0, "WebcastGameGiftMessage"),
    DRIVE_GIFT_MESSAGE(0, "WebcastDriveGiftMessage"),
    PORTAL_MESSAGE(0, "WebcastPortalMessage"),
    NOBLE_UPGRADE_MESSAGE(0, "WebcastNobleUpgradeMessage"),
    NOBLE_TOAST_MESSAGE(0, "WebcastNobleToastMessage"),
    NOBLE_ENTER_LEAVE_MESSAGE(0, "WebcastNobleEnterLeaveMessage"),
    BINDING_GIFT_MESSAGE(0, "WebcastOpenBindingGiftMessage"),
    BANNER_UPDATE(0, "WebcastInRoomBannerEvent"),
    QUIZ_START_MESSAGE(0, "WebcastQuizStartMessage"),
    QUIZ_CHANGE_MESSAGE(0, "WebcastQuizChangeMessage"),
    QUIZ_RESULT_MESSAGE(0, "WebcastQuizResultMessage"),
    BEGINNER_GUIDE_MESSAGE(0, "WebcastBeginnerGuideMessage"),
    LINK_BATTLE_NOTIFY(0, "WebcastBattleNotifyMessage"),
    GIFT_VOTE_MESSAGE(0, "WebcastGiftVoteMessage"),
    CHIJI_NOTICE_MESSAGE(0, "WebcastChijiNoticeMessage"),
    POPULAR_CARD_MESSAGE(0, "WebcastPopularCardMessage"),
    OFFICIAL_ROOM_MESSAGE(0, "WebcastOfficialRoomMessage"),
    IN_ROOM_BANNER_REFRESH_MESSAGE(0, "WebcastOpenInRoomBannerRefreshMessage"),
    ROOM_AUTH_MESSAGE(0, "WebcastOpenRoomAuthMessage"),
    COMMON_POPUP_MESSAGE(0, "WebcastOpenCommonPopupMessage"),
    LINK_MIC_PK_ICON_BUBBLE(0, "WebcastPKIconBubbleMessage"),
    REWARD_TASK_MESSAGE(0, "WebcastOpenTaskRewardToastMessage"),
    UPDATE_KOI_ROOM_STATUS_MESSAGE(0, "WebcastUpdateKoiRoomStatusMessage"),
    CAR_SHOW_MESSAGE(0, "WebcastCarBallShowMessage"),
    CAR_SERIES_INFO_MESSAGE(0, "WebcastCarSeriesInfoMessage"),
    CNY_A_TASK_MESSAGE(0, "WebcastCNYATaskMessage"),
    CNY_REWARD_MESSAGE(0, "WebcastCNYReward"),
    AUTH_NOTIFY_MESSAGE(0, "WebcastAuthorizationNotifyMessage"),
    ROOM_CHALLENGE_MESSAGE(0, "WebcastRoomChallengeMessage"),
    VIP_SEAT_MESSAGE(0, "WebcastVIPSeatMessage"),
    VIP_INFO_MESSAGE(0, "WebcastVIPInfoMessage"),
    DOU_PLUS_INDICATOR_MESSAGE(0, "WebcastDouplusIndicatorMessage"),
    SHORT_TOUCH_AREA_MESSAGE(0, "WebcastOpenShortTouchAreaMessage"),
    VERIFY_CODE_MESSAGE(0, "WebcastVerificationCodeMessage"),
    ROOM_HOTSPOT_MESSAGE(0, "WebcastRoomHotSentenceMessage"),
    NABOB_IM_MESSAGE(0, "WebcastNabobImNoticeMessage"),
    TOOLBAR_ITEM_MESSAGE(0, "WebcastOpenToolbarItemMessage"),
    STAMP_MESSAGE(0, "WebcastOpenStampMessage"),
    COVER_MESSAGE(0, "WebcastUploadCoverMessage"),
    LIKE_MESSAGE(0, "WebcastOpenLikeMessage"),
    COMMERCE_MESSAGE(0, "WebcastCommerceMessage"),
    ANCHOR_BACK_RECORD_MESSAGE(0, "WebcastBackRecordVideoMessage"),
    OFFICIAL_CHANNEL_FOR_USER_MESSAGE(0, "WebcastOpenOChannelUserMessage"),
    OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE(0, "WebcastOpenOChannelAnchorMessage"),
    OFFICIAL_CHANNEL_MODIFY_MESSAGE(0, "WebcastOpenOChannelModifyMessage"),
    ANCHOR_GAME_GIFT_STATUS_MESSAGE(0, "WebcastGameGiftStatusMessage"),
    ANCHOR_GAME_STATE_MESSAGE(0, "WebcastGameStatusMessage"),
    LINKER_CONTRIBUTE_MESSAGE(0, "WebcastOpenLinkerContributeMessage"),
    LINK_SETTING_NOTIFY_MESSAGE(0, "WebcastOpenLinkSettingNotifyMessage"),
    ANCHOR_TASK_MESSAGE(0, "WebcastTaskMessage"),
    ROOM_CONFIG_MESSAGE(0, "WebcastOpenRoomConfigMessage"),
    GAME_INVITE_REPLY_MESSAGE(0, "WebcastGameInviteReplyMessage"),
    DAILY_RANK_AWARD(0, "WebcastOpenRankListAwardMessage"),
    STREAM_CONTROL_MESSAGE(0, "WebcastLiveStreamControlMessage"),
    LINK_MIC_GUIDE_MESSAGE(0, "WebcastOpenLinkMicGuideMessage"),
    GAME_UPDATE_PRESENT_MESSAGE(0, "WebcastGameStatusUpdateMessage"),
    GAME_INVITE_MESSAGE(0, "WebcastGameInviteMessage"),
    PULL_STREAM_UPDATE(0, "WebcastPullStrseamUpdateMessage"),
    LINK_MIC_DYNAMIC_EMOJI_MESSAGE(0, "WebcastOpenLinkMicSendEmojiMessage"),
    ROOM_INTRO_MESSAGE(0, "WebcastOpenRoomIntroMessage"),
    MAGIC_GESTURE_ACTIVITY_MESSAGE(0, "WebcastMagicGestureActivityMessage"),
    LINKMIC_CHANNEL_NOTIFY(0, "WebcastLinkMicOChannelNotifyMsg"),
    TOAST_MESSAGE(0, "WebcastOpenToastMessage"),
    OFFICIAL_CHANNEL_MESSAGE(0, "WebcastOpenLinkOChannelMessage"),
    ROOM_BORDER_MESSAGE(0, "WebcastOpenRoomBorderMessage"),
    PRIZE_NOTICE_MESSAGE(0, "WebcastOpenPrizeNoticeMessage"),
    TRACK_REPORT_MESSAGE(0, "WebcastOpenTrackReportMessage"),
    UPDATE_FAN_TICKET_MESSAGE(0, "WebcastUpdateFanTicketMessage"),
    GAMECP_BASE_MESSAGE(0, "WebcastOpenGameCPBaseMessage");

    public static final int DEFAULT_SERVICE = 0;
    public static final int DIAMOND_SERVICE = 9003;
    public static final Map<Integer, Map<Integer, MessageType>> SERVICE_MAP = new HashMap();
    public static final int SLARDAR_SERVICE = 1004;
    int service;
    String wsMethod;

    public static MessageType valueOf(String str) {
        return (MessageType) ZeusTransformUtils.preCheckCast(Enum.valueOf(MessageType.class, str), MessageType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    static {
        HashMap hashMap = new HashMap();
        for (MessageType messageType : values()) {
            hashMap.put(Integer.valueOf(messageType.ordinal()), messageType);
        }
        SERVICE_MAP.put(0, hashMap);
    }

    MessageType(int i, String str) {
        this.service = i;
        this.wsMethod = str;
    }

    public static MessageType get(int i, int i2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(SERVICE_MAP.get(Integer.valueOf(i)), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map != null) {
            return (MessageType) ZeusTransformUtils.preCheckCast(map.get(Integer.valueOf(i2)), MessageType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public int getService() {
        return this.service;
    }

    public String getWsMethod() {
        return this.wsMethod;
    }

    public int getIntType() {
        return ordinal();
    }
}
