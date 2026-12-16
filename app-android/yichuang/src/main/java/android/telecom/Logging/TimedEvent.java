package android.telecom.Logging;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class TimedEvent<T> {
    public abstract T getKey();

    public abstract long getTime();

    public static <T> Map<T, Double> averageTimings(Collection<? extends TimedEvent<T>> events) {
        HashMap<T, Integer> counts = new HashMap<>();
        HashMap<T, Double> result = new HashMap<>();
        for (TimedEvent<T> entry : events) {
            if (counts.containsKey(entry.getKey())) {
                counts.put(entry.getKey(), Integer.valueOf(counts.get(entry.getKey()).intValue() + 1));
                result.put(entry.getKey(), Double.valueOf(result.get(entry.getKey()).doubleValue() + entry.getTime()));
            } else {
                counts.put(entry.getKey(), 1);
                result.put(entry.getKey(), Double.valueOf(entry.getTime()));
            }
        }
        for (Map.Entry<T, Double> entry2 : result.entrySet()) {
            result.put(entry2.getKey(), Double.valueOf(entry2.getValue().doubleValue() / counts.get(entry2.getKey()).intValue()));
        }
        return result;
    }
}
