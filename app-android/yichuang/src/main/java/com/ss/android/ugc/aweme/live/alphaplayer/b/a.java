package com.ss.android.ugc.aweme.live.alphaplayer.b;

import android.content.Context;
import android.opengl.GLES20;
import android.util.Log;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.ss.android.ugc.aweme.live.alphaplayer.c.b;
import com.ss.android.ugc.aweme.live.alphaplayer.c.c;
import com.ss.android.ugc.aweme.live.alphaplayer.f.d;
import com.ss.android.ugc.aweme.live.alphaplayer.f.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: MaskRender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    a.C0011a a;
    private Context b;
    private float[] c;

    /* renamed from: d, reason: collision with root package name */
    private float[] f239d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f240e;

    /* renamed from: f, reason: collision with root package name */
    private FloatBuffer f241f;

    /* renamed from: g, reason: collision with root package name */
    private FloatBuffer f242g;
    private FloatBuffer h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private Map<String, b> o;
    private Map<String, Integer> p;
    private List<b> q;

    public a(Context context, List<b> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c = new float[8];
        this.f239d = new float[8];
        this.f240e = new float[8];
        this.a = new a.C0011a();
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = new HashMap();
        this.p = new HashMap();
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.q = new ArrayList(list2);
    }

    public void a() {
        c();
        d();
        e();
    }

    private void c() {
        FloatBuffer put = ByteBuffer.allocateDirect(this.c.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.c);
        this.f241f = put;
        put.position(0);
        FloatBuffer put2 = ByteBuffer.allocateDirect(this.f239d.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.f239d);
        this.f242g = put2;
        put2.position(0);
        FloatBuffer put3 = ByteBuffer.allocateDirect(this.f240e.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.f240e);
        this.h = put3;
        put3.position(0);
    }

    private void d() {
        int a = d.a(d.a("mask/mask_vertex.sh", ZeusTransformUtils.getResources(this.b, "com.byted.broadcast.lite")), d.a("mask/mask_frag.sh", ZeusTransformUtils.getResources(this.b, "com.byted.broadcast.lite")));
        this.i = a;
        if (a == 0) {
            return;
        }
        this.j = GLES20.glGetAttribLocation(a, "aPosition");
        d.a("glGetAttribLocation aPosition");
        if (this.j == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.k = GLES20.glGetAttribLocation(this.i, "aTextureCoord");
        d.a("glGetAttribLocation aTextureCoord");
        if (this.k == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.l = GLES20.glGetAttribLocation(this.i, "aMaskTextureCoord");
        d.a("glGetAttribLocation aMaskTextureCoord");
        if (this.l == -1) {
            throw new RuntimeException("Could not get attrib location for aMaskTextureCoord");
        }
        this.m = GLES20.glGetUniformLocation(this.i, "sTexture");
        d.a("glGetUniformLocation sTexture");
        if (this.m == -1) {
            throw new RuntimeException("Could not get attrib location for sTexture");
        }
        this.n = GLES20.glGetUniformLocation(this.i, "sMaskTexture");
        d.a("glGetUniformLocation sMaskTexture");
        if (this.n == -1) {
            throw new RuntimeException("Could not get attrib location for sMaskTexture");
        }
    }

    private void e() {
        List<b> list = this.q;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.p.clear();
        this.o.clear();
        for (int i = 0; i < this.q.size(); i++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.q.get(i), b.class, "com.byted.broadcast.lite");
            this.o.put(bVar.a(), bVar);
            this.p.put(bVar.a(), Integer.valueOf(e.a(bVar.f())));
        }
    }

    public void b() {
        Iterator<Map.Entry<String, Integer>> it = this.p.entrySet().iterator();
        while (it.hasNext()) {
            e.a(((Integer) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
        Iterator<Map.Entry<String, b>> it2 = this.o.entrySet().iterator();
        while (it2.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite")).f();
        }
        this.o.clear();
        this.p.clear();
        this.q.clear();
    }

    public void a(int i, int i2, int i3, int i4, int i5, c cVar, int i6, int i7, String str, a.c cVar2) {
        if (!cVar2.a()) {
            Log.d("MaskRender", "mask: " + str + " is invalid");
            StringBuilder sb = new StringBuilder();
            sb.append("element: ");
            sb.append(cVar2.toString());
            Log.d("MaskRender", sb.toString());
            return;
        }
        GLES20.glUseProgram(this.i);
        d.a("glUseProgram");
        if (((b) ZeusTransformUtils.preCheckCast(this.o.get(str), b.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        a(i2, i3, i4, i5, r0.g(), r0.h(), cVar, cVar2);
        this.f241f.position(0);
        GLES20.glVertexAttribPointer(this.j, 2, 5126, false, 0, (Buffer) this.f241f);
        d.a("glVertexAttribPointer aPositionHandle");
        GLES20.glEnableVertexAttribArray(this.j);
        d.a("glEnableVertexAttribArray aPositionHandle");
        this.f242g.position(0);
        GLES20.glVertexAttribPointer(this.k, 2, 5126, false, 0, (Buffer) this.f242g);
        d.a("glVertexAttribPointer aTextureCoordHandle");
        GLES20.glEnableVertexAttribArray(this.k);
        d.a("glEnableVertexAttribArray aTextureCoordHandle");
        GLES20.glActiveTexture(33984);
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.p.get(str), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() == 0) {
            return;
        }
        GLES20.glBindTexture(3553, num.intValue());
        GLES20.glUniform1i(this.m, 0);
        this.h.position(0);
        GLES20.glVertexAttribPointer(this.l, 2, 5126, false, 0, (Buffer) this.h);
        d.a("glVertexAttribPointer aMaskTextureCoordHandle");
        GLES20.glEnableVertexAttribArray(this.l);
        d.a("glEnableVertexAttribArray aMaskTextureCoordHandle");
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(com.ss.android.ugc.aweme.live.alphaplayer.e.b.a, i);
        GLES20.glUniform1i(this.n, 1);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glDrawArrays(5, 0, 4);
        d.a("glDrawArrays");
        GLES20.glDisable(3042);
    }

    private void a(float f2, float f3, float f4, float f5, float f6, float f7, c cVar, a.c cVar2) {
        if (cVar2.a == 0) {
            a(cVar2, f6, f7, f4, f5, this.a);
        } else {
            this.a.a(cVar2.f253d, f4, f5);
        }
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.a, cVar);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.a);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.c, this.a.a, this.a.b, this.a.c, this.a.f248d);
        this.f241f.position(0);
        this.f241f.put(this.c);
        a(cVar2, this.a, f6, f7);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.f239d, this.a.a, this.a.b, this.a.c, this.a.f248d);
        this.f242g.position(0);
        this.f242g.put(this.f239d);
        this.a.a(cVar2.c, f2, f3);
        com.ss.android.ugc.aweme.live.alphaplayer.f.b.a(this.f240e, this.a.a, this.a.b, this.a.c, this.a.f248d);
        this.h.position(0);
        this.h.put(this.f240e);
    }

    private void a(a.c cVar, a.C0011a c0011a, float f2, float f3) {
        if (cVar.b == 1) {
            c0011a.a(cVar.f253d);
            float a = c0011a.a();
            float b = c0011a.b();
            if (cVar.a == 0) {
                c0011a.a(0.0f, 0.0f, f2, f3, f2, f3);
                return;
            } else {
                a(a, b, f2, f3, c0011a);
                return;
            }
        }
        a.C0011a a2 = c0011a.a(cVar.f253d);
        c0011a.a(0.0f, 0.0f, a2.a(), a2.b(), a2.a(), a2.b());
    }

    private void a(float f2, float f3, float f4, float f5, a.C0011a c0011a) {
        if (f2 <= f4 && f3 <= f5) {
            float f6 = (f4 - f2) / 2.0f;
            float f7 = (f5 - f3) / 2.0f;
            c0011a.a(f6, f7, f6 + f2, f7 + f3, f4, f5);
            return;
        }
        float f8 = f2 / f3;
        if (f8 > f4 / f5) {
            float f9 = f4 / f8;
            float f10 = (f5 - f9) / 2.0f;
            c0011a.a(0.0f, f10, f4, f10 + f9, f4, f5);
        } else {
            float f11 = f8 * f5;
            float f12 = (f4 - f11) / 2.0f;
            c0011a.a(f12, 0.0f, f12 + f11, f5, f4, f5);
        }
    }

    private void a(a.c cVar, float f2, float f3, float f4, float f5, a.C0011a c0011a) {
        int[] iArr = cVar.f253d;
        if (iArr.length < 4) {
            return;
        }
        int i = iArr[0];
        float f6 = i + ((iArr[2] - f2) / 2.0f);
        float f7 = iArr[1] + ((iArr[3] - f3) / 2.0f);
        c0011a.a(f6, f7, f6 + f2, f7 + f3, f4, f5);
    }
}
