package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FansClubData {
    public static final int BADGE_ICON_NORMAL = 1;
    public static final int BADGE_ICON_SMALL = 2;
    public static final int FANS_STATUS_ACTIVE = 1;
    public static final int FANS_STATUS_INACTIVE = 2;
    public static final int FANS_STATUS_UNKNOWN = 0;

    @SerializedName("anchor_open_id")
    public String anchorId;

    @SerializedName("badge")
    public UserBadge badge;

    @SerializedName("club_name")
    public String clubName;

    @SerializedName("level")
    public int level;

    @SerializedName("anchor_union_id")
    public String unionId;

    @SerializedName("user_fans_club_status")
    public int userFansClubStatus;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class UserBadge {

        @SerializedName("icons")
        public Map<Integer, ImageModel> icons;

        @SerializedName("title")
        public String title;
    }

    public static boolean isValid(FansClubData fansClubData) {
        return (fansClubData == null || TextUtils.isEmpty(fansClubData.clubName)) ? false : true;
    }
}
