package com.ss.bytertc.engine.utils;

import android.opengl.GLES20;
import android.os.Handler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import org.webrtc.EglBase;
import org.webrtc.m;
import org.webrtc.o;

/* compiled from: TextureHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private static float[] k = new float[16];
    private static float[] l = new float[16];
    private final Handler a;
    private final EglBase b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1022d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1023e;

    /* renamed from: f, reason: collision with root package name */
    private a f1024f;

    /* renamed from: g, reason: collision with root package name */
    private o f1025g;
    private int h;
    private List<Integer> i;
    private List<Integer> j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TextureHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private ByteBuffer a;
        private int[] b;

        public void a() {
            this.a = null;
            int[] iArr = this.b;
            if (iArr != null) {
                GLES20.glDeleteTextures(3, iArr, 0);
                this.b = null;
            }
        }
    }

    private void b() {
        if (this.a.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (!this.f1023e && this.c) {
            this.f1022d = true;
            o oVar = this.f1025g;
            if (oVar != null) {
                oVar.a();
            }
            a aVar = this.f1024f;
            if (aVar != null) {
                aVar.a();
            }
            List<Integer> list = this.i;
            if (list != null && list.size() > 0) {
                Iterator<Integer> it = this.i.iterator();
                while (it.hasNext()) {
                    GLES20.glDeleteTextures(1, new int[]{((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue()}, 0);
                }
            }
            this.i.clear();
            List<Integer> list2 = this.j;
            if (list2 != null && list2.size() > 0) {
                Iterator<Integer> it2 = this.j.iterator();
                while (it2.hasNext()) {
                    GLES20.glDeleteTextures(1, new int[]{((Integer) ZeusTransformUtils.preCheckCast(it2.next(), Integer.class, "com.byted.broadcast.lite")).intValue()}, 0);
                }
            }
            this.j.clear();
            GLES20.glDeleteFramebuffers(1, new int[]{this.h}, 0);
            this.h = 0;
            this.b.f();
            this.a.getLooper().quit();
            return;
        }
        throw new IllegalStateException("Unexpected release.");
    }

    public synchronized void a() {
        c.a("TextureHelper", "dispose()");
        m.a(this.a, new Runnable() { // from class: com.ss.bytertc.engine.utils.-$$Lambda$d$l_3JyWcUzsZS5aWPxc1L64RLbQc
            @Override // java.lang.Runnable
            public final void run() {
                d.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.c = true;
        if (this.f1023e) {
            return;
        }
        b();
    }
}
