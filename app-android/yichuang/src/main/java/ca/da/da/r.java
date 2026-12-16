package ca.da.da;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import ca.da.da.n;
import ca.da.da.v;
import ca.fa.ca.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Proxy;

/* compiled from: OnePlusOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class r implements n {

    /* renamed from: a, reason: collision with root package name */
    public final n f424a;

    /* renamed from: b, reason: collision with root package name */
    public ca.da.da.b<Boolean> f425b;

    /* compiled from: OnePlusOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a extends ca.da.da.b<Boolean> {
        public a(r rVar) {
        }

        @Override // ca.da.da.b
        public Boolean a(Object[] objArr) {
            long j;
            try {
                PackageInfo packageInfo = ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite")).getPackageManager().getPackageInfo("com.heytap.openid", 0);
                if (packageInfo == null) {
                    return false;
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    j = packageInfo.getLongVersionCode();
                } else {
                    j = packageInfo.versionCode;
                }
                return Boolean.valueOf(j >= 1);
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    public r(n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        this.f425b = new a(this);
        this.f424a = nVar2;
    }

    @Override // ca.da.da.n
    public n.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.f424a != null && !((Boolean) ZeusTransformUtils.preCheckCast(this.f425b.b(new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return this.f424a.a(context2);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        String str = (String) ZeusTransformUtils.preCheckCast(new v(context2, intent, new b(this, context2)).a(), String.class, "com.byted.broadcast.lite");
        n.a aVar = new n.a();
        aVar.f417a = str;
        return aVar;
    }

    @Override // ca.da.da.n
    public boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.f425b.b(context2), Boolean.class, "com.byted.broadcast.lite");
        if (this.f424a != null && !bool.booleanValue()) {
            return INVOKEINTERFACE_ca_da_da_r_com_bytedance_android_openbroadcast_plugin_PrivacyHookUtils_supportOAID1(this.f424a, context2);
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:11:0x002f, B:13:0x0037, B:15:0x0043, B:17:0x0059), top: B:10:0x002f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.content.Context r8 = (android.content.Context) r8
            r0 = 0
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: java.lang.Exception -> L1e
            java.lang.String r8 = r8.getPackageName()     // Catch: java.lang.Exception -> L1e
            r2 = 64
            android.content.pm.PackageInfo r8 = r1.getPackageInfo(r8, r2)     // Catch: java.lang.Exception -> L1e
            if (r8 == 0) goto L22
            android.content.pm.Signature[] r8 = r8.signatures     // Catch: java.lang.Exception -> L1e
            goto L23
        L1e:
            r8 = move-exception
            r8.printStackTrace()
        L22:
            r8 = r0
        L23:
            if (r8 == 0) goto L62
            int r1 = r8.length
            if (r1 <= 0) goto L62
            r1 = 0
            r8 = r8[r1]
            byte[] r8 = r8.toByteArray()
            java.lang.String r2 = "SHA1"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Exception -> L5e
            if (r2 == 0) goto L62
            byte[] r8 = r2.digest(r8)     // Catch: java.lang.Exception -> L5e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5e
            r2.<init>()     // Catch: java.lang.Exception -> L5e
            int r3 = r8.length     // Catch: java.lang.Exception -> L5e
        L41:
            if (r1 >= r3) goto L59
            r4 = r8[r1]     // Catch: java.lang.Exception -> L5e
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | 256(0x100, float:3.59E-43)
            java.lang.String r4 = java.lang.Integer.toHexString(r4)     // Catch: java.lang.Exception -> L5e
            r5 = 3
            r6 = 1
            java.lang.String r4 = r4.substring(r6, r5)     // Catch: java.lang.Exception -> L5e
            r2.append(r4)     // Catch: java.lang.Exception -> L5e
            int r1 = r1 + 1
            goto L41
        L59:
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Exception -> L5e
            return r8
        L5e:
            r8 = move-exception
            r8.printStackTrace()
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.da.r.c(android.content.Context):java.lang.String");
    }

    /* compiled from: OnePlusOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class b implements v.b<ca.fa.ca.a, String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f426a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r f427b;

        public b(r rVar, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f427b = rVar;
            this.f426a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // ca.da.da.v.b
        public String a(ca.fa.ca.a aVar) throws Exception {
            ca.fa.ca.a aVar2 = (ca.fa.ca.a) ZeusTransformUtils.preCheckCast(aVar, ca.fa.ca.a.class, "com.byted.broadcast.lite");
            if (aVar2 != null) {
                String c2 = this.f427b.c(this.f426a);
                if (!TextUtils.isEmpty(c2)) {
                    String packageName = this.f426a.getPackageName();
                    a.AbstractBinderC0021a.C0022a c0022a = (a.AbstractBinderC0021a.C0022a) ZeusTransformUtils.preCheckCast(aVar2, a.AbstractBinderC0021a.C0022a.class, "com.byted.broadcast.lite");
                    Parcel obtain = Parcel.obtain();
                    Parcel obtain2 = Parcel.obtain();
                    try {
                        obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                        obtain.writeString(packageName);
                        obtain.writeString(c2);
                        obtain.writeString("OUID");
                        c0022a.f439a.transact(1, obtain, obtain2, 0);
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

        @Override // ca.da.da.v.b
        public ca.fa.ca.a a(IBinder iBinder) {
            return a.AbstractBinderC0021a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
        }
    }

    @Proxy("b")
    @ImplementedInterface(scope = me.ele.lancet.base.b.ALL_SELF, value = {"ca.da.da.n"})
    public static boolean INVOKEINTERFACE_ca_da_da_r_com_bytedance_android_openbroadcast_plugin_PrivacyHookUtils_supportOAID1(n nVar, Context context) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(context2, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.isCanUseOaId()) {
            Boolean valueOf = Boolean.valueOf(nVar2.b(context2));
            kotlin.jvm.internal.l.a(valueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) ZeusTransformUtils.preCheckCast(valueOf, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
