package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.live.base.model.user.PoiInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.config.LiveAnchorResolution;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveKtvConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.SettingsCompat;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.LiveAudioPkConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: BroadcastToolbarConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/BroadcastToolbarConfig;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IBroadcastToolbarConfig;", "()V", "canShowBroadcastPause", "", "canShowCommonQuestion", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "canShowPoi", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "configEffect", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "configInteractive", "configLeftBottom", "configMore", "configRightBottom", "needHideShare", "needShowDouPlus", "needShowPromotionVideo", "wishListEnable", "Provider", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BroadcastToolbarConfig implements IBroadcastToolbarConfig {
    private final boolean e(com.bytedance.ies.sdk.widgets.a aVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig
    public List<ToolbarButton> a(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        ArrayList arrayList = new ArrayList();
        if (com.bytedance.android.live.core.utils.l.c(aVar)) {
            arrayList.add(ToolbarButton.PK);
            arrayList.add(ToolbarButton.AUDIO_TOGGLE);
        } else if (com.bytedance.android.live.core.utils.l.d(aVar)) {
            SettingKey<LiveAudioPkConfig> settingKey = LiveSettingKeys.LIVE_AUDIO_SUPPORT_PK;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUDIO_SUPPORT_PK");
            if (((LiveAudioPkConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveAudioPkConfig.class, "com.byted.broadcast.lite")).getA()) {
                arrayList.add(ToolbarButton.PK);
            }
            arrayList.add(ToolbarButton.AUDIO_TOGGLE);
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig
    public List<ToolbarButton> b(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        ArrayList arrayList = new ArrayList();
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.core.utils.l.c(aVar) || com.bytedance.android.live.core.utils.l.d(aVar)) {
            arrayList.add(ToolbarButton.BROADCAST_EFFECT);
            arrayList.add(ToolbarButton.MINI_APP);
            arrayList.add(ToolbarButton.COMMERCE);
            if (LiveAdUtils.a(liveMode)) {
                arrayList.add(ToolbarButton.TRANSFORM_WIDGET);
            }
            arrayList.add(ToolbarButton.CLOSE_ROOM);
            arrayList.add(ToolbarButton.MORE);
            arrayList.add(ToolbarButton.GAME_EXIT);
        } else if (com.bytedance.android.live.core.utils.l.e(aVar)) {
            arrayList.add(ToolbarButton.INCOME_MORE);
            arrayList.add(ToolbarButton.BROADCAST_EFFECT);
            arrayList.add(ToolbarButton.COMMERCE);
            if (LiveAdUtils.a(liveMode)) {
                arrayList.add(ToolbarButton.TRANSFORM_WIDGET);
            }
            arrayList.add(ToolbarButton.MINI_APP);
            arrayList.add(ToolbarButton.CLOSE_ROOM);
            arrayList.add(ToolbarButton.MORE);
        } else if (com.bytedance.android.live.core.utils.l.f(aVar)) {
            arrayList.add(ToolbarButton.INCOME_MORE);
            arrayList.add(ToolbarButton.BROADCAST_EFFECT);
            arrayList.add(ToolbarButton.COMMERCE);
            if (LiveAdUtils.a(liveMode)) {
                arrayList.add(ToolbarButton.TRANSFORM_WIDGET);
            }
            arrayList.add(ToolbarButton.MINI_APP);
            arrayList.add(ToolbarButton.CLOSE_ROOM);
            arrayList.add(ToolbarButton.MORE);
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig
    public List<ToolbarButton> c(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        ArrayList arrayList = new ArrayList();
        if (com.bytedance.android.live.core.utils.l.c(aVar)) {
            arrayList.add(ToolbarButton.BEAUTY);
            arrayList.add(ToolbarButton.STICKER);
            arrayList.add(ToolbarButton.DECORATION);
            arrayList.add(ToolbarButton.GESTURE_MAGIC);
            arrayList.add(ToolbarButton.SOUND_EFFECT);
        } else if (com.bytedance.android.live.core.utils.l.d(aVar)) {
            arrayList.add(ToolbarButton.DECORATION);
            arrayList.add(ToolbarButton.SOUND_EFFECT);
        } else if (com.bytedance.android.live.core.utils.l.e(aVar)) {
            arrayList.add(ToolbarButton.DECORATION);
        } else if (com.bytedance.android.live.core.utils.l.f(aVar)) {
            arrayList.add(ToolbarButton.DECORATION);
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig
    public List<ToolbarButton> d(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        ArrayList arrayList = new ArrayList();
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.core.utils.l.c(aVar)) {
            arrayList.add(ToolbarButton.REVERSE_CAMERA);
            arrayList.add(ToolbarButton.REVERSE_MIRROR);
            arrayList.add(ToolbarButton.COMMENT);
            if (com.bytedance.android.livesdk.utils.b.b()) {
                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
            }
            arrayList.add(ToolbarButton.MANAGE);
            if (!a(room)) {
                arrayList.add(ToolbarButton.SHARE);
            }
            arrayList.add(ToolbarButton.BROADCAST_GIFT);
            if (a(room, aVar)) {
                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
            }
            if (b(room, aVar)) {
                arrayList.add(ToolbarButton.POI);
            }
            if (b()) {
                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
            }
            SettingKey<LiveKtvConfig> settingKey = LiveConfigSettingKeys.LIVE_KTV_CONFIG;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_KTV_CONFIG");
            if (((LiveKtvConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveKtvConfig.class, "com.byted.broadcast.lite")).getF()) {
                arrayList.add(ToolbarButton.BGM);
            }
            SettingKey<LiveAnchorResolution> settingKey2 = LiveConfigSettingKeys.LIVE_ANCHOR_CLARITY_DICT;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_ANCHOR_CLARITY_DICT");
            if (((LiveAnchorResolution) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveAnchorResolution.class, "com.byted.broadcast.lite")).getLive_anchor_clarity_open()) {
                arrayList.add(ToolbarButton.IN_ROOM_RESOLUTION);
            }
            Boolean a2 = SettingsCompat.a.a();
            kotlin.jvm.internal.l.b(a2, "SettingsCompat.LIVE_BROADCAST_ROOM_INTRO_ENABLE");
            if (a2.booleanValue()) {
                arrayList.add(ToolbarButton.ROOM_INTRO);
            }
            arrayList.add(ToolbarButton.LOTTERY);
            if (a()) {
                arrayList.add(ToolbarButton.WISH_LIST);
            }
        } else if (com.bytedance.android.live.core.utils.l.d(aVar)) {
            arrayList.add(ToolbarButton.RECORD);
            arrayList.add(ToolbarButton.COMMENT);
            arrayList.add(ToolbarButton.AUDIO_COMMENT);
            if (com.bytedance.android.livesdk.utils.b.b()) {
                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
            }
            arrayList.add(ToolbarButton.MANAGE);
            if (!a(room)) {
                arrayList.add(ToolbarButton.SHARE);
            }
            arrayList.add(ToolbarButton.BROADCAST_GIFT);
            if (a(room, aVar)) {
                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
            }
            if (e(aVar)) {
                arrayList.add(ToolbarButton.PROMOTION_VIDEO);
            }
            if (b()) {
                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
            }
            SettingKey<LiveKtvConfig> settingKey3 = LiveConfigSettingKeys.LIVE_KTV_CONFIG;
            kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_KTV_CONFIG");
            if (((LiveKtvConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveKtvConfig.class, "com.byted.broadcast.lite")).getF()) {
                arrayList.add(ToolbarButton.BGM);
            }
            Boolean a3 = SettingsCompat.a.a();
            kotlin.jvm.internal.l.b(a3, "SettingsCompat.LIVE_BROADCAST_ROOM_INTRO_ENABLE");
            if (a3.booleanValue()) {
                arrayList.add(ToolbarButton.ROOM_INTRO);
            }
            arrayList.add(ToolbarButton.LOTTERY);
            if (a()) {
                arrayList.add(ToolbarButton.WISH_LIST);
            }
        } else if (com.bytedance.android.live.core.utils.l.e(aVar)) {
            arrayList.add(ToolbarButton.COMMENT);
            arrayList.add(ToolbarButton.AUDIO_COMMENT);
            arrayList.add(ToolbarButton.MANAGE);
            if (com.bytedance.android.livesdk.utils.b.b()) {
                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
            }
            if (!a(room)) {
                arrayList.add(ToolbarButton.SHARE);
            }
            arrayList.add(ToolbarButton.BROADCAST_GIFT);
            if (a(room, aVar)) {
                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
            }
            if (e(aVar)) {
                arrayList.add(ToolbarButton.PROMOTION_VIDEO);
            }
            if (b(room, aVar)) {
                arrayList.add(ToolbarButton.POI);
            }
            arrayList.add(ToolbarButton.MESSAGE_PUSH);
            if (b()) {
                arrayList.add(ToolbarButton.BROADCAST_PAUSE);
            }
            Boolean a4 = SettingsCompat.a.a();
            kotlin.jvm.internal.l.b(a4, "SettingsCompat.LIVE_BROADCAST_ROOM_INTRO_ENABLE");
            if (a4.booleanValue()) {
                arrayList.add(ToolbarButton.ROOM_INTRO);
            }
            if (f(aVar)) {
                arrayList.add(ToolbarButton.QUESTION_AND_ANSWER);
            }
            arrayList.add(ToolbarButton.LOTTERY);
            if (a()) {
                arrayList.add(ToolbarButton.WISH_LIST);
            }
        } else if (com.bytedance.android.live.core.utils.l.f(aVar)) {
            arrayList.add(ToolbarButton.PUSH_URL);
            arrayList.add(ToolbarButton.RECORD);
            arrayList.add(ToolbarButton.COMMENT);
            arrayList.add(ToolbarButton.AUDIO_COMMENT);
            if (com.bytedance.android.livesdk.utils.b.b()) {
                arrayList.add(ToolbarButton.ANCHOR_BACKTRACK);
            }
            arrayList.add(ToolbarButton.MANAGE);
            if (!a(room)) {
                arrayList.add(ToolbarButton.SHARE);
            }
            arrayList.add(ToolbarButton.BROADCAST_GIFT);
            if (a(room, aVar)) {
                arrayList.add(ToolbarButton.DOU_PLUS_PROMOTE);
            }
            if (e(aVar)) {
                arrayList.add(ToolbarButton.PROMOTION_VIDEO);
            }
            Boolean a5 = SettingsCompat.a.a();
            kotlin.jvm.internal.l.b(a5, "SettingsCompat.LIVE_BROADCAST_ROOM_INTRO_ENABLE");
            if (a5.booleanValue()) {
                arrayList.add(ToolbarButton.ROOM_INTRO);
            }
            arrayList.add(ToolbarButton.LOTTERY);
            if (a()) {
                arrayList.add(ToolbarButton.WISH_LIST);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    private final boolean a(Room room, com.bytedance.ies.sdk.widgets.a aVar) {
        return (room != null && room.isDouPlusPromotion) || com.bytedance.android.livesdk.utils.r.a(aVar).a;
    }

    private final boolean a() {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_WISH_ENTRANCE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_WISH_ENTRANCE_ENABLE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_WISH_ENTRANCE_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private final boolean a(Room room) {
        if (room == null || room.getOwner() == null) {
            return true;
        }
        User owner = room.getOwner();
        kotlin.jvm.internal.l.b(owner, "room.owner");
        if (owner.getSecret() == 1) {
            return true;
        }
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_SUPPORT_BROADCAST_SHARE_OPERATION;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_SUP…BROADCAST_SHARE_OPERATION");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return room.getRoomAuthStatus() != null && room.getRoomAuthStatus().showShare == 2;
        }
        return true;
    }

    private final boolean b(Room room, com.bytedance.ies.sdk.widgets.a aVar) {
        RoomAuthStatus roomAuthStatus;
        com.bytedance.android.livesdk.user.f fVar = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(aVar.b("data_user_center", (Object) null), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
        if (fVar == null) {
            return false;
        }
        com.bytedance.android.live.base.model.user.h a2 = fVar.a();
        kotlin.jvm.internal.l.b(a2, "userCenter.currentUser");
        if (!ZeusTransformUtils.instanceOf(a2, User.class)) {
            return false;
        }
        if (!((room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null) ? false : roomAuthStatus.isEnablePoi()) || a2.getPoiInfo() == null) {
            return false;
        }
        PoiInfo poiInfo = a2.getPoiInfo();
        kotlin.jvm.internal.l.b(poiInfo, "user.getPoiInfo()");
        return poiInfo.isPoiPermission() && a2.getSecret() != 1;
    }

    private final boolean f(com.bytedance.ies.sdk.widgets.a aVar) {
        com.bytedance.android.live.core.utils.DataCenterCommonFields a2;
        return (aVar == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar)) == null || !a2.c()) ? false : true;
    }

    private final boolean b() {
        kotlin.jvm.internal.l.b(com.bytedance.android.live.network.impl.utils.f.a(), "TrialBroadcastHelper.getInstance()");
        return !r0.b();
    }

    /* compiled from: BroadcastToolbarConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/BroadcastToolbarConfig$Provider;", "Lcom/bytedance/android/livesdk/service/LiveImplProvider$Provider;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IBroadcastToolbarConfig;", "()V", "setup", "Lcom/bytedance/android/livesdk/service/LiveImplProvider$Provider$Config;", "config", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<IBroadcastToolbarConfig> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<IBroadcastToolbarConfig> setup(g.b.a<IBroadcastToolbarConfig> aVar) {
            kotlin.jvm.internal.l.d(aVar, "config");
            g.b.a<IBroadcastToolbarConfig> a = aVar.a(new BroadcastToolbarConfig()).a();
            kotlin.jvm.internal.l.b(a, "config.provideWith(Broad…arConfig()).asSingleton()");
            return a;
        }
    }
}
