package com.bytedance.android.livesdk.gift.platform.business.config;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import kotlin.Metadata;
import kotlin.n;

/* compiled from: GiftStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\nH&J\u000f\u0010\r\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\nH&J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0007H&J&\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\u0012\u0010\u001f\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\u0018\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0007H&J \u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH&¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftDialogStrategy;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftStrategy;", "processDefaultPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "gift", "processDiamondNameColor", "", "panelColor", "processGiftContinued", "", "processGiftNameColor", "processGoldenBean", "processGroupListViewStyle", "()Ljava/lang/Boolean;", "processHonorLevelShow", "liveOrientation", "isOuterShow", "processPropDiamond", "Lkotlin/Pair;", "", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/PropPanel;", "processSendText", "processShowRechargeGuide", "firstChargeCheck", "Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck;", "user", "Lcom/bytedance/android/live/base/model/user/User;", "userCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "processTaskGift", "processTopDefaultView", "isLogin", "processWindowFlag", "isVertical", "isAnchor", "isDigHole", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IGiftDialogStrategy extends IGiftStrategy {
    int a(int i);

    n<String, Boolean> a(g gVar);

    boolean a();

    boolean a(int i, boolean z);

    boolean a(c cVar);

    boolean a(FirstChargeCheck firstChargeCheck, User user, f fVar);

    boolean a(boolean z, int i);

    boolean a(boolean z, boolean z2, boolean z3);

    int b(int i);

    b<c> b(c cVar);

    boolean b();

    int c();

    Boolean d();
}
