package com.bytedance.common.jato.a.a;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: SharedPreferencesManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static ArrayMap<String, SharedPreferences> b;
    private static ArrayMap<File, SharedPreferences> c;
    private static ArrayMap<String, File> d;
    private static Application i;
    private static Thread e = Looper.getMainLooper().getThread();
    private static ArrayList<b> f = new ArrayList<>();
    private static LinkedHashSet<b> g = new LinkedHashSet<>();
    private static volatile boolean h = true;
    private static volatile boolean j = false;
    private static volatile boolean k = false;
    private static volatile boolean l = false;
    public static int a = 1;

    public static void a(Application application, boolean z, boolean z2) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            j = true;
            k = z;
            l = z2;
            i = application2;
            if (Build.VERSION.SDK_INT >= 19) {
                c();
            }
            d();
        } catch (Throwable unused) {
        }
    }

    private static void c() {
        try {
            Class forName = ZeusTransformUtils.forName("android.app.ContextImpl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (Build.VERSION.SDK_INT <= 23) {
                Field declaredField = forName.getDeclaredField("sSharedPrefs");
                declaredField.setAccessible(true);
                ArrayMap arrayMap = (ArrayMap) ZeusTransformUtils.preCheckCast(declaredField.get(null), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (arrayMap != null) {
                    b = (ArrayMap) ZeusTransformUtils.preCheckCast(arrayMap.get(i.getPackageName()), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (b == null) {
                    i.getSharedPreferences("jato_preload_sp", 0);
                    ArrayMap arrayMap2 = (ArrayMap) ZeusTransformUtils.preCheckCast(declaredField.get(null), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (arrayMap2 != null) {
                        b = (ArrayMap) ZeusTransformUtils.preCheckCast(arrayMap2.get(i.getPackageName()), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        return;
                    }
                    return;
                }
                return;
            }
            Field declaredField2 = forName.getDeclaredField("sSharedPrefsCache");
            declaredField2.setAccessible(true);
            ArrayMap arrayMap3 = (ArrayMap) ZeusTransformUtils.preCheckCast(declaredField2.get(null), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (arrayMap3 != null) {
                c = (ArrayMap) ZeusTransformUtils.preCheckCast(arrayMap3.get(i.getPackageName()), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (c == null) {
                i.getSharedPreferences("jato_preload_sp", 0);
                ArrayMap arrayMap4 = (ArrayMap) ZeusTransformUtils.preCheckCast(declaredField2.get(null), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (arrayMap4 != null) {
                    c = (ArrayMap) ZeusTransformUtils.preCheckCast(arrayMap4.get(i.getPackageName()), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            }
            Application application = i;
            Field declaredField3 = ContextWrapper.class.getDeclaredField("mBase");
            declaredField3.setAccessible(true);
            Context context = (Context) ZeusTransformUtils.preCheckCast(declaredField3.get(application), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Field field = (Field) ZeusTransformUtils.preCheckCast(Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(forName, "mSharedPrefsPaths"), Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            field.setAccessible(true);
            d = (ArrayMap) ZeusTransformUtils.preCheckCast(field.get(context), ArrayMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        } catch (NoSuchMethodException e5) {
            e5.printStackTrace();
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[Catch: all -> 0x00bf, TryCatch #6 {, blocks: (B:24:0x0052, B:25:0x0055, B:26:0x0074, B:27:0x007a, B:29:0x0080, B:36:0x00aa, B:32:0x00b9, B:50:0x00c2, B:51:0x00c8, B:47:0x0070), top: B:4:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static synchronized void d() {
        /*
            java.lang.Class<com.bytedance.common.jato.a.a.a> r0 = com.bytedance.common.jato.a.a.a.class
            monitor-enter(r0)
            r1 = 0
            android.app.Application r2 = com.bytedance.common.jato.a.a.a.i     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.io.File r2 = r2.getFilesDir()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            r4.<init>()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            r4.append(r2)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.lang.String r2 = "/jato_preload_sp_list.txt"
            r4.append(r2)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            boolean r2 = r3.exists()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            if (r2 != 0) goto L2d
            r3.createNewFile()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
        L2d:
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L6a
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.io.IOException -> L64 java.lang.Throwable -> Lc1
            r3.<init>(r2)     // Catch: java.io.IOException -> L64 java.lang.Throwable -> Lc1
        L3c:
            java.lang.String r1 = r3.readLine()     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5f
            if (r1 == 0) goto L52
            com.bytedance.common.jato.a.a.b r4 = com.bytedance.common.jato.a.a.b.a(r1)     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5f
            if (r4 == 0) goto L3c
            java.util.ArrayList<com.bytedance.common.jato.a.a.b> r4 = com.bytedance.common.jato.a.a.a.f     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5f
            com.bytedance.common.jato.a.a.b r1 = com.bytedance.common.jato.a.a.b.a(r1)     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5f
            r4.add(r1)     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5f
            goto L3c
        L52:
            a(r3)     // Catch: java.lang.Throwable -> Lbf
        L55:
            a(r2)     // Catch: java.lang.Throwable -> Lbf
            goto L74
        L59:
            r1 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto Lc2
        L5f:
            r1 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L6d
        L64:
            r3 = move-exception
            goto L6d
        L66:
            r2 = move-exception
            r3 = r2
            r2 = r1
            goto Lc2
        L6a:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L6d:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> Lc1
            a(r1)     // Catch: java.lang.Throwable -> Lbf
            goto L55
        L74:
            java.util.ArrayList<com.bytedance.common.jato.a.a.b> r1 = com.bytedance.common.jato.a.a.a.f     // Catch: java.lang.Throwable -> Lbf
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lbf
        L7a:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lbf
            if (r2 == 0) goto Lbd
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lbf
            java.lang.Class<com.bytedance.common.jato.a.a.b> r3 = com.bytedance.common.jato.a.a.b.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)     // Catch: java.lang.Throwable -> Lbf
            com.bytedance.common.jato.a.a.b r2 = (com.bytedance.common.jato.a.a.b) r2     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r3 = "xudong"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbf
            r4.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r5 = "loadPreloadSp: "
            r4.append(r5)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r5 = r2.b     // Catch: java.lang.Throwable -> Lbf
            r4.append(r5)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lbf
            android.util.Log.e(r3, r4)     // Catch: java.lang.Throwable -> Lbf
            int r3 = r2.c     // Catch: java.lang.Throwable -> Lbf
            if (r3 <= 0) goto Lb9
            android.app.Application r3 = com.bytedance.common.jato.a.a.a.i     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r4 = r2.b     // Catch: java.lang.Throwable -> Lbf
            r5 = 0
            r3.getSharedPreferences(r4, r5)     // Catch: java.lang.Throwable -> Lbf
            int r3 = r2.c     // Catch: java.lang.Throwable -> Lbf
            int r3 = r3 + (-1)
            r2.c = r3     // Catch: java.lang.Throwable -> Lbf
            goto L7a
        Lb9:
            r1.remove()     // Catch: java.lang.Throwable -> Lbf
            goto L7a
        Lbd:
            monitor-exit(r0)
            return
        Lbf:
            r1 = move-exception
            goto Lc9
        Lc1:
            r3 = move-exception
        Lc2:
            a(r1)     // Catch: java.lang.Throwable -> Lbf
            a(r2)     // Catch: java.lang.Throwable -> Lbf
            throw r3     // Catch: java.lang.Throwable -> Lbf
        Lc9:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.a.a.a.d():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void e() {
        synchronized (a.class) {
            if (i == null) {
                return;
            }
            BufferedWriter bufferedWriter = null;
            try {
                HashSet hashSet = new HashSet();
                hashSet.addAll(g);
                hashSet.addAll(f);
                ArrayList arrayList = new ArrayList(hashSet);
                Collections.sort(arrayList);
                File file = new File(i.getFilesDir().toString() + "/jato_preload_sp_list.txt");
                if (!file.isFile()) {
                    file.createNewFile();
                }
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Log.e("xudong", "savePreloadSp:" + bVar.toString());
                        bufferedWriter2.write(bVar.toString() + "\n");
                    }
                    bufferedWriter2.close();
                    a(bufferedWriter2);
                } catch (IOException e2) {
                    e = e2;
                    bufferedWriter = bufferedWriter2;
                    try {
                        e.printStackTrace();
                    } finally {
                        a(bufferedWriter);
                    }
                } catch (Throwable unused) {
                    bufferedWriter = bufferedWriter2;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable unused2) {
            }
        }
    }

    public static void a() {
        if (h) {
            h = false;
            if (Jato.getWorkExecutorService() != null) {
                Jato.getWorkExecutorService().execute(new Runnable() { // from class: com.bytedance.common.jato.a.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.e();
                    }
                });
            } else {
                Jato.getInnerExecutorService().execute(new Runnable() { // from class: com.bytedance.common.jato.a.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        a.e();
                    }
                });
            }
        }
    }

    public static void a(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Throwable unused) {
            }
        }
    }
}
