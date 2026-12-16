package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.room.o;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.utils.LiveRoomFollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.GameExitBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarBroadcastEffectBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarBroadcastPauseBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarClearScreenBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarCommonQuestionBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarIncomeMoreBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarMiniAppBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarMinorRefundBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarPlaySettingBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarRechargeRecordBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarRevokeAuthBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarTransformWidgetBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarWishListBehavior;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.au;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.commerce.ICommerceEntranceData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.android.livesdkapi.model.ToolbarRechargeGuideConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: ToolbarConfigImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class af implements com.bytedance.android.live.room.o {
    private boolean a() {
        return true;
    }

    private static boolean a(com.bytedance.ies.sdk.widgets.a aVar) {
        return true;
    }

    @Override // com.bytedance.android.live.room.o
    public /* synthetic */ void c(com.bytedance.ies.sdk.widgets.a aVar, List list) {
        o.CC.$default$c(this, aVar, list);
    }

    @Override // com.bytedance.android.live.room.o
    public /* synthetic */ void d(com.bytedance.ies.sdk.widgets.a aVar, List list) {
        o.CC.$default$d(this, aVar, list);
    }

    private af() {
    }

    @Override // com.bytedance.android.live.room.o
    public void a(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list) {
        List<ToolbarButton> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        list2.clear();
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        if (booleanValue) {
            if (!booleanValue2) {
                list2.add(ToolbarButton.BARRAGE);
            }
            if (booleanValue2 && a()) {
                list2.add(ToolbarButton.COMMERCE);
            }
            if (liveMode == LiveMode.VIDEO) {
                list2.add(ToolbarButton.PK);
                list2.add(ToolbarButton.AUDIO_TOGGLE);
                list2.add(ToolbarButton.INCOME_MORE);
            }
            if (booleanValue2 && LiveAdUtils.a(liveMode)) {
                list2.add(ToolbarButton.TRANSFORM_WIDGET);
            }
            if (liveMode == LiveMode.AUDIO) {
                list2.add(ToolbarButton.INTERACTION_ROOM);
                list2.add(ToolbarButton.AUDIO_TOGGLE);
                list2.add(ToolbarButton.INCOME_MORE);
            }
            list2.add(ToolbarButton.MORE);
            list2.add(ToolbarButton.GIFT);
            return;
        }
        if (!booleanValue2) {
            if (com.bytedance.android.livesdk.commerce.c.b(room)) {
                list2.add(ToolbarButton.COMMERCE);
            }
            if (liveMode == LiveMode.THIRD_PARTY) {
                ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
            if (!a(room, aVar)) {
                list2.add(ToolbarButton.FAST_GIFT);
                if (!room.isMediaRoom() && LiveRechargeUtils.a.a()) {
                    list2.add(ToolbarButton.CASH_EXCHANGE);
                }
            }
            if (liveMode == LiveMode.SCREEN_RECORD || liveMode == LiveMode.THIRD_PARTY) {
                list2.add(ToolbarButton.AIRDROP_GIFT);
            }
            list2.add(ToolbarButton.GIFT);
            return;
        }
        if (room.isMediaRoom()) {
            if (c()) {
                b(list2, room, true, aVar);
                return;
            } else {
                a(list2, room, true, aVar);
                return;
            }
        }
        if (c()) {
            a(aVar, list2, liveMode, room);
        } else {
            b(aVar, list2, liveMode, room);
        }
    }

    private void a(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list, LiveMode liveMode, Room room) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (a(aVar)) {
            list2.add(ToolbarButton.MORE);
        }
        if (!list2.contains(ToolbarButton.MORE) && com.bytedance.android.livesdk.chatroom.record.h.a(false, room)) {
            list2.add(ToolbarButton.MORE);
        }
        if (liveMode != LiveMode.AUDIO && liveMode != LiveMode.VIDEO && liveMode == LiveMode.THIRD_PARTY) {
            ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO) {
            list2.add(ToolbarButton.AUDIO_TOGGLE);
        }
        if (a()) {
            list2.add(ToolbarButton.COMMERCE);
        }
        if (!a(room, aVar)) {
            list2.add(ToolbarButton.FAST_GIFT);
            if (LiveRechargeUtils.a.a()) {
                list2.add(ToolbarButton.CASH_EXCHANGE);
            }
        }
        if (!a(room, aVar) && ToolbarRechargeGuideConfig.enableRechargeGuide((ToolbarRechargeGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TOOLBAR_RECHARGE_GUIDE.getValue(), ToolbarRechargeGuideConfig.class, "com.byted.broadcast.lite")) && !room.isD3Room()) {
            list2.add(ToolbarButton.RECHARGE_GUIDE);
        }
        if (liveMode == LiveMode.THIRD_PARTY || liveMode == LiveMode.SCREEN_RECORD) {
            list2.add(ToolbarButton.AIRDROP_GIFT);
        }
        list2.add(ToolbarButton.GIFT);
        list2.add(ToolbarButton.SWITCH_SCREEN_ORIENTATION);
    }

    private void b(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list, LiveMode liveMode, Room room) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!d(aVar)) {
            list2.add(ToolbarButton.MORE);
        }
        if (liveMode != LiveMode.AUDIO && liveMode != LiveMode.VIDEO && liveMode == LiveMode.THIRD_PARTY) {
            ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO) {
            list2.add(ToolbarButton.AUDIO_TOGGLE);
        }
        if (a()) {
            list2.add(ToolbarButton.COMMERCE);
        }
        if (!a(room, aVar)) {
            list2.add(ToolbarButton.FAST_GIFT);
            if (LiveRechargeUtils.a.a()) {
                list2.add(ToolbarButton.CASH_EXCHANGE);
            }
        }
        if (!a(room, aVar) && ToolbarRechargeGuideConfig.enableRechargeGuide((ToolbarRechargeGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TOOLBAR_RECHARGE_GUIDE.getValue(), ToolbarRechargeGuideConfig.class, "com.byted.broadcast.lite")) && !room.isD3Room()) {
            list2.add(ToolbarButton.RECHARGE_GUIDE);
        }
        if (liveMode == LiveMode.THIRD_PARTY || liveMode == LiveMode.SCREEN_RECORD) {
            list2.add(ToolbarButton.AIRDROP_GIFT);
        }
        list2.add(ToolbarButton.GIFT);
        list2.add(ToolbarButton.SWITCH_SCREEN_ORIENTATION);
        if (a(aVar)) {
            list2.add(ToolbarButton.MORE);
        }
        if (list2.contains(ToolbarButton.MORE) || !com.bytedance.android.livesdk.chatroom.record.h.a(false, room)) {
            return;
        }
        list2.add(ToolbarButton.MORE);
    }

    private boolean a(Room room, com.bytedance.ies.sdk.widgets.a aVar) {
        if (room == null || aVar == null) {
            return false;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return true;
        }
        ICommerceEntranceData iCommerceEntranceData = (ICommerceEntranceData) ZeusTransformUtils.preCheckCast(aVar.b("cmd_douyin_commerce_ready", (Object) null), ICommerceEntranceData.class, "com.byted.broadcast.lite");
        return com.bytedance.android.livesdk.commerce.c.a(room) && a() && iCommerceEntranceData != null && iCommerceEntranceData.isShowEntrance() && ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0;
    }

    private void a(List<ToolbarButton> list, Room room, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (z) {
            if (a()) {
                list2.add(ToolbarButton.COMMERCE);
            }
            list2.add(ToolbarButton.FAST_GIFT);
            list2.add(ToolbarButton.GIFT);
            list2.add(ToolbarButton.MORE);
            return;
        }
        list2.add(ToolbarButton.SWITCH_VIDEO_QUALITY);
        list2.add(ToolbarButton.SWITCH_SCREEN_ORIENTATION);
    }

    private void b(List<ToolbarButton> list, Room room, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (z) {
            list2.add(ToolbarButton.MORE);
            if (a()) {
                list2.add(ToolbarButton.COMMERCE);
            }
            list2.add(ToolbarButton.FAST_GIFT);
            list2.add(ToolbarButton.GIFT);
            return;
        }
        list2.add(ToolbarButton.SWITCH_VIDEO_QUALITY);
        list2.add(ToolbarButton.SWITCH_SCREEN_ORIENTATION);
    }

    @Override // com.bytedance.android.live.room.o
    public void b(com.bytedance.ies.sdk.widgets.a aVar, List<ToolbarButton> list) {
        EnumSet<ToolbarButton> b;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        list2.clear();
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        if (booleanValue) {
            b = c(aVar);
        } else {
            b = b(aVar);
        }
        if (!a(room)) {
            b.add(ToolbarButton.SHARE);
        }
        if (!room.isMediaRoom()) {
            b.add(ToolbarButton.BARRAGE_SETTING);
        }
        Iterator<ToolbarButton> it = a(booleanValue, liveMode).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
            if (b.contains(toolbarButton)) {
                list2.add(toolbarButton);
            }
        }
    }

    private EnumSet<ToolbarButton> b(com.bytedance.ies.sdk.widgets.a aVar) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        EnumSet<ToolbarButton> noneOf = EnumSet.noneOf(ToolbarButton.class);
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).isNeedDouPlusEntry();
        if (!booleanValue) {
            if (com.bytedance.android.livesdk.chatroom.record.h.b(false, room)) {
                noneOf.add(ToolbarButton.AUDIENCE_RECORD);
            }
            return noneOf;
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_EFFECT_CONTROL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1 || ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_EFFECT_CONTROL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
            noneOf.add(ToolbarButton.GIFT_EFFECT);
        }
        noneOf.add(ToolbarButton.CLEAR_SCREEN);
        if (com.bytedance.android.livesdk.chatroom.record.h.a(false, room)) {
            noneOf.add(ToolbarButton.RECORD);
        }
        if (com.bytedance.android.livesdk.chatroom.record.h.b(false, room)) {
            noneOf.add(ToolbarButton.AUDIENCE_RECORD);
        }
        if (b()) {
            noneOf.add(ToolbarButton.REPORT);
        }
        if (VideoFloatWindowHelper.a.g() || VideoFloatWindowHelper.a.h()) {
            noneOf.add(ToolbarButton.PLAY_SETTING);
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
            noneOf.add(ToolbarButton.INTERACTION_MORE);
        }
        noneOf.add(ToolbarButton.AUDIENCE_RESOLUTION);
        noneOf.add(ToolbarButton.IN_ROOM_RESOLUTION);
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_HIDE_TOOLBAR_ENTRANCE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            noneOf.add(ToolbarButton.MINOR_REFUND);
        }
        noneOf.add(ToolbarButton.MESSAGE_BOX);
        noneOf.add(ToolbarButton.REVOKE_AUTH);
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TOOLBAR_RECHARGE_RECORD_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite")) && !((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_HIDE_TOOLBAR_ENTRANCE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            noneOf.add(ToolbarButton.RECHARGE_RECORD);
        }
        return noneOf;
    }

    private EnumSet<ToolbarButton> c(com.bytedance.ies.sdk.widgets.a aVar) {
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        EnumSet<ToolbarButton> noneOf = EnumSet.noneOf(ToolbarButton.class);
        if (liveMode == LiveMode.AUDIO) {
            noneOf.add(ToolbarButton.CLEAR_SCREEN);
        }
        noneOf.add(ToolbarButton.DECORATION);
        noneOf.add(ToolbarButton.MANAGE);
        if (liveMode != LiveMode.AUDIO) {
            if (liveMode != null && liveMode.isUsingCamera) {
                noneOf.add(ToolbarButton.BEAUTY);
                noneOf.add(ToolbarButton.FILTER);
                noneOf.add(ToolbarButton.STICKER);
                noneOf.add(ToolbarButton.GESTURE_MAGIC);
                noneOf.add(ToolbarButton.REVERSE_CAMERA);
                noneOf.add(ToolbarButton.REVERSE_MIRROR);
            }
            if (liveMode == LiveMode.THIRD_PARTY) {
                noneOf.add(ToolbarButton.PUSH_URL);
            }
            if (liveMode == LiveMode.SCREEN_RECORD) {
                noneOf.add(ToolbarButton.MESSAGE_PUSH);
            }
        }
        if (com.bytedance.android.livesdk.utils.b.b()) {
            noneOf.add(ToolbarButton.ANCHOR_BACKTRACK);
        }
        com.bytedance.android.livesdk.user.f fVar = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(aVar.b("data_user_center", (Object) null), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (fVar != null) {
            com.bytedance.android.live.base.model.user.h a2 = fVar.a();
            if (ZeusTransformUtils.instanceOf(a2, User.class) && room.getRoomAuthStatus().isEnablePoi() && a2.getPoiInfo() != null && a2.getPoiInfo().isPoiPermission() && a2.getSecret() != 1) {
                z = true;
            }
        }
        if (z && liveMode == LiveMode.VIDEO) {
            noneOf.add(ToolbarButton.POI);
        }
        noneOf.add(ToolbarButton.BROADCAST_PAUSE);
        if (liveMode == LiveMode.SCREEN_RECORD) {
            noneOf.add(ToolbarButton.QUESTION_AND_ANSWER);
        }
        return noneOf;
    }

    private List<ToolbarButton> a(boolean z, LiveMode liveMode) {
        ArrayList arrayList = new ArrayList(Arrays.asList(ToolbarButton.BEAUTY, ToolbarButton.FILTER, ToolbarButton.STICKER, ToolbarButton.GESTURE_MAGIC, ToolbarButton.DECORATION, ToolbarButton.REVERSE_CAMERA, ToolbarButton.REVERSE_MIRROR, ToolbarButton.MANAGE, ToolbarButton.SHARE, ToolbarButton.BARRAGE_SETTING, ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE, ToolbarButton.GIFT_EFFECT, ToolbarButton.CLEAR_SCREEN, ToolbarButton.PLAY_SETTING, ToolbarButton.REPORT, ToolbarButton.VIP_IM, ToolbarButton.PUSH_URL, ToolbarButton.MESSAGE_PUSH, ToolbarButton.DOU_PLUS_PROMOTE, ToolbarButton.BROADCAST_TASK, ToolbarButton.POI, ToolbarButton.BROADCAST_PAUSE, ToolbarButton.QUESTION_AND_ANSWER, ToolbarButton.INTERACTION_MORE, ToolbarButton.AUDIENCE_RESOLUTION, ToolbarButton.IN_ROOM_RESOLUTION, ToolbarButton.MESSAGE_BOX, ToolbarButton.MINOR_REFUND, ToolbarButton.RECHARGE_RECORD, ToolbarButton.REVOKE_AUTH));
        if (z && liveMode != LiveMode.AUDIO) {
            arrayList.add(arrayList.indexOf(ToolbarButton.MANAGE), ToolbarButton.RECORD);
        } else {
            arrayList.add(arrayList.indexOf(ToolbarButton.PLAY_SETTING), ToolbarButton.RECORD);
        }
        if (!z && liveMode != LiveMode.AUDIO) {
            arrayList.add(arrayList.indexOf(ToolbarButton.PLAY_SETTING), ToolbarButton.AUDIENCE_RECORD);
        }
        return arrayList;
    }

    private boolean b() {
        ReportConfig reportConfig = (ReportConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_CONFIG.getValue(), ReportConfig.class, "com.byted.broadcast.lite");
        return reportConfig == null || reportConfig.enableMore;
    }

    private boolean a(Room room) {
        if (room != null && room.getOwner() != null) {
            if (room.getOwner().getSecret() == 1 || !((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_SUPPORT_SHARE_OPERATION.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !TTLiveSDKContext.getHostService().e().a()) {
                return true;
            }
            if (room.getRoomAuthStatus() != null && room.getRoomAuthStatus().showShare == 2) {
                return true;
            }
        }
        return false;
    }

    private boolean d(com.bytedance.ies.sdk.widgets.a aVar) {
        return com.bytedance.android.livesdk.chatroom.utils.r.a(aVar);
    }

    private boolean c() {
        return LiveRoomFollowMoveDownUtils.a.a();
    }

    @Override // com.bytedance.android.live.room.o
    public void a(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).isNeedDouPlusEntry();
        ak a2 = al.a();
        a2.a(ToolbarButton.BROADCAST_EFFECT, new ToolbarBroadcastEffectBehavior(context2));
        a2.a(ToolbarButton.MORE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.e(context2, aVar));
        a2.a(ToolbarButton.CLOSE_ROOM, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.m());
        a2.a(ToolbarButton.MINI_APP, new ToolbarMiniAppBehavior(context2));
        if (LiveAdUtils.a((LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite"))) {
            a2.a(ToolbarButton.TRANSFORM_WIDGET, new ToolbarTransformWidgetBehavior(context2, false));
        }
        if (((au) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_VOTE_CONFIG.getValue(), au.class, "com.byted.broadcast.lite")).a > 0) {
            a2.a(ToolbarButton.INCOME_MORE.extended(), new ToolbarIncomeMoreBehavior(context2, false, aVar));
            a2.a(ToolbarButton.GAME_EXIT.extended(), new GameExitBehavior(aVar));
        }
        a2.a(ToolbarButton.INCOME_MORE, new ToolbarIncomeMoreBehavior(context2, false, aVar));
        a2.a(ToolbarButton.RECHARGE_GUIDE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.aa());
        a2.a(ToolbarButton.DOUYIN_CLOSE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.p());
        a2.a(ToolbarButton.DOUYIN_OFFICIAL_EFFECT, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.q());
        a2.a(ToolbarButton.MANAGE_UNFOLD, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.w(false));
        ak b = al.b();
        b.a(ToolbarButton.COMMENT, new ToolbarCommentBehavior());
        b.a(ToolbarButton.MANAGE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.w(true));
        b.a(ToolbarButton.REPORT, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ad());
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_HIDE_TOOLBAR_ENTRANCE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            b.a(ToolbarButton.MINOR_REFUND, new ToolbarMinorRefundBehavior(context2));
            a2.a(ToolbarButton.MINOR_REFUND, new ToolbarMinorRefundBehavior(context2));
            b.a(ToolbarButton.RECHARGE_RECORD, new ToolbarRechargeRecordBehavior(context2));
        }
        b.a(ToolbarButton.WISH_LIST, new ToolbarWishListBehavior());
        com.bytedance.android.livesdk.w.a a3 = com.bytedance.android.livesdk.w.b.a.a();
        if (a3 != null) {
            b.a(ToolbarButton.MESSAGE_BOX.extended(), a3.a(context2));
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().e()) {
            b.a(ToolbarButton.REVOKE_AUTH.extended(), new ToolbarRevokeAuthBehavior(context2));
        }
        b.a(ToolbarButton.CLEAR_SCREEN, new ToolbarClearScreenBehavior());
        if (VideoFloatWindowHelper.a.h()) {
            b.a(ToolbarButton.PLAY_SETTING, new ToolbarPlaySettingBehavior(context2));
        }
        b.a(ToolbarButton.BROADCAST_PAUSE, new ToolbarBroadcastPauseBehavior(context2));
        b.a(ToolbarButton.QUESTION_AND_ANSWER, new ToolbarCommonQuestionBehavior(context2));
    }

    /* compiled from: ToolbarConfigImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<com.bytedance.android.live.room.o> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<com.bytedance.android.live.room.o> setup(g.b.a<com.bytedance.android.live.room.o> aVar) {
            return aVar.a(new af()).a();
        }
    }
}
