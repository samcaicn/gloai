package com.ss.avframework.livestreamv2.d;

import com.ss.avframework.buffer.VideoFrame;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: FilterVideoBufferPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private final int a;
    private List<a> b = new ArrayList();

    /* compiled from: FilterVideoBufferPool.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements Runnable {
        private com.ss.avframework.buffer.a a;
        private VideoFrame.a b;
        private AtomicInteger c;

        public void a() {
            this.c.decrementAndGet();
        }

        public int b() {
            return this.c.get();
        }

        public void c() {
            this.a = null;
        }

        public com.ss.avframework.buffer.a d() {
            return this.a;
        }

        public String toString() {
            return "tex:" + this.a.d() + ",fb:" + this.a.c() + ",w:" + this.a.a() + ",h:" + this.a.b();
        }

        public VideoFrame.a e() {
            return this.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    public c(int i) {
        this.a = i;
    }

    public a a() {
        if (this.b.size() > 0) {
            return (a) ZeusTransformUtils.preCheckCast(this.b.remove(0), a.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}
