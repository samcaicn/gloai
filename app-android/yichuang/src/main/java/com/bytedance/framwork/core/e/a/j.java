package com.bytedance.framwork.core.e.a;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: PersistentBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private final File a;
    private ByteBuffer b;

    public j(File file, File file2) {
        this.a = file2;
        try {
            this.b = new RandomAccessFile(file, "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, 262160L);
            a();
        } catch (Throwable th) {
            Log.e("APM-SDK", "create MappedByteBuffer failed. will fallback into HeapByteBuffer", th);
        }
        if (this.b == null) {
            this.b = ByteBuffer.allocate(262160);
        }
        c();
    }

    private void c() {
        this.b.clear();
        this.b.putInt(1095781686);
        this.b.putInt(1);
        this.b.putInt(0);
        this.b.putInt(0);
    }

    private int d() {
        return this.b.getInt(0);
    }

    private int e() {
        return this.b.getInt(4);
    }

    private int f() {
        return this.b.getInt(8);
    }

    private void a(int i) {
        this.b.putInt(8, i);
    }

    private int g() {
        return this.b.getInt(12);
    }

    private void b(int i) {
        this.b.putInt(12, i);
    }

    public synchronized void a(long j, long j2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String jSONObject2 = jSONObject.toString();
        byte[] bytes = jSONObject2.getBytes();
        int length = bytes.length + 4 + 16;
        if (length > 262144) {
            Log.w("APM-SDK", "LogItem " + jSONObject2 + " is too large. please check it.");
            if (k.d()) {
                throw new RuntimeException("LogItem is too large. please check it.");
            }
            return;
        }
        if (length > this.b.remaining()) {
            a();
        }
        this.b.putInt(bytes.length);
        this.b.putLong(j);
        this.b.putLong(j2);
        this.b.put(bytes);
        a(f() + 1);
        b(g() + length);
        if (k.d()) {
            Log.d("APM-SDK", String.format("push success: totalCount=%s, totalBytes=%s, logItem=%s,", Integer.valueOf(f()), Integer.valueOf(g()), jSONObject2));
        }
        if (this.b.position() >= 131072 || f() >= 100) {
            a();
        }
    }

    public synchronized void a() {
        int d = d();
        int e = e();
        int f = f();
        int g = g();
        if (d == 1095781686 && g > 0 && f > 0) {
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flushing: magicNumber=" + d + " version=" + e + " totalCount=" + f + " totalBytes=" + g);
            }
            long nanoTime = System.nanoTime();
            FileChannel fileChannel = null;
            boolean z = false;
            try {
                String str = System.currentTimeMillis() + "_" + UUID.randomUUID().toString();
                try {
                    if (!this.a.exists()) {
                        File parentFile = this.a.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        this.a.mkdirs();
                    }
                } catch (Throwable th) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flushDir create error.", th);
                }
                File file = new File(this.a, str + DefaultDiskStorage.FileType.TEMP);
                if (file.exists()) {
                    com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "file is exist:" + file.getName());
                }
                fileChannel = new FileOutputStream(file, false).getChannel();
                this.b.position(g + 16);
                this.b.flip();
                fileChannel.write(this.b);
                File file2 = new File(this.a, str + ".log");
                if (file.renameTo(file2)) {
                    z = true;
                } else {
                    com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "rename error" + file.getAbsolutePath());
                }
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flush to file success. flushFile=" + file2.getAbsolutePath());
                }
            } catch (Throwable th2) {
                try {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", this.a.exists() + " flush to file failed.", th2);
                } catch (Throwable unused) {
                }
            }
            com.bytedance.a.a.c.a(fileChannel);
            if (!z) {
                h();
            }
            c();
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flush cost=" + (System.nanoTime() - nanoTime));
            }
            return;
        }
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flushing: Skipped. no data to flush. reset buffer now.");
        }
        c();
    }

    private void h() {
        this.b.position(g() + 16);
        this.b.flip();
        b a = b.a(this.b);
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flush to memory success. logFile=" + a);
        }
        e.a().a(a);
    }

    public synchronized List<File> b() {
        File file = this.a;
        if (file == null) {
            return null;
        }
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.framwork.core.e.a.j.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                String name = file2.getName();
                if (j.this.a(file2)) {
                    com.bytedance.a.a.b.b(file2);
                    return false;
                }
                if (name.endsWith(".log")) {
                    return true;
                }
                if (name.endsWith(DefaultDiskStorage.FileType.TEMP)) {
                }
                return false;
            }
        });
        if (listFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            arrayList.add(file2.getName());
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.bytedance.framwork.core.e.a.j.2
            @Override // java.util.Comparator
            public /* synthetic */ int compare(String str, String str2) {
                return a((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str2, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public int a(String str, String str2) {
                return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
            }
        });
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "reportFile: parsing " + arrayList.size() + " files. fileNameList" + arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(new File(this.a, (String) ZeusTransformUtils.preCheckCast(arrayList.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(File file) {
        String name = file.getName();
        boolean z = false;
        try {
            int indexOf = name.indexOf("_");
            if (indexOf != -1 && System.currentTimeMillis() - Long.parseLong(name.substring(0, indexOf)) >= DateDef.WEEK) {
                z = true;
            }
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "fileName:" + name + " " + z);
            }
        } catch (Exception unused) {
        }
        return z;
    }
}
