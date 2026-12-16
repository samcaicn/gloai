package com.facebook.imagepipeline.nativecode;

import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebpTranscoderImpl implements e {
    private static native void nativeTranscodeWebpToJpeg(InputStream inputStream, OutputStream outputStream, int i) throws IOException;

    private static native void nativeTranscodeWebpToPng(InputStream inputStream, OutputStream outputStream) throws IOException;

    @Override // com.facebook.imagepipeline.nativecode.e
    public boolean a(com.facebook.d.c cVar) {
        if (cVar == com.facebook.d.b.f) {
            return Build.VERSION.SDK_INT >= 14;
        }
        if (cVar == com.facebook.d.b.g || cVar == com.facebook.d.b.h || cVar == com.facebook.d.b.i) {
            return com.facebook.common.k.c.c;
        }
        if (cVar == com.facebook.d.b.j) {
            return false;
        }
        throw new IllegalArgumentException("Image format is not a WebP.");
    }

    @Override // com.facebook.imagepipeline.nativecode.e
    public void a(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        d.a();
        nativeTranscodeWebpToJpeg((InputStream) ZeusTransformUtils.preCheckCast(h.a(inputStream), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (OutputStream) ZeusTransformUtils.preCheckCast(h.a(outputStream), OutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    @Override // com.facebook.imagepipeline.nativecode.e
    public void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        d.a();
        nativeTranscodeWebpToPng((InputStream) ZeusTransformUtils.preCheckCast(h.a(inputStream), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (OutputStream) ZeusTransformUtils.preCheckCast(h.a(outputStream), OutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
