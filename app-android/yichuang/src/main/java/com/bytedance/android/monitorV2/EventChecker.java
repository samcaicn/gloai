package com.bytedance.android.monitorV2;

import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.listener.IHybridEventListener;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EventChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\u0005R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/monitorV2/EventChecker;", "", "()V", "eventListenerList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/monitorV2/listener/IHybridEventListener;", "Lkotlin/collections/ArrayList;", "getEventListenerList", "()Ljava/util/ArrayList;", "setEventListenerList", "(Ljava/util/ArrayList;)V", "createEventListener", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventChecker {
    public static final EventChecker a = new EventChecker();
    private static ArrayList<IHybridEventListener> b = new ArrayList<>();

    private EventChecker() {
    }

    public final ArrayList<IHybridEventListener> a() {
        return b;
    }

    /* compiled from: EventChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/monitorV2/EventChecker$createEventListener$1", "Lcom/bytedance/android/monitorV2/listener/IHybridEventListener;", "onEventCreated", "", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "onEventSampled", "onEventTerminated", "onEventUploaded", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements IHybridEventListener {
        a() {
        }

        @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
        public void a(HybridEvent hybridEvent) {
            l.d(hybridEvent, Api.KEY_V1);
            hybridEvent.getState().a(HybridEvent.a.EVENT_CREATE);
            Iterator<IHybridEventListener> it = EventChecker.a.a().iterator();
            while (it.hasNext()) {
                ((IHybridEventListener) ZeusTransformUtils.preCheckCast(it.next(), IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(hybridEvent);
            }
        }

        @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
        public void b(HybridEvent hybridEvent) {
            l.d(hybridEvent, Api.KEY_V1);
            hybridEvent.getState().a(HybridEvent.a.EVENT_TERMINATED);
            Iterator<IHybridEventListener> it = EventChecker.a.a().iterator();
            while (it.hasNext()) {
                ((IHybridEventListener) ZeusTransformUtils.preCheckCast(it.next(), IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(hybridEvent);
            }
        }

        @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
        public void c(HybridEvent hybridEvent) {
            l.d(hybridEvent, Api.KEY_V1);
            hybridEvent.getState().a(HybridEvent.a.SAMPLE_THROW);
            Iterator<IHybridEventListener> it = EventChecker.a.a().iterator();
            while (it.hasNext()) {
                ((IHybridEventListener) ZeusTransformUtils.preCheckCast(it.next(), IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(hybridEvent);
            }
        }

        @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
        public void d(HybridEvent hybridEvent) {
            l.d(hybridEvent, Api.KEY_V1);
            hybridEvent.getState().a(HybridEvent.a.EVENT_UPLOAD);
            Iterator<IHybridEventListener> it = EventChecker.a.a().iterator();
            while (it.hasNext()) {
                ((IHybridEventListener) ZeusTransformUtils.preCheckCast(it.next(), IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(hybridEvent);
            }
        }
    }

    public final IHybridEventListener b() {
        return (IHybridEventListener) ZeusTransformUtils.preCheckCast(new a(), IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
