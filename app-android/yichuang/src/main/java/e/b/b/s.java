package e.b.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import e.b.b.o;
import e.b.b.w;
import e.d.a.a;

/* compiled from: OnePlusOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class s implements o {
    public final o a;
    public e.b.b.b<Boolean> b = new a(this);

    /* compiled from: OnePlusOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a extends e.b.b.b<Boolean> {
        public a(s sVar) {
        }

        @Override // e.b.b.b
        public Boolean a(Object[] objArr) {
            long j;
            Boolean bool = Boolean.FALSE;
            try {
                PackageInfo packageInfo = ((Context) objArr[0]).getPackageManager().getPackageInfo("com.heytap.openid", 0);
                if (packageInfo == null) {
                    return bool;
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    j = packageInfo.getLongVersionCode();
                } else {
                    j = packageInfo.versionCode;
                }
                return Boolean.valueOf(j >= 1);
            } catch (Exception e2) {
                e2.printStackTrace();
                return bool;
            }
        }
    }

    public s(o oVar) {
        this.a = oVar;
    }

    @Override // e.b.b.o
    public o.a a(Context context) {
        if (this.a != null && !this.b.b(new Object[0]).booleanValue()) {
            return this.a.a(context);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        String str = (String) new w(context, intent, new b(context)).a();
        o.a aVar = new o.a();
        aVar.a = str;
        return aVar;
    }

    @Override // e.b.b.o
    public boolean b(Context context) {
        if (context == null) {
            return false;
        }
        Boolean b2 = this.b.b(context);
        if (this.a != null && !b2.booleanValue()) {
            return this.a.b(context);
        }
        return b2.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[Catch: Exception -> 0x0054, TryCatch #0 {Exception -> 0x0054, blocks: (B:11:0x0025, B:13:0x002d, B:15:0x0039, B:17:0x004f), top: B:10:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c(android.content.Context r8) {
        /*
            r7 = this;
            r0 = 0
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: java.lang.Exception -> L14
            java.lang.String r8 = r8.getPackageName()     // Catch: java.lang.Exception -> L14
            r2 = 64
            android.content.pm.PackageInfo r8 = r1.getPackageInfo(r8, r2)     // Catch: java.lang.Exception -> L14
            if (r8 == 0) goto L18
            android.content.pm.Signature[] r8 = r8.signatures     // Catch: java.lang.Exception -> L14
            goto L19
        L14:
            r8 = move-exception
            r8.printStackTrace()
        L18:
            r8 = r0
        L19:
            if (r8 == 0) goto L58
            int r1 = r8.length
            if (r1 <= 0) goto L58
            r1 = 0
            r8 = r8[r1]
            byte[] r8 = r8.toByteArray()
            java.lang.String r2 = "SHA1"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L58
            byte[] r8 = r2.digest(r8)     // Catch: java.lang.Exception -> L54
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L54
            r2.<init>()     // Catch: java.lang.Exception -> L54
            int r3 = r8.length     // Catch: java.lang.Exception -> L54
        L37:
            if (r1 >= r3) goto L4f
            r4 = r8[r1]     // Catch: java.lang.Exception -> L54
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | 256(0x100, float:3.59E-43)
            java.lang.String r4 = java.lang.Integer.toHexString(r4)     // Catch: java.lang.Exception -> L54
            r5 = 3
            r6 = 1
            java.lang.String r4 = r4.substring(r6, r5)     // Catch: java.lang.Exception -> L54
            r2.append(r4)     // Catch: java.lang.Exception -> L54
            int r1 = r1 + 1
            goto L37
        L4f:
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Exception -> L54
            return r8
        L54:
            r8 = move-exception
            r8.printStackTrace()
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.b.s.c(android.content.Context):java.lang.String");
    }

    /* compiled from: OnePlusOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements w.b<e.d.a.a, String> {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // e.b.b.w.b
        public String a(e.d.a.a aVar) {
            e.d.a.a aVar2 = aVar;
            if (aVar2 != null) {
                String c2 = s.this.c(this.a);
                if (!TextUtils.isEmpty(c2)) {
                    String packageName = this.a.getPackageName();
                    a.AbstractBinderC0018a.C0019a c0019a = (a.AbstractBinderC0018a.C0019a) aVar2;
                    Parcel obtain = Parcel.obtain();
                    Parcel obtain2 = Parcel.obtain();
                    try {
                        obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                        obtain.writeString(packageName);
                        obtain.writeString(c2);
                        obtain.writeString("OUID");
                        c0019a.a.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        return obtain2.readString();
                    } finally {
                        obtain2.recycle();
                        obtain.recycle();
                    }
                }
            }
            return null;
        }

        @Override // e.b.b.w.b
        public e.d.a.a a(IBinder iBinder) {
            return a.AbstractBinderC0018a.f(iBinder);
        }
    }
}
