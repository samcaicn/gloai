package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChargeDealSet {

    @SerializedName("data")
    private List<ChargeDeal> chargeDeals;

    @SerializedName("extra")
    private ChargeExtra extra;

    public ChargeDealSet() {
    }

    public ChargeDealSet(ChargeDealSet chargeDealSet) {
        this.chargeDeals = chargeDealSet.chargeDeals == null ? new ArrayList() : new ArrayList(chargeDealSet.chargeDeals);
        ChargeExtra chargeExtra = new ChargeExtra();
        ChargeExtra chargeExtra2 = chargeDealSet.extra;
        chargeExtra.hotsoonHint = chargeExtra2 != null ? chargeExtra2.hotsoonHint : "";
        ChargeExtra chargeExtra3 = chargeDealSet.extra;
        chargeExtra.defaultChosenId = chargeExtra3 != null ? chargeExtra3.getDefaultChosenId() : 0L;
        ChargeExtra chargeExtra4 = chargeDealSet.extra;
        chargeExtra.firstPacketId = chargeExtra4 != null ? chargeExtra4.firstPacketId : 0L;
    }

    public boolean hasTopBanner() {
        return (getExtra() == null || getExtra().getTopBannerMode() == null || getExtra().getTopBannerMode().getBgImg() == null || getExtra().getTopBannerMode().getBgImg().getUrls() == null || getExtra().getTopBannerMode().getBgImg().getUrls().size() <= 0) ? false : true;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ChargeExtra {

        @SerializedName("allow_diamond_exchange")
        private boolean allowDiamondExchange;

        @SerializedName("customized_diamonds")
        private List<CustomChargeDeal> customChargeDeals;

        @SerializedName("default_packet_id")
        private long defaultChosenId;

        @SerializedName("first_charge_packet_id")
        private long firstPacketId;

        @SerializedName("hotsoonHint")
        private String hotsoonHint;

        @SerializedName("recently_purchased_packet_id")
        private int recentlyPurchasedPacketId;

        @SerializedName("top_banner")
        TopBannerModel topBannerModel;

        public boolean getAllowDiamondExchange() {
            return this.allowDiamondExchange;
        }

        public int getRecentlyPurchasedPacketId() {
            return this.recentlyPurchasedPacketId;
        }

        public TopBannerModel getTopBannerMode() {
            return this.topBannerModel;
        }

        public long getDefaultChosenId() {
            return this.defaultChosenId;
        }

        public long getFirstPacketId() {
            return this.firstPacketId;
        }

        public String getHotsoonHint() {
            return this.hotsoonHint;
        }

        public List<CustomChargeDeal> getCustomChargeDeals() {
            return this.customChargeDeals;
        }

        public void setCustomChargeDeals(List<CustomChargeDeal> list) {
            this.customChargeDeals = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public ChargeExtra getExtra() {
        return this.extra;
    }

    public List<ChargeDeal> getChargeDeals() {
        return this.chargeDeals;
    }

    public void setChargeDeals(List<ChargeDeal> list) {
        this.chargeDeals = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class TopBannerModel {

        @SerializedName("action_scheme")
        String actionScheme;

        @SerializedName("bg_img")
        FirstChargeCheck.FlexImageStruct bgImg;

        @SerializedName(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE)
        int source;

        public ImageModel getBgImg() {
            FirstChargeCheck.FlexImageStruct flexImageStruct = this.bgImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.bgImg.urlList);
            }
            return null;
        }

        public String getActionScheme() {
            return this.actionScheme;
        }

        public int getSource() {
            return this.source;
        }
    }
}
