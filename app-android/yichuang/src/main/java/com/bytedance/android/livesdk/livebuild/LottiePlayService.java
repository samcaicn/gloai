package com.bytedance.android.livesdk.livebuild;

import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.room.j;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LottiePlayService implements j {
    private com.bytedance.android.livesdk.commerce.b_.a lottieHelper;

    public void startLotteryFullAnimation(com.bytedance.android.livesdk.t.b bVar, LottieAnimationView lottieAnimationView, boolean z) {
        if (this.lottieHelper == null) {
            this.lottieHelper = new com.bytedance.android.livesdk.commerce.b_.a();
        }
        this.lottieHelper.a(bVar, lottieAnimationView, z);
    }

    @Override // com.bytedance.android.live.room.j
    public void startLotteryAnimation(JSONObject jSONObject, LottieAnimationView lottieAnimationView) {
        if (this.lottieHelper == null) {
            this.lottieHelper = new com.bytedance.android.livesdk.commerce.b_.a();
        }
        this.lottieHelper.a(jSONObject, lottieAnimationView);
    }
}
