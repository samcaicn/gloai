package com.bytedance.android.livesdk.schema;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.monitor.a;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.utils.q;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.c;
import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.constant.MessageConstants;
import com.bytedance.android.livesdkapi.depend.event.JumpFromPangolinEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherWrapperEvent;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableEmitter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomActionHandler implements com.bytedance.android.livesdk.schema.interfaces.c<RoomSchemaMode> {
    private static final String AD_DATA_PARAMS = "ad_data_params";
    private static final String FROM_PANGOLIN_SOURCE = "ad_union";
    private static final String ROOM_TYPE_DOUYIN_STR = "aweme";
    private static final String SOURCE = "source";
    private static final String XT_LEARNING_ROOM_TYPE = "1";
    private boolean isFromPush = false;
    private boolean isNewFeedStyle = false;
    private String schema = "";

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, BaseSchemaModel baseSchemaModel) {
        return handle((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (RoomSchemaMode) ZeusTransformUtils.preCheckCast(baseSchemaModel, RoomSchemaMode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        if (uri.isOpaque()) {
            HashMap hashMap = new HashMap();
            hashMap.put(AppConstants.BUNDLE_URI, uri.toString());
            com.bytedance.android.livesdk.log.h.a().a("livesdk_hierarchical_uri", hashMap, new Object[0]);
            return false;
        }
        this.isNewFeedStyle = false;
        try {
            this.isNewFeedStyle = uri.getBooleanQueryParameter("data_live_new_feed_style", false);
        } catch (Throwable th) {
            Logger.e("RoomActionHandler", th.toString(), th);
        }
        this.isFromPush = uri.getBooleanQueryParameter("is_from_push", false);
        if (TextUtils.equals("live", uri.getHost())) {
            return true;
        }
        String queryParameter = uri.getQueryParameter("host");
        if (TextUtils.equals("webcast_room", uri.getHost()) && TextUtils.equals(ROOM_TYPE_DOUYIN_STR, queryParameter)) {
            return TextUtils.equals("/", uri.getPath()) || TextUtils.equals("", uri.getPath());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(android.content.Context r29, android.net.Uri r30, com.bytedance.android.livesdk.schema.model.RoomSchemaMode r31) {
        /*
            Method dump skipped, instructions count: 1175
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.RoomActionHandler.handle(android.content.Context, android.net.Uri, com.bytedance.android.livesdk.schema.model.RoomSchemaMode):boolean");
    }

    public /* synthetic */ void lambda$handle$0$RoomActionHandler(long j, ObservableEmitter observableEmitter) throws Exception {
        try {
            Room a = com.bytedance.android.livesdk.chatroom.bl.d.a(j, "pre_enter");
            logPushCheckLiveState(a.getOwner(), j, a.getStatus() == 4 ? "live_finish" : "live_on");
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.b("ttlive_push", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ User lambda$handle$1(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private Room parseRoomDataFromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (Room) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().a().fromJson(str, Room.class), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("RoomActionHandler", "parseRoomDataFromString failed");
                e.printStackTrace();
            }
        }
        return null;
    }

    private boolean handleUgpTaskTokenSchema(Uri uri) {
        if (!TextUtils.isEmpty(uri.getQueryParameter(ILiveRoomPlayFragment.ENTER_UGP_TASK_TOKEN))) {
            q.a(getUrlParams(uri.getQuery()));
            return true;
        }
        com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor.a(a.a.b, g.b.e, "进房schema参数传递不规范", this.schema, "RoomActionHandler");
        return false;
    }

    public Map<String, String> getUrlParams(String str) {
        HashMap hashMap = new HashMap(0);
        if (TextUtils.isEmpty(str)) {
            return hashMap;
        }
        for (String str2 : str.split("&")) {
            String[] split = str2.split("=");
            if (split.length == 2) {
                hashMap.put(split[0], split[1]);
            } else {
                hashMap.put(split[0], "");
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logPushCheckLiveState(User user, long j, String str) {
        if (this.isFromPush) {
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            l.a a2 = l.a.a().a("anchor_id", user.getId()).a("anchor_status", str);
            if (j <= 0) {
                j = 0;
            }
            a.a("livesdk_push_click_lookup_anchor", a2.a(IPerformanceManager.Params.room_id, String.valueOf(j)).b(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logPushClick(String str, String str2) {
        if (this.isFromPush) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_push_click", l.a.a().a("anchor_id", str2).a(IPerformanceManager.Params.room_id, str).b(), new Object[0]);
        }
    }

    public boolean handleEnterRoom(Context context, final c.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar.a <= 0) {
            return false;
        }
        final Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        Bundle bundle = new Bundle();
        if (currentRoom == null) {
            if (aVar.P != null) {
                bundle = ArgumentsBuilder.buildRoomArgs(aVar.P);
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_FROM_SCHEMA, this.schema);
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, aVar.a);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, aVar.c);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_REQUEST_ID, aVar.v);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_LOG_PB, aVar.w);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_USER_FROM, String.valueOf(aVar.x));
            bundle.putInt("orientation", aVar.z);
            bundle.putInt("enter_room_type", aVar.G);
            bundle.putString("author_id", aVar.B);
            bundle.putString(ILiveRoomPlayFragment.ENTER_LIVE_POP_TYPE, aVar.H);
            bundle.putLong(ILiveRoomPlayFragment.EXTRA_FROM_PORTAL_ID, aVar.I);
            bundle.putString("live.intent.extra.ENTER_AWEME_ID", aVar.S);
            bundle.putString("source", aVar.T);
            bundle.putString(AD_DATA_PARAMS, aVar.U);
            bundle.putString(ILiveRoomPlayFragment.IES_LIVE_EFFECT_AD_TRACK_EXTRA_SERVICE, aVar.ad);
            bundle.putString("is_other_channel", aVar.ae);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_SEARCH_TYPE, aVar.V);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_LIVE_ENTER_ROOM_HANDLE_SCHEMA, aVar.ah);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_TASK_TOKEN, aVar.ak);
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_TASK_TIMER_INTERVAL, aVar.ai);
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_TASK_LEFT_TIMES, aVar.aj);
            if (!TextUtils.isEmpty(aVar.j)) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_CPS_TRACK, aVar.j);
            }
            if (!TextUtils.isEmpty(aVar.k)) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, aVar.k);
            }
            if (!TextUtils.isEmpty(aVar.l)) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_AD_TO_ECOM_JSON, aVar.l);
            }
            if (!TextUtils.isEmpty(aVar.ac)) {
                bundle.putString(ILiveRoomPlayFragment.ENTER_ECOM_LIVE_PARAMS, aVar.ac);
            }
            if (aVar.b != null) {
                bundle.putLongArray(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_IDS, aVar.b);
            }
            if (aVar.O != null) {
                bundle.putBoolean("enter_from_effect_ad", true);
                bundle.putSerializable(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP, aVar.O);
            }
            bundle.putString("anchor_id", aVar.B);
            if (aVar.Q != null) {
                bundle.putString("enable_feed_drawer", aVar.Q);
            }
            if (aVar.y == null) {
                aVar.y = new Bundle();
            }
            aVar.y.putString("enter_from", aVar.d);
            aVar.y.putString("enter_from_merge", aVar.e);
            aVar.y.putString(ILiveRoomPlayFragment.ENTER_LIVE_POP_TYPE, aVar.H);
            aVar.y.putString("enter_method", aVar.g);
            aVar.y.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL, aVar.o);
            aVar.y.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_PROP_PANEL, aVar.p);
            aVar.y.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_FOLLOW_GUIDE, aVar.q);
            aVar.y.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_FANS_CLUB_GUIDE, aVar.r);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_FANS_CLUB_GUIDE_MSG, aVar.s);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_FANS_CLUB_GUIDE_SOURCE, aVar.t);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_LOG_TOP_MESSAGE_TYPE, aVar.F);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_ENTER_VIDEO_ID, aVar.L);
            aVar.y.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_PICK_PROFILE_PANEL, aVar.J);
            aVar.y.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_PICK_TOP, aVar.K);
            aVar.y.putString(ILiveRoomPlayFragment.REQUEST_PAGE, aVar.M);
            aVar.y.putString("anchor_type", aVar.N);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_ENTER_PUSH_TYPE, aVar.R);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_SEARCH_ID, aVar.W);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_SEARCH_RESULT_ID, aVar.X);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_SEARCH_TYPE, aVar.V);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PAGE_TYPE, aVar.Z);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PANEL_TYPE, aVar.Y);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_GIFT_ID, aVar.i);
            aVar.y.putString(ILiveRoomPlayFragment.EXTRA_LIVE_ENTER_ROOM_HANDLE_SCHEMA, aVar.ah);
            if (!TextUtils.isEmpty(aVar.C)) {
                bundle.putLong(ILiveRoomPlayFragment.EXTRA_APP_ID, bg.a(aVar.C));
            }
            if (!TextUtils.isEmpty(aVar.D)) {
                bundle.putLong(ILiveRoomPlayFragment.EXTRA_XIGUA_UID, bg.a(aVar.D));
            }
            if (!TextUtils.isEmpty(aVar.E)) {
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_IS_MEDIA, "1".equals(aVar.E));
            }
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", aVar.y);
            if (aVar.u != null) {
                aVar.y.putAll(aVar.u);
            }
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", aVar.y);
            TTLiveSDKContext.getHostService().f().startLive(context2, aVar.a, bundle);
            return true;
        }
        if (currentRoom.getOwner() != null && TextUtils.equals(currentRoom.getOwner().getId(), TTLiveSDKContext.getHostService().g().b())) {
            if (ZeusTransformUtils.instanceOf(context2, Activity.class) && ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFinishing()) {
                return true;
            }
            new j.a(context2, 0).d(false).d(ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_anchor_can_not_jump, "string", "ttlive_live_schema_anchor_can_not_jump")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_i_know, "string", "ttlive_live_schema_i_know"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.schema.-$$Lambda$RoomActionHandler$zF16VKYJZ7b5rYOJLhkM8LA1qRI
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
                }
            }).c();
            return true;
        }
        if (currentRoom.getId() == aVar.a) {
            Class liveActivityClass = TTLiveSDKContext.getHostService().c().getLiveActivityClass();
            if (liveActivityClass != null && !liveActivityClass.isAssignableFrom(context2.getClass())) {
                ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).finish();
            }
            return true;
        }
        if (2 == ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()) {
            new j.a(context2, 0).d(false).d(ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_interact_can_not_jump, "string", "ttlive_live_schema_interact_can_not_jump")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_i_know, "string", "ttlive_live_schema_i_know"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.schema.-$$Lambda$RoomActionHandler$FL_X-gYpLULvrLwCeCQwXNIgJrM
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
                }
            }).c();
            return true;
        }
        if (TextUtils.isEmpty(aVar.m) && TextUtils.isEmpty(aVar.n)) {
            jumpToOtherRoom(currentRoom, aVar, bundle);
            return true;
        }
        Spannable spannable = null;
        if (!TextUtils.isEmpty(aVar.n)) {
            try {
                Text text = (Text) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().a().fromJson(aVar.n, Text.class), Text.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (text != null) {
                    spannable = com.bytedance.android.livesdk.chatroom.l.e.a(text.getDefaultPattern(), text);
                }
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.e("RoomSchemaHandler", e.getMessage());
            }
        }
        if (spannable == null || spannable == com.bytedance.android.livesdk.chatroom.l.e.a) {
            spannable = new SpannableString(aVar.m);
        }
        if (!TextUtils.isEmpty(spannable)) {
            j.a b = new j.a(context2, 0).d(false).b(spannable);
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.br.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                b.a(4);
                b.a(0, ZeusTransformUtils.mapRes(R.string.ttlive_confirm_and_never_alert, "string", "ttlive_confirm_and_never_alert"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.schema.-$$Lambda$RoomActionHandler$Q0KBvWCbYXeVPx7QOc-ZFSpnAuU
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        RoomActionHandler.this.lambda$handleEnterRoom$4$RoomActionHandler(currentRoom, aVar, dialogInterface, i);
                    }
                }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_cancel, "string", "ttlive_live_schema_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.schema.-$$Lambda$RoomActionHandler$w_74Demtg8yuhZEUJX_V3EoCI5w
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        RoomActionHandler.this.lambda$handleEnterRoom$5$RoomActionHandler(aVar, dialogInterface, i);
                    }
                }).c();
                if (aVar.c != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("toast_type", aVar.c);
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_toast_show", hashMap, Room.class);
                }
            } else {
                jumpToOtherRoom(currentRoom, aVar.a, aVar.e, aVar.g, aVar.d, aVar.f, aVar.h, aVar.i, aVar.c, aVar.z, aVar.A, aVar.x, aVar.F, aVar.H, aVar.I, aVar.Y, aVar.Z);
                return true;
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$handleEnterRoom$4$RoomActionHandler(Room room, c.a aVar, DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        jumpToOtherRoom(room, aVar.a, aVar.e, aVar.g, aVar.d, aVar.f, aVar.h, aVar.i, aVar.c, aVar.z, aVar.A, aVar.x, aVar.F, aVar.H, aVar.I, aVar.Y, aVar.Z);
        com.bytedance.android.livesdk.ao.b.br.setValue(false);
        dialogInterface2.dismiss();
        toastClickLog(aVar, false);
    }

    public /* synthetic */ void lambda$handleEnterRoom$5$RoomActionHandler(c.a aVar, DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dismiss();
        toastClickLog(aVar, true);
    }

    private /* synthetic */ void lambda$handleEnterRoom$6(Room room, c.a aVar, DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        jumpToOtherRoom(room, aVar.a, aVar.e, aVar.g, aVar.d, aVar.f, aVar.h, aVar.i, aVar.c, aVar.z, aVar.A, aVar.x, aVar.F, aVar.H, aVar.I, aVar.Y, aVar.Z);
        com.bytedance.android.livesdk.ao.b.br.setValue(false);
        dialogInterface2.dismiss();
    }

    private /* synthetic */ void lambda$handleEnterRoom$7(Room room, c.a aVar, DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        jumpToOtherRoom(room, aVar.a, aVar.e, aVar.g, aVar.d, aVar.f, aVar.h, aVar.i, aVar.c, aVar.z, aVar.A, aVar.x, aVar.F, aVar.H, aVar.I, aVar.Y, aVar.Z);
        dialogInterface2.dismiss();
    }

    private void jumpToOtherRoom(Room room, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, String str11, long j2, String str12, String str13) {
        JumpToOtherRoomEvent jumpToOtherRoomEvent = new JumpToOtherRoomEvent(j);
        Bundle bundle = new Bundle();
        bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_FROM_SCHEMA, this.schema);
        bundle.putString("enter_from", str3);
        bundle.putString("source", str4);
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        bundle.putString("anchor_id", str9);
        bundle.putString(ILiveRoomPlayFragment.EXTRA_LOG_TOP_MESSAGE_TYPE, str10);
        if (!TextUtils.isEmpty(str11)) {
            bundle.putString(ILiveRoomPlayFragment.ENTER_LIVE_POP_TYPE, str11);
        }
        bundle.putLong(ILiveRoomPlayFragment.EXTRA_FROM_PORTAL_ID, j2);
        bundle.putString(MessageConstants.KEY_MESSAGE_TYPE, str5);
        bundle.putLong(ILiveRoomPlayFragment.EXTRA_FROM_ROOM_ID, room.getId());
        bundle.putInt("orientation", i);
        if (!StringUtils.isEmpty(str6)) {
            bundle.putString(ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID, str6);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_GIFT_ID, str6);
        }
        if (!TextUtils.isEmpty(str13)) {
            bundle.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PAGE_TYPE, str13);
        }
        if (!TextUtils.isEmpty(str12)) {
            bundle.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PANEL_TYPE, str12);
        }
        jumpToOtherRoomEvent.enterExtra = bundle;
        jumpToOtherRoomEvent.enterLiveSource = str7;
        if ("true".equals(str8)) {
            com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherWrapperEvent(jumpToOtherRoomEvent));
        } else {
            com.bytedance.android.livesdk.ak.a.a().a(jumpToOtherRoomEvent);
        }
    }

    private void jumpToOtherRoom(Room room, c.a aVar, Bundle bundle) {
        JumpToOtherRoomEvent jumpToOtherRoomEvent = new JumpToOtherRoomEvent(aVar.a);
        Bundle a = com.bytedance.android.livesdk.chatroom.h_.a(bundle);
        if (a == null) {
            a = new Bundle();
        }
        a.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_FROM_SCHEMA, this.schema);
        a.putString("enter_from", aVar.d);
        a.putString("source", aVar.f);
        a.putString("enter_from_merge", aVar.e);
        a.putString("enter_method", aVar.g);
        a.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_FOLLOW_GUIDE, aVar.q);
        a.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_FANS_CLUB_GUIDE, aVar.r);
        a.putString(ILiveRoomPlayFragment.EXTRA_FANS_CLUB_GUIDE_MSG, aVar.s);
        a.putString(ILiveRoomPlayFragment.EXTRA_FANS_CLUB_GUIDE_SOURCE, aVar.t);
        a.putString("anchor_id", aVar.x);
        a.putString(ILiveRoomPlayFragment.EXTRA_LOG_TOP_MESSAGE_TYPE, aVar.F);
        a.putString(MessageConstants.KEY_MESSAGE_TYPE, aVar.h);
        a.putLong(ILiveRoomPlayFragment.EXTRA_FROM_ROOM_ID, room.getId());
        a.putInt("orientation", aVar.z);
        a.putString("source", aVar.T);
        a.putString(AD_DATA_PARAMS, aVar.U);
        if (!StringUtils.isEmpty(aVar.i)) {
            a.putString(ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID, aVar.i);
            a.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_GIFT_ID, aVar.i);
        }
        if (!TextUtils.isEmpty(aVar.Z)) {
            a.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PAGE_TYPE, aVar.Z);
        }
        if (!TextUtils.isEmpty(aVar.Y)) {
            a.putString(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PANEL_TYPE, aVar.Y);
        }
        if (aVar.u != null) {
            if (aVar.u.containsKey(ILiveRoomPlayFragment.EXTRA_ENTER_FROM_LABLE)) {
                a.putString(ILiveRoomPlayFragment.EXTRA_ENTER_FROM_LABLE, aVar.u.getString(ILiveRoomPlayFragment.EXTRA_ENTER_FROM_LABLE));
            }
            if (aVar.u.containsKey(ILiveRoomPlayFragment.XT_EXTRA_PREVIOUS_ENTER_METHOD)) {
                a.putString(ILiveRoomPlayFragment.XT_EXTRA_PREVIOUS_ENTER_METHOD, aVar.u.getString(ILiveRoomPlayFragment.XT_EXTRA_PREVIOUS_ENTER_METHOD));
            }
            if (aVar.u.containsKey(ILiveRoomPlayFragment.XT_EXTRA_PREVIOUS_ENTER_FROM_MERGE)) {
                a.putString(ILiveRoomPlayFragment.XT_EXTRA_PREVIOUS_ENTER_FROM_MERGE, aVar.u.getString(ILiveRoomPlayFragment.XT_EXTRA_PREVIOUS_ENTER_FROM_MERGE));
            }
        }
        if (!TextUtils.isEmpty(aVar.H)) {
            a.putString(ILiveRoomPlayFragment.ENTER_LIVE_POP_TYPE, aVar.H);
        }
        jumpToOtherRoomEvent.enterExtra = a;
        jumpToOtherRoomEvent.enterLiveSource = aVar.c;
        a.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_PICK_PROFILE_PANEL, aVar.J);
        a.putBoolean(ILiveRoomPlayFragment.EXTRA_OPEN_PICK_TOP, aVar.K);
        a.putLong(ILiveRoomPlayFragment.EXTRA_FROM_PORTAL_ID, aVar.I);
        a.putString(ILiveRoomPlayFragment.EXTRA_LIVE_ENTER_ROOM_HANDLE_SCHEMA, aVar.ah);
        if (aVar.Q != null) {
            a.putString("enable_feed_drawer", aVar.Q);
        }
        if (TextUtils.equals(aVar.T, FROM_PANGOLIN_SOURCE)) {
            com.bytedance.android.livesdk.ak.a.a().a(new JumpFromPangolinEvent(true));
        }
        if ("true".equals(aVar.A)) {
            com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherWrapperEvent(jumpToOtherRoomEvent));
        } else {
            com.bytedance.android.livesdk.ak.a.a().a(jumpToOtherRoomEvent);
        }
    }

    private void toastClickLog(c.a aVar, boolean z) {
        if (aVar.c == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("toast_type", aVar.c);
        hashMap.put("choose_type", z ? "cancel" : "yes_never");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_toast_click", hashMap, Room.class);
    }
}
