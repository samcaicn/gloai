package com.ss.ugc.live.barrage.cache;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BitmapProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001b\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J \u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0017J\"\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\rH\u0017J\b\u0010\u001a\u001a\u00020\u000fH\u0016J\u001c\u0010\u001b\u001a\u00020\u001c*\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/live/barrage/cache/CachedBitmapProvider;", "Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "countLimit", "", "evictInterval", "", "(IJ)V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "mainThreadHandler", "Landroid/os/Handler;", "pool", "Ljava/util/TreeSet;", "Landroid/graphics/Bitmap;", "clearCache", "", "delayedEvict", "evictLargest", "obtain", DownloadFileUtils.MODE_WRITE, "h", "config", "Landroid/graphics/Bitmap$Config;", "obtainSmallestAvailable", "recycle", "bitmap", "release", "largerThan", "", "Companion", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CachedBitmapProvider implements BitmapProvider {

    @Deprecated
    public static final a a = new a(null);
    private final TreeSet<Bitmap> b;
    private final ReentrantLock c;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f1247d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1248e;

    /* renamed from: f, reason: collision with root package name */
    private final long f1249f;

    public CachedBitmapProvider() {
        this(0, 0L, 3, null);
    }

    public CachedBitmapProvider(int i) {
        this(i, 0L, 2, null);
    }

    /* compiled from: BitmapProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "o1", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "o2", "compare"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.b.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class c<T> implements Comparator<Bitmap> {
        public static final c a = new c();

        c() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Bitmap bitmap, Bitmap bitmap2) {
            return a((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, "com.byted.broadcast.lite"), (Bitmap) ZeusTransformUtils.preCheckCast(bitmap2, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final int a(Bitmap o1, Bitmap o2) {
            if (l.a(o1, o2)) {
                return 0;
            }
            l.b(o1, "o1");
            int byteCount = o1.getByteCount();
            l.b(o2, "o2");
            int byteCount2 = byteCount - o2.getByteCount();
            if (byteCount2 == 0) {
                return -1;
            }
            return byteCount2;
        }
    }

    public CachedBitmapProvider(int i, long j) {
        this.f1248e = i;
        this.f1249f = j;
        this.b = new TreeSet<>((Comparator) ZeusTransformUtils.preCheckCast(c.a, Comparator.class, "com.byted.broadcast.lite"));
        this.c = new ReentrantLock();
        this.f1247d = new Handler(Looper.getMainLooper(), (Handler.Callback) ZeusTransformUtils.preCheckCast(new b(), Handler.Callback.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ CachedBitmapProvider(int i, long j, int i2, g gVar) {
        this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 3000L : j);
    }

    /* compiled from: BitmapProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/os/Message;", "kotlin.jvm.PlatformType", "handleMessage"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            CachedBitmapProvider.this.b();
            CachedBitmapProvider.this.a();
            return true;
        }
    }

    @Override // com.ss.ugc.live.barrage.cache.BitmapProvider
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        l.d(config, "config");
        Lock lock = (Lock) ZeusTransformUtils.preCheckCast(this.c, Lock.class, "com.byted.broadcast.lite");
        lock.lock();
        try {
            Bitmap b2 = b(i, i2, config);
            if (b2 == null) {
                b2 = SimpleBitmapProvider.a.a(i, i2, config);
            }
            return b2;
        } finally {
            lock.unlock();
        }
    }

    @Override // com.ss.ugc.live.barrage.cache.BitmapProvider
    public void a(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        Lock lock = (Lock) ZeusTransformUtils.preCheckCast(this.c, Lock.class, "com.byted.broadcast.lite");
        lock.lock();
        try {
            this.b.add(bitmap);
            if (this.b.size() > this.f1248e) {
                Iterator<Bitmap> it = this.b.iterator();
                ((Bitmap) ZeusTransformUtils.preCheckCast(it.next(), Bitmap.class, "com.byted.broadcast.lite")).recycle();
                it.remove();
            }
            a();
            ab abVar = ab.a;
        } finally {
            lock.unlock();
        }
    }

    private final Bitmap b(int i, int i2, Bitmap.Config config) {
        Iterator<Bitmap> it = this.b.iterator();
        l.b(it, "pool.iterator()");
        while (it.hasNext()) {
            Bitmap next = it.next();
            l.b(next, "iterator.next()");
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(next, Bitmap.class, "com.byted.broadcast.lite");
            if (a(bitmap, i, i2) && bitmap.getConfig() == config) {
                it.remove();
                bitmap.eraseColor(0);
                return bitmap;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        Lock lock = (Lock) ZeusTransformUtils.preCheckCast(this.c, Lock.class, "com.byted.broadcast.lite");
        lock.lock();
        try {
            this.f1247d.removeMessages(1);
            if (this.b.isEmpty()) {
                return;
            }
            this.f1247d.sendEmptyMessageDelayed(1, this.f1249f);
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Lock lock = (Lock) ZeusTransformUtils.preCheckCast(this.c, Lock.class, "com.byted.broadcast.lite");
        lock.lock();
        try {
            Iterator<Bitmap> descendingIterator = this.b.descendingIterator();
            if (!descendingIterator.hasNext()) {
                descendingIterator = null;
            }
            if (descendingIterator != null) {
                ((Bitmap) ZeusTransformUtils.preCheckCast(descendingIterator.next(), Bitmap.class, "com.byted.broadcast.lite")).recycle();
                if (descendingIterator != null) {
                    descendingIterator.remove();
                    ab abVar = ab.a;
                }
            }
        } finally {
            lock.unlock();
        }
    }

    private final boolean a(Bitmap bitmap, int i, int i2) {
        return bitmap.getWidth() >= i && bitmap.getHeight() >= i2;
    }

    /* compiled from: BitmapProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/live/barrage/cache/CachedBitmapProvider$Companion;", "", "()V", "MSG_EVICT", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
