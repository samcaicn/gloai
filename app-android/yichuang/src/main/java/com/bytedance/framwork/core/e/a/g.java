package com.bytedance.framwork.core.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LogSenderHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class g {
    private SharedPreferences a;
    private volatile boolean b;
    private ConcurrentHashMap<String, b> c;

    private g() {
        this.c = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a() {
        return a.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(byte[] bArr, int i, long j) {
        c();
        if (com.bytedance.framwork.core.e.a.a.e() == null) {
            return false;
        }
        File file = new File(com.bytedance.framwork.core.e.a.a.e(), String.format("%d%s%s%s", Long.valueOf(System.currentTimeMillis()), "_", UUID.randomUUID().toString(), ".log"));
        FileChannel fileChannel = null;
        try {
            a(file, i, j);
            fileChannel = new FileOutputStream(file).getChannel();
            fileChannel.write(ByteBuffer.wrap(bArr));
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "saveFile:" + file.getName());
            }
            return true;
        } catch (Throwable th) {
            try {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "saveFile:" + file.getName(), th);
                return false;
            } finally {
                com.bytedance.a.a.c.a(fileChannel);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(File file) {
        if (file == null) {
            return;
        }
        c();
        com.bytedance.a.a.b.b(file);
        this.c.remove(file.getName());
        SharedPreferences.Editor edit = this.a.edit();
        edit.remove(file.getName());
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized File b() {
        File e = com.bytedance.framwork.core.e.a.a.e();
        File file = null;
        if (e == null) {
            return null;
        }
        String[] list = e.list();
        if (list != null && list.length != 0) {
            List asList = Arrays.asList(list);
            Collections.sort(asList, new Comparator<String>() { // from class: com.bytedance.framwork.core.e.a.g.1
                @Override // java.util.Comparator
                public /* synthetic */ int compare(String str, String str2) {
                    return a((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str2, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public int a(String str, String str2) {
                    return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
                }
            });
            Iterator it = asList.iterator();
            b bVar = null;
            while (it.hasNext()) {
                File file2 = new File(e, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                b b2 = b(file2);
                if (b2 != null) {
                    if (k.d()) {
                        com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "list send file:" + file2.getName() + " " + b2.a + " " + b2.b + " " + System.currentTimeMillis());
                    }
                    if (b2.a > d.a().d()) {
                        a(file2);
                        com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "retry count reached top");
                    } else if (b2.a != 0 && b2.b >= System.currentTimeMillis()) {
                        if (bVar == null || bVar.b > b2.b) {
                            bVar = b2;
                            file = file2;
                        }
                    }
                }
                file = file2;
            }
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b(File file) {
        if (file == null) {
            return null;
        }
        c();
        String name = file.getName();
        if (this.c.containsKey(name)) {
            return (b) ZeusTransformUtils.preCheckCast(this.c.get(name), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (this.a.contains(name)) {
            String string = this.a.getString(name, "");
            r0 = TextUtils.isEmpty(string) ? null : b.a(string);
            if (r0 != null) {
                this.c.put(name, r0);
            }
        }
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(File file, int i, long j) {
        b bVar;
        if (file == null) {
            return;
        }
        c();
        SharedPreferences.Editor edit = this.a.edit();
        String name = file.getName();
        if (this.c.containsKey(name)) {
            bVar = (b) ZeusTransformUtils.preCheckCast(this.c.get(name), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            bVar = new b(i, j);
            this.c.put(name, bVar);
        }
        bVar.update(i, j);
        edit.putString(name, bVar.b());
        edit.commit();
    }

    private synchronized void c() {
        if (this.b) {
            return;
        }
        this.a = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("sdk_log_report_message", 0);
        this.b = true;
    }

    /* compiled from: LogSenderHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        private static final g a = new g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LogSenderHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private int a;
        private long b;

        public b(int i, long j) {
            this.a = i;
            this.b = j;
        }

        void update(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static b a(String str) {
            try {
                String[] split = str.split("_");
                if (split.length == 2) {
                    return new b(Integer.parseInt(split[0]), Long.parseLong(split[1]));
                }
                return new b(0, 0L);
            } catch (Exception e) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "parseRetryMessage " + str, e);
                return null;
            }
        }

        public int a() {
            return this.a;
        }

        public String b() {
            return this.a + "_" + this.b;
        }
    }
}
