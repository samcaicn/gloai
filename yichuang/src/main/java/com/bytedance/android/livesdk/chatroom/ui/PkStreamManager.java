package com.bytedance.android.livesdk.chatroom.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PkStreamManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001cJ\u0010\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000f2\u0006\u0010'\u001a\u00020 H\u0002J\u0012\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010*\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010+\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010,\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010-\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0006\u0010.\u001a\u00020\u001eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager;", "", "callback", "Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager$Callback;", "(Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager$Callback;)V", "getCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager$Callback;", "setCallback", "isInOptPkStreamMode", "", "()Z", "setInOptPkStreamMode", "(Z)V", "isPkMode", "jsonObject", "Lorg/json/JSONObject;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mDataCenter", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mTimestamp", "", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "adjustPkStream", "", "sei", "", "livePlayerView", "roomSession", "cropAndPostionPKStream", "layoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "getJsonObjectBySei", "seiString", "isInInteractGameMode", "seiData", "isInNormal", "isInPkMode", "isOptPKStream", "isSameSei", "resetSizeAndPosition", "Callback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.ai, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkStreamManager {
    private com.bytedance.ies.sdk.widgets.a a;
    private boolean b;
    private RoomSession c;
    private JSONObject d;
    private AbsLivePlayerView e;
    private boolean f;
    private long g;
    private a h;

    /* compiled from: PkStreamManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager$Callback;", "", "resizeVideoView", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ai$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void j();
    }

    public PkStreamManager(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "callback");
        this.h = aVar2;
    }

    public final void a(boolean z) {
        this.f = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    private final boolean a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("app_data")) {
                    String string = jSONObject.getString("app_data");
                    kotlin.jvm.internal.l.b(string, "jsonObject.getString(\"app_data\")");
                    long optLong = new JSONObject(new kotlin.e.k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), "")).optLong("timestamp");
                    if (optLong == this.g) {
                        return true;
                    }
                    this.g = optLong;
                    return false;
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private final JSONObject a(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("info") || !jSONObject.has("source") || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("zego", CharSequence.class, "com.byted.broadcast.lite"))) {
                return jSONObject;
            }
            Object obj = jSONObject.get("info");
            if (obj != null) {
                return (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
            }
            throw new kotlin.u("null cannot be cast to non-null type org.json.JSONObject");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void a(String str, AbsLivePlayerView absLivePlayerView, RoomSession roomSession) {
        com.bytedance.ies.sdk.widgets.a aVar;
        MutableLiveData inAnchorInteractMode;
        MutableLiveData inAnchorInteractMode2;
        kotlin.jvm.internal.l.d(str, "sei");
        kotlin.jvm.internal.l.d(absLivePlayerView, "livePlayerView");
        kotlin.jvm.internal.l.d(roomSession, "roomSession");
        JSONObject a2 = a(str);
        this.d = a2;
        if (e(a2)) {
            com.bytedance.ies.sdk.widgets.a aVar2 = this.a;
            if (aVar2 != null) {
                aVar2.a("data_anchor_gift_in_pk", true);
            }
        } else if (b(this.d) && (aVar = this.a) != null) {
            aVar.a("data_anchor_gift_in_pk", false);
        }
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_STREAM_OPT_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_STREAM_OPT_ENABLE");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || a(this.d)) {
            return;
        }
        this.e = absLivePlayerView;
        this.c = roomSession;
        if (e(this.d)) {
            com.bytedance.ies.sdk.widgets.a aVar3 = this.a;
            if (aVar3 != null) {
                aVar3.a("cmd_audience_add_pk_background", true);
            }
            this.b = true;
            if (d(this.d) || !c(this.d)) {
                this.f = false;
                b();
                return;
            }
            this.f = true;
            RoomSession roomSession2 = this.c;
            if (roomSession2 == null) {
                kotlin.jvm.internal.l.c("session");
            }
            if (roomSession2.getAi() != null) {
                RoomSession roomSession3 = this.c;
                if (roomSession3 == null) {
                    kotlin.jvm.internal.l.c("session");
                }
                LiveRequest ai = roomSession3.getAi();
                if (ai != null && (inAnchorInteractMode2 = ai.getInAnchorInteractMode()) != null) {
                    inAnchorInteractMode2.setValue(true);
                }
            }
            RoomSession roomSession4 = this.c;
            if (roomSession4 == null) {
                kotlin.jvm.internal.l.c("session");
            }
            roomSession4.d(true);
            this.h.j();
            return;
        }
        if (b(this.d) && this.b) {
            this.b = false;
            this.f = false;
            RoomSession roomSession5 = this.c;
            if (roomSession5 == null) {
                kotlin.jvm.internal.l.c("session");
            }
            if (roomSession5.getAi() != null) {
                RoomSession roomSession6 = this.c;
                if (roomSession6 == null) {
                    kotlin.jvm.internal.l.c("session");
                }
                LiveRequest ai2 = roomSession6.getAi();
                if (ai2 != null && (inAnchorInteractMode = ai2.getInAnchorInteractMode()) != null) {
                    inAnchorInteractMode.setValue(false);
                }
            }
            RoomSession roomSession7 = this.c;
            if (roomSession7 == null) {
                kotlin.jvm.internal.l.c("session");
            }
            roomSession7.d(false);
            b();
        }
    }

    private final boolean b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    private final boolean c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            if (!jSONObject.has("app_data")) {
                return false;
            }
            String string = jSONObject.getString("app_data");
            kotlin.jvm.internal.l.b(string, "jsonObject.getString(\"app_data\")");
            JSONArray jSONArray = new JSONArray(new JSONObject(new kotlin.e.k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), "")).optString("grids"));
            float f = 0.0f;
            if (jSONArray.length() > 0) {
                Object opt = jSONArray.opt(0);
                if (opt == null) {
                    throw new kotlin.u("null cannot be cast to non-null type org.json.JSONObject");
                }
                f = (float) ((JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite")).optDouble("h");
            }
            return f >= 0.5f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private final boolean d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString("interact_game_sei");
                if (optString != null) {
                    JSONObject jSONObject2 = new JSONObject(optString);
                    if (!kotlin.jvm.internal.l.a(jSONObject2.optString("state"), "gameStart") && !kotlin.jvm.internal.l.a(jSONObject2.optString("state"), "countdownStart") && !kotlin.jvm.internal.l.a(jSONObject2.optString("state"), "gamePlaying") && !kotlin.jvm.internal.l.a(jSONObject2.optString("state"), "interact_endPropPK") && !kotlin.jvm.internal.l.a(jSONObject2.optString("state"), "interact_startPropPK")) {
                        if (kotlin.jvm.internal.l.a(jSONObject2.optString("state"), "gameLeave")) {
                            return false;
                        }
                    }
                    return true;
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public final void a(FrameLayout.LayoutParams layoutParams) {
        AbsLivePlayerView absLivePlayerView = this.e;
        if (absLivePlayerView != null) {
            try {
                JSONObject jSONObject = this.d;
                if (jSONObject != null) {
                    if (jSONObject.has("app_data")) {
                        String string = jSONObject.getString("app_data");
                        kotlin.jvm.internal.l.b(string, "jsonObject.getString(\"app_data\")");
                        JSONObject jSONObject2 = new JSONObject(new kotlin.e.k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), ""));
                        Object opt = new JSONArray(jSONObject2.optString("grids")).opt(0);
                        if (opt == null) {
                            throw new kotlin.u("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        JSONObject jSONObject3 = (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite");
                        double optDouble = jSONObject3.optDouble("y");
                        float optDouble2 = (float) jSONObject3.optDouble("h");
                        JSONObject optJSONObject = jSONObject2.optJSONObject("canvas");
                        Resources system = Resources.getSystem();
                        kotlin.jvm.internal.l.b(system, "Resources.getSystem()");
                        int i = system.getDisplayMetrics().widthPixels;
                        int optInt = optJSONObject.optInt("height");
                        float optInt2 = (i * 1.0f) / optJSONObject.optInt("width");
                        float f = (float) (optDouble * optInt * optInt2);
                        float f2 = optDouble2 * optInt * optInt2;
                        float height = (absLivePlayerView.getRenderView().getHeight() - f) - f2;
                        com.bytedance.android.live.liveinteract.api.f linkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget();
                        kotlin.jvm.internal.l.b(linkCrossRoomWidget, "ServiceManager.getServic…va).linkCrossRoomWidget()");
                        float d = (i / 2) * linkCrossRoomWidget.d();
                        if (d < f2) {
                            float f3 = (f2 - d) / 2;
                            f += f3;
                            height += f3;
                        }
                        ILivePlayerClient client = absLivePlayerView.getClient();
                        if (client != null) {
                            client.clipRenderViewVertical((int) f, (int) height);
                        }
                        if (layoutParams != null) {
                            layoutParams.gravity = 48;
                        }
                        if (layoutParams != null) {
                            kotlin.jvm.internal.l.b(LiveSettingKeys.LIVE_PK_STREAM_MIN_TOPMARGIN, "LiveSettingKeys.LIVE_PK_STREAM_MIN_TOPMARGIN");
                            layoutParams.topMargin = (int) (com.bytedance.android.live.core.utils.an.a(((Number) ZeusTransformUtils.preCheckCast(r0.getValue(), Number.class, "com.byted.broadcast.lite")).intValue()) - f);
                        }
                    }
                    kotlin.ab abVar = kotlin.ab.a;
                }
            } catch (JSONException unused) {
                kotlin.ab abVar2 = kotlin.ab.a;
            }
        }
    }

    private final boolean e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            if (!jSONObject.has("app_data")) {
                return false;
            }
            String string = jSONObject.getString("app_data");
            kotlin.jvm.internal.l.b(string, "jsonObject.getString(\"app_data\")");
            JSONObject jSONObject2 = new JSONObject(new kotlin.e.k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), ""));
            JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast((Object) null, JSONArray.class, "com.byted.broadcast.lite");
            if (jSONObject2.has("grids")) {
                jSONArray = jSONObject2.getJSONArray("grids");
            }
            if (jSONObject2.has("ver") && jSONObject2.optInt("ver") == 2 && jSONArray != null) {
                return jSONArray.length() > 0;
            }
            return false;
        } catch (JSONException unused) {
            return false;
        }
    }

    public final void b() {
        AbsLivePlayerView absLivePlayerView = this.e;
        if (absLivePlayerView != null) {
            ViewGroup.LayoutParams layoutParams = absLivePlayerView.getRenderView().getLayoutParams();
            if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
                layoutParams = null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams2 != null) {
                layoutParams2.topMargin = 0;
                layoutParams2.gravity = 17;
                absLivePlayerView.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            ILivePlayerClient client = absLivePlayerView.getClient();
            if (client != null) {
                client.clipRenderViewVertical(0, 0);
            }
            this.h.j();
        }
    }
}
