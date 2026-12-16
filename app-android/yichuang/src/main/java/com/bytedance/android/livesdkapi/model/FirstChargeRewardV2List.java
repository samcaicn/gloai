package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FirstChargeRewardV2List {

    @SerializedName("first_charge_deal")
    private ChargeDeal chargeDeal;

    @SerializedName("reward")
    private List<FirstChargeRewardV2> firstChargeRewards;

    public List<FirstChargeRewardV2> getFirstChargeRewards() {
        return this.firstChargeRewards;
    }

    public ChargeDeal getChargeDeal() {
        return this.chargeDeal;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FirstChargeRewardV2 {

        @SerializedName("icon")
        private ImageModel icon;

        @SerializedName("msg")
        private Text msg;

        @SerializedName("reward_name")
        private Text rewardName;

        @SerializedName("reward_num")
        private Text rewardNum;

        public Text getMsg() {
            return this.msg;
        }

        public Text getRewardName() {
            return this.rewardName;
        }

        public Text getRewardNum() {
            return this.rewardNum;
        }

        public ImageModel getIcon() {
            return this.icon;
        }
    }
}
