package com.bytedance.android.livesdk.broadcast.presettings;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: PreBroadcastEvents.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0015\u001a\u00020\u0010J\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\tJ\u0006\u0010\u0019\u001a\u00020\u0010J\u0016\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001f\u001a\u00020\u0010J\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010!\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u00020\t*\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/presettings/PreBroadcastEvents;", "", "()V", "isGame", "", "()Z", "setGame", "(Z)V", "roomId", "", "getRoomId", "()Ljava/lang/String;", "liveType", "getLiveType", "(Z)Ljava/lang/String;", "logAgreementDialogClick", "", "clickType", "logAgreementDialogShow", "logGameBannerClick", "logGameBannerShow", "logGameModuleClick", "logGameSwitchShow", "logGameWebDialogClick", "buttonName", "logGameWebDialogShow", "logJumpDouyinDialogClick", "type", "", "jump", "logJumpDouyinDialogShow", "logPreSettingDialogShow", "logSetClose", "logSetCover", "logSetTitle", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreBroadcastEvents {
    public static final PreBroadcastEvents a = new PreBroadcastEvents();
    private static boolean b;

    private PreBroadcastEvents() {
    }

    public final void a(boolean z) {
        b = z;
    }

    private final String k() {
        IService a2 = e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            return currentRoom.getIdStr();
        }
        return null;
    }

    public final void a() {
        h a2 = h.a();
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, k());
        a2.a("tobsdk_livesdk_live_dygame_module_popup_show", ak.a(nVarArr), new Object[0]);
    }

    public final void b() {
        h a2 = h.a();
        n[] nVarArr = new n[2];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        a2.a("tobsdk_livesdk_live_set_close", ak.a(nVarArr), new Object[0]);
    }

    public final void c() {
        r<PreSettingModel> a2;
        PreSettingModel preSettingModel;
        MutableLiveData<Boolean> b2;
        Boolean bool;
        PreSettingsContext a3 = PreSettingsContext.b.a();
        if (a3 != null && (a2 = a3.a()) != null && (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null && (b2 = preSettingModel.b()) != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite")) != null) {
            l.b(bool, "it");
            bool.booleanValue();
        }
        h a4 = h.a();
        n[] nVarArr = new n[2];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        a4.a("tobsdk_livesdk_live_set_cover", ak.a(nVarArr), new Object[0]);
    }

    public final void d() {
        r<PreSettingModel> a2;
        PreSettingModel preSettingModel;
        MutableLiveData<Boolean> d;
        Boolean bool;
        PreSettingsContext a3 = PreSettingsContext.b.a();
        if (a3 != null && (a2 = a3.a()) != null && (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null && (d = preSettingModel.d()) != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(d.getValue(), Boolean.class, "com.byted.broadcast.lite")) != null) {
            l.b(bool, "it");
            bool.booleanValue();
        }
        h a4 = h.a();
        n[] nVarArr = new n[2];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        a4.a("tobsdk_livesdk_live_set_title", ak.a(nVarArr), new Object[0]);
    }

    public final void e() {
        h a2 = h.a();
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("promote_scene", "live");
        nVarArr[3] = t.a("user_type", "creator");
        nVarArr[4] = t.a("user_id", LoginStatusStub.INSTANCE.getUid());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("current_page", "sdk_live_setting");
        nVarArr[5] = t.a("location", jSONObject.toString());
        nVarArr[6] = t.a("module_name", "sdk_default_gamepromote_switch");
        nVarArr[7] = t.a("attr", "{}");
        a2.a("tobsdk_livesdk_dygame_module_show", ak.a(nVarArr), new Object[0]);
    }

    public final void f() {
        h a2 = h.a();
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("promote_scene", "live");
        nVarArr[3] = t.a("user_type", "creator");
        nVarArr[4] = t.a("user_id", LoginStatusStub.INSTANCE.getUid());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("current_page", "sdk_live_setting");
        nVarArr[5] = t.a("location", jSONObject.toString());
        nVarArr[6] = t.a("module_name", "sdk_gamepromote_rules");
        nVarArr[7] = t.a("attr", "{}");
        a2.a("tobsdk_livesdk_dygame_module_click", ak.a(nVarArr), new Object[0]);
    }

    public final void g() {
        h a2 = h.a();
        n[] nVarArr = new n[2];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        a2.a("tobsdk_livesdk_live_anchor_greement_show", ak.a(nVarArr), new Object[0]);
    }

    public final void a(String str) {
        l.d(str, "clickType");
        h a2 = h.a();
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("click_type", str);
        a2.a("tobsdk_livesdk_live_anchor_greement_click", ak.a(nVarArr), new Object[0]);
    }

    public final void a(int i) {
        String str;
        if (i == 1) {
            str = "no_game";
        } else if (i == 2) {
            str = b ? "game_no_name" : "video_no_name";
        } else {
            str = b ? "game_wrong" : "video_wrong";
        }
        h a2 = h.a();
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("pop_status", str);
        a2.a("tobsdk_livesdk_live_jumpdy_show", ak.a(nVarArr), new Object[0]);
    }

    public final void a(int i, boolean z) {
        String str;
        if (i == 1) {
            str = "no_game";
        } else if (i == 2) {
            str = b ? "game_no_name" : "video_no_name";
        } else {
            str = b ? "game_wrong" : "video_wrong";
        }
        h a2 = h.a();
        n[] nVarArr = new n[5];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("pop_status", str);
        nVarArr[3] = t.a("click_type", z ? "jumpdy" : "cancel");
        nVarArr[4] = t.a("jump_result", "success");
        a2.a("tobsdk_livesdk_live_jumpdy_click", ak.a(nVarArr), new Object[0]);
    }

    public final void h() {
        h a2 = h.a();
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("promote_scene", "live");
        a2.a("tobsdk_livesdk_live_set_banner_show", ak.a(nVarArr), new Object[0]);
    }

    public final void i() {
        h a2 = h.a();
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("promote_scene", "live");
        a2.a("tobsdk_livesdk_live_set_banner_click", ak.a(nVarArr), new Object[0]);
    }

    public final void j() {
        h a2 = h.a();
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("promote_scene", "live");
        a2.a("tobsdk_livesdk_live_activity_page_show", ak.a(nVarArr), new Object[0]);
    }

    public final void b(String str) {
        l.d(str, "buttonName");
        h a2 = h.a();
        n[] nVarArr = new n[4];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a("promote_scene", "live");
        nVarArr[3] = t.a("button_name", str);
        a2.a("tobsdk_livesdk_live_activity_page_click", ak.a(nVarArr), new Object[0]);
    }
}
