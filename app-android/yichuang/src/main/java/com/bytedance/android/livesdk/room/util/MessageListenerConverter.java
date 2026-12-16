package com.bytedance.android.livesdk.room.util;

import com.bytedance.android.livesdkapi.room.handler.IExternalMessageListener;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.ugc.live.b.a.a.b;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Convertor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/room/util/MessageListenerConverter;", "", "()V", "transToInternal", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "listener", "Lcom/bytedance/android/livesdkapi/room/handler/IExternalMessageListener;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MessageListenerConverter {
    public static final MessageListenerConverter a = new MessageListenerConverter();

    private MessageListenerConverter() {
    }

    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "p0", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "kotlin.jvm.PlatformType", "onMessage"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.d.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements g {
        final /* synthetic */ IExternalMessageListener a;

        a(IExternalMessageListener iExternalMessageListener) {
            this.a = (IExternalMessageListener) ZeusTransformUtils.wrapperContextForParams(iExternalMessageListener, IExternalMessageListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final void onMessage(b bVar) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IExternalMessageListener iExternalMessageListener = this.a;
            l.b(bVar2, "p0");
            iExternalMessageListener.onMessage(bVar2);
        }
    }

    public final g a(IExternalMessageListener iExternalMessageListener) {
        IExternalMessageListener iExternalMessageListener2 = (IExternalMessageListener) ZeusTransformUtils.wrapperContextForParams(iExternalMessageListener, IExternalMessageListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalMessageListener2, "listener");
        return (g) ZeusTransformUtils.preCheckCast(new a(iExternalMessageListener2), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
