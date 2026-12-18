package com.facebook.imagepipeline.i;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.MemoryFile;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h_;
import com.facebook.common.f.j_;
import com.facebook.common.internal.m;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* compiled from: GingerbreadPurgeableDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends DalvikPurgeableDecoder {
    private static Method b;

    @Nullable
    private final com.facebook.common.k.b c = com.facebook.common.k.c.a();

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public Bitmap a(com.facebook.common.g.a<h> aVar, BitmapFactory.Options options) {
        return a(aVar, ((h) ZeusTransformUtils.preCheckCast(aVar.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), (byte[]) null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public Bitmap a(com.facebook.common.g.a<h> aVar, int i, BitmapFactory.Options options) {
        return a(aVar, i, a(aVar, i) ? null : a, options);
    }

    private static MemoryFile a(com.facebook.common.g.a<h> aVar, int i, @Nullable byte[] bArr) throws IOException {
        OutputStream outputStream;
        com.facebook.common.i.a aVar2;
        j jVar = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i);
        memoryFile.allowPurging(false);
        try {
            j jVar2 = new j((h) ZeusTransformUtils.preCheckCast(aVar.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            try {
                aVar2 = new com.facebook.common.i.a(jVar2, i);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    com.facebook.common.internal.a.a(aVar2, outputStream2);
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i, bArr.length);
                    }
                    com.facebook.common.g.a.c(aVar);
                    com.facebook.common.internal.b.a(jVar2);
                    com.facebook.common.internal.b.a(aVar2);
                    com.facebook.common.internal.b.a(outputStream2, true);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    jVar = jVar2;
                    com.facebook.common.g.a.c(aVar);
                    com.facebook.common.internal.b.a(jVar);
                    com.facebook.common.internal.b.a(aVar2);
                    com.facebook.common.internal.b.a(outputStream, true);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                aVar2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            aVar2 = null;
        }
    }

    private synchronized Method a() {
        if (b == null) {
            try {
                b = MemoryFile.class.getDeclaredMethod("getFileDescriptor", new Class[0]);
            } catch (Exception e) {
                throw m.b(e);
            }
        }
        return b;
    }

    private FileDescriptor a(MemoryFile memoryFile) {
        try {
            return (FileDescriptor) ZeusTransformUtils.preCheckCast(a().invoke(memoryFile, new Object[0]), FileDescriptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            throw m.b(e);
        }
    }

    private Bitmap a(com.facebook.common.g.a<h> aVar, int i, byte[] bArr, BitmapFactory.Options options) {
        MemoryFile a;
        MemoryFile memoryFile = null;
        try {
            try {
                a = a(aVar, i, bArr);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            FileDescriptor a2 = a(a);
            com.facebook.common.k.b bVar = this.c;
            if (bVar != null) {
                Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(bVar.a(a2, (Rect) null, options), "BitmapFactory returned null"), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (a != null) {
                    a.close();
                }
                return bitmap;
            }
            throw new IllegalStateException("WebpBitmapFactory is null");
        } catch (IOException e2) {
            e = e2;
            memoryFile = a;
            throw m.b(e);
        } catch (Throwable th2) {
            th = th2;
            memoryFile = a;
            if (memoryFile != null) {
                memoryFile.close();
            }
            throw th;
        }
    }
}
