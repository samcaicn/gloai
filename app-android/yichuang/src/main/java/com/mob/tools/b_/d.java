package com.mob.tools.b_;

import android.content.Context;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0244r;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    private static d a;
    private static volatile boolean d;
    private Context b;
    private HashMap<String, Object> c;
    private volatile File g;
    private long k;
    private long l;
    private long m;
    private final byte[] e = new byte[0];

    /* renamed from: f, reason: collision with root package name */
    private AtomicBoolean f289f = new AtomicBoolean(false);
    private ConcurrentLinkedQueue<CountDownLatch> h = new ConcurrentLinkedQueue<>();
    private volatile String i = null;
    private volatile int j = -1;

    private d(Context context) {
        this.b = context;
    }

    private String e() {
        try {
            String str = (String) com.mob.commons.b_.b(C0244r.b("002[eheh"), (Object) null);
            return str == null ? (String) com.mob.commons.b_.b(C0244r.b("009;eheecidkefch;hbg"), (Object) null) : str;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public static boolean c() {
        return d;
    }

    public CountDownLatch d() {
        ConcurrentLinkedQueue<CountDownLatch> concurrentLinkedQueue = this.h;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return this.h.peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("#")) == null || split.length != 2) {
            return null;
        }
        return split[1];
    }

    public int b() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("#")) == null || split.length != 2) {
            return null;
        }
        return split[0];
    }

    private void d(String str) {
        File dataCacheFile = ResHelper.getDataCacheFile(this.b, str);
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        dataCacheFile.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        return (TextUtils.isEmpty(b(str)) || TextUtils.isEmpty(c(str))) ? false : true;
    }

    public static d a(Context context) {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d(context);
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        d(str);
        return new File(file, str);
    }

    public final CountDownLatch a() {
        return a(e());
    }

    public void a(int i) {
        this.j = i;
    }

    public final CountDownLatch a(final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        MobLog.getInstance().d("dhs ofr: " + countDownLatch, new Object[0]);
        this.h.offer(countDownLatch);
        z.f273f.execute(new Runnable() { // from class: com.mob.tools.b_.d.1
            /* JADX WARN: Removed duplicated region for block: B:47:0x02bb A[Catch: all -> 0x04aa, TryCatch #3 {all -> 0x04aa, blocks: (B:7:0x001c, B:9:0x005b, B:18:0x012f, B:20:0x0142, B:38:0x0283, B:40:0x028c, B:42:0x0292, B:45:0x029b, B:47:0x02bb, B:49:0x02e1, B:50:0x033b, B:52:0x0369, B:54:0x0375, B:56:0x0382, B:58:0x0388, B:64:0x03cc, B:75:0x02f4, B:79:0x0328), top: B:6:0x001c, outer: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x03c9 A[Catch: all -> 0x03cc, TRY_LEAVE, TryCatch #4 {all -> 0x03cc, blocks: (B:60:0x03c3, B:62:0x03c9), top: B:59:0x03c3 }] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0328 A[Catch: all -> 0x04aa, TryCatch #3 {all -> 0x04aa, blocks: (B:7:0x001c, B:9:0x005b, B:18:0x012f, B:20:0x0142, B:38:0x0283, B:40:0x028c, B:42:0x0292, B:45:0x029b, B:47:0x02bb, B:49:0x02e1, B:50:0x033b, B:52:0x0369, B:54:0x0375, B:56:0x0382, B:58:0x0388, B:64:0x03cc, B:75:0x02f4, B:79:0x0328), top: B:6:0x001c, outer: #5 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 1666
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.b_.d.AnonymousClass1.run():void");
            }
        });
        return countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        if (this.g != null && this.g.exists()) {
            if (this.g.delete()) {
                MobLog.getInstance().d("dhs dof succ", new Object[0]);
            } else {
                MobLog.getInstance().d("dhs dof fail", new Object[0]);
            }
        }
        this.g = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(File file, String str) {
        HashMap hashMap = new HashMap();
        String c = ab.a().c();
        if (TextUtils.isEmpty(c)) {
            c = HashonHelper.fromHashMap(hashMap);
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        if (this.c == null) {
            HashMap<String, Object> hashMap3 = new HashMap<>();
            this.c = hashMap3;
            hashMap3.put("cacheMap", new ConcurrentHashMap());
            this.c.put("invokeTimesMap", new ConcurrentHashMap());
            this.c.put("expireTimeMap", new ConcurrentHashMap());
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            com.mob.commons.cc.a.a(MobSDK.getContext(), file.getAbsolutePath(), c, hashMap2, this.c);
            this.k = System.currentTimeMillis() - currentTimeMillis;
            MobLog.getInstance().d(TextUtils.isEmpty(null) ? String.format("dhs l %d", Long.valueOf(this.k)) : null, new Object[0]);
        } catch (Throwable th) {
            try {
                r3 = "dhs l e: " + th.getMessage();
                hashMap2.clear();
                com.mob.commons.g.a().a(5, b(), th, "" + str);
                MobLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            this.k = System.currentTimeMillis() - currentTimeMillis;
            if (TextUtils.isEmpty(r3)) {
                r3 = String.format("dhs l %d", Long.valueOf(this.k));
            }
            MobLog.getInstance().d(r3, new Object[0]);
        }
        return hashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, File file, String str2) {
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && file != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String str3 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    MobLog.getInstance().d("dhs d...", new Object[0]);
                    new NetworkHelper().download(str, fileOutputStream, null);
                    String MD5 = Data.MD5(file);
                    if (!TextUtils.equals(str2, MD5)) {
                        com.mob.commons.g.a().a(-1, 20, "", str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(null)) {
                            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis2;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis2));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        return "";
                    }
                    v.a(fileOutputStream);
                    if (TextUtils.isEmpty(null)) {
                        long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis;
                        this.l = currentTimeMillis3;
                        str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis3));
                    }
                    MobLog.getInstance().d(str3, new Object[0]);
                    return MD5;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        str3 = "dhs d e: " + th.getMessage();
                        MobLog.getInstance().d(th);
                        com.mob.commons.g.a().a(2, b(), th, "" + str2);
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis4;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis4));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        return "";
                    } catch (Throwable th2) {
                        v.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long currentTimeMillis5 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis5;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis5));
                        }
                        MobLog.getInstance().d(str3, new Object[0]);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return "";
    }
}
