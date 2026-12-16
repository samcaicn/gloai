package org.apache.xml.dtm;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public abstract class DTMAxisTraverser {
    public abstract int next(int i, int i2);

    public abstract int next(int i, int i2, int i3);

    public int first(int context) {
        return next(context, context);
    }

    public int first(int context, int extendedTypeID) {
        return next(context, context, extendedTypeID);
    }
}
