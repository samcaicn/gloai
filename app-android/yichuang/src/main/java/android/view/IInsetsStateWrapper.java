package android.view;

import android.util.SparseArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IInsetsStateWrapper {
    default IInsetsStateExt getExtImpl() {
        return new IInsetsStateExt() { // from class: android.view.IInsetsStateWrapper.1
        };
    }

    default SparseArray<InsetsSource> getSources() {
        return new SparseArray<>();
    }
}
