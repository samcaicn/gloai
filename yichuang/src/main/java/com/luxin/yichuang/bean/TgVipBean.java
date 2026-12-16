package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgVipBean {
    private String jinpai_quanyi;
    private String svip_quanyi;
    private String tegong_quanyi;
    private VipItemDTO vipItem;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class VipItemDTO {
        private String describe;
        private String goods;
        private String icon;
        private Integer id;
        private String itemId;
        private String laber5;
        private String name;
        private double price;
        private String priceRemark;
        private Integer reduction;
        private String remark;

        public String getDescribe() {
            return this.describe;
        }

        public String getGoods() {
            return this.goods;
        }

        public String getIcon() {
            return this.icon;
        }

        public Integer getId() {
            return this.id;
        }

        public String getItemId() {
            return this.itemId;
        }

        public String getLaber5() {
            return this.laber5;
        }

        public String getName() {
            return this.name;
        }

        public double getPrice() {
            return this.price;
        }

        public String getPriceRemark() {
            return this.priceRemark;
        }

        public Integer getReduction() {
            return this.reduction;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setDescribe(String str) {
            this.describe = str;
        }

        public void setGoods(String str) {
            this.goods = str;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setId(Integer num) {
            this.id = num;
        }

        public void setItemId(String str) {
            this.itemId = str;
        }

        public void setLaber5(String str) {
            this.laber5 = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPrice(double d2) {
            this.price = d2;
        }

        public void setPriceRemark(String str) {
            this.priceRemark = str;
        }

        public void setReduction(Integer num) {
            this.reduction = num;
        }

        public void setRemark(String str) {
            this.remark = str;
        }
    }

    public String getJinpai_quanyi() {
        return this.jinpai_quanyi;
    }

    public String getSvipQuanyi() {
        return this.svip_quanyi;
    }

    public String getTegongQuanyi() {
        return this.tegong_quanyi;
    }

    public VipItemDTO getVipItem() {
        return this.vipItem;
    }

    public void setJinpai_quanyi(String str) {
        this.jinpai_quanyi = str;
    }

    public void setSvipQuanyi(String str) {
        this.svip_quanyi = str;
    }

    public void setTegongQuanyi(String str) {
        this.tegong_quanyi = str;
    }

    public void setVipItem(VipItemDTO vipItemDTO) {
        this.vipItem = vipItemDTO;
    }
}
