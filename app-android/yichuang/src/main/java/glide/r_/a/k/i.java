package glide.r_.a.k;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import java.util.LinkedList;
import java.util.Vector;

/* compiled from: RecordManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i {
    public MediaCodec a;
    public MediaCodec b;
    public AudioRecord c;
    public MediaMuxer d;
    public String e = "";

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList<Integer> f366f = new LinkedList<>();
    public final LinkedList<MediaCodec.BufferInfo> g = new LinkedList<>();
    public volatile Vector<byte[]> h = new Vector<>();

    public String a() {
        return this.e;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c() {
        this.h.clear();
        this.f366f.clear();
        this.g.clear();
        AudioRecord audioRecord = this.c;
        if (audioRecord != null) {
            audioRecord.stop();
            this.c.release();
            this.c = null;
        }
        MediaCodec mediaCodec = this.a;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.a.release();
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            this.a = null;
        }
        MediaCodec mediaCodec2 = this.b;
        if (mediaCodec2 != null) {
            try {
                mediaCodec2.stop();
                this.b.release();
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
            }
            this.b = null;
        }
        MediaMuxer mediaMuxer = this.d;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.d.release();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            this.d = null;
        }
    }
}
