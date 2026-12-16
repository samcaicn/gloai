package com.facebook.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: FileBinaryResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements a {
    private final File a;

    private b(File file) {
        this.a = (File) ZeusTransformUtils.preCheckCast(h.a(file), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public File c() {
        return this.a;
    }

    @Override // com.facebook.a.a
    public InputStream a() throws IOException {
        return new FileInputStream(this.a);
    }

    @Override // com.facebook.a.a
    public long b() {
        return this.a.length();
    }

    public boolean equals(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, b.class)) {
            return false;
        }
        return this.a.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public static b a(File file) {
        if (file != null) {
            return new b(file);
        }
        return null;
    }
}
