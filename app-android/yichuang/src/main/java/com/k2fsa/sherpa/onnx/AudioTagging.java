package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import java.util.ArrayList;
import l.m.b.d;
import l.m.b.f;

/* compiled from: AudioTagging.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class AudioTagging {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: AudioTagging.kt */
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

    public AudioTagging(AssetManager assetManager, AudioTaggingConfig audioTaggingConfig) {
        long newFromFile;
        f.e(audioTaggingConfig, "config");
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, audioTaggingConfig);
        } else {
            newFromFile = newFromFile(audioTaggingConfig);
        }
        this.ptr = newFromFile;
    }

    private final native Object[] compute(long j, long j2, int i);

    public static /* synthetic */ ArrayList compute$default(AudioTagging audioTagging, OfflineStream offlineStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        return audioTagging.compute(offlineStream, i);
    }

    private final native long createStream(long j);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, AudioTaggingConfig audioTaggingConfig);

    private final native long newFromFile(AudioTaggingConfig audioTaggingConfig);

    public final ArrayList<AudioEvent> compute(OfflineStream offlineStream, int i) {
        f.e(offlineStream, "stream");
        Object[] compute = compute(this.ptr, offlineStream.getPtr(), i);
        ArrayList<AudioEvent> arrayList = new ArrayList<>();
        for (Object obj : compute) {
            f.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
            Object[] objArr = (Object[]) obj;
            Object obj2 = objArr[0];
            f.d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = objArr[1];
            f.d(obj3, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj3).intValue();
            Object obj4 = objArr[2];
            f.d(obj4, "null cannot be cast to non-null type kotlin.Float");
            arrayList.add(new AudioEvent((String) obj2, intValue, ((Float) obj4).floatValue()));
        }
        return arrayList;
    }

    public final OfflineStream createStream() {
        return new OfflineStream(createStream(this.ptr));
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final void release() {
        finalize();
    }

    public /* synthetic */ AudioTagging(AssetManager assetManager, AudioTaggingConfig audioTaggingConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, audioTaggingConfig);
    }
}
