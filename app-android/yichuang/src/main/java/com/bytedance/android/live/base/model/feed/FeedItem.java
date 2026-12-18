package com.bytedance.android.live.base.model.feed;

import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FeedItem {
    public transient JSONObject adJSONObject;

    @SerializedName("ad")
    public String adRawString;

    @SerializedName("banner")
    public com.bytedance.android.live.base.model.b_.b bannerContainer;
    public transient List<com.bytedance.android.live.base.model.b_.a> banners;

    @SerializedName("data")
    public Room data;

    @SerializedName("is_pseudo_living")
    public boolean isPseudoLiving;

    @SerializedName("is_recommend_card")
    public boolean isRecommendCard;
    public transient com.bytedance.android.live.base.model.d item;

    @SerializedName("live_reason")
    public String liveReason;
    public transient String logPb;
    public transient Object object;

    @SerializedName("placeholder")
    public PlaceHolder placeHolder;

    @SerializedName("rank_round_banner")
    public com.bytedance.android.live.base.model.b_.c rankRoundBanner;
    public transient boolean repeatDisable;

    @SerializedName("rid")
    public String resId;

    @SerializedName("UserLiveRecord")
    public ScheduledLiveItem scheduledLive;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("type")
    public int type;
    public transient String searchReqId = "";
    public transient String searchId = "";

    public Room getRoom() {
        return this.data;
    }

    public void setRoomFrom(FeedItem feedItem) {
        this.data = feedItem.data;
    }

    public void setRoom(Room room) {
        this.data = room;
    }

    /* renamed from: item, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.live.base.model.d m46item() {
        return this.item;
    }

    public String logPb() {
        return this.logPb;
    }

    public String requestId() {
        return this.resId;
    }

    public String toString() {
        com.bytedance.android.live.base.model.d dVar = this.item;
        return dVar == null ? "null" : dVar.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return com.bytedance.android.live.c_.a(this.item, ((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite")).item);
    }

    public int hashCode() {
        return com.bytedance.android.live.c_.a(this.item);
    }

    public void init() {
        int i = this.type;
        if (i == 1 || i == 2 || i == 3) {
            this.item = getRoom();
        }
    }

    public static FeedItem create(int i, com.bytedance.android.live.base.model.d dVar) {
        com.bytedance.android.live.base.model.d dVar2 = (com.bytedance.android.live.base.model.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.base.model.d_.class, "com.byted.broadcast.lite");
        FeedItem feedItem = new FeedItem();
        feedItem.type = i;
        feedItem.item = dVar2;
        return feedItem;
    }

    public static FeedItem create(int i, com.bytedance.android.live.base.model.d dVar, String str, String str2) {
        com.bytedance.android.live.base.model.d dVar2 = (com.bytedance.android.live.base.model.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.base.model.d_.class, "com.byted.broadcast.lite");
        FeedItem feedItem = new FeedItem();
        feedItem.type = i;
        feedItem.item = dVar2;
        feedItem.logPb = str;
        feedItem.resId = str2;
        return feedItem;
    }
}
