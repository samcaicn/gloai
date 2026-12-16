package com.facebook.imagepipeline.transcoder;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: MultiImageTranscoderFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements c {
    private final int a;
    private final boolean b;

    @Nullable
    private final c c;

    @Nullable
    private final Integer d;

    public e(int i, boolean z, @Nullable c cVar, @Nullable Integer num) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = i;
        this.b = z;
        this.c = cVar2;
        this.d = num;
    }

    @Override // com.facebook.imagepipeline.transcoder.c
    public b a(com.facebook.d.c cVar, boolean z) {
        b b = b(cVar, z);
        if (b == null) {
            b = e(cVar, z);
        }
        if (b == null) {
            b = c(cVar, z);
        }
        return b == null ? d(cVar, z) : b;
    }

    @Nullable
    private b b(com.facebook.d.c cVar, boolean z) {
        c cVar2 = this.c;
        if (cVar2 == null) {
            return null;
        }
        return cVar2.a(cVar, z);
    }

    @Nullable
    private b c(com.facebook.d.c cVar, boolean z) {
        return new com.facebook.imagepipeline.nativecode.c(this.a, this.b).a(cVar, z);
    }

    private b d(com.facebook.d.c cVar, boolean z) {
        return new g(this.a).a(cVar, z);
    }

    @Nullable
    private b e(com.facebook.d.c cVar, boolean z) {
        Integer num = this.d;
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return c(cVar, z);
        }
        if (intValue == 1) {
            return d(cVar, z);
        }
        throw new IllegalArgumentException("Invalid ImageTranscoderType");
    }
}
