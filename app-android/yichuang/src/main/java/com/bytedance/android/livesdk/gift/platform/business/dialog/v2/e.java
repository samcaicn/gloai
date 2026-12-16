package com.bytedance.android.livesdk.gift.platform.business.dialog.v2;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.g;
import com.bytedance.c.a.j;
import com.bytedance.c.a.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveGiftInternalHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0010\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\u001a\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"isAssetDownloaded", "", "effectId", "", "isBigGift", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "isSendToAnchor", "manager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "needForceUpdateGiftListUI", "isSendToOtherAnchor", "openBackpackGiftRecord", "", "context", "Landroid/content/Context;", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e {
    public static final boolean a(r rVar) {
        w<Room> a;
        Room room;
        User owner;
        String id;
        User f;
        String str = null;
        String id2 = (rVar == null || (f = rVar.f()) == null) ? null : f.getId();
        g a2 = j.a(RoomContext.class);
        if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
            a2 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext == null || (a = roomContext.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a.a(), Room.class, "com.byted.broadcast.lite")) == null || (owner = room.getOwner()) == null || (id = owner.getId()) == null) {
            IService a3 = com.bytedance.android.live.m.e.a(m.class);
            l.b(a3, "ServiceManager.getServic…Service::class.java\n    )");
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a3, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null) {
                str = currentRoom.getOwnerUserId();
            }
        } else {
            str = id;
        }
        if (str == null) {
            str = "";
        }
        return l.a(id2, str);
    }

    public static final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_BAG_GIFT_CHECK_RECORD;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_BAG_GIFT_CHECK_RECORD");
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle(context2, Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite")));
    }

    public static final boolean a(com.bytedance.android.livesdk.gift.model.c cVar) {
        l.d(cVar, "gift");
        return cVar.getType() == 2 || cVar.getType() == 8 || cVar.getType() == 4 || cVar.getType() == 13;
    }

    public static final boolean a(long j) {
        f a = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects");
        AssetsModel c = a.c(j);
        if (c == null) {
            return true;
        }
        l.b(c, "manager.getAssets(effectId) ?: return true");
        if (c.getResourceType() == 5) {
            return true;
        }
        return a.a(c);
    }
}
