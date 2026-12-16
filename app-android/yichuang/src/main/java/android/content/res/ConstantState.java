package android.content.res;

import android.content.res.Resources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class ConstantState<T> {
    public abstract int getChangingConfigurations();

    public abstract T newInstance();

    public T newInstance(Resources res) {
        return newInstance();
    }

    public T newInstance(Resources res, Resources.Theme theme) {
        return newInstance(res);
    }
}
