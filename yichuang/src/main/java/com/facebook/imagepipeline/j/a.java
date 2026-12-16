package com.facebook.imagepipeline.j;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.d;
import com.facebook.cache.a.i;
import com.facebook.common.internal.h;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import javax.annotation.Nullable;

/* compiled from: IterativeBoxBlurPostProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends com.facebook.imagepipeline.k.a {
    private final int a;
    private final int b;
    private d c;

    public a(int i) {
        this(3, i);
    }

    public a(int i, int i2) {
        h.a(i > 0);
        h.a(i2 > 0);
        this.a = i;
        this.b = i2;
    }

    @Override // com.facebook.imagepipeline.k.a
    public void a(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.a, this.b);
    }

    @Override // com.facebook.imagepipeline.k.a, com.facebook.imagepipeline.k.d
    @Nullable
    public d b() {
        if (this.c == null) {
            this.c = new i(String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "i%dr%d", Integer.valueOf(this.a), Integer.valueOf(this.b)));
        }
        return this.c;
    }
}
