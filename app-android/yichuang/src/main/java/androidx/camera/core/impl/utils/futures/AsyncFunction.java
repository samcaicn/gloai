package androidx.camera.core.impl.utils.futures;

import androidx.annotation.Nullable;
import glide.m_.b.a.a.a;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface AsyncFunction<I, O> {
    a<O> apply(@Nullable I i);
}
