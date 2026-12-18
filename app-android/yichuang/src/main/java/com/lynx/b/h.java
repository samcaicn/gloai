package com.lynx.b;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.BlurUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageLoaderInitializer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    private static g a;
    private static a b;
    private static d c;
    private static c d;

    public static g a() {
        final Class forName;
        g gVar = a;
        if (gVar != null) {
            return gVar;
        }
        try {
            try {
                forName = ZeusTransformUtils.forName("com.lynx.fresco.FrescoImageLoader", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (ClassNotFoundException unused) {
                forName = ZeusTransformUtils.forName("com.lynx.glide.GlideImageLoader", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            g gVar2 = new g() { // from class: com.lynx.b.h.1
                @Override // com.lynx.b.g
                public f a() {
                    try {
                        return (f) ZeusTransformUtils.preCheckCast(forName.newInstance(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    } catch (Exception e) {
                        throw new RuntimeException("instance lynx ImageLoader failed", e);
                    }
                }
            };
            a = gVar2;
            return gVar2;
        } catch (ClassNotFoundException unused2) {
            throw new RuntimeException("can not find lynx ImageLoader!");
        }
    }

    public static a b() {
        Class forName;
        a aVar = b;
        if (aVar != null) {
            return aVar;
        }
        try {
            try {
                forName = ZeusTransformUtils.forName("com.lynx.fresco.FrescoBitmapPool", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (ClassNotFoundException unused) {
                forName = ZeusTransformUtils.forName("com.lynx.glide.GlideBitmapPool", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            try {
                a aVar2 = (a) ZeusTransformUtils.preCheckCast(forName.newInstance(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                b = aVar2;
                return aVar2;
            } catch (Exception e) {
                throw new RuntimeException("instance lynx BitmapCache failed", e);
            }
        } catch (ClassNotFoundException unused2) {
            throw new RuntimeException("can not find lynx BitmapCache!");
        }
    }

    public static d c() {
        d dVar = c;
        if (dVar != null) {
            return dVar;
        }
        try {
            try {
                d dVar2 = (d) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.lynx.fresco.FrescoImageConverter", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                c = dVar2;
                return dVar2;
            } catch (Exception e) {
                throw new RuntimeException("instance lynx ImageConverter failed", e);
            }
        } catch (ClassNotFoundException unused) {
            d dVar3 = new d() { // from class: com.lynx.b.h.2
                @Override // com.lynx.b.d
                public com.lynx.d.b<Bitmap> convert(Object obj) {
                    LLog.d("Image", "fall back converter");
                    return null;
                }
            };
            c = dVar3;
            return dVar3;
        }
    }

    public static c d() {
        c cVar = d;
        if (cVar != null) {
            return cVar;
        }
        try {
            d = (c) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.lynx.fresco.FrescoBlur", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            LLog.d("Image", "get FrescoBlur failed, use default, " + e.getMessage());
            d = new c() { // from class: com.lynx.b.h.3
                @Override // com.lynx.b.c
                public void blur(Bitmap bitmap, int i) {
                    BlurUtils.iterativeBoxBlur(bitmap, i);
                }
            };
        }
        return d;
    }
}
