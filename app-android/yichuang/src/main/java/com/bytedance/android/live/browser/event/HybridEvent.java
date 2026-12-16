package com.bytedance.android.live.browser.event;

import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.model.HybridActionEvent;
import kotlin.Metadata;

/* compiled from: HybridEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/event/HybridEvent;", "Lcom/bytedance/android/live/browser/event/IHybridEvent;", "()V", "TAG", "", "onDestroy", "", "url", "containerId", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridEvent {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridEvent f2458a = new HybridEvent();

    private HybridEvent() {
    }

    public void a(String str, String str2) {
        HybridActionEvent hybridActionEvent = new HybridActionEvent("hybrid_container_destroy", str, str2, null, 8, null);
        a.c("HybridEvent", hybridActionEvent.toString());
        com.bytedance.android.livesdk.ak.a.a().a(hybridActionEvent);
    }
}
