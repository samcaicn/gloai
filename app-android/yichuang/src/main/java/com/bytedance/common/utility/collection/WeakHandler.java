package com.bytedance.common.utility.collection;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WeakHandler extends Handler {
    WeakReference<IHandler> mRef;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IHandler {
        void handleMsg(Message message);
    }

    public WeakHandler(IHandler iHandler) {
        this(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (IHandler) ZeusTransformUtils.wrapperContextForParams(iHandler, IHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeakHandler(Looper looper, IHandler iHandler) {
        super(looper);
        IHandler iHandler2 = (IHandler) ZeusTransformUtils.wrapperContextForParams(iHandler, IHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mRef = new WeakReference<>(iHandler2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        IHandler iHandler = (IHandler) ZeusTransformUtils.preCheckCast(this.mRef.get(), IHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHandler == null || message == null) {
            return;
        }
        iHandler.handleMsg(message);
    }
}
