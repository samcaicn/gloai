package com.bytedance.android.livesdk.gift.platform.business.config;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: GiftStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016J&\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\bH\u0016J \u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0016¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/DefaultGiftDialogStrategy;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftDialogStrategy;", "()V", "processDefaultPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "gift", "processDiamondNameColor", "", "panelColor", "processGiftContinued", "", "processGiftNameColor", "processGoldenBean", "processGroupListViewStyle", "()Ljava/lang/Boolean;", "processHonorLevelShow", "liveOrientation", "isOuterShow", "processPropDiamond", "Lkotlin/Pair;", "", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/PropPanel;", "processSendText", "processShowRechargeGuide", "firstChargeCheck", "Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck;", "user", "Lcom/bytedance/android/live/base/model/user/User;", "userCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "processTaskGift", "processTopDefaultView", "isLogin", "processWindowFlag", "isVertical", "isAnchor", "isDigHole", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultGiftDialogStrategy implements IGiftDialogStrategy {
    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(int i, boolean z) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(c cVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(FirstChargeCheck firstChargeCheck, User user, f fVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(boolean z, int i) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(boolean z, boolean z2, boolean z3) {
        return (z && (z2 || z3)) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public b<c> b(c cVar) {
        l.d(cVar, "gift");
        return (b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f(cVar), b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public int a(int i) {
        Integer valueOf = Integer.valueOf(i);
        if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() != 0)) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s5, "color", "ttlive_core_hs_s5"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public int b(int i) {
        Integer valueOf = Integer.valueOf(i);
        if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() != 0)) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : an.b(ZeusTransformUtils.mapRes(R.color.ttlive_hs_s5_60, "color", "ttlive_hs_s5_60"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public n<String, Boolean> a(g gVar) {
        l.d(gVar, "panel");
        if (gVar.a() <= 0) {
            return t.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_free, "string", "ttlive_live_free")), true);
        }
        return t.a("", false);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public int c() {
        return ZeusTransformUtils.mapRes(R.string.ttlive_send, "string", "ttlive_send");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public Boolean d() {
        return false;
    }
}
