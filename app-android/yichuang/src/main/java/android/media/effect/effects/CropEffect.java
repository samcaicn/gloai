package android.media.effect.effects;

import android.filterpacks.imageproc.CropRectFilter;
import android.media.effect.EffectContext;
import android.media.effect.SizeChangeEffect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class CropEffect extends SizeChangeEffect {
    public CropEffect(EffectContext context, String name) {
        super(context, name, CropRectFilter.class, "image", "image", new Object[0]);
    }
}
