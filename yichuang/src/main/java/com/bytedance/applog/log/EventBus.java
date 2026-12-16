package com.bytedance.applog.log;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventBus extends Thread implements Handler.Callback {
    private static final int EMIT_EVENT_MSG = 1;
    private static final int LIMIT_CACHE_EVENT_SIZE = 100;
    public static AbsSingleton<EventBus> global = new AbsSingleton<EventBus>() { // from class: com.bytedance.applog.log.EventBus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.applog.log.AbsSingleton
        public EventBus create(Object... objArr) {
            return new EventBus();
        }
    };
    private Handler eventHandler;
    private final Map<String, List<Subscription>> subscriptionMap = new ConcurrentHashMap();
    private final LinkedList<MessageEvent> cache = new LinkedList<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface DataFetcher {
        Object fetch();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Subscription {
        void sub(Object obj);
    }

    public EventBus() {
        start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class MessageEvent {
        Object data;
        String event;

        MessageEvent(String str, Object obj) {
            this.event = str;
            this.data = obj;
        }
    }

    public void emit(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MessageEvent messageEvent = new MessageEvent(str, obj);
        if (!this.subscriptionMap.containsKey(str)) {
            cache(messageEvent);
        } else {
            emit(messageEvent);
        }
    }

    public void emit(String str, DataFetcher dataFetcher) {
        DataFetcher dataFetcher2 = (DataFetcher) ZeusTransformUtils.wrapperContextForParams(dataFetcher, DataFetcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str) || dataFetcher2 == null) {
            return;
        }
        MessageEvent messageEvent = new MessageEvent(str, dataFetcher2.fetch());
        if (!this.subscriptionMap.containsKey(str)) {
            cache(messageEvent);
        } else {
            emit(messageEvent);
        }
    }

    public synchronized void listen(String str, Subscription subscription) {
        Subscription subscription2 = (Subscription) ZeusTransformUtils.wrapperContextForParams(subscription, Subscription.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Subscription> list = (List) ZeusTransformUtils.preCheckCast(this.subscriptionMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(subscription2);
        this.subscriptionMap.put(str, list);
        handleCache();
    }

    public synchronized void remove(String str, Subscription subscription) {
        Subscription subscription2 = (Subscription) ZeusTransformUtils.wrapperContextForParams(subscription, Subscription.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Subscription> list = (List) ZeusTransformUtils.preCheckCast(this.subscriptionMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list != null && list.contains(subscription2)) {
            list.remove(subscription2);
            if (list.size() == 0) {
                this.subscriptionMap.remove(str);
            } else {
                this.subscriptionMap.put(str, list);
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        Looper.prepare();
        this.eventHandler = new Handler(this);
        Looper.loop();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            emitEvent((MessageEvent) ZeusTransformUtils.preCheckCast(message.obj, MessageEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return true;
    }

    private void emit(MessageEvent messageEvent) {
        Handler handler = this.eventHandler;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1, messageEvent));
        } else {
            emitEvent(messageEvent);
        }
    }

    private void emitEvent(MessageEvent messageEvent) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.subscriptionMap.get(messageEvent.event), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        byte[] bArr = null;
        try {
            if ("applog_event_upload_eid".equals(messageEvent.event) && ZeusTransformUtils.instanceOf(messageEvent.data, JSONObject.class) && ((JSONObject) ZeusTransformUtils.preCheckCast(messageEvent.data, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).has("$$EVENT_LOCAL_IDS")) {
                Object opt = ((JSONObject) ZeusTransformUtils.preCheckCast(messageEvent.data, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).opt("$$EVENT_LOCAL_IDS");
                if (ZeusTransformUtils.instanceOf(opt, Collection.class)) {
                    hashSet.addAll((Collection) ZeusTransformUtils.preCheckCast(opt, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            } else if ("applog_do_request_end".equals(messageEvent.event) && ZeusTransformUtils.instanceOf(messageEvent.data, JSONObject.class) && ((JSONObject) ZeusTransformUtils.preCheckCast(messageEvent.data, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).has("responseByte")) {
                Object opt2 = ((JSONObject) ZeusTransformUtils.preCheckCast(messageEvent.data, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).opt("responseByte");
                if (opt2 instanceof byte[]) {
                    bArr = (byte[]) ((byte[]) opt2).clone();
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Subscription subscription = (Subscription) ZeusTransformUtils.preCheckCast(it.next(), Subscription.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(messageEvent.data, JSONObject.class)) {
                    try {
                        JSONObject jSONObject = new JSONObject(messageEvent.data.toString());
                        if (!hashSet.isEmpty()) {
                            jSONObject.put("$$EVENT_LOCAL_IDS", hashSet);
                        }
                        if (bArr != null) {
                            jSONObject.put("responseByte", bArr);
                        }
                        subscription.sub(jSONObject);
                    } catch (JSONException unused) {
                        subscription.sub(messageEvent.data);
                    }
                } else {
                    subscription.sub(messageEvent.data);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void cache(MessageEvent messageEvent) {
        synchronized (this.cache) {
            if (this.cache.size() >= 100) {
                this.cache.poll();
            }
            this.cache.add(messageEvent);
        }
    }

    private void handleCache() {
        synchronized (this.cache) {
            ArrayList arrayList = new ArrayList(this.cache);
            this.cache.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                emit((MessageEvent) ZeusTransformUtils.preCheckCast(it.next(), MessageEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }
}
