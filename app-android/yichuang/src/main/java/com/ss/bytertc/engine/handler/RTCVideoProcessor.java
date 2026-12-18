package com.ss.bytertc.engine.handler;

import android.os.Handler;
import android.os.HandlerThread;
import com.ss.bytertc.engine.video.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.webrtc.EglBase;
import org.webrtc.m;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RTCVideoProcessor {
    private WeakReference<com.ss.bytertc.engine.d_.a> b;
    private WeakReference<b> c;

    /* renamed from: f, reason: collision with root package name */
    private final Handler f996f;

    /* renamed from: d, reason: collision with root package name */
    private a f994d = null;
    int a = 0;

    /* renamed from: e, reason: collision with root package name */
    private EglBase f995e = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class a {
    }

    public RTCVideoProcessor(com.ss.bytertc.engine.d_.a aVar) {
        this.b = new WeakReference<>(aVar);
        HandlerThread handlerThread = new HandlerThread("RTCVideoProcessor");
        handlerThread.start();
        this.f996f = new Handler(handlerThread.getLooper());
    }

    public void a() {
        m.a(this.f996f, new Runnable() { // from class: com.ss.bytertc.engine.handler.-$$Lambda$RTCVideoProcessor$g5VlVIFxseDBW6bef4NBipXi_3w
            @Override // java.lang.Runnable
            public final void run() {
                RTCVideoProcessor.this.d();
            }
        });
        this.f996f.getLooper().quit();
    }

    public b b() {
        WeakReference<b> weakReference = this.c;
        if (weakReference == null) {
            return null;
        }
        return (b) ZeusTransformUtils.preCheckCast(weakReference.get(), b.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d() {
        if (this.f995e == null) {
            return;
        }
        b b = b();
        if (b != null) {
            b.a();
        }
        this.f995e.g();
        this.f995e.f();
        this.f995e = null;
    }
}
