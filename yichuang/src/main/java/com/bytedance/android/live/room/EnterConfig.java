package com.bytedance.android.live.room;

import android.os.Bundle;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: EnterConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020IJ\b\u0010K\u001a\u00020LH\u0016J\b\u0010M\u001a\u00020+H\u0016J\b\u0010N\u001a\u00020\u0010H\u0016J\b\u0010O\u001a\u00020\u0010H\u0016J\b\u0010P\u001a\u00020\u0010H\u0016J\b\u0010Q\u001a\u00020\u0010H\u0016J\b\u0010R\u001a\u00020\u0004H\u0016J\b\u0010S\u001a\u00020\nH\u0016J\b\u0010T\u001a\u00020\nH\u0016J\b\u0010U\u001a\u00020\u0004H\u0016J\b\u0010V\u001a\u00020\nH\u0016J\b\u0010W\u001a\u00020\nH\u0016J\b\u0010X\u001a\u00020\nH\u0016J\b\u0010Y\u001a\u00020\nH\u0016J\b\u0010Z\u001a\u00020\nH\u0016J\b\u00109\u001a\u00020\nH\u0016J\b\u0010[\u001a\u00020\u0010H\u0016J\b\u0010\\\u001a\u00020LH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u001a\u00103\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\f\"\u0004\b5\u0010\u000eR\u001a\u00106\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0012\"\u0004\b8\u0010\u0014R\u001a\u00109\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR\u001a\u0010<\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0012\"\u0004\b>\u0010\u0014R\u001a\u0010?\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001a\u0010B\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\bR\u001a\u0010E\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u000e¨\u0006^"}, d2 = {"Lcom/bytedance/android/live/room/EnterConfig;", "Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "()V", "authCheckBoxShow", "", "getAuthCheckBoxShow", "()I", "setAuthCheckBoxShow", "(I)V", "authCouponShow", "", "getAuthCouponShow", "()Z", "setAuthCouponShow", "(Z)V", "autoAuthExtraInfo", "", "getAutoAuthExtraInfo", "()Ljava/lang/String;", "setAutoAuthExtraInfo", "(Ljava/lang/String;)V", "autoAuthLoginSource", "getAutoAuthLoginSource", "setAutoAuthLoginSource", "autoAuthPromotionId", "getAutoAuthPromotionId", "setAutoAuthPromotionId", "autoAuthScene", "getAutoAuthScene", "setAutoAuthScene", "autoAuthSuccessHasCoupon", "getAutoAuthSuccessHasCoupon", "setAutoAuthSuccessHasCoupon", "autoCSJLibraInfo", "getAutoCSJLibraInfo", "setAutoCSJLibraInfo", "coinTaskStatus", "Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;", "getCoinTaskStatus", "()Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;", "setCoinTaskStatus", "(Lcom/bytedance/android/livesdkapi/coin/CoinTaskStatus;)V", "csjAuthRewardGold", "", "getCsjAuthRewardGold", "()J", "setCsjAuthRewardGold", "(J)V", "fromCoinTask", "getFromCoinTask", "setFromCoinTask", "fromPangleDoubleEnter", "getFromPangleDoubleEnter", "setFromPangleDoubleEnter", "jumpDyDeepLinkUrl", "getJumpDyDeepLinkUrl", "setJumpDyDeepLinkUrl", "jumpFromDrawer", "getJumpFromDrawer", "setJumpFromDrawer", "mGiftId", "getMGiftId", "setMGiftId", "needShowJumpDyDialog", "getNeedShowJumpDyDialog", "setNeedShowJumpDyDialog", "pangleInteractionTypeValue", "getPangleInteractionTypeValue", "setPangleInteractionTypeValue", "shouldRequestLogin", "getShouldRequestLogin", "setShouldRequestLogin", "bindBundle", "Landroid/os/Bundle;", "bundle", "consumeAuthRewardGold", "", "getAuthRewardGold", "getAutoAuthSource", "getCSJLibraParams", "getEnterRoomAutoAuthPromotionId", "getGiftId", "getPangleInteractionType", "isAutoAuthScene", "isAutoAuthSuccessCoupon", "isEnterRoomAuthCheckBoxShow", "isEnterRoomAuthCouponOrGoldCoinShow", "isEnterRoomAutoAuth", "isFromCoinTask", "isFromPangleDoubleEnter", "isRequestLogin", "needShowJumpDyDialogAndGetUrl", "resetLoginFlag", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.room.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EnterConfig implements IEnterConfigManager.a {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private CoinTaskStatus d;
    private boolean f;
    private boolean g;
    private boolean j;
    private boolean m;
    private boolean p;
    private long r;
    private boolean s;
    private String e = "";
    private String h = "";
    private int i = -1;
    private String k = "";
    private int l = -1;
    private String n = "";
    private String o = "";
    private int q = -1;

    public final void a(boolean z) {
        this.b = z;
    }

    public final void b(boolean z) {
        this.c = z;
    }

    /* renamed from: a, reason: from getter */
    public final CoinTaskStatus getD() {
        return this.d;
    }

    public final void a(CoinTaskStatus coinTaskStatus) {
        this.d = coinTaskStatus;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.e = str;
    }

    public final void c(boolean z) {
        this.f = z;
    }

    public final void d(boolean z) {
        this.g = z;
    }

    public final void b(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.h = str;
    }

    public final void a(int i) {
        this.i = i;
    }

    public final void e(boolean z) {
        this.j = z;
    }

    /* renamed from: b, reason: from getter */
    public final String getK() {
        return this.k;
    }

    public final void c(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.k = str;
    }

    public final void b(int i) {
        this.l = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getL() {
        return this.l;
    }

    public final void f(boolean z) {
        this.m = z;
    }

    public final void d(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.n = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getO() {
        return this.o;
    }

    public final void e(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.o = str;
    }

    public final void g(boolean z) {
        this.p = z;
    }

    public final void c(int i) {
        this.q = i;
    }

    public final void a(long j) {
        this.r = j;
    }

    public final void h(boolean z) {
        this.s = z;
    }

    /* compiled from: EnterConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/room/EnterConfig$Companion;", "", "()V", "ENTER_ROOM_AUTH_LITE_INTERACTION", "", "ENTER_ROOM_LITE_INTERACTION_DEFAULT", "ENTER_ROOM_SILENT_AUTH_LITE_INTERACTION", "fromBundle", "Lcom/bytedance/android/live/room/EnterConfig;", "bundle", "Landroid/os/Bundle;", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.room.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final EnterConfig a(Bundle bundle) {
            CoinTaskStatus coinTaskStatus;
            kotlin.jvm.internal.l.d(bundle, "bundle");
            EnterConfig enterConfig = new EnterConfig();
            enterConfig.a(bundle.getBoolean("live.intent.extra.SHOULD_REQUEST_LOGIN", false));
            enterConfig.b(bundle.getBoolean("live.intent.extra.FROM_COIN_TASK", false));
            enterConfig.h(bundle.getBoolean("live.intent.extra.EXTRA_JUMP_FROM_DRAWER", false));
            boolean z = true;
            enterConfig.c(bundle.getInt("live_popup_dou_auth_dialog", 0) == 1);
            enterConfig.d(bundle.getInt("live_popup_dou_deeplink_dialog", 0) == 1);
            String string = bundle.getString("live_popup_dou_deeplink_url", "");
            kotlin.jvm.internal.l.b(string, "bundle.getString(EXTRA_JUMP_DY_DEEP_LINK_URL, \"\")");
            enterConfig.b(string);
            enterConfig.a(bundle.getInt("live_pangle_interaction_type", -1));
            String string2 = bundle.getString("live_auth_extra_info", "");
            kotlin.jvm.internal.l.b(string2, "bundle.getString(EXTRA_L…AUTO_AUTH_EXTRA_INFO, \"\")");
            enterConfig.c(string2);
            try {
                JSONObject jSONObject = new JSONObject(enterConfig.getK());
                enterConfig.b(jSONObject.optInt("live_auto_auth_login_source", -1));
                if (enterConfig.getL() == -1) {
                    z = false;
                }
                enterConfig.e(z);
                enterConfig.f(jSONObject.optBoolean("live_auto_auth_success_has_ticket", false));
                String optString = jSONObject.optString("live_auto_auth_promotion_id", "");
                kotlin.jvm.internal.l.b(optString, "autoAuthBody.optString(E…TO_AUTH_PROMOTION_ID, \"\")");
                enterConfig.d(optString);
                enterConfig.a(jSONObject.optLong("auth_reward_gold", 0L));
            } catch (Exception e) {
                e.printStackTrace();
            }
            int i = bundle.getInt("live.intent.extra.COIN_TASK_STATUS", CoinTaskStatus.UNKNOWN.ordinal());
            if (i == CoinTaskStatus.WATCH_FIRST.ordinal()) {
                coinTaskStatus = CoinTaskStatus.WATCH_FIRST;
            } else if (i == CoinTaskStatus.WATCH_DAILY.ordinal()) {
                coinTaskStatus = CoinTaskStatus.WATCH_DAILY;
            } else if (i == CoinTaskStatus.GIFT_FIRST.ordinal()) {
                coinTaskStatus = CoinTaskStatus.GIFT_FIRST;
            } else {
                coinTaskStatus = i == CoinTaskStatus.GIFT_DAILY.ordinal() ? CoinTaskStatus.GIFT_DAILY : CoinTaskStatus.UNKNOWN;
            }
            enterConfig.a(coinTaskStatus);
            String string3 = bundle.getString("live.intent.extra.EXTRA_GIFT_ID", "");
            kotlin.jvm.internal.l.b(string3, "bundle.getString(EXTRA_GIFT_ID, \"\")");
            enterConfig.a(string3);
            String string4 = bundle.getString("live_csj_libra_param", "");
            kotlin.jvm.internal.l.b(string4, "bundle.getString(EXTRA_LIVE_CSJ_LIBRA_PARAM, \"\")");
            enterConfig.e(string4);
            try {
                JSONObject jSONObject2 = new JSONObject(enterConfig.getO());
                enterConfig.g(jSONObject2.optBoolean("live_coupon_auth_control", false));
                enterConfig.c(jSONObject2.optInt("live_auth_check_box_control", -1));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return enterConfig;
        }
    }

    public final Bundle a(Bundle bundle) {
        kotlin.jvm.internal.l.d(bundle, "bundle");
        bundle.putBoolean("live.intent.extra.SHOULD_REQUEST_LOGIN", this.b);
        bundle.putBoolean("live.intent.extra.FROM_COIN_TASK", this.c);
        bundle.putBoolean("live.intent.extra.EXTRA_JUMP_FROM_DRAWER", this.s);
        bundle.putString("live.intent.extra.EXTRA_GIFT_ID", this.e);
        CoinTaskStatus coinTaskStatus = this.d;
        if (coinTaskStatus != null) {
            bundle.putInt("live.intent.extra.COIN_TASK_STATUS", coinTaskStatus.ordinal());
        }
        return bundle;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: e, reason: from getter */
    public boolean getB() {
        return this.b;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: f, reason: from getter */
    public boolean getC() {
        return this.c;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: g, reason: from getter */
    public boolean getF() {
        return this.f;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: h, reason: from getter */
    public int getI() {
        return this.i;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public String i() {
        return this.o;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public String j() {
        return this.g ? this.h : "";
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public void k() {
        this.b = false;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: l, reason: from getter */
    public boolean getS() {
        return this.s;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: m, reason: from getter */
    public String getE() {
        return this.e;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: n, reason: from getter */
    public boolean getJ() {
        return this.j;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public boolean o() {
        int i = this.l;
        return i != -1 && (i == 1 || i == 2);
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public String p() {
        int i = this.l;
        String str = i != 1 ? i != 2 ? "" : "lite_interaction" : "silent_lite_interaction";
        this.l = -1;
        return str;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: q, reason: from getter */
    public boolean getM() {
        return this.m;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: r, reason: from getter */
    public String getN() {
        return this.n;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public boolean s() {
        return this.p || this.r > 0;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    /* renamed from: t, reason: from getter */
    public int getQ() {
        return this.q;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public long u() {
        long j = this.r;
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    @Override // com.bytedance.android.live.room.IEnterConfigManager.a
    public void v() {
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_TOB_CSJ_CONSUME_GOLD;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_TOB_CSJ_CONSUME_GOLD");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…OB_CSJ_CONSUME_GOLD.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.r = 0L;
        }
    }
}
