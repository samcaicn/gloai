package com.bytedance.android.livesdk.gift.platform.core.strategy;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HotsoonCompatGiftUIStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements c {
    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public long e(int i) {
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int a(int i) {
        if (i > 1000) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_5, "drawable", "ttlive_bg_normal_gift_level_5");
        }
        if (i > 500) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_4, "drawable", "ttlive_bg_normal_gift_level_4");
        }
        if (i > 200) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_3, "drawable", "ttlive_bg_normal_gift_level_3");
        }
        if (i > 60) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_2, "drawable", "ttlive_bg_normal_gift_level_2");
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_1, "drawable", "ttlive_bg_normal_gift_level_1");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int b(int i) {
        if (i > 1000) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_5_rtl, "drawable", "ttlive_bg_normal_gift_level_5_rtl");
        }
        if (i > 500) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_4_rtl, "drawable", "ttlive_bg_normal_gift_level_4_rtl");
        }
        if (i > 200) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_3_rtl, "drawable", "ttlive_bg_normal_gift_level_3_rtl");
        }
        if (i > 60) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_2_rtl, "drawable", "ttlive_bg_normal_gift_level_2_rtl");
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_1_rtl, "drawable", "ttlive_bg_normal_gift_level_1_rtl");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int c(int i) {
        if (i > 1000) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_5_rotation_0, "drawable", "ttlive_bg_normal_gift_level_5_rotation_0");
        }
        if (i > 500) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_4_rotation_0, "drawable", "ttlive_bg_normal_gift_level_4_rotation_0");
        }
        if (i > 200) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_3_rotation_0, "drawable", "ttlive_bg_normal_gift_level_3_rotation_0");
        }
        if (i > 60) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_2_rotation_0, "drawable", "ttlive_bg_normal_gift_level_2_rotation_0");
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_normal_gift_level_1_rotation_0, "drawable", "ttlive_bg_normal_gift_level_1_rotation_0");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.strategy.c
    public int[] d(int i) {
        int[] iArr = new int[2];
        if (i > 1000) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_five_start, "color", "ttlive_gift_anim_lv_five_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_five_end, "color", "ttlive_gift_anim_lv_five_end");
        } else if (i > 500) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_four_start, "color", "ttlive_gift_anim_lv_four_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_four_end, "color", "ttlive_gift_anim_lv_four_end");
        } else if (i > 200) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_three_start, "color", "ttlive_gift_anim_lv_three_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_three_end, "color", "ttlive_gift_anim_lv_three_end");
        } else if (i > 60) {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_two_start, "color", "ttlive_gift_anim_lv_two_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_two_end, "color", "ttlive_gift_anim_lv_two_end");
        } else {
            iArr[0] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_one_start, "color", "ttlive_gift_anim_lv_one_start");
            iArr[1] = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_lv_one_end, "color", "ttlive_gift_anim_lv_one_end");
        }
        return iArr;
    }
}
