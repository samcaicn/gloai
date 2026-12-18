package com.bytedance.android.livesdk.feed.k_;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedDataKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements Parcelable {
    private String a;
    private String b;
    private long f;
    private int g;
    private static final Integer c = 1;
    private static final Integer d = 0;
    private static final Integer e = 31;
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.bytedance.android.livesdk.feed.k_.c.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private c(String str, String str2, long j, int i) {
        this.a = "";
        this.b = "";
        this.f = Long.MIN_VALUE;
        this.g = c.intValue();
        this.b = str;
        this.a = str2;
        this.f = j;
        this.g = i;
    }

    public static c a(String str, String str2, long j) {
        return a(str, str2, j, c.intValue());
    }

    public static c a(String str, String str2, long j, int i) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("label must not be null or empty");
        }
        return new c(str, str2, j, i);
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.f;
    }

    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, c.class)) {
            return false;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite");
        return TextUtils.equals(this.b, cVar.b) && TextUtils.equals(this.a, cVar.a) && this.f == cVar.f;
    }

    public int hashCode() {
        Integer num = e;
        int intValue = num.intValue();
        String str = this.b;
        int intValue2 = num.intValue() * (intValue + (str != null ? str.hashCode() : 0));
        String str2 = this.a;
        return (num.intValue() * (intValue2 + (str2 != null ? str2.hashCode() : 0))) + Long.valueOf(this.f).hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("label: ");
        String str = this.b;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append("; url: ");
        String str2 = this.a;
        sb.append(str2 != null ? str2 : "null");
        sb.append("; id: ");
        sb.append(this.f);
        sb.append("; repeatCheck: ");
        sb.append(this.g);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.a);
        parcel.writeLong(this.f);
        parcel.writeInt(this.g);
    }
}
