package com.ss.texturerender.effect;

import com.ss.texturerender.TextureRenderLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectConfig {
    private static final String LOG_TAG = "EffectConfig";
    private boolean openSR = false;
    private boolean openSharpen = false;
    private ConcurrentHashMap<Integer, Integer> mEffectOpenMap = new ConcurrentHashMap<>();

    public boolean isOpenSR() {
        return this.openSR;
    }

    public EffectConfig setOpenSR(boolean z) {
        this.openSR = z;
        this.mEffectOpenMap.put(5, Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public boolean isOpenSharpen() {
        return this.openSharpen;
    }

    public EffectConfig setOpenSharpen(boolean z) {
        this.openSharpen = z;
        this.mEffectOpenMap.put(1, Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public EffectConfig setEffectOpen(int i, int i2) {
        TextureRenderLog.d(LOG_TAG, "setEffectOpen effect:" + i + ",isOpen:" + i2);
        if (i == 1) {
            this.openSharpen = i2 == 1;
        }
        if (i == 5) {
            this.openSR = i2 == 1;
        }
        this.mEffectOpenMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        return this;
    }

    public boolean getEffectOpen(int i) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.mEffectOpenMap.get(Integer.valueOf(i)), Integer.class, "com.byted.broadcast.lite");
        return num != null && num.intValue() == 1;
    }

    public boolean isSubSet(EffectConfig effectConfig) {
        boolean z = effectConfig.openSR;
        if (z && !this.openSR) {
            return false;
        }
        boolean z2 = effectConfig.openSharpen;
        if (z2 && !this.openSharpen) {
            return false;
        }
        if (z2 || z) {
            return true;
        }
        return (this.openSR || this.openSharpen) ? false : true;
    }

    public boolean hasFboEffect() {
        Iterator<Map.Entry<Integer, Integer>> it = this.mEffectOpenMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1 && ((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, "com.byted.broadcast.lite")).intValue() != 5) {
                return true;
            }
        }
        return false;
    }

    public ConcurrentHashMap<Integer, Integer> getEffectConfigMap() {
        return this.mEffectOpenMap;
    }

    public String toString() {
        return "Config:[opengSR:" + this.openSR + " opengSharpen:" + this.openSharpen + " config:" + this.mEffectOpenMap.toString() + "]";
    }
}
