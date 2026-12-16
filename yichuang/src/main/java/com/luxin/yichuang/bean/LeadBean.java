package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LeadBean implements Parcelable {
    public static final Parcelable.Creator<LeadBean> CREATOR = new Parcelable.Creator<LeadBean>() { // from class: com.luxin.yichuang.bean.LeadBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LeadBean createFromParcel(Parcel parcel) {
            return new LeadBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LeadBean[] newArray(int i) {
            return new LeadBean[i];
        }
    };
    private int isShow;
    private String url;

    public LeadBean() {
        this.isShow = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getIsShow() {
        return this.isShow;
    }

    public String getUrl() {
        return this.url;
    }

    public void setIsShow(int i) {
        this.isShow = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "LeadBean{url='" + this.url + "', isShow=" + this.isShow + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
        parcel.writeInt(this.isShow);
    }

    public LeadBean(Parcel parcel) {
        this.isShow = 1;
        this.url = parcel.readString();
        this.isShow = parcel.readInt();
    }
}
