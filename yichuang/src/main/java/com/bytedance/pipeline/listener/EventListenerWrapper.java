package com.bytedance.pipeline.listener;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventListenerWrapper extends EventListener {
    private List<EventListener> mListeners;

    public EventListenerWrapper(EventListener... eventListenerArr) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.mListeners = copyOnWriteArrayList;
        if (eventListenerArr == null) {
            return;
        }
        copyOnWriteArrayList.addAll(Arrays.asList(eventListenerArr));
    }

    public void addListener(EventListener eventListener) {
        if (eventListener == null) {
            return;
        }
        this.mListeners.add(eventListener);
    }

    public void removeListener(EventListener eventListener) {
        if (eventListener == null) {
            return;
        }
        this.mListeners.remove(eventListener);
    }

    @Override // com.bytedance.pipeline.listener.EventListener
    public <T> void onStart(Chain<T> chain, Interceptor interceptor) {
        Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<EventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            EventListener eventListener = (EventListener) ZeusTransformUtils.preCheckCast(it.next(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListener != null) {
                eventListener.onStart(chain2, interceptor);
            }
        }
    }

    @Override // com.bytedance.pipeline.listener.EventListener
    public <T> void onEnd(Chain<T> chain, Interceptor interceptor) {
        Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<EventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            EventListener eventListener = (EventListener) ZeusTransformUtils.preCheckCast(it.next(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListener != null) {
                eventListener.onEnd(chain2, interceptor);
            }
        }
    }

    @Override // com.bytedance.pipeline.listener.EventListener
    public <T> void onPipelineEnd(Chain<T> chain, Interceptor interceptor) {
        Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<EventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            EventListener eventListener = (EventListener) ZeusTransformUtils.preCheckCast(it.next(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListener != null) {
                eventListener.onPipelineEnd(chain2, interceptor);
            }
        }
    }

    @Override // com.bytedance.pipeline.listener.EventListener
    public <T> void onException(Chain<T> chain, Interceptor interceptor, Throwable th) {
        Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<EventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            EventListener eventListener = (EventListener) ZeusTransformUtils.preCheckCast(it.next(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListener != null) {
                eventListener.onException(chain2, interceptor, th);
            }
        }
    }

    @Override // com.bytedance.pipeline.listener.EventListener
    public <T> void onPostException(Chain<T> chain, Interceptor interceptor, Throwable th) {
        Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<EventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            EventListener eventListener = (EventListener) ZeusTransformUtils.preCheckCast(it.next(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListener != null) {
                eventListener.onPostException(chain2, interceptor, th);
            }
        }
    }

    @Override // com.bytedance.pipeline.listener.EventListener
    public <T> void onChainException(Chain<T> chain, Interceptor interceptor, Throwable th) {
        Chain<T> chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<EventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            EventListener eventListener = (EventListener) ZeusTransformUtils.preCheckCast(it.next(), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListener != null) {
                eventListener.onChainException(chain2, interceptor, th);
            }
        }
    }
}
