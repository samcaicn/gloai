package android.media.effect.effects;

import android.filterpacks.imageproc.ContrastFilter;
import android.media.effect.EffectContext;
import android.media.effect.SingleFilterEffect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class ContrastEffect extends SingleFilterEffect {
    public ContrastEffect(EffectContext context, String name) {
        super(context, name, ContrastFilter.class, "image", "image", new Object[0]);
    }
}
