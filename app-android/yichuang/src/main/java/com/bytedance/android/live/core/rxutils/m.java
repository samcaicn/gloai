package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: RxUtil.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class m implements Function {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function1 f3504a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Function1 function1) {
        this.f3504a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
    }

    public final /* synthetic */ Object apply(Object obj) {
        return this.f3504a.invoke(obj);
    }
}
