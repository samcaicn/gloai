package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.shopping.UpdatedCampaignInfo;
import com.bytedance.android.live.base.model.shopping.UpdatedCouponInfo;
import com.bytedance.android.live.base.model.shopping.UpdatedProductInfo;
import com.bytedance.android.live.base.model.shopping.UpdatedSkuInfo;
import com.bytedance.android.livesdkapi.commerce.ILiveShoppingMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LiveShoppingMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cj extends i implements ILiveShoppingMessage {

    @SerializedName("promotion_id")
    long a;

    @SerializedName("msg_type")
    int b = 0;

    @SerializedName("target_uid")
    List<Long> c;

    @SerializedName("sec_target_uid")
    List<String> d;

    @SerializedName("bubble_type")
    int e;

    @SerializedName("screenshot_timestamp")
    long f;

    @SerializedName("ecom_notice")
    String g;

    @SerializedName("update_type")
    int h;

    @SerializedName("sold_out")
    boolean i;

    @SerializedName("update_timestamp")
    long j;

    @SerializedName("updated_coupon_info")
    UpdatedCouponInfo k;

    @SerializedName("updated_campaign_info")
    UpdatedCampaignInfo l;

    @SerializedName("updated_product_info")
    UpdatedProductInfo m;

    @SerializedName("updated_product_ids")
    List<Long> n;

    @SerializedName("promotions_num")
    int o;

    @SerializedName("update_sku_info")
    UpdatedSkuInfo p;

    public cj() {
        this.type = MessageType.LIVE_SHOPPING;
    }

    public int getMsgType() {
        return this.b;
    }

    public long getPromotionId() {
        return this.a;
    }

    public List<Long> getTargetUid() {
        return this.c;
    }

    public List<String> getSecTargetUid() {
        return this.d;
    }

    public int getBubbleType() {
        return this.e;
    }

    public boolean isNormalPromotion() {
        return this.e == 0;
    }

    public boolean isFullFlashPromotion() {
        return this.e == 1;
    }

    public long getScreenshotTimestamp() {
        return this.f;
    }

    public String getEcomNotice() {
        return this.g;
    }

    public String toString() {
        return "msgType:" + getMsgType();
    }

    public int getUpdateType() {
        return this.h;
    }

    public boolean isSoldOut() {
        return this.i;
    }

    public long getTimeStamp() {
        return this.j;
    }

    public UpdatedCouponInfo getCouponInfo() {
        return this.k;
    }

    public UpdatedCampaignInfo getCampaignInfo() {
        return this.l;
    }

    public List<Long> getProductIds() {
        return this.n;
    }

    public UpdatedProductInfo getProductInfo() {
        return this.m;
    }

    public int getPromotionNum() {
        return this.o;
    }

    public UpdatedSkuInfo getSkuInfo() {
        return this.p;
    }
}
