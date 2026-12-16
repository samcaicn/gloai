package com.facebook.soloader;

import android.os.StrictMode;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: DirectorySoSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends q {
    protected final File a;
    protected final int b;
    protected final List<String> c;

    public d(File file, int i) {
        this(file, i, new String[0]);
    }

    public d(File file, int i, String[] strArr) {
        this.a = file;
        this.b = i;
        this.c = Arrays.asList(strArr);
    }

    @Override // com.facebook.soloader.q
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return a(str, i, this.a, threadPolicy);
    }

    public int a(String str, int i, File file, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (p.b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        if (this.c.contains(str)) {
            Log.d("SoLoader", str + " is on the denyList, skip loading from " + file.getCanonicalPath());
            return 0;
        }
        File a = a(str);
        if (a == null) {
            Log.v("SoLoader", str + " not found on " + file.getCanonicalPath());
            return 0;
        }
        Log.d("SoLoader", str + " found on " + file.getCanonicalPath());
        if ((i & 1) != 0 && (this.b & 2) != 0) {
            Log.d("SoLoader", str + " loaded implicitly");
            return 2;
        }
        e eVar = null;
        boolean z = (this.b & 1) != 0;
        boolean equals = a.getName().equals(str);
        if (z || !equals) {
            try {
                eVar = a(a);
            } catch (Throwable th) {
                if (eVar != null) {
                    eVar.close();
                }
                throw th;
            }
        }
        if (z) {
            a(str, eVar, i, threadPolicy);
        } else {
            Log.d("SoLoader", "Not resolving dependencies for " + str);
        }
        try {
            if (equals) {
                p.b.a(a.getAbsolutePath(), i);
            } else {
                p.b.a(a.getAbsolutePath(), eVar, i);
            }
            if (eVar != null) {
                eVar.close();
            }
            return 1;
        } catch (UnsatisfiedLinkError e) {
            if (e.getMessage().contains("bad ELF magic")) {
                Log.d("SoLoader", "Corrupted lib file detected");
                if (eVar != null) {
                    eVar.close();
                }
                return 3;
            }
            throw e;
        }
    }

    @Override // com.facebook.soloader.q
    @Nullable
    public File a(String str) throws IOException {
        File file = new File(this.a, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    private void a(String str, e eVar, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        String[] a = a(str, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Log.d("SoLoader", "Loading " + str + "'s dependencies: " + Arrays.toString(a));
        for (String str2 : a) {
            if (!str2.startsWith("/")) {
                p.a(str2, i | 1, threadPolicy);
            }
        }
    }

    public e a(File file) throws IOException {
        return new f(file);
    }

    public String[] a(String str, e eVar) throws IOException {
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

    @Override // com.facebook.soloader.q
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.a.getName();
        }
        return getClass().getName() + "[root = " + name + " flags = " + this.b + ']';
    }
}
