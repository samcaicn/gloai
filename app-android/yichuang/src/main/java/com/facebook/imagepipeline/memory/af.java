package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.bytedance.applog.throttle.CongestionController;
import javax.annotation.Nullable;

/* compiled from: PoolParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class af {
    public final int a;
    public final int b;
    public final SparseIntArray c;
    public final int d;
    public final int e;
    public boolean f;
    public final int g;

    public af(int i, int i2, @Nullable SparseIntArray sparseIntArray) {
        this(i, i2, sparseIntArray, 0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, -1);
    }

    public af(int i, int i2, @Nullable SparseIntArray sparseIntArray, int i3, int i4, int i5) {
        com.facebook.common.internal.h.b(i >= 0 && i2 >= i);
        this.b = i;
        this.a = i2;
        this.c = sparseIntArray;
        this.d = i3;
        this.e = i4;
        this.g = i5;
    }
}
