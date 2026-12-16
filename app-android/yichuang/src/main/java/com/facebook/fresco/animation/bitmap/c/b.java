package com.facebook.fresco.animation.bitmap.c;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.a.c.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: AnimatedDrawableBackendFrameRenderer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.facebook.fresco.animation.bitmap.b {
    private static final Class<?> a = b.class;
    private final com.facebook.fresco.animation.bitmap.a b;
    private com.facebook.imagepipeline.a.a.a c;
    private d d;
    private final d.a e;

    public b(com.facebook.fresco.animation.bitmap.a aVar, com.facebook.imagepipeline.a.a.a aVar2) {
        com.facebook.fresco.animation.bitmap.a aVar3 = (com.facebook.fresco.animation.bitmap.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.bitmap.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.a.a.a aVar4 = (com.facebook.imagepipeline.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.imagepipeline.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d.a aVar5 = new d.a() { // from class: com.facebook.fresco.animation.bitmap.c.b.1
            @Override // com.facebook.imagepipeline.a.c.d.a
            public void a(int i, Bitmap bitmap) {
            }

            @Override // com.facebook.imagepipeline.a.c.d.a
            @Nullable
            public com.facebook.common.g.a<Bitmap> a(int i) {
                return b.this.b.a(i);
            }
        };
        this.e = aVar5;
        this.b = aVar3;
        this.c = aVar4;
        this.d = new d(aVar4, aVar5);
    }

    @Override // com.facebook.fresco.animation.bitmap.b
    public void a(@Nullable Rect rect) {
        com.facebook.imagepipeline.a.a.a a2 = this.c.a(rect);
        if (a2 != this.c) {
            this.c = a2;
            this.d = new d(a2, this.e);
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.b
    public int a() {
        return this.c.c();
    }

    @Override // com.facebook.fresco.animation.bitmap.b
    public int b() {
        return this.c.d();
    }

    @Override // com.facebook.fresco.animation.bitmap.b
    public boolean a(int i, Bitmap bitmap) {
        try {
            this.d.a(i, bitmap);
            return true;
        } catch (IllegalStateException e) {
            com.facebook.common.d.a.b(a, e, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(i));
            return false;
        }
    }
}
