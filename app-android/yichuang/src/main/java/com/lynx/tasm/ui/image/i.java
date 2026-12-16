package com.lynx.tasm.ui.image;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.d.q;

/* compiled from: LynxCoverStartScaleType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i implements q.b {
    public Matrix a(Matrix matrix, Rect rect, int i, int i2, float f2, float f3) {
        float width = rect.width() / i;
        float height = rect.height() / i2;
        float max = Math.max(width, height);
        float f4 = rect.left;
        float f5 = rect.top;
        if (width > height) {
            matrix.postTranslate(f4, 0.0f);
        } else {
            matrix.postTranslate(0.0f, f5);
        }
        matrix.setScale(max, max);
        return matrix;
    }
}
