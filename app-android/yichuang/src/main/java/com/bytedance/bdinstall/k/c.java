package com.bytedance.bdinstall.k;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.au;
import com.bytedance.bdinstall.l.q;
import com.bytedance.bdinstall.l.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONArray;

/* compiled from: CNDeviceParamsProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c extends a {
    private volatile String h;
    private volatile String[] i;
    private volatile String j;
    private volatile JSONArray k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, k kVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), kVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d4  */
    @Override // com.bytedance.bdinstall.k.a, com.bytedance.bdinstall.j.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(boolean r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.e
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.String r9 = r8.e
            return r9
        Lb:
            android.content.Context r0 = r8.a
            java.lang.String r0 = com.bytedance.bdinstall.l.g.a(r0)
            android.content.Context r1 = r8.a
            com.bytedance.bdinstall.k.k r2 = r8.b
            com.bytedance.bdinstall.ai r2 = r2.h()
            android.content.SharedPreferences r1 = com.bytedance.bdinstall.l.j.a(r1, r2)
            java.lang.String r2 = "openudid"
            r3 = 0
            java.lang.String r4 = r1.getString(r2, r3)
            boolean r5 = com.bytedance.bdinstall.au.a(r0)     // Catch: java.lang.Exception -> Lb6
            if (r5 == 0) goto L49
            java.lang.String r5 = "9774d56d682e549c"
            boolean r5 = r5.equals(r0)     // Catch: java.lang.Exception -> Lb6
            if (r5 == 0) goto L33
            goto L49
        L33:
            boolean r9 = com.bytedance.bdinstall.au.a(r4)     // Catch: java.lang.Exception -> Lb6
            if (r9 == 0) goto L40
            com.bytedance.bdinstall.k.d r9 = r8.c     // Catch: java.lang.Exception -> Lb6
            java.lang.String r9 = r9.b(r0, r4)     // Catch: java.lang.Exception -> Lb6
            goto L46
        L40:
            com.bytedance.bdinstall.k.d r9 = r8.c     // Catch: java.lang.Exception -> Lb6
            java.lang.String r9 = r9.b(r3, r0)     // Catch: java.lang.Exception -> Lb6
        L46:
            r0 = r9
            goto Lb7
        L49:
            boolean r5 = com.bytedance.bdinstall.au.a(r4)     // Catch: java.lang.Exception -> Lb6
            if (r5 != 0) goto Lab
            java.security.SecureRandom r4 = new java.security.SecureRandom     // Catch: java.lang.Exception -> Lb6
            r4.<init>()     // Catch: java.lang.Exception -> Lb6
            java.math.BigInteger r5 = new java.math.BigInteger     // Catch: java.lang.Exception -> Lb6
            r6 = 80
            r5.<init>(r6, r4)     // Catch: java.lang.Exception -> Lb6
            r4 = 16
            java.lang.String r4 = r5.toString(r4)     // Catch: java.lang.Exception -> Lb6
            r5 = 0
            char r5 = r4.charAt(r5)     // Catch: java.lang.Exception -> Lb6
            r6 = 45
            if (r5 != r6) goto L6f
            r5 = 1
            java.lang.String r4 = r4.substring(r5)     // Catch: java.lang.Exception -> Lb6
        L6f:
            int r5 = r4.length()     // Catch: java.lang.Exception -> Lb6
            int r5 = 13 - r5
            if (r5 <= 0) goto L8d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb6
            r6.<init>()     // Catch: java.lang.Exception -> Lb6
        L7c:
            if (r5 <= 0) goto L86
            r7 = 70
            r6.append(r7)     // Catch: java.lang.Exception -> Lb6
            int r5 = r5 + (-1)
            goto L7c
        L86:
            r6.append(r4)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Exception -> Lb6
        L8d:
            if (r9 == 0) goto La0
            com.bytedance.bdinstall.k.b r9 = r8.d     // Catch: java.lang.Exception -> Lb6
            if (r9 == 0) goto L99
            com.bytedance.bdinstall.k.b r9 = r8.d     // Catch: java.lang.Exception -> Lb6
            java.lang.String r3 = r9.b(r3, r4)     // Catch: java.lang.Exception -> Lb6
        L99:
            boolean r9 = com.bytedance.bdinstall.au.a(r3)     // Catch: java.lang.Exception -> Lb6
            if (r9 == 0) goto La0
            r4 = r3
        La0:
            android.content.SharedPreferences$Editor r9 = r1.edit()     // Catch: java.lang.Exception -> Lb6
            r9.putString(r2, r4)     // Catch: java.lang.Exception -> Lb6
            r9.apply()     // Catch: java.lang.Exception -> Lb6
            goto Lb4
        Lab:
            com.bytedance.bdinstall.k.b r9 = r8.d     // Catch: java.lang.Exception -> Lb6
            if (r9 == 0) goto Lb4
            com.bytedance.bdinstall.k.b r9 = r8.d     // Catch: java.lang.Exception -> Lb6
            r9.b(r4, r3)     // Catch: java.lang.Exception -> Lb6
        Lb4:
            r0 = r4
            goto Lb7
        Lb6:
        Lb7:
            boolean r9 = android.text.TextUtils.isEmpty(r0)
            if (r9 != 0) goto Lce
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r0)
            java.lang.String r0 = r8.g
            r9.append(r0)
            java.lang.String r0 = r9.toString()
        Lce:
            boolean r9 = android.text.TextUtils.isEmpty(r0)
            if (r9 != 0) goto Ld6
            r8.e = r0
        Ld6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.k.c.a(boolean):java.lang.String");
    }

    @Override // com.bytedance.bdinstall.k.a, com.bytedance.bdinstall.j.a
    public String a() {
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        try {
            SharedPreferences a = com.bytedance.bdinstall.l.j.a(this.a, this.b.h());
            String string = a.getString(Api.KEY_C_UDID, null);
            if (!au.a(string)) {
                string = UUID.randomUUID().toString();
                String c = this.d != null ? this.d.c(null, string) : null;
                if (au.a(c)) {
                    string = c;
                }
                SharedPreferences.Editor edit = a.edit();
                edit.putString(Api.KEY_C_UDID, string);
                edit.apply();
            } else if (this.d != null) {
                this.d.c(string, null);
            }
            if (!TextUtils.isEmpty(string)) {
                string = string + this.g;
            }
            this.f = string;
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.bytedance.bdinstall.j.a
    public void c() {
        this.c.a(Arrays.asList(Api.KEY_OPEN_UDID, Api.KEY_C_UDID, "serial_number", "sim_serial_number", "udid", Api.KEY_DEVICE_ID, Api.KEY_INSTALL_ID));
    }

    public String d() {
        if (!TextUtils.isEmpty(this.h)) {
            return this.h;
        }
        try {
            String d = this.c.d(null, q.g(this.a, this.b.h()));
            if (!TextUtils.isEmpty(d)) {
                d = d + this.g;
            }
            this.h = d;
            return d;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String[] e() {
        if (this.i != null && this.i.length > 0) {
            return this.i;
        }
        try {
            String[] a = this.c.a((String[]) null, q.c(this.a, this.b.h()));
            if (a == null) {
                a = new String[0];
            }
            for (int i = 0; i < a.length; i++) {
                a[i] = a[i] + this.g;
            }
            this.i = a;
            return a;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String f() {
        if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        try {
            String e = this.c.e(null, q.a(this.a, this.b.h()));
            if (!TextUtils.isEmpty(e)) {
                e = e + this.g;
            }
            this.j = e;
            return e;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public JSONArray g() {
        if (this.k != null) {
            return this.k;
        }
        try {
            this.k = q.d(this.a, this.b.h());
            return this.k;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.bytedance.bdinstall.k.a
    public void a(k kVar, d dVar) {
        String h = h();
        boolean z = !kVar.d();
        try {
            h hVar = new h(this.a, z, Environment.getExternalStorageDirectory().getPath() + s.a("L0FuZHJvaWQvZGF0YS9jb20uc25zc2RrLmFwaS9ieXRlZGFuY2U=") + this.g, kVar.a(), h, kVar.h().b());
            dVar.a(hVar);
            dVar = hVar;
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            dVar.a(new h(this.a, z, Environment.getExternalStorageDirectory().getPath() + "/" + s.a() + this.g, kVar.a(), h, kVar.h().b()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static String h() {
        String str = "ZQLiNFJR+CWEI4px" + s.a();
        return new String(new char[]{str.charAt(1), str.charAt(3), str.charAt(1), str.charAt(11), str.charAt(15), str.charAt(10), str.charAt(8), str.charAt(17), str.charAt(9), str.charAt(9), str.charAt(12), str.charAt(13), str.charAt(13), str.charAt(5), str.charAt(18), str.charAt(13), str.charAt(14), str.charAt(11), str.charAt(4), str.charAt(19), str.charAt(7)}).substring(2, 18);
    }
}
