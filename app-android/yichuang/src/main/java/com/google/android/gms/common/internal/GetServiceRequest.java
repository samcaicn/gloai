package com.google.android.gms.common.internal;

import WV.AbstractBinderC1450m0;
import WV.AbstractC0367Oe;
import WV.AbstractC0467Sa;
import WV.AbstractC2176xM;
import WV.C0798bt;
import WV.InterfaceC0862ct;
import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public static final Scope[] o = new Scope[0];
    public static final Feature[] p = new Feature[0];
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle g;
    public Account h;
    public Feature[] i;
    public Feature[] j;
    public final boolean k;
    public final int l;
    public boolean m;
    public final String n;

    public GetServiceRequest(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        Feature[] featureArr3;
        IInterface abstractC0467Sa;
        if (scopeArr == null) {
            scopeArr2 = o;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        Feature[] featureArr4 = p;
        if (featureArr == null) {
            featureArr3 = featureArr4;
        } else {
            featureArr3 = featureArr;
        }
        featureArr4 = featureArr2 != null ? featureArr2 : featureArr4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i5 = AbstractBinderC1450m0.a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof InterfaceC0862ct) {
                    abstractC0467Sa = (InterfaceC0862ct) queryLocalInterface;
                } else {
                    abstractC0467Sa = new AbstractC0467Sa(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                }
                if (abstractC0467Sa != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            C0798bt c0798bt = (C0798bt) abstractC0467Sa;
                            Parcel t = c0798bt.t(c0798bt.n(), 2);
                            Account account3 = (Account) AbstractC0367Oe.a(t, Account.CREATOR);
                            t.recycle();
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.h = account2;
        } else {
            this.e = iBinder;
            this.h = account;
        }
        this.f = scopeArr2;
        this.g = bundle2;
        this.i = featureArr3;
        this.j = featureArr4;
        this.k = z;
        this.l = i4;
        this.m = z2;
        this.n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.c);
        AbstractC2176xM.k(parcel, 4, this.d);
        AbstractC2176xM.g(parcel, 5, this.e);
        AbstractC2176xM.m(parcel, 6, this.f, i);
        AbstractC2176xM.c(parcel, 7, this.g);
        AbstractC2176xM.j(parcel, 8, this.h, i);
        AbstractC2176xM.m(parcel, 10, this.i, i);
        AbstractC2176xM.m(parcel, 11, this.j, i);
        AbstractC2176xM.f(parcel, 12, 4);
        parcel.writeInt(this.k ? 1 : 0);
        AbstractC2176xM.f(parcel, 13, 4);
        parcel.writeInt(this.l);
        boolean z = this.m;
        AbstractC2176xM.f(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        AbstractC2176xM.k(parcel, 15, this.n);
        AbstractC2176xM.b(parcel, a);
    }
}
