package com.airbnb.lottie;

import android.util.Log;
import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.MeanCalculator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PerformanceTracker {
    private boolean onlyEnabledSaveFrame = false;
    private boolean enabled = false;
    private final Set<FrameListener> frameListeners = new ArraySet();
    private final Map<String, MeanCalculator> layerRenderTimes = new HashMap();
    private final Comparator<Pair<String, Float>> floatComparator = new Comparator<Pair<String, Float>>() { // from class: com.airbnb.lottie.PerformanceTracker.1
        @Override // java.util.Comparator
        public /* synthetic */ int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            return compare2((Pair<String, Float>) ZeusTransformUtils.preCheckCast(pair, Pair.class, "com.byted.broadcast.lite"), (Pair<String, Float>) ZeusTransformUtils.preCheckCast(pair2, Pair.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(pair.second, Float.class, "com.byted.broadcast.lite")).floatValue();
            float floatValue2 = ((Float) ZeusTransformUtils.preCheckCast(pair2.second, Float.class, "com.byted.broadcast.lite")).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface FrameListener {
        void onFrameRendered(float f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setOnlyEnabledRecord(boolean z) {
        this.onlyEnabledSaveFrame = z;
    }

    public void recordRenderTime(String str, float f) {
        boolean z = this.enabled;
        if (z || this.onlyEnabledSaveFrame) {
            if (!this.onlyEnabledSaveFrame || z) {
                MeanCalculator meanCalculator = (MeanCalculator) ZeusTransformUtils.preCheckCast(this.layerRenderTimes.get(str), MeanCalculator.class, "com.byted.broadcast.lite");
                if (meanCalculator == null) {
                    meanCalculator = new MeanCalculator();
                    this.layerRenderTimes.put(str, meanCalculator);
                }
                meanCalculator.add(f);
            }
            if (str.equals("__container")) {
                Iterator<FrameListener> it = this.frameListeners.iterator();
                while (it.hasNext()) {
                    ((FrameListener) ZeusTransformUtils.preCheckCast(it.next(), FrameListener.class, "com.byted.broadcast.lite")).onFrameRendered(f);
                }
            }
        }
    }

    public void addFrameListener(FrameListener frameListener) {
        this.frameListeners.add((FrameListener) ZeusTransformUtils.wrapperContextForParams(frameListener, FrameListener.class, "com.byted.broadcast.lite"));
    }

    public void removeFrameListener(FrameListener frameListener) {
        FrameListener frameListener2 = (FrameListener) ZeusTransformUtils.wrapperContextForParams(frameListener, FrameListener.class, "com.byted.broadcast.lite");
        if (OptConfig.AB.optSwitch) {
            this.frameListeners.remove(frameListener2);
        } else {
            this.frameListeners.add(frameListener2);
        }
    }

    public void clearRenderTimes() {
        this.layerRenderTimes.clear();
    }

    public void logRenderTimes() {
        if (this.enabled) {
            List<Pair<String, Float>> sortedRenderTimes = getSortedRenderTimes();
            Log.d(L.TAG, "Render times:");
            for (int i = 0; i < sortedRenderTimes.size(); i++) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(sortedRenderTimes.get(i), Pair.class, "com.byted.broadcast.lite");
                Log.d(L.TAG, String.format("\t\t%30s:%.2f", pair.first, pair.second));
            }
        }
    }

    public List<Pair<String, Float>> getSortedRenderTimes() {
        if (!this.enabled) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.layerRenderTimes.size());
        Iterator<Map.Entry<String, MeanCalculator>> it = this.layerRenderTimes.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            arrayList.add(new Pair(entry.getKey(), Float.valueOf(((MeanCalculator) ZeusTransformUtils.preCheckCast(entry.getValue(), MeanCalculator.class, "com.byted.broadcast.lite")).getMean())));
        }
        Collections.sort(arrayList, this.floatComparator);
        return arrayList;
    }
}
