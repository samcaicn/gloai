package com.volcengine.zeus.plugin;

import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.ZeusPluginEventCallback;
import com.volcengine.zeus.log.ZeusLogger;
import f.a0.a.a.a;
import f.a0.a.g;
import f.a0.a.h;
import f.a0.a.k.e;
import f.a0.a.p.d;
import f.a0.a.r;
import f.a0.a.z.j;
import f.a0.a.z.k;
import f.a0.a.z.l;
import f.a0.a.z.o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static final r a = r.a();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a extends IOException {
        public /* synthetic */ a(String str, byte b) {
            this(str);
        }

        public /* synthetic */ a(String str, Throwable th, byte b) {
            this(str, th);
        }

        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    /* renamed from: com.volcengine.zeus.plugin.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0001b implements a.b {
        public final /* synthetic */ File a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ StringBuffer d;

        public C0001b(File file, String str, int i2, StringBuffer stringBuffer) {
            this.a = file;
            this.b = str;
            this.c = i2;
            this.d = stringBuffer;
        }

        @Override // f.a0.a.a.a.b
        public final void a() {
            b.a(this.a, this.b, this.c, this.d);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements a.b {
        public final /* synthetic */ File a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ StringBuffer d;
        public final /* synthetic */ boolean[] e;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a implements a.b {
            public final /* synthetic */ Map a;

            public a(Map map) {
                this.a = map;
            }

            @Override // f.a0.a.a.a.b
            public final void a() {
                c cVar = c.this;
                b.d(cVar.b, cVar.c, this.a, cVar.d);
            }
        }

        /* renamed from: com.volcengine.zeus.plugin.b$c$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class C0002b implements a.b {
            public final /* synthetic */ boolean[] a;

            public C0002b(boolean[] zArr) {
                this.a = zArr;
            }

            @Override // f.a0.a.a.a.b
            public final void a() {
                boolean[] zArr = this.a;
                c cVar = c.this;
                zArr[0] = b.n(cVar.a, cVar.b, cVar.c, cVar.d);
            }
        }

        public c(File file, String str, int i2, StringBuffer stringBuffer, boolean[] zArr) {
            this.a = file;
            this.b = str;
            this.c = i2;
            this.d = stringBuffer;
            this.e = zArr;
        }

        @Override // f.a0.a.a.a.b
        public final void a() {
            Map l2 = b.l(this.a, this.b, this.c, this.d);
            b.i(this.a, this.b, this.c, this.d);
            b.e(b.m(this.a, this.b, this.c, this.d), this.b, this.c, this.d);
            if (!l.h() && !l.d()) {
                b.d(this.b, this.c, l2, this.d);
                this.e[0] = b.g(this.b, this.c, false, this.d);
                b.b(this.b, this.c);
            } else {
                boolean[] zArr = {false};
                f.a0.a.a.a.a(new a(l2), new C0002b(zArr));
                this.e[0] = b.g(this.b, this.c, zArr[0], this.d);
            }
        }
    }

    public static /* synthetic */ void a(File file, String str, int i2, StringBuffer stringBuffer) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (d.a(file.getAbsolutePath(), str)) {
                } else {
                    throw new RuntimeException("安装包签名校验失败[1]");
                }
            } catch (Exception e) {
                c(g.c.f20g, g.c.a.f36q, str, i2, -1L, null);
                a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -3, str, i2, e);
                throw new a(e.getMessage(), e, (byte) 0);
            }
        } finally {
            stringBuffer.append("checkSignature cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static /* synthetic */ void b(String str, int i2) {
        byte b = 0;
        try {
            if (l.g() || l.i()) {
                o.b().j(str, i2, false);
                f.a0.a.k.b.a(Zeus.getAppApplication()).edit().putInt(str, i2).apply();
                e.a();
            }
        } catch (Exception e) {
            c(g.c.f20g, g.c.a.u, str, i2, -1L, null);
            throw new a("dexOpt2失败", e, b);
        }
    }

    public static void c(String str, int i2, @NonNull String str2, int i3, long j2, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", f.a0.a.s.b.a(Integer.valueOf(i2)));
            jSONObject.putOpt("plugin_package_name", f.a0.a.s.b.a(str2));
            jSONObject.putOpt("version_code", f.a0.a.s.b.a(Integer.valueOf(i3)));
            jSONObject3.putOpt("duration", Integer.valueOf(f.a0.a.s.b.c(Long.valueOf(j2))));
            jSONObject2.putOpt("message", f.a0.a.s.b.a(str3));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        g.c.a().b(str, jSONObject, jSONObject3, jSONObject2);
    }

    public static /* synthetic */ void d(String str, int i2, Map map, StringBuffer stringBuffer) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                h.c.e(new File(h.d.g(str, i2)), new File(h.d.j(str, i2)), str, map);
            } catch (Exception e) {
                c(g.c.f20g, g.c.a.f39t, str, i2, -1L, null);
                a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -7, str, i2, e);
                throw new a("安装包动态库拷贝失败", e, (byte) 0);
            }
        } finally {
            stringBuffer.append("copySo cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static /* synthetic */ void e(String str, String str2, int i2, StringBuffer stringBuffer) {
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        int a2 = new f.a0.a.w.a.c().a(new File(str), false, sb);
        stringBuffer.append(a2 == 100 ? "modifyRes" : "noModifyRes");
        stringBuffer.append(" cost:");
        stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
        stringBuffer.append(";");
        if (a2 == 100 || a2 == 200) {
            return;
        }
        String sb2 = sb.toString();
        c(g.c.f20g, g.c.a.w, str2, i2, -1L, sb2);
        a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -2, str2, i2, null);
        throw new a("modifyRes failed. result = " + a2 + ", errorLog = " + sb2, b);
    }

    public static boolean f(File file, String str, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("useOpt;");
        boolean[] zArr = {false};
        try {
            r rVar = a;
            rVar.b(1000, 0, str, i2, null);
            f.a0.a.s.a c2 = f.a0.a.s.a.c(ZeusLogger.TAG_INSTALL, "PluginInstaller", "install:".concat(String.valueOf(str)));
            c(g.c.f19f, g.c.a.f33n, str, i2, -1L, null);
            int h2 = o.b().h(str, i2, "install");
            int h3 = o.b().h(str, i2, "load");
            int removeApkEntryFlag = GlobalParam.getInstance().getRemoveApkEntryFlag(str);
            if (h2 > 3 || h3 > 3) {
                removeApkEntryFlag = 0;
            }
            SharedPreferences.Editor edit = o.b().a.edit();
            edit.putInt("remove_entry_flag_" + str + "_" + i2, removeApkEntryFlag);
            edit.apply();
            o.b().l(str, i2, false);
            j.f(h.d.d(str, i2));
            f.a0.a.a.a.a(new C0001b(file, str, i2, stringBuffer), new c(file, str, i2, stringBuffer, zArr));
            j.c(file);
            c(g.c.f20g, g.c.a.f34o, str, i2, c2.a(), stringBuffer.toString());
            c2.b("success");
            rVar.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, 0, str, i2, null);
            return true;
        } catch (Throwable th) {
            if (th instanceof a) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed.", th);
            } else {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed unknown error.", th);
                c(g.c.f20g, g.c.a.f35p, str, i2, -1L, stringBuffer.toString());
                a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -1, str, i2, th);
            }
            if (zArr[0]) {
                o.b().c(str, i2, "install");
            }
            return false;
        }
    }

    public static /* synthetic */ boolean g(String str, int i2, boolean z, StringBuffer stringBuffer) {
        int g2 = o.b().g(str, i2);
        boolean z2 = (g2 & 1) != 0;
        boolean z3 = (g2 & 2) != 0;
        if (!z2 && !z3) {
            stringBuffer.append("removeEntry skip;");
            return false;
        }
        boolean z4 = z && z2;
        String g3 = h.d.g(str, i2);
        long currentTimeMillis = System.currentTimeMillis();
        boolean b = f.a0.a.z.c.d.b(g3, z4, z3, str, i2, 1);
        stringBuffer.append("removeEntry cost:");
        stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
        stringBuffer.append(";");
        return b;
    }

    public static /* synthetic */ void i(File file, String str, int i2, StringBuffer stringBuffer) {
        long currentTimeMillis = System.currentTimeMillis();
        byte b = 0;
        try {
            try {
                PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 4096);
                PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 4096);
                List asList = Arrays.asList(packageInfo.requestedPermissions);
                String[] strArr = packageArchiveInfo.requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : packageArchiveInfo.requestedPermissions) {
                        if (!asList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ZeusLogger.w("PluginInstaller", "The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                        if (GlobalParam.getInstance().checkPermission()) {
                            throw new a("The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)), b);
                        }
                    }
                }
            } catch (Exception e) {
                c(g.c.f20g, g.c.a.f37r, str, i2, -1L, null);
                a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -4, str, i2, e);
                throw new a("安装包权限校验失败", e, b);
            }
        } finally {
            stringBuffer.append("checkPermissions cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static Map<String, List<ZipEntry>> l(File file, String str, int i2, StringBuffer stringBuffer) {
        String str2 = "插件包包含so不符合宿主ABI类型";
        if (!GlobalParam.getInstance().checkMatchHostAbi()) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        byte b = 0;
        try {
            try {
                f.a0.a.z.h<Boolean, Map<String, List<ZipEntry>>> a2 = h.c.a(file);
                boolean booleanValue = a2.a.booleanValue();
                Map<String, List<ZipEntry>> map = a2.b;
                if (booleanValue) {
                    return map;
                }
                throw new a(str2, b);
            } catch (Exception e) {
                c(g.c.f20g, g.c.a.v, str, i2, -1L, null);
                a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -5, str, i2, e);
                throw new a(str2, e, b);
            }
        } finally {
            stringBuffer.append("checkMatchHostAbi cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static String m(File file, String str, int i2, StringBuffer stringBuffer) {
        long currentTimeMillis = System.currentTimeMillis();
        String g2 = h.d.g(str, i2);
        try {
            try {
                k.a(file.getAbsolutePath(), g2);
                return g2;
            } catch (Exception e) {
                c(g.c.f20g, g.c.a.f38s, str, i2, -1L, null);
                a.b(ZeusPluginEventCallback.EVENT_FINISH_INSTALLATION, -6, str, i2, e);
                throw new a("安装包拷贝失败", e, (byte) 0);
            }
        } finally {
            stringBuffer.append("copyApk cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x023e: MOVE (r9 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:92:0x023e */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0242: MOVE (r9 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:88:0x0242 */
    public static boolean n(java.io.File r21, java.lang.String r22, int r23, java.lang.StringBuffer r24) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.volcengine.zeus.plugin.b.n(java.io.File, java.lang.String, int, java.lang.StringBuffer):boolean");
    }
}
