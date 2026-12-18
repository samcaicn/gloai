package com.facebook.imagepipeline.nativecode;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.producers.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NativeJpegTranscoder implements com.facebook.imagepipeline.transcoder.b {
    private boolean a;
    private int b;
    private boolean c;

    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @Override // com.facebook.imagepipeline.transcoder.b
    public String getIdentifier() {
        return "NativeJpegTranscoder";
    }

    static {
        a.a();
    }

    public NativeJpegTranscoder(boolean z, int i, boolean z2) {
        this.a = z;
        this.b = i;
        this.c = z2;
    }

    @Override // com.facebook.imagepipeline.transcoder.b
    public boolean a(com.facebook.imagepipeline.g.e eVar, @Nullable RotationOptions rotationOptions, @Nullable com.facebook.imagepipeline.common.d dVar) {
        if (rotationOptions == null) {
            rotationOptions = RotationOptions.a();
        }
        return com.facebook.imagepipeline.transcoder.d.a(rotationOptions, dVar, eVar, this.a) < 8;
    }

    @Override // com.facebook.imagepipeline.transcoder.b
    public boolean a(com.facebook.d.c cVar) {
        return cVar == com.facebook.d.b.a;
    }

    @Override // com.facebook.imagepipeline.transcoder.b
    public com.facebook.imagepipeline.transcoder.a a(com.facebook.imagepipeline.g.e eVar, OutputStream outputStream, @Nullable RotationOptions rotationOptions, @Nullable com.facebook.imagepipeline.common.d dVar, @Nullable com.facebook.d.c cVar, @Nullable Integer num) throws IOException {
        if (num == null) {
            num = 85;
        }
        if (rotationOptions == null) {
            rotationOptions = RotationOptions.a();
        }
        int a = p.a(rotationOptions, dVar, eVar, this.b);
        try {
            int a2 = com.facebook.imagepipeline.transcoder.d.a(rotationOptions, dVar, eVar, this.a);
            int c = com.facebook.imagepipeline.transcoder.d.c(a);
            if (this.c) {
                a2 = c;
            }
            InputStream d = eVar.d();
            if (com.facebook.imagepipeline.transcoder.d.a_.contains(Integer.valueOf(eVar.m()))) {
                b(d, outputStream, com.facebook.imagepipeline.transcoder.d.b(rotationOptions, eVar), a2, num.intValue());
            } else {
                a(d, outputStream, com.facebook.imagepipeline.transcoder.d.a(rotationOptions, eVar), a2, num.intValue());
            }
            com.facebook.common.internal.b.a(d);
            return new com.facebook.imagepipeline.transcoder.a(a != 1 ? 0 : 1);
        } catch (Throwable th) {
            com.facebook.common.internal.b.a(null);
            throw th;
        }
    }

    public static void a(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException {
        h.a(i2 >= 1);
        h.a(i2 <= 16);
        h.a(i3 >= 0);
        h.a(i3 <= 100);
        h.a(com.facebook.imagepipeline.transcoder.d.a(i));
        h.a((i2 == 8 && i == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) ZeusTransformUtils.preCheckCast(h.a(inputStream), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (OutputStream) ZeusTransformUtils.preCheckCast(h.a(outputStream), OutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2, i3);
    }

    public static void b(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException {
        h.a(i2 >= 1);
        h.a(i2 <= 16);
        h.a(i3 >= 0);
        h.a(i3 <= 100);
        h.a(com.facebook.imagepipeline.transcoder.d.b(i));
        h.a((i2 == 8 && i == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) ZeusTransformUtils.preCheckCast(h.a(inputStream), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (OutputStream) ZeusTransformUtils.preCheckCast(h.a(outputStream), OutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2, i3);
    }
}
