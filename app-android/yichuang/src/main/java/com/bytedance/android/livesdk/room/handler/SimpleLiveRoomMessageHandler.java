package com.bytedance.android.livesdk.room.handler;

import com.bytedance.android.livesdk.room.util.MessageListenerConverter;
import com.bytedance.android.livesdkapi.room.handler.IExternalMessageListener;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomMessageHandler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.ugc.live.b.a.c.d;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SimpleLiveRoomMessageHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/room/handler/SimpleLiveRoomMessageHandler;", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "(Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;)V", "listenerMap", "", "Lcom/bytedance/android/livesdkapi/room/handler/IExternalMessageListener;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "getMessageManager", "()Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "addListener", "", "msgId", "", "listener", "removeListener", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SimpleLiveRoomMessageHandler implements ILiveRoomMessageHandler {
    private Map<IExternalMessageListener, g> a = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private final d b;

    public SimpleLiveRoomMessageHandler(d dVar) {
        this.b = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomMessageHandler
    public void addListener(int msgId, IExternalMessageListener listener) {
        IExternalMessageListener iExternalMessageListener = (IExternalMessageListener) ZeusTransformUtils.wrapperContextForParams(listener, IExternalMessageListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalMessageListener, "listener");
        Map<IExternalMessageListener, g> map = this.a;
        if (map.get(iExternalMessageListener) == null) {
            map.put(iExternalMessageListener, MessageListenerConverter.a.a(iExternalMessageListener));
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.a(msgId, (g) ZeusTransformUtils.preCheckCast(this.a.get(iExternalMessageListener), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomMessageHandler
    public void removeListener(IExternalMessageListener listener) {
        IExternalMessageListener iExternalMessageListener = (IExternalMessageListener) ZeusTransformUtils.wrapperContextForParams(listener, IExternalMessageListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalMessageListener, "listener");
        d dVar = this.b;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this.a.get(iExternalMessageListener), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.a.remove(iExternalMessageListener);
    }
}
