package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import android.util.Log;
import l.h;
import l.m.b.f;

/* compiled from: Speaker.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpeakerRecognition {
    public static final SpeakerRecognition INSTANCE = new SpeakerRecognition();
    private static SpeakerEmbeddingExtractor _extractor;
    private static SpeakerEmbeddingManager _manager;

    private SpeakerRecognition() {
    }

    public static /* synthetic */ void initExtractor$default(SpeakerRecognition speakerRecognition, AssetManager assetManager, int i, Object obj) {
        if ((i & 1) != 0) {
            assetManager = null;
        }
        speakerRecognition.initExtractor(assetManager);
    }

    public final SpeakerEmbeddingExtractor getExtractor() {
        SpeakerEmbeddingExtractor speakerEmbeddingExtractor = _extractor;
        f.c(speakerEmbeddingExtractor);
        return speakerEmbeddingExtractor;
    }

    public final SpeakerEmbeddingManager getManager() {
        SpeakerEmbeddingManager speakerEmbeddingManager = _manager;
        f.c(speakerEmbeddingManager);
        return speakerEmbeddingManager;
    }

    public final SpeakerEmbeddingExtractor get_extractor() {
        return _extractor;
    }

    public final SpeakerEmbeddingManager get_manager() {
        return _manager;
    }

    public final void initExtractor(AssetManager assetManager) {
        String str;
        synchronized (this) {
            if (_extractor != null) {
                return;
            }
            Log.i("sherpa-onnx", "Initializing speaker embedding extractor");
            str = SpeakerKt.modelName;
            _extractor = new SpeakerEmbeddingExtractor(assetManager, new SpeakerEmbeddingExtractorConfig(str, 2, false, "cpu"));
            SpeakerEmbeddingExtractor speakerEmbeddingExtractor = _extractor;
            f.c(speakerEmbeddingExtractor);
            _manager = new SpeakerEmbeddingManager(speakerEmbeddingExtractor.dim());
            h hVar = h.a;
        }
    }

    public final void set_extractor(SpeakerEmbeddingExtractor speakerEmbeddingExtractor) {
        _extractor = speakerEmbeddingExtractor;
    }

    public final void set_manager(SpeakerEmbeddingManager speakerEmbeddingManager) {
        _manager = speakerEmbeddingManager;
    }
}
