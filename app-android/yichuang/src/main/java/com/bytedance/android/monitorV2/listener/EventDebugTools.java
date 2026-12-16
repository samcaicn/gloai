package com.bytedance.android.monitorV2.listener;

import com.bytedance.android.monitorV2.ValidationReport;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.l.b;
import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EventDebugTools.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/monitorV2/listener/EventDebugTools;", "Lcom/bytedance/android/monitorV2/listener/IHybridEventListener;", "()V", "onEventCreated", "", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "onEventSampled", "onEventTerminated", "onEventUploaded", "Companion", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventDebugTools implements IHybridEventListener {
    public static final a a = new a(null);
    private static final String b = b;
    private static final String b = b;

    /* compiled from: EventDebugTools.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/monitorV2/listener/EventDebugTools$Companion;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.k.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void a(HybridEvent hybridEvent) {
        l.d(hybridEvent, Api.KEY_V1);
        ValidationReport.a.a(hybridEvent);
        b.a(b, hybridEvent.getEventId() + " - " + hybridEvent.getEventType() + " onEventCreate");
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void b(HybridEvent hybridEvent) {
        l.d(hybridEvent, Api.KEY_V1);
        ValidationReport.a.a(hybridEvent);
        b.a(b, hybridEvent.getEventId() + " - " + hybridEvent.getEventType() + " onEventTerminated eventPhase: + " + hybridEvent.getState().getA());
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void c(HybridEvent hybridEvent) {
        l.d(hybridEvent, Api.KEY_V1);
        ValidationReport.a.a(hybridEvent);
        b.a(b, hybridEvent.getEventId() + " - " + hybridEvent.getEventType() + " onEventSampled");
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void d(HybridEvent hybridEvent) {
        l.d(hybridEvent, Api.KEY_V1);
        ValidationReport.a.a(hybridEvent);
        b.a(b, hybridEvent.getEventId() + " - " + hybridEvent.getEventType() + " onEventUploaded");
    }
}
