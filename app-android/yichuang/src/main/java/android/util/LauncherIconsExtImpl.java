package android.util;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LauncherIconsExtImpl implements ILauncherIconsExt {
    public LauncherIconsExtImpl(Object object) {
    }

    public Drawable getCorpIconBadgeShadow(Resources overlayableRes) {
        return overlayableRes.getDrawable(201851465);
    }

    public Drawable getCorpIconBadgeColor(Resources overlayableRes) {
        return overlayableRes.getDrawable(201851464).getConstantState().newDrawable().mutate();
    }
}
