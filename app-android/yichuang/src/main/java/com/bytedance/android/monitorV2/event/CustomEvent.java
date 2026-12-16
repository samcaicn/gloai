package com.bytedance.android.monitorV2.event;

import com.bytedance.android.monitorV2.entity.c;
import kotlin.Metadata;

/* compiled from: CustomEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/monitorV2/event/CustomEvent;", "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "()V", "customInfo", "Lcom/bytedance/android/monitorV2/entity/CustomInfo;", "getCustomInfo", "()Lcom/bytedance/android/monitorV2/entity/CustomInfo;", "setCustomInfo", "(Lcom/bytedance/android/monitorV2/entity/CustomInfo;)V", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class CustomEvent extends HybridEvent {
    private c a;

    public CustomEvent() {
        super("custom");
    }

    /* renamed from: a, reason: from getter */
    public final c getA() {
        return this.a;
    }

    public final void a(c cVar) {
        this.a = cVar;
    }
}
