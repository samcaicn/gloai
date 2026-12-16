package com.android.ttcjpaysdk.base.eventbus;

import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EventManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/android/ttcjpaysdk/base/eventbus/EventManager;", "", "()V", "handler", "Landroid/os/Handler;", "observers", "Ljava/util/HashMap;", "", "Ljava/util/LinkedList;", "Lcom/android/ttcjpaysdk/base/eventbus/Observer;", "Lkotlin/collections/HashMap;", "notify", "", NotificationCompat.CATEGORY_EVENT, "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "notifyNow", "register", "observer", "unregister", "base-eventbus_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EventManager {
    public static final EventManager INSTANCE = new EventManager();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final HashMap<String, LinkedList<Observer>> observers = new HashMap<>();

    private EventManager() {
    }

    public final synchronized void register(Observer observer) {
        Class<? extends BaseEvent>[] listEvents;
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (observer2 != null && (listEvents = observer2.listEvents()) != null) {
            for (Class<? extends BaseEvent> cls : listEvents) {
                HashMap<String, LinkedList<Observer>> hashMap = observers;
                LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(hashMap.get(cls.getName()), LinkedList.class, "com.byted.broadcast.lite");
                if (linkedList == null) {
                    linkedList = new LinkedList();
                    Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                    String name = cls.getName();
                    l.b(name, "classEvent.name");
                    map.put(name, linkedList);
                }
                if (!linkedList.contains(observer2)) {
                    linkedList.add(observer2);
                }
            }
        }
    }

    public final synchronized void unregister(Observer observer) {
        Class<? extends BaseEvent>[] listEvents;
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (observer2 != null && (listEvents = observer2.listEvents()) != null) {
            for (Class<? extends BaseEvent> cls : listEvents) {
                LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(observers.get(cls.getName()), LinkedList.class, "com.byted.broadcast.lite");
                if (linkedList != null) {
                    linkedList.removeLastOccurrence(observer2);
                }
            }
        }
    }

    public final synchronized void notify(final BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(observers.get(event.getClass().getName()), LinkedList.class, "com.byted.broadcast.lite");
        if (linkedList != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(linkedList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                final Observer observer = (Observer) ZeusTransformUtils.preCheckCast(it.next(), Observer.class, "com.byted.broadcast.lite");
                handler.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(observer, event) { // from class: com.android.ttcjpaysdk.base.eventbus.EventManager$notify$$inlined$forEach$lambda$1
                    final /* synthetic */ BaseEvent $event$inlined;
                    final /* synthetic */ Observer $observer;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.$observer = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
                        this.$event$inlined = event;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.$observer.onEvent(this.$event$inlined);
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final synchronized void notifyNow(BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(observers.get(event.getClass().getName()), LinkedList.class, "com.byted.broadcast.lite");
        if (linkedList != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(linkedList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((Observer) ZeusTransformUtils.preCheckCast(it.next(), Observer.class, "com.byted.broadcast.lite")).onEvent(event);
            }
        }
    }
}
