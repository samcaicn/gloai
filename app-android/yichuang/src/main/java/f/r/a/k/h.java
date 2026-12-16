package f.r.a.k;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseLongArray;
import f.r.a.k.f;
import f.r.a.k.h;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MicRecorder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class h implements g {
    public final e a;
    public final HandlerThread b;
    public b c;
    public AudioRecord d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f365f;
    public f.b i;
    public a j;
    public int k;
    public int g = 2;
    public AtomicBoolean h = new AtomicBoolean(false);
    public SparseLongArray l = new SparseLongArray(2);

    /* compiled from: MicRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a extends Handler {
        public f.b a;

        public a(Looper looper, f.b bVar) {
            super(looper);
            this.a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public /* synthetic */ void b(g gVar, Exception exc) {
            f.b bVar = this.a;
            if (bVar != null) {
                bVar.a(gVar, exc);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public /* synthetic */ void d(f fVar, int i, MediaCodec.BufferInfo bufferInfo) {
            f.b bVar = this.a;
            if (bVar != null) {
                bVar.c(fVar, i, bufferInfo);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public /* synthetic */ void f(f fVar, MediaFormat mediaFormat) {
            f.b bVar = this.a;
            if (bVar != null) {
                bVar.d(fVar, mediaFormat);
            }
        }

        public void g(final g gVar, final Exception exc) {
            Message.obtain(this, new Runnable() { // from class: f.r.a.k.c
                @Override // java.lang.Runnable
                public final void run() {
                    h.a.this.b(gVar, exc);
                }
            }).sendToTarget();
        }

        public void h(final f fVar, final int i, final MediaCodec.BufferInfo bufferInfo) {
            Message.obtain(this, new Runnable() { // from class: f.r.a.k.b
                @Override // java.lang.Runnable
                public final void run() {
                    h.a.this.d(fVar, i, bufferInfo);
                }
            }).sendToTarget();
        }

        public void i(final f fVar, final MediaFormat mediaFormat) {
            Message.obtain(this, new Runnable() { // from class: f.r.a.k.a
                @Override // java.lang.Runnable
                public final void run() {
                    h.a.this.f(fVar, mediaFormat);
                }
            }).sendToTarget();
        }
    }

    /* compiled from: MicRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Handler {
        public LinkedList<MediaCodec.BufferInfo> a;
        public LinkedList<Integer> b;
        public int c;

        /* compiled from: MicRecorder.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements AudioRecord.OnRecordPositionUpdateListener {
            public a(b bVar) {
            }

            @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
            public void onMarkerReached(AudioRecord audioRecord) {
            }

            @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
            public void onPeriodicNotification(AudioRecord audioRecord) {
            }
        }

        public b(Looper looper) {
            super(looper);
            this.a = new LinkedList<>();
            this.b = new LinkedList<>();
            this.c = 2048000 / h.this.e;
        }

        public final void a() {
            while (!h.this.h.get()) {
                MediaCodec.BufferInfo poll = this.a.poll();
                if (poll == null) {
                    poll = new MediaCodec.BufferInfo();
                }
                int dequeueOutputBuffer = h.this.a.d().dequeueOutputBuffer(poll, 1L);
                if (dequeueOutputBuffer == -2) {
                    h.this.j.i(h.this.a, h.this.a.d().getOutputFormat());
                }
                if (dequeueOutputBuffer < 0) {
                    poll.set(0, 0, 0L, 0);
                    this.a.offer(poll);
                    return;
                } else {
                    this.b.offer(Integer.valueOf(dequeueOutputBuffer));
                    h.this.j.h(h.this.a, dequeueOutputBuffer, poll);
                }
            }
        }

        public final int b() {
            return h.this.a.d().dequeueInputBuffer(0L);
        }

        public final void c() {
            if (this.b.size() > 1 || h.this.h.get()) {
                return;
            }
            removeMessages(1);
            sendEmptyMessageDelayed(1, 0L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                AudioRecord l = h.l(h.this.e, h.this.f365f, h.this.g);
                if (l == null) {
                    Log.e("MicRecorder", "create audio record failure");
                    h.this.j.g(h.this, new IllegalArgumentException());
                    return;
                }
                l.setRecordPositionUpdateListener(new a(this));
                l.startRecording();
                h.this.d = l;
                try {
                    h.this.a.h();
                } catch (Exception e) {
                    h.this.j.g(h.this, e);
                    return;
                }
            } else if (i != 1) {
                if (i == 2) {
                    a();
                    c();
                    return;
                }
                if (i == 3) {
                    h.this.a.k(message.arg1);
                    this.b.poll();
                    c();
                    return;
                } else if (i == 4) {
                    if (h.this.d != null) {
                        h.this.d.stop();
                    }
                    h.this.a.m();
                    return;
                } else {
                    if (i != 5) {
                        return;
                    }
                    if (h.this.d != null) {
                        h.this.d.release();
                        h.this.d = null;
                    }
                    h.this.a.j();
                    return;
                }
            }
            if (h.this.h.get()) {
                return;
            }
            int b = b();
            if (b >= 0) {
                h.this.m(b);
                if (h.this.h.get()) {
                    return;
                }
                sendEmptyMessage(2);
                return;
            }
            sendEmptyMessageDelayed(1, this.c);
        }
    }

    public h(d dVar) {
        this.a = new e(dVar);
        int i = dVar.d;
        this.e = i;
        int i2 = dVar.e;
        this.k = i * i2;
        this.f365f = i2 == 2 ? 12 : 16;
        this.b = new HandlerThread("MicRecorder");
    }

    public static AudioRecord l(int i, int i2, int i3) {
        int minBufferSize = AudioRecord.getMinBufferSize(i, i2, i3);
        if (minBufferSize <= 0) {
            Log.e("MicRecorder", String.format(Locale.US, "Bad arguments: getMinBufferSize(%d, %d, %d)", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            return null;
        }
        AudioRecord audioRecord = new AudioRecord(1, i, i2, i3, minBufferSize * 2);
        if (audioRecord.getState() != 0) {
            return audioRecord;
        }
        Log.e("MicRecorder", String.format(Locale.US, "Bad arguments to new AudioRecord %d, %d, %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        return null;
    }

    public final long k(int i) {
        int i2 = i >> 4;
        long j = this.l.get(i2, -1L);
        if (j == -1) {
            j = (1000000 * i2) / this.k;
            this.l.put(i2, j);
        }
        long elapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() / 1000) - j;
        long j2 = this.l.get(-1, -1L);
        if (j2 == -1) {
            j2 = elapsedRealtimeNanos;
        }
        if (elapsedRealtimeNanos - j2 < (j << 1)) {
            elapsedRealtimeNanos = j2;
        }
        this.l.put(-1, j + elapsedRealtimeNanos);
        return elapsedRealtimeNanos;
    }

    public final void m(int i) {
        int read;
        if (i < 0 || this.h.get()) {
            return;
        }
        AudioRecord audioRecord = this.d;
        Objects.requireNonNull(audioRecord, "maybe release");
        AudioRecord audioRecord2 = audioRecord;
        boolean z = audioRecord2.getRecordingState() == 1;
        ByteBuffer e = this.a.e(i);
        int position = e.position();
        int i2 = (z || (read = audioRecord2.read(e, e.limit())) < 0) ? 0 : read;
        this.a.i(i, position, i2, k(i2 << 3), z ? 4 : 1);
    }

    public ByteBuffer n(int i) {
        return this.a.f(i);
    }

    public void o() {
        Looper myLooper = Looper.myLooper();
        Objects.requireNonNull(myLooper, "Should prepare in HandlerThread");
        this.j = new a(myLooper, this.i);
        this.b.start();
        b bVar = new b(this.b.getLooper());
        this.c = bVar;
        bVar.sendEmptyMessage(0);
    }

    public void p() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.sendEmptyMessage(5);
        }
        this.b.quitSafely();
    }

    public void q(int i) {
        Message.obtain(this.c, 3, i, 0).sendToTarget();
    }

    public void r(f.b bVar) {
        this.i = bVar;
    }

    public void s() {
        a aVar = this.j;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
        }
        this.h.set(true);
        b bVar = this.c;
        if (bVar != null) {
            bVar.sendEmptyMessage(4);
        }
    }
}
