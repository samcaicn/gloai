package com.airbnb.lottie.model;

import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.opt.OptConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieCompositionCache {
    private static final int CACHE_SIZE_MB = 10;
    private static final LottieCompositionCache INSTANCE = new LottieCompositionCache();
    private final LruCache<String, LottieComposition> cache;

    public static LottieCompositionCache getInstance() {
        return INSTANCE;
    }

    LottieCompositionCache() {
        if (OptConfig.AB.optSwitch) {
            if (OptConfig.AB.optMemory && OptConfig.Settings.isLowDevice) {
                this.cache = new LruCache<>(12);
                return;
            } else {
                this.cache = new LruCache<>(20);
                return;
            }
        }
        this.cache = new LruCache<>(10485760);
    }

    public LottieComposition getRawRes(int i) {
        return get(Integer.toString(i));
    }

    public LottieComposition get(String str) {
        if (str == null) {
            return null;
        }
        return (LottieComposition) ZeusTransformUtils.preCheckCast(this.cache.get(str), LottieComposition.class, "com.byted.broadcast.lite");
    }

    public void put(int i, LottieComposition lottieComposition) {
        put(Integer.toString(i), lottieComposition);
    }

    public void put(String str, LottieComposition lottieComposition) {
        if (str == null) {
            return;
        }
        this.cache.put(str, lottieComposition);
    }

    public void clear() {
        this.cache.evictAll();
    }

    public void resize(int i) {
        this.cache.resize(i);
    }

    public String getCacheSet() {
        return this.cache.snapshot().keySet().toString();
    }
}
