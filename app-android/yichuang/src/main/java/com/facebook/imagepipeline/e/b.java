package com.facebook.imagepipeline.e;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.g.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: DefaultImageDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements c {
    private final c a;
    private final c b;
    private final c c;
    private final c d;
    private final com.facebook.imagepipeline.i.g e;
    private final c f;

    @Nullable
    private final Map<com.facebook.d.c, c> g;

    public static final String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append('0');
            }
            sb.append(hexString.toLowerCase());
        }
        return sb.toString();
    }

    public b(c cVar, c cVar2, c cVar3, c cVar4, com.facebook.imagepipeline.i.g gVar) {
        this((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (c) ZeusTransformUtils.wrapperContextForParams(cVar3, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (c) ZeusTransformUtils.wrapperContextForParams(cVar4, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.imagepipeline.i.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.facebook.imagepipeline.i.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public b(c cVar, c cVar2, c cVar3, c cVar4, com.facebook.imagepipeline.i.g gVar, @Nullable Map<com.facebook.d.c, c> map) {
        c cVar5 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar6 = (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar7 = (c) ZeusTransformUtils.wrapperContextForParams(cVar3, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar8 = (c) ZeusTransformUtils.wrapperContextForParams(cVar4, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.i.g gVar2 = (com.facebook.imagepipeline.i.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.facebook.imagepipeline.i.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<com.facebook.d.c, c> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = new c() { // from class: com.facebook.imagepipeline.e.b.1
            @Override // com.facebook.imagepipeline.e.c
            public com.facebook.imagepipeline.g.c a(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
                String str;
                i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.facebook.d.c k = eVar.k();
                if (k == com.facebook.d.b.a) {
                    return b.this.c(eVar, i, iVar2, bVar);
                }
                if (k == com.facebook.d.b.c) {
                    return b.this.b(eVar, i, iVar2, bVar);
                }
                if (k == com.facebook.d.b.j) {
                    return b.this.d(eVar, i, iVar2, bVar);
                }
                if (k == com.facebook.imageutils.c.b()) {
                    return b.this.e(eVar, i, iVar2, bVar);
                }
                if (k == com.facebook.d.c.a) {
                    try {
                        byte[] bArr = new byte[22];
                        com.facebook.common.internal.a.a(eVar.d(), bArr, 0, 22);
                        str = b.a(bArr);
                    } catch (Throwable unused) {
                        str = "unknow";
                    }
                    throw new a("unknown image format, errorHead: " + str, eVar);
                }
                return b.this.a(eVar, bVar);
            }
        };
        this.a = cVar5;
        this.b = cVar6;
        this.c = cVar7;
        this.d = cVar8;
        this.e = gVar2;
        this.g = map2;
    }

    @Override // com.facebook.imagepipeline.e.c
    public com.facebook.imagepipeline.g.c a(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
        c cVar;
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar.i != null) {
            return bVar.i.a(eVar, i, iVar2, bVar);
        }
        com.facebook.d.c k = eVar.k();
        if (k == null || k == com.facebook.d.c.a) {
            k = com.facebook.d.d.c(eVar.d());
            eVar.a(k);
        }
        Map<com.facebook.d.c, c> map = this.g;
        if (map != null && (cVar = (c) ZeusTransformUtils.preCheckCast(map.get(k), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return cVar.a(eVar, i, iVar2, bVar);
        }
        return this.f.a(eVar, i, iVar2, bVar);
    }

    public com.facebook.imagepipeline.g.c b(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
        c cVar;
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!bVar.f && (cVar = this.a) != null) {
            return cVar.a(eVar, i, iVar2, bVar);
        }
        return a(eVar, bVar);
    }

    public com.facebook.imagepipeline.g.d a(com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.common.b bVar) {
        com.facebook.common.g.a<Bitmap> a = this.e.a(eVar, bVar.h, (Rect) null, bVar.g);
        try {
            a(bVar.j, a);
            return new com.facebook.imagepipeline.g.d(a, com.facebook.imagepipeline.g.g.a, eVar.l(), eVar.m(), eVar.k());
        } finally {
            a.close();
        }
    }

    public com.facebook.imagepipeline.g.d c(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.g.a<Bitmap> a = this.e.a(eVar, bVar.h, null, i, bVar.g);
        try {
            a(bVar.j, a);
            return new com.facebook.imagepipeline.g.d(a, iVar2, eVar.l(), eVar.m(), eVar.k());
        } finally {
            a.close();
        }
    }

    public com.facebook.imagepipeline.g.c d(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
        return this.b.a(eVar, i, (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bVar);
    }

    public com.facebook.imagepipeline.g.c e(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
        return this.c.a(eVar, i, (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bVar);
    }

    private void a(@Nullable com.facebook.imagepipeline.m.a aVar, com.facebook.common.g.a<Bitmap> aVar2) {
        com.facebook.imagepipeline.m.a aVar3 = (com.facebook.imagepipeline.m.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.imagepipeline.m.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar3 == null) {
            return;
        }
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(aVar2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 12 && aVar3.a()) {
            bitmap.setHasAlpha(true);
        }
        aVar3.a(bitmap);
    }
}
