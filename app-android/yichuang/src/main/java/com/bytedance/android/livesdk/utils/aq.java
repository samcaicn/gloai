package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: LiveProfileLogHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class aq {
    private Context a;
    private Room b;
    private String c;

    public aq(Context context, Room room, String str) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = room;
        this.c = str;
    }

    public void a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rid", this.b.getId());
            jSONObject.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, this.b.getRequestId());
            jSONObject.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, this.b.getLog_pb());
        } catch (Exception unused) {
        }
    }

    public void a(boolean z, String str, String str2, boolean z2, int i, String str3, boolean z3) {
        String str4 = str2;
        com.bytedance.android.livesdk.log.model.e eVar = new com.bytedance.android.livesdk.log.model.e("", this.c);
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String b = TTLiveSDKContext.getHostService().g().b();
        boolean z4 = iMicRoomService != null && iMicRoomService.isMicRoom(this.b);
        boolean z5 = iMicRoomService != null && z4 && iMicRoomService.isLoyalAudience();
        boolean z6 = z4 && ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isMicRoomHost(b);
        boolean z7 = z4 && ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isMicRoomHost(str);
        if (z3) {
            eVar.b("right_anchor");
        }
        if (TextUtils.isEmpty(str2)) {
            str4 = null;
        } else if (str4.equals("guest_connection") || str4.equals("guest_contribution_list") || str4.equals("guest_waiting_list")) {
            eVar.b(str4);
        }
        if (z2) {
            if (z4 && z7) {
                eVar.a("anchor_c_carousel_host");
            } else if (z3) {
                eVar.a("anchor_c_anchor");
            } else {
                eVar.a("live_anchor_c_audience");
                if (eVar.d() == null) {
                    str4 = "live_anchor_c_audience";
                }
            }
            if (TextUtils.isEmpty(str4)) {
                eVar.a("live_anchor_c_audience");
            }
        } else if (z4 && (i == 0 || i == 3)) {
            if (i == 0) {
                if (z6) {
                    eVar.a("carousel_host_c_anchor");
                } else {
                    eVar.a(z5 ? "loyal_audience_c_anchor" : "carousel_audience_c_anchor");
                }
            } else if (i == 3) {
                if (z6) {
                    eVar.a("carousel_host_c_official_id");
                } else {
                    eVar.a(z5 ? "loyal_audience_c_official_id" : "carousel_audience_c_official_id");
                }
            }
        } else if (i != 1) {
            eVar.a("live_audience_c_anchor");
        } else {
            if (z4 && z7) {
                str4 = z5 ? "loyal_audience_c_carousel_host" : "carousel_audience_c_carousel_host";
                eVar.a(str4);
            }
            if (z3) {
                eVar.a("audience_c_anchor");
                if (eVar.d() == null) {
                    str4 = "audience_c_anchor";
                }
            } else {
                eVar.a("live_audience_c_audience");
                if (eVar.d() == null) {
                    str4 = "live_audience_c_audience";
                }
            }
            if (TextUtils.isEmpty(str4)) {
                eVar.a("live_audience_c_audience");
            }
        }
        if (TextUtils.equals(str3, "top_single_room_rank") || TextUtils.equals(str3, "single_room_rank") || TextUtils.equals(str3, "weekly_rank")) {
            eVar.a(str3);
        }
        eVar.a(z);
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put("growth_deepevent", String.valueOf(1));
        }
        hashMap.put("is_personal_profile", "1");
        hashMap.put(IPerformanceManager.Params.is_anchor, TextUtils.equals(str, this.b.getOwnerUserId()) ? "1" : Room.USER_FROM_TIMELINE);
        if (z) {
            hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isPlayingGame() ? "1" : Room.USER_FROM_TIMELINE);
        }
        if (z) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("follow_type", "follow");
            hashMap2.put("type", "native");
            com.bytedance.android.live.core.c.f.a("ttlive_monitor_profile_follow", 0, hashMap2);
        }
        hashMap.putAll(LiveTypeUtils.a.a(this.b));
        hashMap.put("live_type", LiveTypeUtils.a.a(this.b.getStreamType()));
        if (this.b.getAutoCover() != 0) {
            hashMap.put(ILiveRoomPlayFragment.EXTRA_COVER_TYPE, this.b.getAutoCover() == 1 ? "autocover" : "other");
        }
        hashMap.put("action_page", "profile_card");
        com.bytedance.android.livesdk.log.h.a().a(z ? "livesdk_follow" : "livesdk_unfollow", hashMap, eVar, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s().b("live_interact").a("live_detail"), Room.class, com.bytedance.android.livesdk.log.model.j.a());
    }

    public void a(String str, String str2, String str3) {
        com.bytedance.android.livesdk.log.filter.t tVar = (com.bytedance.android.livesdk.log.filter.t) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class), com.bytedance.android.livesdk.log.filter.t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", tVar.a().get("enter_from_merge"));
        hashMap.put("enter_method", tVar.a().get("enter_method"));
        hashMap.put("anchor_id", str);
        hashMap.put(IPerformanceManager.Params.room_id, str2);
        hashMap.put("action_type", tVar.a().get("action_type"));
        hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, str3);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_enter_personal_detail", hashMap, com.bytedance.android.livesdk.log.model.s.class, ClickSourceLog.class, Room.class);
    }
}
