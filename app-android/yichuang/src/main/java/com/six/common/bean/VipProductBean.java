package com.six.common.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipProductBean implements Serializable {
    private int id;
    private List<ItemsBean> items;
    private String name;
    private String remark;
    private String serial;
    private int type;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ItemsBean {
        private String describe;
        private String icon;
        private int id;
        private int isSelect;
        private Object itemId;
        private String laber5;
        private String name;
        private int oneLevel;
        private double price;
        private String priceRemark;
        private int reduction;
        private String remark;
        private Object serial;
        private double times;
        private int twoLevel;
        private int type;

        public String getDescribe() {
            return this.describe;
        }

        public String getIcon() {
            return this.icon;
        }

        public int getId() {
            return this.id;
        }

        public int getIsSelect() {
            return this.isSelect;
        }

        public Object getItemId() {
            return this.itemId;
        }

        public String getLaber5() {
            return this.laber5;
        }

        public String getName() {
            return this.name;
        }

        public int getOneLevel() {
            return this.oneLevel;
        }

        public double getPrice() {
            return this.price;
        }

        public String getPriceRemark() {
            return this.priceRemark;
        }

        public int getReduction() {
            return this.reduction;
        }

        public String getRemark() {
            return this.remark;
        }

        public Object getSerial() {
            return this.serial;
        }

        public double getTimes() {
            return this.times;
        }

        public int getTwoLevel() {
            return this.twoLevel;
        }

        public int getType() {
            return this.type;
        }

        public void setDescribe(String str) {
            this.describe = str;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setIsSelect(int i) {
            this.isSelect = i;
        }

        public void setItemId(Object obj) {
            this.itemId = obj;
        }

        public void setLaber5(String str) {
            this.laber5 = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setOneLevel(int i) {
            this.oneLevel = i;
        }

        public void setPrice(double d) {
            this.price = d;
        }

        public void setPriceRemark(String str) {
            this.priceRemark = str;
        }

        public void setReduction(int i) {
            this.reduction = i;
        }

        public void setRemark(String str) {
            this.remark = str;
        }

        public void setSerial(Object obj) {
            this.serial = obj;
        }

        public void setTimes(double d) {
            this.times = d;
        }

        public void setTwoLevel(int i) {
            this.twoLevel = i;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String toString() {
            return "ItemsBean{describe='" + this.describe + "', icon=" + this.icon + ", id=" + this.id + ", isSelect=" + this.isSelect + ", itemId=" + this.itemId + ", name='" + this.name + "', price=" + this.price + ", priceRemark='" + this.priceRemark + "', remark='" + this.remark + "', serial=" + this.serial + ", times=" + this.times + ", type=" + this.type + ", oneLevel=" + this.oneLevel + ", twoLevel=" + this.twoLevel + '}';
        }
    }

    public int getId() {
        return this.id;
    }

    public List<ItemsBean> getItems() {
        return this.items;
    }

    public String getName() {
        return this.name;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getSerial() {
        return this.serial;
    }

    public int getType() {
        return this.type;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setItems(List<ItemsBean> list) {
        this.items = list;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setSerial(String str) {
        this.serial = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
