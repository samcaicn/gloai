package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/lang/ThreadLocal;", "Landroid/os/Looper;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class LooperHelper$sLooperLocal$2 extends Lambda implements Function0<ThreadLocal<Looper>> {
    public static final LooperHelper$sLooperLocal$2 INSTANCE = new LooperHelper$sLooperLocal$2();

    LooperHelper$sLooperLocal$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ThreadLocal<Looper> invoke() {
        Field field = Looper.class.getDeclaredField("sThreadLocal");
        l.b(field, "field");
        field.setAccessible(true);
        Object obj = field.get(null);
        return (ThreadLocal) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj, ThreadLocal.class) ? obj : null, ThreadLocal.class, "com.byted.broadcast.lite");
    }
}
