package com.bytedance.android.livesdk.feed.repository.open;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.depend.model.open.OpenUser;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J*\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/feed/repository/open/OpenRoomConvert;", "", "()V", "convert", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenUser;", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "feedItem", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "logPb", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.repository.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenRoomConvert {
    public static final OpenRoomConvert a = new OpenRoomConvert();

    private OpenRoomConvert() {
    }

    @JvmStatic
    public static final OpenRoom a(Room room, FeedItem feedItem, FeedType feedType, String str) {
        Boolean bool;
        List urls;
        l.d(room, "room");
        l.d(feedItem, "feedItem");
        l.d(feedType, "feedType");
        PangleAdLogger.a.a().a(room.getRoomId(), feedItem.type);
        OpenUser a2 = a.a((h) ZeusTransformUtils.preCheckCast(room.getOwner(), h.class, "com.byted.broadcast.lite"));
        String title = room.getTitle();
        ImageModel imageModel = room.contentLabel;
        ImageModel imageModel2 = room.operationLabel;
        int status = room.getStatus();
        ImageModel cover = room.getCover();
        List list = (cover == null || (urls = cover.getUrls()) == null || !(((Collection) ZeusTransformUtils.preCheckCast(urls, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true)) ? null : room.getCover().mUrls;
        int audienceCount = room.getAudienceCount();
        StreamUrl streamUrl = room.getStreamUrl();
        l.b(streamUrl, "room.streamUrl");
        long id = room.getId();
        String str2 = feedItem.resId;
        if (feedType == FeedType.FOLLOW_FEED) {
            bool = false;
        } else {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED;
            l.b(settingKey, "LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED");
            bool = (Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite");
        }
        l.b(bool, "if (feedType == FeedType…BLE_DISLIKE_IN_FEED.value");
        return new OpenRoom(a2, title, imageModel, imageModel2, status, list, audienceCount, streamUrl, id, str2, str, bool.booleanValue());
    }

    private final OpenUser a(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        return new OpenUser(hVar2 != null ? hVar2.getNickName() : null, hVar2 != null ? hVar2.getAvatarThumb() : null, hVar2 != null ? hVar2.getId() : null);
    }
}
