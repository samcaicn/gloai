package glide.g_.a.j.m.d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import glide.g_.a.j.m.d.q;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* compiled from: Downsampler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k {

    /* renamed from: f, reason: collision with root package name */
    public static final glide.g_.a.j.e<DecodeFormat> f1225f = glide.g_.a.j.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
    public static final glide.g_.a.j.e<PreferredColorSpace> g = glide.g_.a.j.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);
    public static final glide.g_.a.j.e<Boolean> h = glide.g_.a.j.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", (Boolean.FALSE));
    public static final glide.g_.a.j.e<Boolean> i = glide.g_.a.j.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", (Boolean.FALSE));
    public static final Set<String> j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
    public static final b k = new a();
    public static final Set<ImageHeaderParser.ImageType> l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
    public static final Queue<BitmapFactory.Options> m = glide.g_.a.p.j.e(0);
    public final glide.g_.a.j.k.x.e a;
    public final DisplayMetrics b;

    /* renamed from: c, reason: collision with root package name */
    public final glide.g_.a.j.k.x.b f1226c;

    /* renamed from: d, reason: collision with root package name */
    public final List<ImageHeaderParser> f1227d;

    /* renamed from: e, reason: collision with root package name */
    public final p f1228e = p.a();

    /* compiled from: Downsampler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements b {
        @Override // glide.g_.a.j.m.d.k.b
        public void a(glide.g_.a.j.k.x.e eVar, Bitmap bitmap) {
        }

        @Override // glide.g_.a.j.m.d.k.b
        public void b() {
        }
    }

    /* compiled from: Downsampler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        void a(glide.g_.a.j.k.x.e eVar, Bitmap bitmap);

        void b();
    }

    public k(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, glide.g_.a.j.k.x.e eVar, glide.g_.a.j.k.x.b bVar) {
        this.f1227d = list;
        glide.g_.a.p.i.d(displayMetrics);
        this.b = displayMetrics;
        glide.g_.a.p.i.d(eVar);
        this.a = eVar;
        glide.g_.a.p.i.d(bVar);
        this.f1226c = bVar;
    }

    public static int a(double d2) {
        return x((d2 / (r1 / r0)) * x(l(d2) * d2));
    }

    public static void c(ImageHeaderParser.ImageType imageType, q qVar, b bVar, glide.g_.a.j.k.x.e eVar, DownsampleStrategy downsampleStrategy, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) {
        int i7;
        int i8;
        int min;
        int i9;
        int floor;
        double floor2;
        int i10;
        if (i3 > 0 && i4 > 0) {
            if (r(i2)) {
                i8 = i3;
                i7 = i4;
            } else {
                i7 = i3;
                i8 = i4;
            }
            float b2 = downsampleStrategy.b(i7, i8, i5, i6);
            if (b2 > 0.0f) {
                DownsampleStrategy.SampleSizeRounding a2 = downsampleStrategy.a(i7, i8, i5, i6);
                if (a2 != null) {
                    float f2 = i7;
                    float f3 = i8;
                    int x = i7 / x(b2 * f2);
                    int x2 = i8 / x(b2 * f3);
                    DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
                    if (a2 == sampleSizeRounding) {
                        min = Math.max(x, x2);
                    } else {
                        min = Math.min(x, x2);
                    }
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 > 23 || !j.contains(options.outMimeType)) {
                        int max = Math.max(1, Integer.highestOneBit(min));
                        if (a2 == sampleSizeRounding && max < 1.0f / b2) {
                            max <<= 1;
                        }
                        i9 = max;
                    } else {
                        i9 = 1;
                    }
                    options.inSampleSize = i9;
                    if (imageType == ImageHeaderParser.ImageType.JPEG) {
                        float min2 = Math.min(i9, 8);
                        floor = (int) Math.ceil(f2 / min2);
                        i10 = (int) Math.ceil(f3 / min2);
                        int i12 = i9 / 8;
                        if (i12 > 0) {
                            floor /= i12;
                            i10 /= i12;
                        }
                    } else {
                        if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                            if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                                if (i11 >= 24) {
                                    float f4 = i9;
                                    floor = Math.round(f2 / f4);
                                    i10 = Math.round(f3 / f4);
                                } else {
                                    float f5 = i9;
                                    floor = (int) Math.floor(f2 / f5);
                                    floor2 = Math.floor(f3 / f5);
                                }
                            } else if (i7 % i9 == 0 && i8 % i9 == 0) {
                                floor = i7 / i9;
                                i10 = i8 / i9;
                            } else {
                                int[] m2 = m(qVar, options, bVar, eVar);
                                floor = m2[0];
                                i10 = m2[1];
                            }
                        } else {
                            float f6 = i9;
                            floor = (int) Math.floor(f2 / f6);
                            floor2 = Math.floor(f3 / f6);
                        }
                        i10 = (int) floor2;
                    }
                    double b3 = downsampleStrategy.b(floor, i10, i5, i6);
                    if (i11 >= 19) {
                        options.inTargetDensity = a(b3);
                        options.inDensity = l(b3);
                    }
                    if (s(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculate scaling, source: [" + i3 + "x" + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + "x" + i6 + "], power of two scaled: [" + floor + "x" + i10 + "], exact scale factor: " + b2 + ", power of 2 sample size: " + i9 + ", adjusted scale factor: " + b3 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + b2 + " from: " + downsampleStrategy + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        if (Log.isLoggable("Downsampler", 3)) {
            Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i5 + "x" + i6 + "]");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap i(glide.g_.a.j.m.d.q r5, android.graphics.BitmapFactory.Options r6, glide.g_.a.j.m.d.k.b r7, glide.g_.a.j.k.x.e r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.b()
            r5.c()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = glide.g_.a.j.m.d.x.h()
            r4.lock()
            android.graphics.Bitmap r5 = r5.b(r6)     // Catch: java.lang.Throwable -> L25 java.lang.IllegalArgumentException -> L27
            java.util.concurrent.locks.Lock r6 = glide.g_.a.j.m.d.x.h()
            r6.unlock()
            return r5
        L25:
            r5 = move-exception
            goto L50
        L27:
            r4 = move-exception
            java.io.IOException r1 = u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L25
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L38
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L25
        L38:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L4f
            r8.c(r0)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            android.graphics.Bitmap r5 = i(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            java.util.concurrent.locks.Lock r6 = glide.g_.a.j.m.d.x.h()
            r6.unlock()
            return r5
        L4e:
            throw r1     // Catch: java.lang.Throwable -> L25
        L4f:
            throw r1     // Catch: java.lang.Throwable -> L25
        L50:
            java.util.concurrent.locks.Lock r6 = glide.g_.a.j.m.d.x.h()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.g_.a.j.m.d.k.i(glide.g_.a.j.m.d.q, android.graphics.BitmapFactory$Options, glide.g_.a.j.m.d.k$b, glide.g_.a.j.k.x.e):android.graphics.Bitmap");
    }

    @Nullable
    @TargetApi(19)
    public static String j(Bitmap bitmap) {
        String str;
        if (bitmap == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            str = " (" + bitmap.getAllocationByteCount() + ")";
        } else {
            str = BuildConfig.FLAVOR;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + str;
    }

    public static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options poll;
        synchronized (k.class) {
            Queue<BitmapFactory.Options> queue = m;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                w(poll);
            }
        }
        return poll;
    }

    public static int l(double d2) {
        if (d2 > 1.0d) {
            d2 = 1.0d / d2;
        }
        return (int) Math.round(d2 * 2.147483647E9d);
    }

    public static int[] m(q qVar, BitmapFactory.Options options, b bVar, glide.g_.a.j.k.x.e eVar) {
        options.inJustDecodeBounds = true;
        i(qVar, options, bVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    public static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static boolean s(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    public static void t(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + n(options) + " for [" + i4 + "x" + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + glide.g_.a.p.e.a(j2));
    }

    public static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    public static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = m;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int x(double d2) {
        return (int) (d2 + 0.5d);
    }

    @TargetApi(26)
    public static void y(BitmapFactory.Options options, glide.g_.a.j.k.x.e eVar, int i2, int i3) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = eVar.e(i2, i3, config);
    }

    public final void b(q qVar, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        if (this.f1228e.e(i2, i3, options, z, z2)) {
            return;
        }
        if (decodeFormat != DecodeFormat.PREFER_ARGB_8888 && Build.VERSION.SDK_INT != 16) {
            boolean z3 = false;
            try {
                z3 = qVar.d().hasAlpha();
            } catch (IOException e2) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e2);
                }
            }
            Bitmap.Config config = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            options.inPreferredConfig = config;
            if (config == Bitmap.Config.RGB_565) {
                options.inDither = true;
                return;
            }
            return;
        }
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    @RequiresApi(21)
    public glide.g_.a.j.k.s<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, glide.g_.a.j.f fVar) {
        return e(new q.b(parcelFileDescriptor, this.f1227d, this.f1226c), i2, i3, fVar, k);
    }

    public final glide.g_.a.j.k.s<Bitmap> e(q qVar, int i2, int i3, glide.g_.a.j.f fVar, b bVar) {
        byte[] bArr = (byte[]) this.f1226c.e(65536, byte[].class);
        BitmapFactory.Options k2 = k();
        k2.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) fVar.c(f1225f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) fVar.c(g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) fVar.c(DownsampleStrategy.f);
        boolean booleanValue = ((Boolean) fVar.c(h)).booleanValue();
        glide.g_.a.j.e<Boolean> eVar = i;
        try {
            return e.d(h(qVar, k2, downsampleStrategy, decodeFormat, preferredColorSpace, fVar.c(eVar) != null && ((Boolean) fVar.c(eVar)).booleanValue(), i2, i3, booleanValue, bVar), this.a);
        } finally {
            v(k2);
            this.f1226c.d(bArr);
        }
    }

    public glide.g_.a.j.k.s<Bitmap> f(InputStream inputStream, int i2, int i3, glide.g_.a.j.f fVar) {
        return g(inputStream, i2, i3, fVar, k);
    }

    public glide.g_.a.j.k.s<Bitmap> g(InputStream inputStream, int i2, int i3, glide.g_.a.j.f fVar, b bVar) {
        return e(new q.a(inputStream, this.f1227d, this.f1226c), i2, i3, fVar, bVar);
    }

    public final Bitmap h(q qVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, b bVar) {
        int i4;
        int i5;
        int i6;
        k kVar;
        int round;
        int round2;
        int i7;
        ColorSpace colorSpace;
        long b2 = glide.g_.a.p.e.b();
        int[] m2 = m(qVar, options, bVar, this.a);
        boolean z3 = false;
        int i8 = m2[0];
        int i9 = m2[1];
        String str = options.outMimeType;
        boolean z4 = (i8 == -1 || i9 == -1) ? false : z;
        int a2 = qVar.a();
        int i10 = x.i(a2);
        boolean l2 = x.l(a2);
        if (i2 == Integer.MIN_VALUE) {
            i4 = i3;
            i5 = r(i10) ? i9 : i8;
        } else {
            i4 = i3;
            i5 = i2;
        }
        if (i4 == Integer.MIN_VALUE) {
            i6 = r(i10) ? i8 : i9;
        } else {
            i6 = i4;
        }
        ImageHeaderParser.ImageType d2 = qVar.d();
        c(d2, qVar, bVar, this.a, downsampleStrategy, i10, i8, i9, i5, i6, options);
        b(qVar, decodeFormat, z4, l2, options, i5, i6);
        int i11 = Build.VERSION.SDK_INT;
        boolean z5 = i11 >= 19;
        if (options.inSampleSize == 1 || z5) {
            kVar = this;
            if (kVar.z(d2)) {
                if (i8 < 0 || i9 < 0 || !z2 || !z5) {
                    float f2 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                    int i12 = options.inSampleSize;
                    float f3 = i12;
                    float f4 = f2;
                    int ceil = (int) Math.ceil(i8 / f3);
                    int ceil2 = (int) Math.ceil(i9 / f3);
                    round = Math.round(ceil * f4);
                    round2 = Math.round(ceil2 * f4);
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculated target [" + round + "x" + round2 + "] for source [" + i8 + "x" + i9 + "], sampleSize: " + i12 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f4);
                    }
                } else {
                    round = i5;
                    round2 = i6;
                }
                if (round > 0 && round2 > 0) {
                    y(options, kVar.a, round, round2);
                }
            }
        } else {
            kVar = this;
        }
        if (i11 >= 28) {
            if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) {
                z3 = true;
            }
            options.inPreferredColorSpace = ColorSpace.get(z3 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else if (i11 >= 26) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap i13 = i(qVar, options, bVar, kVar.a);
        bVar.a(kVar.a, i13);
        if (Log.isLoggable("Downsampler", 2)) {
            i7 = a2;
            t(i8, i9, str, options, i13, i2, i3, b2);
        } else {
            i7 = a2;
        }
        Bitmap bitmap = null;
        if (i13 != null) {
            i13.setDensity(kVar.b.densityDpi);
            bitmap = x.m(kVar.a, i13, i7);
            if (!i13.equals(bitmap)) {
                kVar.a.c(i13);
            }
        }
        return bitmap;
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return glide.g_.a.j.j.m.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    public final boolean z(ImageHeaderParser.ImageType imageType) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return l.contains(imageType);
    }
}
