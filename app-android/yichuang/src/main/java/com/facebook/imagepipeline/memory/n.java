package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.bytedance.android.sodecompress.constant.Constant;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;

/* compiled from: DefaultNativeMemoryChunkPoolParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n {
    public static af a() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(BytePatchException.ErrorCode.modifySameFile, 5);
        sparseIntArray.put(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O, 5);
        sparseIntArray.put(4096, 5);
        sparseIntArray.put(8192, 5);
        sparseIntArray.put(16384, 5);
        sparseIntArray.put(Constant.BUFFER_SIZE, 5);
        sparseIntArray.put(65536, 5);
        sparseIntArray.put(131072, 5);
        sparseIntArray.put(262144, 2);
        sparseIntArray.put(524288, 2);
        sparseIntArray.put(1048576, 2);
        return new af(b(), c(), sparseIntArray);
    }

    private static int b() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min < 16777216) {
            return 3145728;
        }
        return min < 33554432 ? 6291456 : 12582912;
    }

    private static int c() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min < 16777216) {
            return min / 2;
        }
        return (min / 4) * 3;
    }
}
