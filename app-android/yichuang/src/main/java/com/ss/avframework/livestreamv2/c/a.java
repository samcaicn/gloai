package com.ss.avframework.livestreamv2.c;

import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.livestreamv2.c.c;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AudioDeviceControl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements c {
    private AudioDeviceModule a;
    private List<C0026a> b = new ArrayList();

    public a(AudioDeviceModule audioDeviceModule) {
        this.a = audioDeviceModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioDeviceControl.java */
    /* renamed from: com.ss.avframework.livestreamv2.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class C0026a implements c.a {
        private final String b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private int f542d;

        /* renamed from: e, reason: collision with root package name */
        private int f543e;

        /* renamed from: f, reason: collision with root package name */
        private float f544f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        private AudioDeviceModule.AudioRenderSink f545g;

        public C0026a(String str, int i, int i2, int i3, AudioDeviceModule.AudioRenderSink audioRenderSink) {
            this.f545g = audioRenderSink;
            this.b = str;
            this.c = audioRenderSink.b();
            this.f542d = i;
            this.f543e = i2;
        }

        public String a() {
            return this.b;
        }

        @Override // com.ss.avframework.livestreamv2.c.c.a
        public void a(float f2) {
            this.f544f = f2;
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.f545g;
            if (audioRenderSink != null) {
                audioRenderSink.a(f2);
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.c.a
        public void b() {
            a.this.b(a());
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.f545g;
            if (audioRenderSink != null) {
                audioRenderSink.a();
                this.f545g = null;
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.c.a
        public void a(AudioTrack audioTrack) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.f545g;
            if (audioRenderSink != null) {
                audioRenderSink.a(audioTrack);
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.c.a
        public void a(long j) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.f545g;
            if (audioRenderSink != null) {
                audioRenderSink.b(j);
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.c.a
        public double a(int i) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.f545g;
            if (audioRenderSink != null) {
                return audioRenderSink.a(i);
            }
            return 0.0d;
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.c
    public c.a a(String str) {
        return c(str);
    }

    @Override // com.ss.avframework.livestreamv2.c.c
    public c.a a(String str, int i, int i2, int i3) {
        if (str == null) {
            return null;
        }
        C0026a c = c(str);
        if (c != null) {
            AVLog.b(6, "AudioDeviceControl", "Audio render with name " + str + " already exists", null);
            return c;
        }
        C0026a c0026a = new C0026a(str, i, i2, i3, this.a.h());
        a(c0026a);
        return c0026a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        synchronized (this.b) {
            Iterator<C0026a> it = this.b.iterator();
            while (it.hasNext()) {
                if (((C0026a) ZeusTransformUtils.preCheckCast(it.next(), C0026a.class, "com.byted.broadcast.lite")).a().equals(str)) {
                    it.remove();
                }
            }
        }
    }

    private void a(C0026a c0026a) {
        synchronized (this.b) {
            this.b.add(c0026a);
        }
    }

    private C0026a c(String str) {
        synchronized (this.b) {
            Iterator<C0026a> it = this.b.iterator();
            while (it.hasNext()) {
                C0026a c0026a = (C0026a) ZeusTransformUtils.preCheckCast(it.next(), C0026a.class, "com.byted.broadcast.lite");
                if (c0026a.a().equals(str)) {
                    return c0026a;
                }
            }
            return null;
        }
    }

    public void a() {
        synchronized (this.b) {
            while (!this.b.isEmpty()) {
                C0026a c0026a = (C0026a) ZeusTransformUtils.preCheckCast(this.b.remove(0), C0026a.class, "com.byted.broadcast.lite");
                if (c0026a != null) {
                    c0026a.b();
                }
            }
        }
    }
}
