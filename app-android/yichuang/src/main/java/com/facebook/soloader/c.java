package com.facebook.soloader;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.soloader.SysUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: DirectApkSoSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends q {
    private final Map<String, Set<String>> a;
    private final Set<String> b;
    private final File c;

    public c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new HashMap();
        this.b = b("");
        this.c = new File(context2.getApplicationInfo().sourceDir);
    }

    public c(File file) {
        this.a = new HashMap();
        this.b = b(SysUtil.a(file.getName()));
        this.c = file;
    }

    @Override // com.facebook.soloader.q
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (p.b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Set set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(str2), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.isEmpty(str2) || set == null || !set.contains(str)) {
                Log.v("SoLoader", str + " not found on " + str2);
            } else {
                b(str, i, threadPolicy);
                try {
                    i |= 4;
                    p.b.a(str2 + File.separator + str, i);
                    Log.d("SoLoader", str + " found on " + str2);
                    return 1;
                } catch (UnsatisfiedLinkError e) {
                    Log.w("SoLoader", str + " not found on " + str2 + " flag: " + i, e);
                }
            }
        }
        return 0;
    }

    static Set<String> b(String str) {
        HashSet hashSet = new HashSet();
        String a = Build.VERSION.SDK_INT >= 14 ? SysUtil.Api14Utils.a() : null;
        if (a != null) {
            for (String str2 : a.split(":")) {
                if (str2.contains(str + ".apk!/")) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    private static String[] a(String str, e eVar) throws IOException {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (p.a) {
            Api18TraceUtils.a("SoLoader.getElfDependencies[", str, "]");
        }
        try {
            return m.a(str, eVar2);
        } finally {
            if (p.a) {
                Api18TraceUtils.a();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        r2 = new com.facebook.soloader.g(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        r8 = a(r8, r2);
        r3 = r8.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r4 >= r3) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        r5 = r8[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (c(r5) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r5.startsWith("/") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        com.facebook.soloader.p.a(r5, r9 | 1, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        throw r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.lang.String r8, int r9, android.os.StrictMode.ThreadPolicy r10) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.String r0 = "/"
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile
            java.io.File r2 = r7.c
            r1.<init>(r2)
            java.util.Enumeration r2 = r1.entries()     // Catch: java.lang.Throwable -> L72
        Ld:
            boolean r3 = r2.hasMoreElements()     // Catch: java.lang.Throwable -> L72
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r2.nextElement()     // Catch: java.lang.Throwable -> L72
            java.lang.Class<java.util.zip.ZipEntry> r4 = java.util.zip.ZipEntry.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)     // Catch: java.lang.Throwable -> L72
            java.util.zip.ZipEntry r3 = (java.util.zip.ZipEntry) r3     // Catch: java.lang.Throwable -> L72
            if (r3 == 0) goto Ld
            java.lang.String r4 = r3.getName()     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r5.<init>()     // Catch: java.lang.Throwable -> L72
            r5.append(r0)     // Catch: java.lang.Throwable -> L72
            r5.append(r8)     // Catch: java.lang.Throwable -> L72
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L72
            boolean r4 = r4.endsWith(r5)     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto Ld
            com.facebook.soloader.g r2 = new com.facebook.soloader.g     // Catch: java.lang.Throwable -> L72
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L72
            java.lang.String[] r8 = a(r8, r2)     // Catch: java.lang.Throwable -> L64
            int r3 = r8.length     // Catch: java.lang.Throwable -> L64
            r4 = 0
        L47:
            if (r4 >= r3) goto L60
            r5 = r8[r4]     // Catch: java.lang.Throwable -> L64
            boolean r6 = r7.c(r5)     // Catch: java.lang.Throwable -> L64
            if (r6 != 0) goto L5d
            boolean r6 = r5.startsWith(r0)     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L58
            goto L5d
        L58:
            r6 = r9 | 1
            com.facebook.soloader.p.a(r5, r6, r10)     // Catch: java.lang.Throwable -> L64
        L5d:
            int r4 = r4 + 1
            goto L47
        L60:
            r2.close()     // Catch: java.lang.Throwable -> L72
            goto L6e
        L64:
            r8 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L69
            goto L6d
        L69:
            r9 = move-exception
            r8.addSuppressed(r9)     // Catch: java.lang.Throwable -> L72
        L6d:
            throw r8     // Catch: java.lang.Throwable -> L72
        L6e:
            r1.close()
            return
        L72:
            r8 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L77
            goto L7b
        L77:
            r9 = move-exception
            r8.addSuppressed(r9)
        L7b:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.c.b(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    @Override // com.facebook.soloader.q
    public void a(int i) throws IOException {
        int indexOf;
        int i2;
        Iterator<String> it = this.b.iterator();
        String str = null;
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str2) && (indexOf = str2.indexOf(33)) >= 0 && (i2 = indexOf + 2) < str2.length()) {
                str = str2.substring(i2);
            }
            if (!TextUtils.isEmpty(str)) {
                ZipFile zipFile = new ZipFile(this.c);
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry zipEntry = (ZipEntry) ZeusTransformUtils.preCheckCast(entries.nextElement(), ZipEntry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (zipEntry != null && zipEntry.getName().startsWith(str) && zipEntry.getName().endsWith(".so") && zipEntry.getMethod() == 0) {
                            a(str2, zipEntry.getName().substring(str.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.soloader.q
    public String toString() {
        return getClass().getName() + "[root = " + a() + ']';
    }

    private synchronized boolean c(String str) {
        Iterator<Set<String>> it = this.a.values().iterator();
        while (it.hasNext()) {
            if (((Set) ZeusTransformUtils.preCheckCast(it.next(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(str)) {
                return true;
            }
        }
        return false;
    }

    private synchronized void a(String str, String str2) {
        if (!this.a.containsKey(str)) {
            this.a.put(str, new HashSet());
        }
        ((Set) ZeusTransformUtils.preCheckCast(this.a.get(str), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).add(str2);
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            sb.append(", ");
        }
        sb.append(')');
        return sb.toString();
    }
}
