package com.bytedance.android.openbroadcast.broadcast.util;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: EventReport.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J&\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006JB\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0018J\u0018\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u001c\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J8\u0010\u001d\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0018J\u0016\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020#J?\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00062*\u0010$\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060&0%\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060&¢\u0006\u0002\u0010'J\"\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0018J\u0018\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010+¨\u0006,"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/util/EventReport;", "", "()V", "logHideBtnClick", "", "roomId", "", "logLoginResult", "errorMsg", "logMoreBtnClick", "logMsManagerInitError", "appId", "did", "webcastAppId", "deviceType", "logStartBroadcast", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "locationStatus", "isGame", "", "extra", "", "logStartBroadcastFail", "resp", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "logStreamShow", "logTakeBroadcast", "logTurnOffBroadcast", "openRoomId", "onEvent", "eventName", "bundle", "Landroid/os/Bundle;", Api.COL_PARAM, "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)V", "reportMethodCall", "method", PlayerMonitorEvent.LEVEL_ERROR, "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventReport {
    public static final EventReport a = new EventReport();

    private EventReport() {
    }

    public final void a(String str, n<String, String>... nVarArr) {
        l.e(str, "eventName");
        l.e(nVarArr, Api.COL_PARAM);
        Bundle bundle = new Bundle();
        for (n<String, String> nVar : nVarArr) {
            bundle.putString((String) nVar.a(), (String) nVar.b());
        }
        a(str, bundle);
    }

    public final void a(String str, Bundle bundle) {
        l.e(str, "eventName");
        l.e(bundle, "bundle");
        bundle.putString("_param_live_platform", "live");
        bundle.putString("device_type", "mobile");
        AppLog.onEventV3(str, bundle);
    }

    public final void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, "start_live");
        bundle.putString(Api.KEY_USER_TYPE, "anchor");
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            bundle.putString("interact_authorized_type", "1");
        } else {
            bundle.putString("interact_authorized_type", Room.USER_FROM_TIMELINE);
            bundle.putString("aweme_authorization_error_code", str);
        }
        a("tobsdk_livesdk_aweme_authorization_result", bundle);
    }

    public final void a(String str, String str2, String str3, String str4) {
        l.e(str, "appId");
        l.e(str2, "did");
        l.e(str3, "webcastAppId");
        l.e(str4, "deviceType");
        a("tobsdk_livesdk_live_msmanager_init_error", t.a("live_type", "video_live"), t.a(Api.KEY_AID, str), t.a("bd_did", str2), t.a("webcast_app_id", str3), t.a("device_type", str4));
    }

    public final void a(LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, boolean z, Map<String, String> map) {
        l.e(map, "extra");
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("event_type", "click");
        bundle.putString("live_type", z ? LiveMode.SCENE_GAME : "video_live");
        bundle.putString("live_mode", LiveAngleWrapper.INSTANCE.getAngleString(liveAngleWrapper));
        bundle.putString("steaming_method", CamTypeWrapper.INSTANCE.getCamString(camTypeWrapper));
        if (z) {
            String str = map.get("game_status");
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                str = "unpromote";
            }
            bundle.putString("game_status", str);
        }
        a("tobsdk_livesdk_live_take", bundle);
    }

    public final void a(LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, String str, boolean z, Map<String, String> map) {
        l.e(str, "locationStatus");
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("event_type", "click");
        bundle.putString("live_type", z ? LiveMode.SCENE_GAME : "video_live");
        bundle.putString("live_mode", LiveAngleWrapper.INSTANCE.getAngleString(liveAngleWrapper));
        bundle.putString("steaming_method", CamTypeWrapper.INSTANCE.getCamString(camTypeWrapper));
        bundle.putString("location_status", str);
        if (z) {
            String str2 = map != null ? map.get("game_status") : null;
            String str3 = str2;
            if (str3 == null || str3.length() == 0) {
                str2 = "unpromote";
            }
            bundle.putString("game_status", str2);
        }
        a("tobsdk_livesdk_live_action", bundle);
    }

    public final void a(StartLiveRespWrapper startLiveRespWrapper, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("live_type", z ? LiveMode.SCENE_GAME : "video_live");
        if (startLiveRespWrapper != null) {
            bundle.putString("error_code", String.valueOf(startLiveRespWrapper.getStatusCode()));
            bundle.putString("message", String.valueOf(startLiveRespWrapper.getPrompts()));
        }
        a("tobsdk_livesdk_live_take_failure", bundle);
    }

    public final void a(String str, boolean z) {
        l.e(str, "openRoomId");
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("live_type", z ? LiveMode.SCENE_GAME : "video_live");
        bundle.putString(IPerformanceManager.Params.room_id, str);
        a("tobsdk_livesdk_live_overclick", bundle);
    }

    public final void b(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("live_type", "video_live");
        bundle.putString(IPerformanceManager.Params.room_id, str);
        a("tobsdk_livesdk_tob_live_page_minimize_click", bundle);
    }

    public final void c(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("live_type", "video_live");
        bundle.putString(IPerformanceManager.Params.room_id, str);
        a("tobsdk_livesdk_toblive_take_more_click", bundle);
    }

    public final void d(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", "direct_shoot");
        bundle.putString("live_type", "video_live");
        bundle.putString(IPerformanceManager.Params.room_id, str);
        a("tobsdk_livesdk_tob_live_page_show", bundle);
    }

    public final void a(String str, Throwable th) {
        l.e(str, "method");
        Bundle bundle = new Bundle();
        bundle.putString("method", str);
        if (th != null) {
            bundle.putString(PlayerMonitorEvent.LEVEL_ERROR, th.toString());
        }
        a("tobsdk_livesdk_sdk_method_call", bundle);
    }
}
