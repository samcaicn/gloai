package com.tencent.liteav.videobase.a;

import android.opengl.GLES20;
import com.tencent.liteav.base.util.n;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.Rotation;
import java.lang.reflect.Array;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class k extends b {
    public final a a;
    private final FloatBuffer b;
    private final FloatBuffer c;
    private final List<a> d;
    private final Map<a, Integer> e;
    private a f;
    private int[] g;
    private int h;
    private com.tencent.liteav.videobase.frame.d i;
    private FloatBuffer j;
    private FloatBuffer k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public final b a;
        public final Map<String, a> b;
        public com.tencent.liteav.videobase.frame.d c;
        public int d;

        public /* synthetic */ a(b bVar, byte b) {
            this(bVar);
        }

        public final void a(a aVar) {
            aVar.d++;
            this.b.put("input-texture-name-for-on-draw", aVar);
        }

        private a(b bVar) {
            this.b = new HashMap();
            this.c = null;
            this.d = 0;
            this.a = bVar;
        }

        public final void a(String str, a aVar) {
            aVar.d++;
            this.b.put(str, aVar);
        }
    }

    public k() {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new HashMap();
        this.b = OpenGlUtils.createNormalCubeVerticesBuffer();
        this.c = OpenGlUtils.createTextureCoordsBuffer(Rotation.NORMAL, false, false);
        a aVar = new a(null, (byte) 0);
        this.a = aVar;
        arrayList.add(aVar);
    }

    public final a a(b bVar) {
        a aVar = new a(bVar, (byte) 0);
        this.d.add(aVar);
        return aVar;
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onDraw(int i, com.tencent.liteav.videobase.frame.d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (isInitialized()) {
            runPendingOnDrawTasks();
            this.h = i;
            this.i = dVar;
            this.j = floatBuffer;
            this.k = floatBuffer2;
            Arrays.fill(this.g, 0);
            a(this.f);
            Iterator<a> it = this.d.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        super.onInit(eVar);
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            b bVar = it.next().a;
            if (bVar != null) {
                bVar.initialize(eVar);
            }
        }
        for (int i = 0; i < this.d.size(); i++) {
            this.e.put(this.d.get(i), Integer.valueOf(i));
        }
        int size = this.d.size();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(Integer.valueOf(i2));
        }
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) boolean.class, size, size);
        for (int i3 = 0; i3 < this.d.size(); i3++) {
            Arrays.fill(zArr[i3], false);
        }
        for (a aVar : this.d) {
            int intValue = this.e.get(aVar).intValue();
            Iterator<a> it2 = aVar.b.values().iterator();
            while (it2.hasNext()) {
                zArr[this.e.get(it2.next()).intValue()][intValue] = true;
            }
        }
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        ArrayList arrayList2 = new ArrayList();
        while (arrayList.size() > 1) {
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            arrayList2.clear();
            for (int i4 = 0; i4 < size; i4++) {
                for (int i5 = 0; i5 < size; i5++) {
                    if (zArr[i4][i5]) {
                        iArr2[i4] = iArr2[i4] + 1;
                        iArr[i5] = iArr[i5] + 1;
                    }
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                int intValue2 = ((Integer) it3.next()).intValue();
                if (iArr[intValue2] == 0 && iArr2[intValue2] != 0) {
                    arrayList2.add(Integer.valueOf(intValue2));
                }
            }
            if (arrayList2.isEmpty()) {
                break;
            }
            arrayList.removeAll(arrayList2);
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Arrays.fill(zArr[((Integer) it4.next()).intValue()], false);
            }
        }
        a aVar2 = arrayList.size() == 1 ? this.d.get(((Integer) arrayList.get(0)).intValue()) : null;
        this.f = aVar2;
        if (aVar2 != null) {
            this.g = new int[this.d.size()];
            return;
        }
        throw new RuntimeException("Directed acyclic graph can't find a final node.");
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            b bVar = it.next().a;
            if (bVar != null) {
                bVar.onOutputSizeChanged(i, i2);
            }
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onUninit() {
        super.onUninit();
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            b bVar = it.next().a;
            if (bVar != null) {
                bVar.uninitialize();
            }
        }
    }

    private void a(a aVar) {
        for (a aVar2 : aVar.b.values()) {
            if (aVar2 != this.a && aVar2.c == null) {
                a(aVar2);
            }
        }
        b bVar = aVar.a;
        if (bVar instanceof j) {
            j jVar = (j) bVar;
            for (Map.Entry<String, a> entry : aVar.b.entrySet()) {
                if (!"input-texture-name-for-on-draw".equals(entry.getKey())) {
                    if (entry.getValue() == this.a) {
                        jVar.a(entry.getKey(), this.h);
                    } else {
                        jVar.a(entry.getKey(), entry.getValue().c.a());
                    }
                }
            }
        }
        com.tencent.liteav.videobase.frame.d dVar = this.i;
        n nVar = this.mOutputSize;
        int i = nVar.a;
        int i2 = nVar.b;
        if (aVar != this.f) {
            i = aVar.a.getOutputSize().a;
            i2 = aVar.a.getOutputSize().b;
            dVar = this.mTexturePool.a(i, i2);
            aVar.c = dVar;
        }
        a aVar3 = aVar.b.get("input-texture-name-for-on-draw");
        GLES20.glViewport(0, 0, i, i2);
        if (aVar3 == this.a) {
            aVar.a.onDraw(this.h, dVar, this.j, this.k);
        } else {
            aVar.a.onDraw(aVar3.c.a(), dVar, this.b, this.c);
        }
        for (a aVar4 : aVar.b.values()) {
            int intValue = this.e.get(aVar4).intValue();
            int[] iArr = this.g;
            iArr[intValue] = iArr[intValue] + 1;
            com.tencent.liteav.videobase.frame.d dVar2 = aVar4.c;
            if (dVar2 != null && iArr[intValue] == aVar4.d) {
                dVar2.release();
                aVar4.c = null;
            }
        }
    }
}
