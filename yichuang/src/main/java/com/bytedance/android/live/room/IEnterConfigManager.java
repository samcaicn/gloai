package com.bytedance.android.live.room;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: IEnterConfigManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/room/IEnterConfigManager;", "", "getEnterConfig", "Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "initEnterConfig", "", "enterConfig", "Lcom/bytedance/android/live/room/EnterConfig;", "roomFragmentHashCode", "", "release", "IEnterConfig", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.room.IEnterConfigManager, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IEnterConfigManager {

    /* compiled from: IEnterConfigManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\b\u0010\u0010\u001a\u00020\fH&J\b\u0010\u0011\u001a\u00020\u000eH&J\b\u0010\u0012\u001a\u00020\u000eH&J\b\u0010\u0013\u001a\u00020\u000eH&J\b\u0010\u0014\u001a\u00020\u000eH&J\b\u0010\u0015\u001a\u00020\u000eH&J\b\u0010\u0016\u001a\u00020\u000eH&J\b\u0010\u0017\u001a\u00020\u0007H&J\b\u0010\u0018\u001a\u00020\u0003H&¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "", "consumeAuthRewardGold", "", "getAuthRewardGold", "", "getAutoAuthSource", "", "getCSJLibraParams", "getEnterRoomAutoAuthPromotionId", "getGiftId", "getPangleInteractionType", "", "isAutoAuthScene", "", "isAutoAuthSuccessCoupon", "isEnterRoomAuthCheckBoxShow", "isEnterRoomAuthCouponOrGoldCoinShow", "isEnterRoomAutoAuth", "isFromCoinTask", "isFromPangleDoubleEnter", "isRequestLogin", "jumpFromDrawer", "needShowJumpDyDialogAndGetUrl", "resetLoginFlag", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.room.IEnterConfigManager$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        /* renamed from: e */
        boolean getB();

        /* renamed from: f */
        boolean getC();

        /* renamed from: g */
        boolean getF();

        /* renamed from: h */
        int getI();

        String i();

        String j();

        void k();

        /* renamed from: l */
        boolean getS();

        /* renamed from: m */
        String getE();

        /* renamed from: n */
        boolean getJ();

        boolean o();

        String p();

        /* renamed from: q */
        boolean getM();

        /* renamed from: r */
        String getN();

        boolean s();

        /* renamed from: t */
        int getQ();

        long u();

        void v();
    }

    a a();

    void a(int i);

    void a(EnterConfig enterConfig, int i);
}
