package com.bytedance.android.live.core.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: UtilityKotlinExtentions.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class az implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function0 f3634a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public az(Function0 function0) {
        this.f3634a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        kotlin.jvm.internal.l.b(this.f3634a.invoke(), "invoke(...)");
    }
}
