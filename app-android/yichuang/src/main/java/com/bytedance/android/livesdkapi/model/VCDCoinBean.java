package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VCDCoinBean {

    @SerializedName("point")
    String point = "音浪";

    @SerializedName("coin")
    String coin = "抖币";

    @SerializedName("short_coin")
    String shortCoin = "抖币";

    @SerializedName("ic_coin")
    String icCoin = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/vcd/ttlive_ic_coin_douyin_1578379767827.png";

    public String getPoint() {
        return this.point;
    }

    public String getCoin() {
        return this.coin;
    }

    public String getShortCoin() {
        return this.shortCoin;
    }

    public String getIcCoin() {
        return this.icCoin;
    }

    public ImageModel getCoinImageModel() {
        ImageModel imageModel = new ImageModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.icCoin);
        imageModel.setUrls(arrayList);
        return imageModel;
    }
}
