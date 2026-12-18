package com.bytedance.android.live.core.rxutils.autodispose.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import java.util.Objects;

/* compiled from: AutoDisposeAndroidPlugins.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile BooleanSupplier f3416a;

    public static boolean a(BooleanSupplier booleanSupplier) {
        BooleanSupplier booleanSupplier2 = (BooleanSupplier) ZeusTransformUtils.wrapperContextForParams(booleanSupplier, BooleanSupplier.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(booleanSupplier2, "defaultChecker == null");
        BooleanSupplier booleanSupplier3 = f3416a;
        try {
            if (booleanSupplier3 == null) {
                return booleanSupplier2.getAsBoolean();
            }
            return booleanSupplier3.getAsBoolean();
        } catch (Exception e) {
            throw Exceptions.propagate(e);
        }
    }
}
