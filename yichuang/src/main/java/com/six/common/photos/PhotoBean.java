package com.six.common.photos;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotoBean implements Parcelable {
    public static final Parcelable.Creator<PhotoBean> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public String f64505a;

    /* renamed from: b, reason: collision with root package name */
    public String f64506b;

    /* renamed from: c, reason: collision with root package name */
    public String f64507c;

    /* renamed from: d, reason: collision with root package name */
    public int f64508d;

    /* renamed from: e, reason: collision with root package name */
    public int f64509e;

    /* renamed from: f, reason: collision with root package name */
    public long f64510f;

    /* renamed from: g, reason: collision with root package name */
    public long f64511g;

    /* renamed from: h, reason: collision with root package name */
    public long f64512h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f64513i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f64514j;

    /* renamed from: k, reason: collision with root package name */
    public String f64515k;

    /* renamed from: l, reason: collision with root package name */
    public String f64516l;

    /* renamed from: m, reason: collision with root package name */
    public String f64517m;

    /* renamed from: n, reason: collision with root package name */
    public String f64518n;

    /* renamed from: o, reason: collision with root package name */
    public int f64519o;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements Parcelable.Creator<PhotoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PhotoBean createFromParcel(Parcel parcel) {
            return new PhotoBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PhotoBean[] newArray(int i2) {
            return new PhotoBean[i2];
        }
    }

    public PhotoBean(Parcel parcel) {
        this.f64505a = parcel.readString();
        this.f64506b = parcel.readString();
        this.f64515k = parcel.readString();
        this.f64507c = parcel.readString();
        this.f64508d = parcel.readInt();
        this.f64509e = parcel.readInt();
        this.f64510f = parcel.readLong();
        this.f64511g = parcel.readLong();
        this.f64512h = parcel.readLong();
        this.f64513i = parcel.readByte() != 0;
        this.f64514j = parcel.readByte() != 0;
    }

    public PhotoBean(String str) {
        this.f64506b = str;
    }

    public PhotoBean(String str, String str2, long j2, int i2, int i3, long j3, long j4, String str3) {
        this.f64505a = str;
        this.f64506b = str2;
        this.f64512h = j2;
        this.f64508d = i2;
        this.f64509e = i3;
        this.f64507c = str3;
        this.f64510f = j3;
        this.f64511g = j4;
        this.f64513i = false;
        this.f64514j = false;
    }

    public int a() {
        return this.f64519o;
    }

    public void b(String str) {
        this.f64515k = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        try {
            return this.f64506b.equalsIgnoreCase(((PhotoBean) obj).f64506b);
        } catch (ClassCastException unused) {
            return super.equals(obj);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f64505a);
        parcel.writeString(this.f64506b);
        parcel.writeString(this.f64515k);
        parcel.writeString(this.f64507c);
        parcel.writeInt(this.f64508d);
        parcel.writeInt(this.f64509e);
        parcel.writeLong(this.f64510f);
        parcel.writeLong(this.f64511g);
        parcel.writeLong(this.f64512h);
        parcel.writeByte(this.f64513i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f64514j ? (byte) 1 : (byte) 0);
    }
}
