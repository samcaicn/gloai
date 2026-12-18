package com.bytedance.android.live.base.b_;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RoomStatusEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.bytedance.android.live.base.b_.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public long f2145a;

    /* renamed from: b, reason: collision with root package name */
    public String f2146b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2147c;
    public int d;
    public List<Long> e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a() {
    }

    public a(Parcel parcel) {
        this.f2145a = parcel.readLong();
        this.f2146b = parcel.readString();
        this.f2147c = parcel.readByte() != 0;
        this.d = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        parcel.readList(arrayList, List.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f2145a);
        parcel.writeString(this.f2146b);
        parcel.writeByte(this.f2147c ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.d);
        parcel.writeList(this.e);
    }
}
