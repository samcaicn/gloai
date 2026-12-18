package glide.g_.a.j.m.h;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import glide.g_.a.j.k.s;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: StreamGifDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i implements glide.g_.a.j.g<InputStream, GifDrawable> {
    public final List<ImageHeaderParser> a;
    public final glide.g_.a.j.g<ByteBuffer, GifDrawable> b;

    /* renamed from: c, reason: collision with root package name */
    public final glide.g_.a.j.k.x.b f1254c;

    public i(List<ImageHeaderParser> list, glide.g_.a.j.g<ByteBuffer, GifDrawable> gVar, glide.g_.a.j.k.x.b bVar) {
        this.a = list;
        this.b = gVar;
        this.f1254c = bVar;
    }

    public static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e2) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e2);
            return null;
        }
    }

    @Override // glide.g_.a.j.g
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public s<GifDrawable> b(@NonNull InputStream inputStream, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        byte[] e2 = e(inputStream);
        if (e2 == null) {
            return null;
        }
        return this.b.b(ByteBuffer.wrap(e2), i, i2, fVar);
    }

    @Override // glide.g_.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull glide.g_.a.j.f fVar) {
        return !((Boolean) fVar.c(h.b)).booleanValue() && glide.g_.a.j.b.e(this.a, inputStream, this.f1254c) == ImageHeaderParser.ImageType.GIF;
    }
}
