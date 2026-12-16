package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FirstChargeRewardList {

    @SerializedName("reward")
    public List<FirstChargeReward> firstChargeRewards;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    public Text title;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class FirstChargeReward {

        @SerializedName("icon")
        public ImageModel icon;

        @SerializedName("msg")
        public Text msg;

        public FirstChargeReward() {
        }
    }
}
