package com.bytedance.android.livesdk.chatroom.event;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserProfileEvent {
    public static final String DATA_TYPE_CARD_ANCHOR = "data_card_anchor";
    public static final String DATA_TYPE_CARD_AUDIENCE = "data_card_audience";
    public static final String DATA_TYPE_CARD_BARRAGE = "data_card_barrage";
    public static final String DATA_TYPE_CARD_HOURLY_RANK = "data_card_hourly_rank";
    public static final String DATA_TYPE_CARD_INCOME_INFO = "data_card_incomeinfo";
    public static final String DATA_TYPE_CARD_LINKED_ANCHOR = "data_card_linked_anchor";
    public static final String DATA_TYPE_CARD_LINKED_AUDIENCE = "data_card_linked_audience";
    public static final String DATA_TYPE_CARD_LINKED_AUDIENCE_MULTIAUDIENCE = "data_card_linked_audience_mutiaudience";
    public static final String DATA_TYPE_CARD_LINKER_RANK = "data_type_card_linker_rank";
    public static final String DATA_TYPE_CARD_PK_ANCHOR = "data_card_pk_anchor";
    public static final String DATA_TYPE_CARD_SEND_GIFT_INFO = "data_card_sendgiftinfo";
    public static final String POSITION_LINKED_ANCHOR = "linked_anchor";
    public static final String POSITION_LINKED_AUDIENCE = "pk_linked_audience";
    public static final String POSITION_LINKED_AUDIENCE_MULTIAUDIENCE = "linked_audience_multiaudience";
    public static final String POSITION_NONE = "NONE";
    public static final String POSITION_OPEN_TOP_LEFT_ANCHOR = "live_open_top_left_anchor";
    public static final String POSITION_PK_HISTORY_RECORD = "pk_history";
    public static final String POSITION_PK_LINKED_ANCHOR = "pk_linked_anchor";
    public static final String POSITION_PK_RIGHT_ANCHOR = "live_pk_right_anchor";
    public static final String POSITION_SINGLE_ROOM_RANK = "single_room_rank";
    public static final String POSITION_TOP_SINGLE_ROOM_RANK = "top_single_room_rank";
    public static final String SOURCE_ANCHOR_AVATAR = "anchor_profile";
    public static final String SOURCE_BARRAGE = "live_barrage";
    public static final String SOURCE_COMMENT = "personal_profile";
    private boolean fallbackFromLynx;
    public String interactLogLabel;
    public boolean isFromRecommendDialog;
    public String mClickUserPosition;
    public g mCommentReportModel;
    public String mEventModule;
    public String mReportSource;
    public String mReportTypeForLog;
    public String mSource;
    public int order;
    public boolean showSendGift;
    public String unionId;
    public User user;
    public String userId;

    public UserProfileEvent(User user) {
        this.order = -1;
        this.showSendGift = false;
        if (user == null) {
            throw new RuntimeException("mUser cannot be null!");
        }
        this.user = user;
        this.unionId = user.getUnionId();
    }

    public UserProfileEvent(String str) {
        this.order = -1;
        this.showSendGift = false;
        this.userId = str;
    }

    public UserProfileEvent(User user, String str) {
        this(user);
        this.interactLogLabel = str;
    }

    public void setEventModule(String str) {
        this.mEventModule = str;
    }

    public UserProfileEvent setClickUserPosition(String str) {
        this.mClickUserPosition = str;
        return this;
    }

    public UserProfileEvent setReportSource(String str) {
        this.mReportSource = str;
        return this;
    }

    public boolean isFallbackFromLynx() {
        return this.fallbackFromLynx;
    }

    public void setFallbackFromLynx(boolean z) {
        this.fallbackFromLynx = z;
    }

    public UserProfileEvent setReportType(String str) {
        this.mReportTypeForLog = str;
        return this;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getClickUserPosition() {
        return this.mClickUserPosition;
    }

    public boolean showProfileInfoCard() {
        return TextUtils.equals(POSITION_LINKED_AUDIENCE, getClickUserPosition()) || TextUtils.equals(POSITION_LINKED_ANCHOR, getClickUserPosition()) || TextUtils.equals(POSITION_PK_LINKED_ANCHOR, getClickUserPosition()) || TextUtils.equals(POSITION_LINKED_AUDIENCE_MULTIAUDIENCE, getClickUserPosition());
    }

    public UserProfileEvent setShowSendGift(boolean z) {
        this.showSendGift = z;
        return this;
    }

    public boolean getShowSendGift() {
        return this.showSendGift;
    }
}
