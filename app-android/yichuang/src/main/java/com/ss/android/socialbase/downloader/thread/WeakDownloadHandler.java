package com.ss.android.socialbase.downloader.thread;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class WeakDownloadHandler extends Handler {
    private final WeakReference<IHandler> mRef;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface IHandler {
        void handleMsg(Message message);
    }

    public WeakDownloadHandler(IHandler iHandler) {
        this.mRef = new WeakReference<>((IHandler) ZeusTransformUtils.wrapperContextForParams(iHandler, IHandler.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeakDownloadHandler(Looper looper, IHandler iHandler) {
        super(looper);
        IHandler iHandler2 = (IHandler) ZeusTransformUtils.wrapperContextForParams(iHandler, IHandler.class, "com.byted.broadcast.lite");
        this.mRef = new WeakReference<>(iHandler2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        IHandler iHandler = (IHandler) ZeusTransformUtils.preCheckCast(this.mRef.get(), IHandler.class, "com.byted.broadcast.lite");
        if (iHandler == null || message == null) {
            return;
        }
        iHandler.handleMsg(message);
    }
}
