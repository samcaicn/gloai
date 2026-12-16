package com.bytedance.android.livesdk.gift.platform.core.strategy;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGiftQueueConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DouyinGiftUIStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J+\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/strategy/DouyinGiftUIStrategy;", "Lcom/bytedance/android/livesdk/gift/platform/core/strategy/IGiftUIStrategy;", "()V", "getAnimationColors", "", "groupPrice", "", "getAnimationDuration", "", "getGiftViewBg", "getItemSafely", "T", "arr", "", "price", "([Ljava/lang/Object;I)Ljava/lang/Object;", "getLandscapeGiftDanmakuBg", "getLevel", "getPriceIndex", "getRtlGiftViewBg", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinGiftUIStrategy implements c {
    public static final a a = new a(null);
    private static final Integer[] b = {200, 700, 6000, 10000};
    private static final Long[] c = {1000L, 1500L, 1500L, 1500L, 2000L};
    private static final Integer[] d = {Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_1_v2, "drawable", "ttlive_bg_new_normal_gift_level_1_v2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_2_v2, "drawable", "ttlive_bg_new_normal_gift_level_2_v2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_3_v2, "drawable", "ttlive_bg_new_normal_gift_level_3_v2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_4_v2, "drawable", "ttlive_bg_new_normal_gift_level_4_v2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_5_v2, "drawable", "ttlive_bg_new_normal_gift_level_5_v2"))};
    private static final Integer[] e = {Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_1_v2_rotation_0, "drawable", "ttlive_bg_new_normal_gift_level_1_v2_rotation_0")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_2_v2_rotation_0, "drawable", "ttlive_bg_new_normal_gift_level_2_v2_rotation_0")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_3_v2_rotation_0, "drawable", "ttlive_bg_new_normal_gift_level_3_v2_rotation_0")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_4_v2_rotation_0, "drawable", "ttlive_bg_new_normal_gift_level_4_v2_rotation_0")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_5_v2_rotation_0, "drawable", "ttlive_bg_new_normal_gift_level_5_v2_rotation_0"))};

    /* compiled from: DouyinGiftUIStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/strategy/DouyinGiftUIStrategy$Companion;", "", "()V", "BG_RES_ID", "", "", "[Ljava/lang/Integer;", "BG_RES_Id_ROTATION_0", "DURATION_1000", "", "DURATION_1500", "DURATION_2000", "GROUP_PRICE_LEVEL", "TRAY_DURATION", "[Ljava/lang/Long;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.e.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int a(int i) {
        int g = g(i);
        Integer[] numArr = d;
        if (g <= numArr.length) {
            return numArr[g].intValue();
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_1_v2, "drawable", "ttlive_bg_new_normal_gift_level_1_v2");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int b(int i) {
        if (i > 10000) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_5_rtl, "drawable", "ttlive_bg_new_normal_gift_level_5_rtl");
        }
        if (i > 6000) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_4_rtl, "drawable", "ttlive_bg_new_normal_gift_level_4_rtl");
        }
        if (i > 700) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_3_rtl, "drawable", "ttlive_bg_new_normal_gift_level_3_rtl");
        }
        if (i > 200) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_2_rtl, "drawable", "ttlive_bg_new_normal_gift_level_2_rtl");
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_1_rtl, "drawable", "ttlive_bg_new_normal_gift_level_1_rtl");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int c(int i) {
        int g = g(i);
        Integer[] numArr = e;
        if (g <= numArr.length) {
            return numArr[g].intValue();
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_normal_gift_level_1_v2_rotation_0, "drawable", "ttlive_bg_new_normal_gift_level_1_v2_rotation_0");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int[] d(int i) {
        int[] iArr = new int[2];
        if (i > 10000) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_5_start, "color", "ttlive_bg_new_normal_gift_level_5_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_5_end, "color", "ttlive_bg_new_normal_gift_level_5_end");
        } else if (i > 6000) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_4_start, "color", "ttlive_bg_new_normal_gift_level_4_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_4_end, "color", "ttlive_bg_new_normal_gift_level_4_end");
        } else if (i > 700) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_3_start, "color", "ttlive_bg_new_normal_gift_level_3_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_3_end, "color", "ttlive_bg_new_normal_gift_level_3_end");
        } else if (i > 200) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_2_start, "color", "ttlive_bg_new_normal_gift_level_2_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_2_end, "color", "ttlive_bg_new_normal_gift_level_2_end");
        } else {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_1_start, "color", "ttlive_bg_new_normal_gift_level_1_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_bg_new_normal_gift_level_1_end, "color", "ttlive_bg_new_normal_gift_level_1_end");
        }
        return iArr;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public long e(int i) {
        Long l = (Long) ZeusTransformUtils.preCheckCast(a(c, i), Long.class, "com.byted.broadcast.lite");
        if (l != null) {
            return ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue();
        }
        return 1000L;
    }

    private final <T> T a(T[] tArr, int i) {
        int f = f(i);
        if (f <= tArr.length) {
            return tArr[f];
        }
        return null;
    }

    private final int g(int i) {
        Integer[] numArr = b;
        if ((!(numArr.length == 0)) && i < numArr[0].intValue()) {
            return 0;
        }
        int length = numArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i < b[i2].intValue()) {
                return i2;
            }
        }
        return b.length;
    }

    public final int f(int i) {
        int g = g(i);
        SettingKey<LiveGiftQueueConfig> settingKey = LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG");
        if (g > ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getB().length) {
            return 0;
        }
        SettingKey<LiveGiftQueueConfig> settingKey2 = LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG;
        l.b(settingKey2, "LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG");
        return ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getB()[g].intValue();
    }
}
