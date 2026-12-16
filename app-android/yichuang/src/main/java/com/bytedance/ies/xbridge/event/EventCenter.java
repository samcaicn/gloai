package com.bytedance.ies.xbridge.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: EventCenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0007J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0014H\u0007J \u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0004H\u0007J\u001c\u0010\u001e\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0007J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000eH\u0007J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0004H\u0007J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0014H\u0007J\u001c\u0010$\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR-\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00060\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0015\u0010\u0011¨\u0006%"}, d2 = {"Lcom/bytedance/ies/xbridge/event/EventCenter;", "", "()V", "EVENT_EFFECTIVE_DURATION", "", "eventQueue", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/ies/xbridge/event/Event;", "getEventQueue", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "eventQueue$delegate", "Lkotlin/Lazy;", "eventSubscribers", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/ies/xbridge/event/Subscriber;", "getEventSubscribers", "()Ljava/util/concurrent/ConcurrentHashMap;", "eventSubscribers$delegate", "nativeSubscribers", "Lcom/bytedance/ies/xbridge/event/JsEventSubscriber;", "getNativeSubscribers", "nativeSubscribers$delegate", "enqueueEvent", "", Api.KEY_V1, "registerJsEventSubscriber", "eventName", "subscriber", "timestamp", "registerSubscriber", "release", "containerId", "setEventTTL", "timeInMills", "unregisterJsEventSubscriber", "unregisterSubscriber", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventCenter {
    public static final EventCenter a = new EventCenter();
    private static long b = 300000;
    private static final g c = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final g d = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final g e = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final CopyOnWriteArrayList<Event> a() {
        return (CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(c.a(), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final ConcurrentHashMap<String, CopyOnWriteArrayList<Subscriber>> b() {
        return (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(d.a(), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final ConcurrentHashMap<JsEventSubscriber, Subscriber> c() {
        return (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(e.a(), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private EventCenter() {
    }

    /* compiled from: EventCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/ies/xbridge/event/Event;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<CopyOnWriteArrayList<Event>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CopyOnWriteArrayList<Event> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* compiled from: EventCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/ies/xbridge/event/Subscriber;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<ConcurrentHashMap<String, CopyOnWriteArrayList<Subscriber>>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConcurrentHashMap<String, CopyOnWriteArrayList<Subscriber>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: EventCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/ies/xbridge/event/JsEventSubscriber;", "Lcom/bytedance/ies/xbridge/event/Subscriber;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<ConcurrentHashMap<JsEventSubscriber, Subscriber>> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConcurrentHashMap<JsEventSubscriber, Subscriber> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    @JvmStatic
    public static final void a(String str, JsEventSubscriber jsEventSubscriber) {
        JsEventSubscriber jsEventSubscriber2 = (JsEventSubscriber) ZeusTransformUtils.wrapperContextForParams(jsEventSubscriber, JsEventSubscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "eventName");
        l.d(jsEventSubscriber2, "subscriber");
        a(str, jsEventSubscriber2, System.currentTimeMillis());
    }

    @JvmStatic
    public static final void a(String str, JsEventSubscriber jsEventSubscriber, long j) {
        JsEventSubscriber jsEventSubscriber2 = (JsEventSubscriber) ZeusTransformUtils.wrapperContextForParams(jsEventSubscriber, JsEventSubscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "eventName");
        l.d(jsEventSubscriber2, "subscriber");
        String uuid = UUID.randomUUID().toString();
        l.b(uuid, "UUID.randomUUID().toString()");
        Subscriber subscriber = new Subscriber(uuid, j, (XBridgeMethod.e) ZeusTransformUtils.preCheckCast(new d(jsEventSubscriber2), XBridgeMethod.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
        ((Map) ZeusTransformUtils.preCheckCast(a.c(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(jsEventSubscriber2, subscriber);
        a(subscriber, str);
    }

    /* compiled from: EventCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ies/xbridge/event/EventCenter$registerJsEventSubscriber$internalSubscriber$1", "Lcom/bytedance/ies/xbridge/XBridgeMethod$JsEventDelegate;", "sendJsEvent", "", "eventName", "", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/XReadableMap;", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements XBridgeMethod.e {
        final /* synthetic */ JsEventSubscriber a;

        d(JsEventSubscriber jsEventSubscriber) {
            this.a = (JsEventSubscriber) ZeusTransformUtils.wrapperContextForParams(jsEventSubscriber, JsEventSubscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.xbridge.XBridgeMethod.e
        public void a(String str, XReadableMap xReadableMap) {
            XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(str, "eventName");
            this.a.a(new Js2NativeEvent(str, xReadableMap2));
        }
    }

    @JvmStatic
    public static final void b(String str, JsEventSubscriber jsEventSubscriber) {
        JsEventSubscriber jsEventSubscriber2 = (JsEventSubscriber) ZeusTransformUtils.wrapperContextForParams(jsEventSubscriber, JsEventSubscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "eventName");
        l.d(jsEventSubscriber2, "subscriber");
        EventCenter eventCenter = a;
        b((Subscriber) ZeusTransformUtils.preCheckCast(eventCenter.c().get(jsEventSubscriber2), Subscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        eventCenter.c().remove(jsEventSubscriber2);
    }

    @JvmStatic
    public static final void a(Subscriber subscriber, String str) {
        XBridgeMethod.e c2;
        if (subscriber == null || str == null) {
            return;
        }
        EventCenter eventCenter = a;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(eventCenter.b().get(str), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            ((Map) ZeusTransformUtils.preCheckCast(eventCenter.b(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(subscriber)) {
            return;
        }
        copyOnWriteArrayList.add(subscriber);
        ((Map) ZeusTransformUtils.preCheckCast(eventCenter.b(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, copyOnWriteArrayList);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(eventCenter.a(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            Event event = (Event) ZeusTransformUtils.preCheckCast(it.next(), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (l.a(event.getEventName(), str) && subscriber.getB() <= event.getTimestamp() && (c2 = subscriber.getC()) != null) {
                c2.a(str, event.getParams());
            }
        }
    }

    @JvmStatic
    public static final void b(Subscriber subscriber, String str) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (subscriber == null || str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(a.b().get(str), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        copyOnWriteArrayList.remove(subscriber);
    }

    @JvmStatic
    public static final void a(Event event) {
        if ((event != null ? event.getEventName() : null) == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet();
        Iterator<Event> it = a.a().iterator();
        l.b(it, "eventQueue.iterator()");
        while (it.hasNext()) {
            Event event2 = (Event) ZeusTransformUtils.preCheckCast(it.next(), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (Math.abs(currentTimeMillis - event2.getTimestamp()) > b) {
                concurrentSkipListSet.add(event2);
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(concurrentSkipListSet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it2.hasNext()) {
            a.a().remove((Event) ZeusTransformUtils.preCheckCast(it2.next(), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        EventCenter eventCenter = a;
        eventCenter.a().add(event);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(eventCenter.b().get(event.getEventName()), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (copyOnWriteArrayList != null) {
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it3.hasNext()) {
                XBridgeMethod.e c2 = ((Subscriber) ZeusTransformUtils.preCheckCast(it3.next(), Subscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC();
                if (c2 != null) {
                    c2.a(event.getEventName(), event.getParams());
                }
            }
        }
    }

    @JvmStatic
    public static final void a(String str) {
        l.d(str, "containerId");
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(a.b(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(entry.getValue(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                Subscriber subscriber = (Subscriber) ZeusTransformUtils.preCheckCast(it2.next(), Subscriber.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (l.a(subscriber.getA(), str)) {
                    ((CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(entry.getValue(), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).remove(subscriber);
                }
            }
        }
    }
}
