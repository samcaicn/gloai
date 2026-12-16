package com.bytedance.sdk.component.b.d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: WeakHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends Handler {
    private final WeakReference<a> a;

    /* compiled from: WeakHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(Message message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Looper looper, a aVar) {
        super(looper);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new WeakReference<>(aVar2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
