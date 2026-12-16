package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: RxUtil.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class l implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function1 f3503a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Function1 function1) {
        this.f3503a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
    }

    public final /* synthetic */ void accept(Object obj) {
        kotlin.jvm.internal.l.b(this.f3503a.invoke(obj), "invoke(...)");
    }
}
