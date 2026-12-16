package com.bytedance.android.livesdkapi.depend.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChargeDeal implements Parcelable {
    public static final Parcelable.Creator<ChargeDeal> CREATOR = new Parcelable.Creator<ChargeDeal>() { // from class: com.bytedance.android.livesdkapi.depend.model.ChargeDeal.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChargeDeal createFromParcel(Parcel parcel) {
            return new ChargeDeal(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChargeDeal[] newArray(int i) {
            return new ChargeDeal[i];
        }
    };
    private boolean mChosen;

    @SerializedName("currency_price")
    private List<CurrencyPrice> mCurrencyPrice;

    @SerializedName("describe")
    private String mDescribe;

    @SerializedName("diamond_count")
    private int mDiamondCount;

    @SerializedName("discount_price")
    private int mDiscountPrice;

    @SerializedName("exchange_price")
    private int mExchangePrice;

    @SerializedName("hide_giving_count")
    private boolean mHideGivingCount;

    @SerializedName("id")
    private long mId;

    @SerializedName("price")
    private int mPrice;

    @SerializedName("giving_count")
    private int mRewardDiamondCount;

    @SerializedName("iap_id")
    private String mSku;
    private transient HsSkuDetail mSkuDetail;
    private int totalDiamond;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChargeDeal(Parcel parcel) {
        this.mDescribe = "";
        this.mId = parcel.readLong();
        this.mExchangePrice = parcel.readInt();
        this.mPrice = parcel.readInt();
        this.mDiscountPrice = parcel.readInt();
        this.mDescribe = parcel.readString();
        this.mDiamondCount = parcel.readInt();
        this.mRewardDiamondCount = parcel.readInt();
        this.mSku = parcel.readString();
        this.mCurrencyPrice = parcel.createTypedArrayList(CurrencyPrice.CREATOR);
        this.totalDiamond = parcel.readInt();
        this.mChosen = parcel.readByte() != 0;
        this.mHideGivingCount = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mId);
        parcel.writeInt(this.mExchangePrice);
        parcel.writeInt(this.mPrice);
        parcel.writeInt(this.mDiscountPrice);
        parcel.writeString(this.mDescribe);
        parcel.writeInt(this.mDiamondCount);
        parcel.writeInt(this.mRewardDiamondCount);
        parcel.writeString(this.mSku);
        parcel.writeTypedList(this.mCurrencyPrice);
        parcel.writeInt(this.totalDiamond);
        parcel.writeByte(this.mChosen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mHideGivingCount ? (byte) 1 : (byte) 0);
    }

    public boolean isChosen() {
        return this.mChosen;
    }

    public void setChosen(boolean z) {
        this.mChosen = z;
    }

    public boolean isHideGivingCount() {
        return this.mHideGivingCount;
    }

    public void setTotalDiamond(int i) {
        this.totalDiamond = i;
    }

    public int getTotalDiamond() {
        int i = this.totalDiamond;
        return i != 0 ? i : this.mDiamondCount + this.mRewardDiamondCount;
    }

    public ChargeDeal() {
        this.mDescribe = "";
    }

    public long getId() {
        return this.mId;
    }

    public void setId(long j) {
        this.mId = j;
    }

    public int getExchangePrice() {
        return this.mExchangePrice;
    }

    public void setExchangePrice(int i) {
        this.mExchangePrice = i;
    }

    public int getPrice() {
        return this.mPrice;
    }

    public void setPrice(int i) {
        this.mPrice = i;
    }

    public int getDiscountPrice() {
        return this.mDiscountPrice;
    }

    public void setDiscountPrice(int i) {
        this.mDiscountPrice = i;
    }

    public String getDescribe() {
        return this.mDescribe;
    }

    public void setDescribe(String str) {
        this.mDescribe = str;
    }

    public int getDiamondCount() {
        return this.mDiamondCount;
    }

    public void setDiamondCount(int i) {
        this.mDiamondCount = i;
    }

    public int getRewardDiamondCount() {
        return this.mRewardDiamondCount;
    }

    public void setRewardDiamondCount(int i) {
        this.mRewardDiamondCount = i;
    }

    public String getSku() {
        return this.mSku;
    }

    public void setSku(String str) {
        this.mSku = str;
    }

    public void setSkuDetail(HsSkuDetail hsSkuDetail) {
        this.mSkuDetail = hsSkuDetail;
    }

    public List<CurrencyPrice> getCurrencyPrice() {
        return this.mCurrencyPrice;
    }

    public HsSkuDetail getSkuDetail() {
        return this.mSkuDetail;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class HsSkuDetail implements Parcelable {
        public static final Parcelable.Creator<HsSkuDetail> CREATOR = new Parcelable.Creator<HsSkuDetail>() { // from class: com.bytedance.android.livesdkapi.depend.model.ChargeDeal.HsSkuDetail.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HsSkuDetail createFromParcel(Parcel parcel) {
                return new HsSkuDetail(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HsSkuDetail[] newArray(int i) {
                return new HsSkuDetail[i];
            }
        };
        private final String description;
        private final String price;
        private final String priceCurrencyCode;
        private final String sku;
        private final String title;
        private final String type;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public HsSkuDetail(String str, String str2, String str3, String str4, String str5, String str6) {
            this.sku = str;
            this.type = str2;
            this.price = str3;
            this.title = str4;
            this.description = str5;
            this.priceCurrencyCode = str6;
        }

        public HsSkuDetail(Parcel parcel) {
            this.sku = parcel.readString();
            this.type = parcel.readString();
            this.price = parcel.readString();
            this.title = parcel.readString();
            this.description = parcel.readString();
            this.priceCurrencyCode = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.sku);
            parcel.writeString(this.type);
            parcel.writeString(this.price);
            parcel.writeString(this.title);
            parcel.writeString(this.description);
            parcel.writeString(this.priceCurrencyCode);
        }

        public String getSku() {
            return this.sku;
        }

        public String getType() {
            return this.type;
        }

        public String getPrice() {
            return this.price;
        }

        public String getTitle() {
            return this.title;
        }

        public String getDescription() {
            return this.description;
        }

        public String getPriceCurrencyCode() {
            return this.priceCurrencyCode;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class CurrencyPrice implements Parcelable {
        public static final Parcelable.Creator<CurrencyPrice> CREATOR = new Parcelable.Creator<CurrencyPrice>() { // from class: com.bytedance.android.livesdkapi.depend.model.ChargeDeal.CurrencyPrice.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CurrencyPrice createFromParcel(Parcel parcel) {
                return new CurrencyPrice(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CurrencyPrice[] newArray(int i) {
                return new CurrencyPrice[i];
            }
        };

        @SerializedName("currency")
        private String currency;

        @SerializedName("price")
        private String price;

        @SerializedName("price_show_form")
        private String priceShowForm;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public CurrencyPrice(Parcel parcel) {
            this.currency = parcel.readString();
            this.price = parcel.readString();
            this.priceShowForm = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.currency);
            parcel.writeString(this.price);
            parcel.writeString(this.priceShowForm);
        }

        public String getCurrency() {
            return this.currency;
        }

        public String getPrice() {
            return this.price;
        }

        public String getPriceShowForm() {
            return this.priceShowForm;
        }
    }

    public String toString() {
        return "ChargeDeal{mId=" + this.mId + ", mExchangePrice=" + this.mExchangePrice + ", mPrice=" + this.mPrice + ", mDescribe='" + this.mDescribe + "', mDiamondCount=" + this.mDiamondCount + ", mRewardDiamondCount=" + this.mRewardDiamondCount + ", totalDiamond=" + this.totalDiamond + '}';
    }
}
