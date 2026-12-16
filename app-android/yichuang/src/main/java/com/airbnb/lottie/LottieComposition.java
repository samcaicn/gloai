package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.JsonReader;
import android.util.Log;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.layer.Layer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieComposition {
    private Rect bounds;
    private SparseArrayCompat<FontCharacter> characters;
    private float endFrame;
    private Map<String, Font> fonts;
    private float frameRate;
    private Map<String, LottieImageAsset> images;
    private boolean isBitmapReady;
    private LongSparseArray<Layer> layerMap;
    private List<Layer> layers;
    private boolean needPolyfill;
    private Map<String, List<Layer>> precomps;
    private float startFrame;
    private final PerformanceTracker performanceTracker = new PerformanceTracker();
    private final HashSet<String> warnings = new HashSet<>();
    public String errorReportResId = "";

    public void init(Rect rect, float f, float f2, float f3, List<Layer> list, LongSparseArray<Layer> longSparseArray, Map<String, List<Layer>> map, Map<String, LottieImageAsset> map2, SparseArrayCompat<FontCharacter> sparseArrayCompat, Map<String, Font> map3) {
        List<Layer> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map<String, List<Layer>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, LottieImageAsset> map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        Map<String, Font> map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite");
        this.bounds = rect;
        this.startFrame = f;
        this.endFrame = f2;
        this.frameRate = f3;
        this.layers = list2;
        this.layerMap = longSparseArray;
        this.precomps = map4;
        this.images = map5;
        this.characters = sparseArrayCompat;
        this.fonts = map6;
    }

    public void addWarning(String str) {
        Log.w(L.TAG, str);
        this.warnings.add(str);
    }

    public ArrayList<String> getWarnings() {
        HashSet<String> hashSet = this.warnings;
        return new ArrayList<>(Arrays.asList(hashSet.toArray(new String[hashSet.size()])));
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.performanceTracker.setEnabled(z);
    }

    public PerformanceTracker getPerformanceTracker() {
        return this.performanceTracker;
    }

    public Layer layerModelForId(long j) {
        return (Layer) ZeusTransformUtils.preCheckCast(this.layerMap.get(j), Layer.class, "com.byted.broadcast.lite");
    }

    public Rect getBounds() {
        return this.bounds;
    }

    public float getDuration() {
        return (getDurationFrames() / this.frameRate) * 1000.0f;
    }

    public float getStartFrame() {
        return this.startFrame;
    }

    public float getEndFrame() {
        return this.endFrame;
    }

    public float getFrameRate() {
        return this.frameRate;
    }

    public List<Layer> getLayers() {
        return this.layers;
    }

    public List<Layer> getPrecomps(String str) {
        return (List) ZeusTransformUtils.preCheckCast(this.precomps.get(str), List.class, "com.byted.broadcast.lite");
    }

    public SparseArrayCompat<FontCharacter> getCharacters() {
        return this.characters;
    }

    public Map<String, Font> getFonts() {
        return this.fonts;
    }

    public boolean hasImages() {
        return !this.images.isEmpty();
    }

    public Map<String, LottieImageAsset> getImages() {
        return this.images;
    }

    public float getDurationFrames() {
        return this.endFrame - this.startFrame;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.layers.iterator();
        while (it.hasNext()) {
            sb.append(((Layer) ZeusTransformUtils.preCheckCast(it.next(), Layer.class, "com.byted.broadcast.lite")).toString("\t"));
        }
        return sb.toString();
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Factory {
        private Factory() {
        }

        @Deprecated
        public static Cancellable fromAssetFileName(Context context, String str, OnCompositionLoadedListener onCompositionLoadedListener) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ListenerAdapter listenerAdapter = new ListenerAdapter((OnCompositionLoadedListener) ZeusTransformUtils.wrapperContextForParams(onCompositionLoadedListener, OnCompositionLoadedListener.class, "com.byted.broadcast.lite"));
            LottieCompositionFactory.fromAsset(context2, str).addListener(listenerAdapter);
            return listenerAdapter;
        }

        @Deprecated
        public static Cancellable fromRawFile(Context context, int i, OnCompositionLoadedListener onCompositionLoadedListener) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ListenerAdapter listenerAdapter = new ListenerAdapter((OnCompositionLoadedListener) ZeusTransformUtils.wrapperContextForParams(onCompositionLoadedListener, OnCompositionLoadedListener.class, "com.byted.broadcast.lite"));
            LottieCompositionFactory.fromRawRes(context2, i).addListener(listenerAdapter);
            return listenerAdapter;
        }

        @Deprecated
        public static Cancellable fromInputStream(InputStream inputStream, OnCompositionLoadedListener onCompositionLoadedListener) {
            ListenerAdapter listenerAdapter = new ListenerAdapter((OnCompositionLoadedListener) ZeusTransformUtils.wrapperContextForParams(onCompositionLoadedListener, OnCompositionLoadedListener.class, "com.byted.broadcast.lite"));
            LottieCompositionFactory.fromJsonInputStream(inputStream, null).addListener(listenerAdapter);
            return listenerAdapter;
        }

        @Deprecated
        public static Cancellable fromJsonString(String str, OnCompositionLoadedListener onCompositionLoadedListener) {
            ListenerAdapter listenerAdapter = new ListenerAdapter((OnCompositionLoadedListener) ZeusTransformUtils.wrapperContextForParams(onCompositionLoadedListener, OnCompositionLoadedListener.class, "com.byted.broadcast.lite"));
            LottieCompositionFactory.fromJsonString(str, null).addListener(listenerAdapter);
            return listenerAdapter;
        }

        @Deprecated
        public static Cancellable fromJsonReader(JsonReader jsonReader, OnCompositionLoadedListener onCompositionLoadedListener) {
            ListenerAdapter listenerAdapter = new ListenerAdapter((OnCompositionLoadedListener) ZeusTransformUtils.wrapperContextForParams(onCompositionLoadedListener, OnCompositionLoadedListener.class, "com.byted.broadcast.lite"));
            LottieCompositionFactory.fromJsonReader(jsonReader, null).addListener(listenerAdapter);
            return listenerAdapter;
        }

        @Deprecated
        public static LottieComposition fromFileSync(Context context, String str) {
            return (LottieComposition) ZeusTransformUtils.preCheckCast(LottieCompositionFactory.fromAssetSync((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
        }

        @Deprecated
        public static LottieComposition fromInputStreamSync(InputStream inputStream) {
            return (LottieComposition) ZeusTransformUtils.preCheckCast(LottieCompositionFactory.fromJsonInputStreamSync(inputStream, null).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
        }

        @Deprecated
        public static LottieComposition fromInputStreamSync(InputStream inputStream, boolean z) {
            if (z) {
                Log.w(L.TAG, "Lottie now auto-closes input stream!");
            }
            return (LottieComposition) ZeusTransformUtils.preCheckCast(LottieCompositionFactory.fromJsonInputStreamSync(inputStream, null).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
        }

        @Deprecated
        public static LottieComposition fromJsonSync(Resources resources, JSONObject jSONObject) {
            return (LottieComposition) ZeusTransformUtils.preCheckCast(LottieCompositionFactory.fromJsonSync(jSONObject, null).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
        }

        @Deprecated
        public static LottieComposition fromJsonSync(String str) {
            return (LottieComposition) ZeusTransformUtils.preCheckCast(LottieCompositionFactory.fromJsonStringSync(str, null).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
        }

        @Deprecated
        public static LottieComposition fromJsonSync(JsonReader jsonReader) throws IOException {
            return (LottieComposition) ZeusTransformUtils.preCheckCast(LottieCompositionFactory.fromJsonReaderSync(jsonReader, null).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        private static final class ListenerAdapter implements Cancellable, LottieListener<LottieComposition> {
            private boolean cancelled;
            private final OnCompositionLoadedListener listener;

            @Override // com.airbnb.lottie.LottieListener
            public /* synthetic */ void onResult(LottieComposition lottieComposition) {
                onResult2((LottieComposition) ZeusTransformUtils.preCheckCast(lottieComposition, LottieComposition.class, "com.byted.broadcast.lite"));
            }

            private ListenerAdapter(OnCompositionLoadedListener onCompositionLoadedListener) {
                OnCompositionLoadedListener onCompositionLoadedListener2 = (OnCompositionLoadedListener) ZeusTransformUtils.wrapperContextForParams(onCompositionLoadedListener, OnCompositionLoadedListener.class, "com.byted.broadcast.lite");
                this.cancelled = false;
                this.listener = onCompositionLoadedListener2;
            }

            /* renamed from: onResult, reason: avoid collision after fix types in other method */
            public void onResult2(LottieComposition lottieComposition) {
                if (this.cancelled) {
                    return;
                }
                this.listener.onCompositionLoaded(lottieComposition);
            }

            @Override // com.airbnb.lottie.Cancellable
            public void cancel() {
                this.cancelled = true;
            }
        }
    }

    public void setBitmapReady(boolean z) {
        this.isBitmapReady = z;
    }

    public boolean isBitmapReady() {
        return this.isBitmapReady;
    }

    public void setNeedPolyfill(boolean z) {
        this.needPolyfill = z;
    }

    public boolean isNeedPolyfill() {
        return this.needPolyfill;
    }
}
