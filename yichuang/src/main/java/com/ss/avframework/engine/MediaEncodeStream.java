package com.ss.avframework.engine;

import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class MediaEncodeStream extends MediaEditorStream {
    private long a;
    private ArrayList<MediaTrack> b;
    private Transport c;

    /* renamed from: d, reason: collision with root package name */
    private a f512d;

    /* renamed from: e, reason: collision with root package name */
    private VsyncModule f513e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
    }

    private native void nativeAddTrack(long j, MediaTrack mediaTrack);

    private native TEBundle nativeGetParameter(long j);

    private native double nativeGetStaticsInfoWithKey(long j, String str);

    private native boolean nativeGetStaticsReport(long j, StaticsReport staticsReport);

    private native void nativeRegisterObserver(long j, Object obj);

    private native void nativeRelease(long j);

    private native void nativeRemoveTrack(long j, MediaTrack mediaTrack);

    private native void nativeRequestIDRFrame(long j);

    private native void nativeSetEstimateTimeInterval(long j, int i);

    private native void nativeSetIsAddCropInfo(long j, boolean z);

    private native void nativeSetParameter(long j, TEBundle tEBundle);

    private native void nativeSetSITICaculator(long j, SITICalculator sITICalculator);

    private native void nativeSetVideoEncoderFactory(long j, VideoEncoderFactory videoEncoderFactory);

    private native void nativeStart(long j);

    private native void nativeStartRecord(long j, String str);

    private native void nativeStop(long j);

    private native void nativeStopRecord(long j);

    private static native long nativeToEditorStream(long j);

    private native void nativeUnRegisterObserver(long j, Object obj);

    public native long nativeGetVsyncModule(long j);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class a extends NativeObject implements b {
        private b b = null;

        public a() {
        }

        public void a(b bVar) {
            this.b = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        }
    }

    public MediaEncodeStream(long j, Transport transport) {
        super(nativeToEditorStream(j));
        this.a = j;
        this.c = transport;
        this.f513e = new VsyncModule(nativeGetVsyncModule(j));
        this.b = new ArrayList<>();
        a aVar = new a();
        this.f512d = aVar;
        nativeRegisterObserver(this.a, aVar);
    }

    public void a(b bVar) {
        this.f512d.a((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.avframework.engine.MediaEditorStream
    public synchronized void a() {
        if (this.a == 0) {
            return;
        }
        e();
        Iterator<MediaTrack> it = this.b.iterator();
        while (it.hasNext()) {
            MediaTrack mediaTrack = (MediaTrack) ZeusTransformUtils.preCheckCast(it.next(), MediaTrack.class, "com.byted.broadcast.lite");
            nativeRemoveTrack(this.a, mediaTrack);
            mediaTrack.a();
            it.remove();
        }
        nativeSetVideoEncoderFactory(this.a, null);
        if (this.c != null) {
            this.c = null;
        }
        VsyncModule vsyncModule = this.f513e;
        if (vsyncModule != null) {
            vsyncModule.a();
            this.f513e = null;
        }
        nativeUnRegisterObserver(this.a, this.f512d);
        this.f512d.a();
        this.f512d = null;
        super.a();
        nativeRelease(this.a);
        this.a = 0L;
    }

    public void a(MediaTrack mediaTrack) {
        nativeAddTrack(this.a, mediaTrack);
        this.b.add(mediaTrack);
    }

    public void a(boolean z) {
        nativeSetIsAddCropInfo(this.a, z);
    }

    public void b(MediaTrack mediaTrack) {
        if (this.b.remove(mediaTrack)) {
            nativeRemoveTrack(this.a, mediaTrack);
        }
    }

    public boolean c(MediaTrack mediaTrack) {
        return this.b.contains(mediaTrack);
    }

    public void d() {
        nativeStart(this.a);
    }

    public void e() {
        nativeStop(this.a);
    }

    public void c(String str) {
        nativeStartRecord(this.a, str);
    }

    public void f() {
        nativeStopRecord(this.a);
    }

    public void a(TEBundle tEBundle) {
        nativeSetParameter(this.a, tEBundle);
    }

    public void a(int i) {
        nativeSetEstimateTimeInterval(this.a, i);
    }

    public double d(String str) {
        return nativeGetStaticsInfoWithKey(this.a, str);
    }

    public boolean a(StaticsReport staticsReport) {
        return nativeGetStaticsReport(this.a, staticsReport);
    }

    public void a(SITICalculator sITICalculator) {
        nativeSetSITICaculator(this.a, sITICalculator);
    }

    public TEBundle g() {
        return nativeGetParameter(this.a);
    }

    public VsyncModule h() {
        return this.f513e;
    }

    public void i() {
        nativeRequestIDRFrame(this.a);
    }
}
