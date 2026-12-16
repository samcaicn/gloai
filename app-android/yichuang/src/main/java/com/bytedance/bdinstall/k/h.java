package com.bytedance.bdinstall.k;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.au;
import com.bytedance.bdinstall.l.s;
import com.bytedance.bdinstall.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ExternalCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends d {
    private static volatile Pair<byte[], String> j;
    private static volatile Pair<String, byte[]> k;
    private final String a;
    private final Context b;
    private final boolean c;
    private final String d;
    private final String e;
    private String f;
    private volatile Map<String, String> g;
    private AtomicBoolean h;
    private String i;

    static /* synthetic */ String a(h hVar, Map map) throws JSONException {
        return hVar.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context, boolean z, String str, String str2, String str3, String str4) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = new AtomicBoolean(false);
        this.a = Environment.getExternalStorageState();
        this.f = str;
        this.c = z;
        this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = str2;
        this.e = str3;
        this.i = str4;
    }

    @Override // com.bytedance.bdinstall.k.d, com.bytedance.bdinstall.k.i
    public void a(String str, String str2) {
        g(str, str2);
    }

    private String a() {
        return this.f + "/" + this.d;
    }

    @Override // com.bytedance.bdinstall.k.d, com.bytedance.bdinstall.k.i
    public String a(String str) {
        return c(str);
    }

    @Override // com.bytedance.bdinstall.k.d
    public String[] b(String str) {
        String c = c(str);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return c.split("\n");
    }

    @Override // com.bytedance.bdinstall.k.d
    public void a(String str, String[] strArr) {
        if (str == null || strArr == null) {
            return;
        }
        a(str, TextUtils.join("\n", strArr));
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0146, code lost:
    
        if (r5 == null) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String c(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.k.h.c(java.lang.String):java.lang.String");
    }

    private Map<String, String> d(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return new ConcurrentHashMap();
        }
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> keys = jSONObject.keys();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        while (keys.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            concurrentHashMap.put(str2, (String) ZeusTransformUtils.preCheckCast(jSONObject.get(str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return concurrentHashMap;
    }

    private void g(String str, String str2) {
        if (this.g == null) {
            c((String) null);
            if (this.g == null) {
                this.g = new ConcurrentHashMap();
            }
        }
        if (au.a((String) ZeusTransformUtils.preCheckCast(this.g.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2)) {
            return;
        }
        if (TextUtils.isEmpty(str2) && this.g.containsKey(str)) {
            this.g.remove(str);
        } else if (!TextUtils.isEmpty(str2)) {
            this.g.put(str, str2);
        }
        if (this.c && this.h.compareAndSet(false, true)) {
            t.b(this.i).postDelayed(new Runnable() { // from class: com.bytedance.bdinstall.k.h.1
                @Override // java.lang.Runnable
                public void run() {
                    t.b(h.this.i, new a());
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        RandomAccessFile randomAccessFile;
        File file;
        if (!"mounted".equals(this.a)) {
            return;
        }
        FileLock fileLock = null;
        try {
            file = new File(this.f);
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
        }
        if (!file.exists() && !file.mkdirs()) {
            return;
        }
        randomAccessFile = new RandomAccessFile(new File(a()), "rwd");
        try {
            try {
                fileLock = randomAccessFile.getChannel().lock();
                byte[] f = f(str);
                randomAccessFile.setLength(0L);
                randomAccessFile.write(f);
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!ZeusTransformUtils.instanceOf(th, IOException.class)) {
                        th.printStackTrace();
                    }
                    if (fileLock != null) {
                        try {
                            fileLock.release();
                        } catch (Exception unused2) {
                        }
                    }
                    if (randomAccessFile == null) {
                        return;
                    }
                    randomAccessFile.close();
                } finally {
                }
            }
            randomAccessFile.close();
        } catch (Exception unused3) {
        }
    }

    @Override // com.bytedance.bdinstall.k.d
    public void a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.g != null) {
                this.g.remove(str);
            }
            g(str, null);
        }
        super.a(list2);
    }

    /* compiled from: ExternalCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.h.set(false);
            String str = "";
            try {
                if (h.this.g != null) {
                    h hVar = h.this;
                    str = h.a(hVar, hVar.g);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            h.this.e(str);
        }
    }

    private String a(Map<String, String> map) throws JSONException {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
        }
        return jSONObject.toString();
    }

    private String a(byte[] bArr) {
        if (j != null && Arrays.equals(bArr, (byte[]) j.first)) {
            return (String) ZeusTransformUtils.preCheckCast(j.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (k != null && Arrays.equals(bArr, (byte[]) k.second)) {
            return (String) ZeusTransformUtils.preCheckCast(k.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        String str = null;
        try {
            str = s.a(bArr, this.e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (str != null) {
            j = new Pair<>(bArr, str);
        }
        return str;
    }

    private byte[] f(String str) {
        if (k != null && au.a(str, (String) ZeusTransformUtils.preCheckCast(k.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return (byte[]) k.second;
        }
        if (j != null && au.a(str, (String) ZeusTransformUtils.preCheckCast(j.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return (byte[]) j.first;
        }
        byte[] bArr = null;
        try {
            bArr = s.a(str, this.e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (bArr != null) {
            k = new Pair<>(str, bArr);
        }
        return bArr;
    }
}
