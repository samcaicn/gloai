package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.model.UserProfileSchemaModel;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: UserProfileActionHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n implements com.bytedance.android.livesdk.schema.interfaces.e<UserProfileSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, BaseSchemaModel baseSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (UserProfileSchemaModel) ZeusTransformUtils.preCheckCast(baseSchemaModel, UserProfileSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        return TextUtils.equals("webcast_profile", uri.getHost());
    }

    public boolean a(Context context, Uri uri, UserProfileSchemaModel userProfileSchemaModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = uri.getQueryParameter(Api.KEY_USER_ID);
        String queryParameter2 = uri.getQueryParameter("sec_user_id");
        if (TextUtils.isEmpty(queryParameter2)) {
            queryParameter2 = uri.getQueryParameter("sec_uid");
        }
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(queryParameter2)) {
            hashMap.put("sec_user_id", queryParameter2);
        }
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String queryParameter3 = uri.getQueryParameter(str);
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            hashMap.put(str, queryParameter3);
        }
        return a(context2, queryParameter, uri.getQueryParameter("type"), hashMap);
    }

    public boolean a(Context context, String str, String str2, Map<String, String> map) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.android.livesdk.al.h.k().j().isRecording()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_jump_other_room_tip, "string", "ttlive_record_recording_jump_other_room_tip"));
            return true;
        }
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (TextUtils.isEmpty(str)) {
            str = TTLiveSDKContext.getHostService().g().b();
        }
        if (currentRoom != null && TextUtils.equals(str2, "half")) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(str);
            if (map2 != null) {
                if (map2.containsKey("click_user_position")) {
                    userProfileEvent.mClickUserPosition = (String) ZeusTransformUtils.preCheckCast(map2.get("click_user_position"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey("is_from_recommend_dialog")) {
                    try {
                        userProfileEvent.isFromRecommendDialog = Integer.parseInt((String) ZeusTransformUtils.preCheckCast(map2.get("is_from_recommend_dialog"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == 1;
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
                if (map2.containsKey("interact_log_label")) {
                    userProfileEvent.interactLogLabel = (String) ZeusTransformUtils.preCheckCast(map2.get("interact_log_label"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey("event_module")) {
                    userProfileEvent.mEventModule = (String) ZeusTransformUtils.preCheckCast(map2.get("event_module"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE)) {
                    userProfileEvent.mSource = (String) ZeusTransformUtils.preCheckCast(map2.get(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey("report_source")) {
                    userProfileEvent.mReportSource = (String) ZeusTransformUtils.preCheckCast(map2.get("report_source"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey("report_type_for_log")) {
                    userProfileEvent.mReportSource = (String) ZeusTransformUtils.preCheckCast(map2.get("report_type_for_log"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey("commont_report_model")) {
                    userProfileEvent.mCommentReportModel = (com.bytedance.android.livesdk.chatroom.event.g) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson((String) ZeusTransformUtils.preCheckCast(map2.get("commont_report_model"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.livesdk.chatroom.event.g.class), com.bytedance.android.livesdk.chatroom.event.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (map2.containsKey("from_fallback") && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(map2.get("from_fallback"), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "1")) {
                    userProfileEvent.setFallbackFromLynx(true);
                }
            }
            com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
        } else {
            if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.a.a.a.a().q(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() == 2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_can_not_jump, "string", "ttlive_live_interact_guest_can_not_jump"));
                return true;
            }
            ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openHybridUserProfilePage(context2, str, map2);
        }
        return true;
    }
}
