package com.lynx.tasm.animation;

import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.lynx.tasm.base.LLog;

/* compiled from: PropertyFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    public static final String a(int i) {
        if (i == 1) {
            return "opacity";
        }
        if (i == 2) {
            return "scaleX";
        }
        switch (i) {
            case 4:
                return "scaleY";
            case 8:
                return "scaleXY";
            case 16:
                return "width";
            case 32:
                return "height";
            case 64:
                return "background-color";
            case RoomErrorKt.ERROR_CODE_TEEN_MODE /* 128 */:
                return "visibility";
            case 256:
                return "left";
            case Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O /* 512 */:
                return "top";
            case BytePatchException.ErrorCode.modifySameFile /* 1024 */:
                return "right";
            case Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O /* 2048 */:
                return "bottom";
            case 4096:
                return "transform";
            default:
                LLog.a(new IllegalArgumentException("Unsupported animated property: " + i));
                return "none";
        }
    }
}
