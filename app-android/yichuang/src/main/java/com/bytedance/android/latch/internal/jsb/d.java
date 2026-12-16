package com.bytedance.android.latch.internal.jsb;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: AttachComponentMethodBase.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class d implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function1 f2118a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Function1 function1) {
        this.f2118a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
    }

    public final /* synthetic */ void accept(Object obj) {
        l.b(this.f2118a.invoke(obj), "invoke(...)");
    }
}
