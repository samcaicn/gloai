package com.mob.commons;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.mob.tools.MobLog;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class n extends Binder implements IInterface {
    private CountDownLatch a;
    private volatile String b;
    private volatile boolean c = false;
    private final String d;

    public n() {
        String a = s.a("043c7dkdfdl_hYdi,h)dk+eKdkdjdlWcg-dkdgdcfi7fKdjdddi3cfCdldk(d7didcdleeghfdeefledUdgg fj<dc'eh");
        this.d = a;
        attachInterface(this, a);
    }

    public String a() {
        return this.b;
    }

    public void a(int i, long j, boolean z, float f2, double d, String str) {
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public boolean b() {
        return this.c;
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        return this.d;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(this.d);
            a(parcel.readInt(), parcel.readLong(), parcel.readInt() > 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
        } else {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(this.d);
                return true;
            }
            parcel.enforceInterface(this.d);
            a(parcel.readInt(), parcel.readInt() > 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
        }
        parcel2.writeNoException();
        return true;
    }

    public n a(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
        return this;
    }

    public void a(int i, Bundle bundle) {
        try {
            if (bundle.containsKey(s.a("010)dkSdHdhdidcdhefTgd'ej"))) {
                this.b = bundle.getString(s.a("010]dk dWdhdidcdhefTgd1ej"));
            } else if (bundle.containsKey(s.a("017_dk6d=dhdidcdhEgKdidfdi>i4dhfi?idif"))) {
                this.c = bundle.getBoolean(s.a("0171dkBd9dhdidcdhPgNdidfdiSi?dhfiQidif"));
            }
            CountDownLatch countDownLatch = this.a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
