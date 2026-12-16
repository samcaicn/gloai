package android.media.effect.effects;

import android.filterpacks.imageproc.RedEyeFilter;
import android.media.effect.EffectContext;
import android.media.effect.SingleFilterEffect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class RedEyeEffect extends SingleFilterEffect {
    public RedEyeEffect(EffectContext context, String name) {
        super(context, name, RedEyeFilter.class, "image", "image", new Object[0]);
    }
}
