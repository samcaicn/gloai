package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PosterPromotionBean implements Parcelable {
    public static final Parcelable.Creator<PosterPromotionBean> CREATOR = new Parcelable.Creator<PosterPromotionBean>() { // from class: com.luxin.yichuang.bean.PosterPromotionBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PosterPromotionBean createFromParcel(Parcel parcel) {
            return new PosterPromotionBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PosterPromotionBean[] newArray(int i) {
            return new PosterPromotionBean[i];
        }
    };
    private String discountCode;
    private String name;
    private String posterUrl;
    private String qrCode;

    public PosterPromotionBean(Parcel parcel) {
        this.posterUrl = parcel.readString();
        this.discountCode = parcel.readString();
        this.qrCode = parcel.readString();
        this.name = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDiscountCode() {
        return this.discountCode;
    }

    public String getName() {
        return this.name;
    }

    public String getPosterUrl() {
        return this.posterUrl;
    }

    public String getQrCode() {
        return this.qrCode;
    }

    public void setDiscountCode(String str) {
        this.discountCode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPosterUrl(String str) {
        this.posterUrl = str;
    }

    public void setQrCode(String str) {
        this.qrCode = str;
    }

    public String toString() {
        return "PosterPromotionBean{posterUrl='" + this.posterUrl + "', discountCode='" + this.discountCode + "', qrCode='" + this.qrCode + "', name='" + this.name + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.posterUrl);
        parcel.writeString(this.discountCode);
        parcel.writeString(this.qrCode);
        parcel.writeString(this.name);
    }
}
