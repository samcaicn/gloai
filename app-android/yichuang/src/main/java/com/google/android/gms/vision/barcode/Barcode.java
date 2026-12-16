package com.google.android.gms.vision.barcode;

import WV.AbstractC2176xM;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class Barcode extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public Email f;
    public Phone g;
    public Sms h;
    public WiFi i;
    public UrlBookmark j;
    public GeoPoint k;
    public CalendarEvent l;
    public ContactInfo m;
    public DriverLicense n;
    public byte[] o;
    public boolean p;
    public double q;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class Address extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public int a;
        public String[] b;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.f(parcel, 2, 4);
            parcel.writeInt(this.a);
            AbstractC2176xM.l(parcel, 3, this.b);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class CalendarDateTime extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public String h;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.f(parcel, 2, 4);
            parcel.writeInt(this.a);
            AbstractC2176xM.f(parcel, 3, 4);
            parcel.writeInt(this.b);
            AbstractC2176xM.f(parcel, 4, 4);
            parcel.writeInt(this.c);
            AbstractC2176xM.f(parcel, 5, 4);
            parcel.writeInt(this.d);
            AbstractC2176xM.f(parcel, 6, 4);
            parcel.writeInt(this.e);
            AbstractC2176xM.f(parcel, 7, 4);
            parcel.writeInt(this.f);
            AbstractC2176xM.f(parcel, 8, 4);
            parcel.writeInt(this.g ? 1 : 0);
            AbstractC2176xM.k(parcel, 9, this.h);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class CalendarEvent extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public CalendarDateTime f;
        public CalendarDateTime g;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 2, this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.k(parcel, 4, this.c);
            AbstractC2176xM.k(parcel, 5, this.d);
            AbstractC2176xM.k(parcel, 6, this.e);
            AbstractC2176xM.j(parcel, 7, this.f, i);
            AbstractC2176xM.j(parcel, 8, this.g, i);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class ContactInfo extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public PersonName a;
        public String b;
        public String c;
        public Phone[] d;
        public Email[] e;
        public String[] f;
        public Address[] g;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.j(parcel, 2, this.a, i);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.k(parcel, 4, this.c);
            AbstractC2176xM.m(parcel, 5, this.d, i);
            AbstractC2176xM.m(parcel, 6, this.e, i);
            AbstractC2176xM.l(parcel, 7, this.f);
            AbstractC2176xM.m(parcel, 8, this.g, i);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class DriverLicense extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 2, this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.k(parcel, 4, this.c);
            AbstractC2176xM.k(parcel, 5, this.d);
            AbstractC2176xM.k(parcel, 6, this.e);
            AbstractC2176xM.k(parcel, 7, this.f);
            AbstractC2176xM.k(parcel, 8, this.g);
            AbstractC2176xM.k(parcel, 9, this.h);
            AbstractC2176xM.k(parcel, 10, this.i);
            AbstractC2176xM.k(parcel, 11, this.j);
            AbstractC2176xM.k(parcel, 12, this.k);
            AbstractC2176xM.k(parcel, 13, this.l);
            AbstractC2176xM.k(parcel, 14, this.m);
            AbstractC2176xM.k(parcel, 15, this.n);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class Email extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public int a;
        public String b;
        public String c;
        public String d;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.f(parcel, 2, 4);
            parcel.writeInt(this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.k(parcel, 4, this.c);
            AbstractC2176xM.k(parcel, 5, this.d);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class GeoPoint extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public double a;
        public double b;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.f(parcel, 2, 8);
            parcel.writeDouble(this.a);
            AbstractC2176xM.f(parcel, 3, 8);
            parcel.writeDouble(this.b);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class PersonName extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 2, this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.k(parcel, 4, this.c);
            AbstractC2176xM.k(parcel, 5, this.d);
            AbstractC2176xM.k(parcel, 6, this.e);
            AbstractC2176xM.k(parcel, 7, this.f);
            AbstractC2176xM.k(parcel, 8, this.g);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class Phone extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public int a;
        public String b;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.f(parcel, 2, 4);
            parcel.writeInt(this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class Sms extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public String a;
        public String b;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 2, this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class UrlBookmark extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public String a;
        public String b;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 2, this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class WiFi extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public String a;
        public String b;
        public int c;

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 2, this.a);
            AbstractC2176xM.k(parcel, 3, this.b);
            AbstractC2176xM.f(parcel, 4, 4);
            parcel.writeInt(this.c);
            AbstractC2176xM.b(parcel, a);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.k(parcel, 3, this.b);
        AbstractC2176xM.k(parcel, 4, this.c);
        AbstractC2176xM.f(parcel, 5, 4);
        parcel.writeInt(this.d);
        AbstractC2176xM.m(parcel, 6, this.e, i);
        AbstractC2176xM.j(parcel, 7, this.f, i);
        AbstractC2176xM.j(parcel, 8, this.g, i);
        AbstractC2176xM.j(parcel, 9, this.h, i);
        AbstractC2176xM.j(parcel, 10, this.i, i);
        AbstractC2176xM.j(parcel, 11, this.j, i);
        AbstractC2176xM.j(parcel, 12, this.k, i);
        AbstractC2176xM.j(parcel, 13, this.l, i);
        AbstractC2176xM.j(parcel, 14, this.m, i);
        AbstractC2176xM.j(parcel, 15, this.n, i);
        AbstractC2176xM.d(parcel, 16, this.o);
        AbstractC2176xM.f(parcel, 17, 4);
        parcel.writeInt(this.p ? 1 : 0);
        AbstractC2176xM.f(parcel, 18, 8);
        parcel.writeDouble(this.q);
        AbstractC2176xM.b(parcel, a);
    }
}
