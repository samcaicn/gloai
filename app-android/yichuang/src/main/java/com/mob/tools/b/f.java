package com.mob.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import com.mob.tools.MobLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f implements a {
    private HashMap<String, Object> a;

    public f(HashMap<String, Object> hashMap) {
        this.a = hashMap;
    }

    private Object a(String str, Object... objArr) {
        LinkedList<Object> a;
        try {
            HashMap<String, Object> hashMap = this.a;
            if (hashMap == null || !hashMap.containsKey(str) || (a = com.mob.commons.cc.a.a(this.a.get(str), objArr)) == null || a.isEmpty()) {
                return null;
            }
            return a.get(0);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Long> A() {
        return (HashMap) a(HashMap.class, a("gmrin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String B() {
        return (String) a(String.class, a("galgu", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String C() {
        return (String) a(String.class, a("gscsz", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String D() {
        return (String) a(String.class, a("gneypnw", new Object[0]));
    }

    @Override // com.mob.tools.b.a
    public String E() {
        return (String) a(String.class, a("gnktpfs", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String F() {
        return (String) a(String.class, a("gdtlnktpfs", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean G() {
        return ((Boolean) a(Boolean.TYPE, a("cknavbl", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public int H() {
        return ((Integer) a(Integer.TYPE, a("gdntp", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String I() {
        return (String) a(String.class, a("gtmne", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String J() {
        return (String) a(String.class, a("gflv", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String K() {
        return (String) a(String.class, a("gbsbd", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String L() {
        return (String) a(String.class, a("gbfspy", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String M() {
        return (String) a(String.class, a("gbplfo", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String N() {
        return (String) a(String.class, a("giads", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> O() {
        return (ArrayList) a(ArrayList.class, a("gal", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> P() {
        return (ArrayList) a(ArrayList.class, a("gsl", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String Q() {
        return (String) a(String.class, a("gdvk", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String R() {
        return (String) a(String.class, a("gscpt", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String S() {
        return (String) a(String.class, a("gsnmd", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String T() {
        return (String) a(String.class, a("gpgnm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String U() {
        return (String) a(String.class, a("gpnmmt", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public int V() {
        return ((Integer) a(Integer.TYPE, a("gpvsnm", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String W() {
        return (String) a(String.class, a("gpvsme", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean X() {
        return ((Boolean) a(Boolean.TYPE, a("cinmnps", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String Y() {
        return (String) a(String.class, a("gcrtpcnm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean Z() {
        return ((Boolean) a(Boolean.TYPE, a("ciafgd", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public Context aa() {
        return (Context) a(Context.class, a("gaplcn", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ab() {
        return (String) a(String.class, a("gdvda", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ac() {
        return (String) a(String.class, a("gdvdtnas", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public long ad() {
        return ((Long) a(Long.TYPE, a("galtut", (Object[]) null))).longValue();
    }

    @Override // com.mob.tools.b.a
    public String ae() {
        return (String) a(String.class, a("gdvme", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String af() {
        return (String) a(String.class, a("gcrup", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ag() {
        return (String) a(String.class, a("gcifm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ah() {
        return (String) a(String.class, a("godm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ai() {
        return (String) a(String.class, a("godhm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> aj() {
        return (HashMap) a(HashMap.class, a("galdm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo ak() {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaif", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> al() {
        return (ArrayList) a(ArrayList.class, a("gtaifok", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public long am() {
        return ((Long) a(Long.TYPE, a("gtbdt", (Object[]) null))).longValue();
    }

    @Override // com.mob.tools.b.a
    public double an() {
        return ((Double) a(Double.TYPE, a("gtscnin", (Object[]) null))).doubleValue();
    }

    @Override // com.mob.tools.b.a
    public int ao() {
        return ((Integer) a(Integer.TYPE, a("gtscnppi", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public boolean ap() {
        return ((Boolean) a(Boolean.TYPE, a("ishmos", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String aq() {
        return (String) a(String.class, a("gthmosv", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ar() {
        return (String) a(String.class, a("gthmosdtlv", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public int as() {
        return ((Integer) a(Integer.TYPE, a("gthmpmst", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public int at() {
        return ((Integer) a(Integer.TYPE, a("gthmepmst", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String au() {
        return (String) a(String.class, a("gtinnerlangmt", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public int av() {
        return ((Integer) a(Integer.TYPE, a("gtgramgendt", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public boolean aw() {
        return ((Boolean) a(Boolean.TYPE, a("ctedebbing", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> ax() {
        return (ArrayList) a(ArrayList.class, a("gteacifo", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean b() {
        return ((Boolean) a(Boolean.TYPE, a("cx", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean c() {
        return ((Boolean) a(Boolean.TYPE, a("ckpd", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean d() {
        return ((Boolean) a(Boolean.TYPE, a("degb", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean e() {
        return ((Boolean) a(Boolean.TYPE, a("vnmt", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean f() {
        return ((Boolean) a(Boolean.TYPE, a("ckua", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean g() {
        return ((Boolean) a(Boolean.TYPE, a("dvenbl", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean h() {
        return ((Boolean) a(Boolean.TYPE, a("ubenbl", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean i() {
        return ((Boolean) a(Boolean.TYPE, a("iwpxy", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String j() {
        return (String) a(String.class, a("gavti", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String k() {
        return (String) a(String.class, a("gmivsn", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String l() {
        return (String) a(String.class, a("bgmdl", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String m() {
        return (String) a(String.class, a("gmnft", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String n() {
        return (String) a(String.class, a("gbrd", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String o() {
        return (String) a(String.class, a("gdvtp", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public Object p() {
        return a(Object.class, a("gtecloc", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> q() {
        return (ArrayList) a(ArrayList.class, a("gnbclin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> r() {
        return e(false);
    }

    @Override // com.mob.tools.b.a
    public int s() {
        return ((Integer) a(Integer.TYPE, a("govsit", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String t() {
        return (String) a(String.class, a("govsnm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String u() {
        return (String) a(String.class, a("golgu", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String v() {
        return (String) a(String.class, a("gocnty", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> w() {
        return (HashMap) a(HashMap.class, a("gcuin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<ArrayList<String>> x() {
        return (ArrayList) a(ArrayList.class, a("gtydvin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String y() {
        return (String) a(String.class, a("gqmkn", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, HashMap<String, Long>> z() {
        return (HashMap) a(HashMap.class, a("gszin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String b(boolean z) {
        return (String) a(String.class, a("gbsifce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String c(boolean z) {
        return (String) a(String.class, a("gcriefce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String d(boolean z) {
        return (String) a(String.class, a("gcrnmfce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> e(boolean z) {
        return (HashMap) a(HashMap.class, a("wmcwifce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String f(boolean z) {
        return (String) a(String.class, a("gneypfce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String g(boolean z) {
        return (String) a(String.class, a("gdvkfc", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String h(boolean z) {
        return (String) a(String.class, a("gtdm", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public boolean b(String str) {
        return ((Boolean) a(Boolean.TYPE, a("ipgist", str))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String c(String str) {
        return (String) a(String.class, a("gsnmdfp", str));
    }

    @Override // com.mob.tools.b.a
    public String d(String str) {
        return (String) a(String.class, a("gpnmfp", str));
    }

    @Override // com.mob.tools.b.a
    public boolean e(String str) {
        return ((Boolean) a(Boolean.TYPE, a("ckpmsi", str))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public long f(String str) {
        return ((Long) a(Long.TYPE, a("gtlstactme", str))).longValue();
    }

    @Override // com.mob.tools.b.a
    public ResolveInfo b(Intent intent, int i) {
        return (ResolveInfo) a(ResolveInfo.class, a("rsaciy", intent, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public Object b(boolean z, int i, String str, int i2) {
        return a(Object.class, a("gpgiffist", Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        if (r4 != r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return (T) java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r4 != java.lang.Integer.TYPE) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return (T) (-1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
    
        if (r4 != java.lang.Byte.TYPE) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return (T) (byte) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008e, code lost:
    
        if (r4 != java.lang.Character.TYPE) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return (T) (char) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0097, code lost:
    
        if (r4 != java.lang.Short.TYPE) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return (T) (short) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a0, code lost:
    
        if (r4 != java.lang.Long.TYPE) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return (T) 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ab, code lost:
    
        if (r4 != java.lang.Float.TYPE) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return (T) java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b5, code lost:
    
        if (r4 != java.lang.Double.TYPE) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00bd, code lost:
    
        return (T) java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T a(java.lang.Class<T> r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.Class r0 = java.lang.Boolean.TYPE
            r1 = 0
            if (r4 == 0) goto L71
            if (r5 == 0) goto L71
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            if (r4 != r2) goto Ld
            goto L71
        Ld:
            if (r4 != r0) goto L17
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
        L15:
            r1 = r5
            goto L71
        L17:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L22
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L22:
            java.lang.Class r2 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L2d
            java.lang.Class<java.lang.Byte> r2 = java.lang.Byte.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L2d:
            java.lang.Class r2 = java.lang.Character.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L38
            java.lang.Class<java.lang.Character> r2 = java.lang.Character.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L38:
            java.lang.Class r2 = java.lang.Short.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L43
            java.lang.Class<java.lang.Short> r2 = java.lang.Short.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L43:
            java.lang.Class r2 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L4e
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L4e:
            java.lang.Class r2 = java.lang.Float.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L59
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L59:
            java.lang.Class r2 = java.lang.Double.TYPE     // Catch: java.lang.Throwable -> L69
            if (r4 != r2) goto L64
            java.lang.Class<java.lang.Double> r2 = java.lang.Double.class
            java.lang.Object r5 = r2.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L64:
            java.lang.Object r5 = r4.cast(r5)     // Catch: java.lang.Throwable -> L69
            goto L15
        L69:
            r5 = move-exception
            com.mob.tools.log.NLog r2 = com.mob.tools.MobLog.getInstance()
            r2.d(r5)
        L71:
            if (r1 != 0) goto Lbd
            if (r4 != r0) goto L78
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto Lbd
        L78:
            java.lang.Class r5 = java.lang.Integer.TYPE
            if (r4 != r5) goto L82
            r4 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            goto Lbd
        L82:
            java.lang.Class r5 = java.lang.Byte.TYPE
            r0 = 0
            if (r4 != r5) goto L8c
            java.lang.Byte r1 = java.lang.Byte.valueOf(r0)
            goto Lbd
        L8c:
            java.lang.Class r5 = java.lang.Character.TYPE
            if (r4 != r5) goto L95
            java.lang.Character r1 = java.lang.Character.valueOf(r0)
            goto Lbd
        L95:
            java.lang.Class r5 = java.lang.Short.TYPE
            if (r4 != r5) goto L9e
            java.lang.Short r1 = java.lang.Short.valueOf(r0)
            goto Lbd
        L9e:
            java.lang.Class r5 = java.lang.Long.TYPE
            if (r4 != r5) goto La9
            r4 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            goto Lbd
        La9:
            java.lang.Class r5 = java.lang.Float.TYPE
            if (r4 != r5) goto Lb3
            r4 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r4)
            goto Lbd
        Lb3:
            java.lang.Class r5 = java.lang.Double.TYPE
            if (r4 != r5) goto Lbd
            r4 = 0
            java.lang.Double r1 = java.lang.Double.valueOf(r4)
        Lbd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.b.f.a(java.lang.Class, java.lang.Object):java.lang.Object");
    }

    @Override // com.mob.tools.b.a
    public boolean a() {
        return ((Boolean) a(Boolean.TYPE, a("cird", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String a(boolean z) {
        return (String) a(String.class, a("gsimtfce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> a(boolean z, boolean z2) {
        return (ArrayList) a(ArrayList.class, a("giafce", Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // com.mob.tools.b.a
    public Location a(int i, int i2, boolean z) {
        return (Location) a(Location.class, a("glctn", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String a(String str) {
        return (String) a(String.class, a("gstmpts", str));
    }

    @Override // com.mob.tools.b.a
    public List<ResolveInfo> a(Intent intent, int i) {
        return (List) a(List.class, a("qritsvc", intent, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public PackageInfo a(boolean z, int i, String str, int i2) {
        return (PackageInfo) a(PackageInfo.class, a("gpgiffist", Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)));
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo a(String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaifprm", str, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo a(boolean z, String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaifprmfce", Boolean.valueOf(z), str, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public List a(int i, int i2, boolean z, boolean z2) {
        return (List) a(List.class, a("gtelcmefce", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)));
    }
}
