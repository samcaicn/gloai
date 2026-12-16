package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Locale;

/* compiled from: ResizedImageCacheKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class u implements com.facebook.cache.a.d {
    private final String a;
    private final com.facebook.imagepipeline.common.d b;
    private final String c;
    private final int d;

    public u(String str, com.facebook.imagepipeline.common.d dVar, File file) {
        String str2 = (String) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = str2;
        this.b = (com.facebook.imagepipeline.common.d) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(dVar), com.facebook.imagepipeline.common.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = Long.toString(((File) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(file), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).lastModified()) + Long.toString(file.length());
        this.d = com.facebook.common.j.b.a(str2.hashCode(), dVar.hashCode(), str2.hashCode());
    }

    public String toString() {
        return String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "%s_%s_%s_%d", this.a, this.b, this.c, Integer.valueOf(this.d));
    }

    @Override // com.facebook.cache.a.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, u.class)) {
            return false;
        }
        u uVar = (u) ZeusTransformUtils.preCheckCast(obj, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.d == uVar.d && this.a.equals(uVar.a) && this.b.equals(uVar.b) && this.c.equals(uVar.c);
    }

    @Override // com.facebook.cache.a.d
    public int hashCode() {
        return this.d;
    }

    @Override // com.facebook.cache.a.d
    public String a() {
        return toString();
    }
}
