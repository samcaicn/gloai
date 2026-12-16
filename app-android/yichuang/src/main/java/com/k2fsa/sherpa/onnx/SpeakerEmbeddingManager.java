package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: Speaker.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpeakerEmbeddingManager {
    public static final Companion Companion = new Companion(null);
    private final int dim;
    private long ptr;

    /* compiled from: Speaker.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(d dVar) {
            this();
        }
    }

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public SpeakerEmbeddingManager(int i) {
        this.dim = i;
        this.ptr = create(i);
    }

    private final native boolean add(long j, String str, float[] fArr);

    private final native boolean addList(long j, String str, float[][] fArr);

    private final native String[] allSpeakerNames(long j);

    private final native boolean contains(long j, String str);

    private final native long create(int i);

    private final native void delete(long j);

    private final native int numSpeakers(long j);

    private final native boolean remove(long j, String str);

    private final native String search(long j, float[] fArr, float f2);

    private final native boolean verify(long j, String str, float[] fArr, float f2);

    public final boolean add(String str, float[] fArr) {
        f.e(str, "name");
        f.e(fArr, "embedding");
        return add(this.ptr, str, fArr);
    }

    public final String[] allSpeakerNames() {
        return allSpeakerNames(this.ptr);
    }

    public final boolean contains(String str) {
        f.e(str, "name");
        return contains(this.ptr, str);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final int getDim() {
        return this.dim;
    }

    public final int numSpeakers() {
        return numSpeakers(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final boolean remove(String str) {
        f.e(str, "name");
        return remove(this.ptr, str);
    }

    public final String search(float[] fArr, float f2) {
        f.e(fArr, "embedding");
        return search(this.ptr, fArr, f2);
    }

    public final boolean verify(String str, float[] fArr, float f2) {
        f.e(str, "name");
        f.e(fArr, "embedding");
        return verify(this.ptr, str, fArr, f2);
    }

    public final boolean add(String str, float[][] fArr) {
        f.e(str, "name");
        f.e(fArr, "embedding");
        return addList(this.ptr, str, fArr);
    }
}
