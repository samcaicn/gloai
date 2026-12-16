package com.ss.avframework.capture.audio;

import android.media.AudioRecord;
import android.os.Process;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.f;
import com.ss.avframework.utils.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.LinkedList;

/* compiled from: AudioRecordThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d implements Runnable {
    private AudioRecord a;
    private f b;
    private volatile boolean c = true;

    /* renamed from: d, reason: collision with root package name */
    private final ByteBuffer f487d;

    /* renamed from: e, reason: collision with root package name */
    private final int f488e;

    /* renamed from: f, reason: collision with root package name */
    private final int f489f;

    /* renamed from: g, reason: collision with root package name */
    private int f490g;
    private final int h;
    private Deque<ByteBuffer> i;
    private a j;

    /* compiled from: AudioRecordThread.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, Exception exc);

        void a(ByteBuffer byteBuffer, int i, int i2, int i3, long j);
    }

    public d(AudioRecord audioRecord, int i) {
        this.i = null;
        this.i = new LinkedList();
        this.h = i;
        int channelCount = audioRecord.getChannelCount();
        this.f488e = channelCount;
        int sampleRate = audioRecord.getSampleRate();
        this.f489f = sampleRate;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(channelCount * 2 * (sampleRate / 100));
        this.f487d = allocateDirect;
        if (!allocateDirect.hasArray()) {
            throw new IllegalStateException("ByteBuffer does not have backing array.");
        }
        AVLog.b("AudioRecordThread", "byteBuffer.capacity: " + allocateDirect.capacity() + " mScreenAudioCaptureDelayMicPackage :" + i);
        this.a = audioRecord;
        f a2 = g.a("AudioRecordJavaThread");
        this.b = a2;
        a2.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        String str;
        Process.setThreadPriority(-19);
        long a2 = TimeUtils.a() / 1000;
        while (this.c) {
            try {
                AudioRecord audioRecord = this.a;
                ByteBuffer byteBuffer = this.f487d;
                i = audioRecord.read(byteBuffer, byteBuffer.capacity());
            } catch (Throwable unused) {
                i = -3;
            }
            if (i == this.f487d.capacity()) {
                a aVar = this.j;
                Deque<ByteBuffer> deque = this.i;
                if (this.h > 0 && deque != null) {
                    ByteBuffer a3 = com.ss.avframework.utils.a.a(this.f487d);
                    int i2 = this.f490g;
                    this.f490g = i2 + 1;
                    if (i2 < this.h) {
                        ByteBuffer allocate = ByteBuffer.allocate(this.f487d.capacity());
                        while (allocate.hasRemaining()) {
                            allocate.put((byte) 0);
                        }
                        allocate.flip();
                        deque.addFirst(allocate);
                    }
                    deque.addLast(a3);
                    this.f487d.rewind();
                    this.f487d.put((ByteBuffer) ZeusTransformUtils.preCheckCast(deque.poll(), ByteBuffer.class, "com.byted.broadcast.lite"));
                }
                if (aVar != null) {
                    ByteBuffer byteBuffer2 = this.f487d;
                    int i3 = this.f489f;
                    aVar.a(byteBuffer2, i3 / 100, i3, this.f488e, a2);
                }
                a2 += 10000;
            } else {
                AVLog.d("AudioRecordThread", "AudioRecord.read failed: " + i);
                if (i == -3) {
                    this.c = false;
                    AVLog.d("AudioRecordThread", "AudioRecord read error, invalid operation");
                    a aVar2 = this.j;
                    if (aVar2 != null) {
                        aVar2.a(-1, new Exception("AudioRecord read error, invalid operation"));
                    }
                }
                AudioRecord audioRecord2 = this.a;
                if (audioRecord2 != null) {
                    String str2 = "AudioRecord read error (" + i + ") stat ";
                    try {
                        str = str2 + audioRecord2.getState();
                    } catch (Throwable unused2) {
                        str = str2 + "unknown";
                    }
                    AVLog.a(4, "AudioRecordThread", str, null, "AudioCapturerAudioRecord.java:AudioRecordThread", 10000);
                }
            }
        }
    }

    public void a(a aVar) {
        this.j = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void a() {
        this.b.b(this);
    }

    public void b() {
        g.a(this.b);
        AVLog.b("AudioRecordThread", "stop");
        this.c = false;
        Deque<ByteBuffer> deque = this.i;
        if (deque != null) {
            deque.clear();
            this.i = null;
        }
    }
}
