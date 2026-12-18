package com.apm.insight.log;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.apm.insight.log.a_;
import com.apm.insight.log.a_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b extends Handler {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            glide.b();
        } else {
            if (message.obj == null || !ZeusTransformUtils.instanceOf(message.obj, a.C0046a.class)) {
                return;
            }
            a.a((a.C0046a) ZeusTransformUtils.preCheckCast(message.obj, a.C0046a.class, "com.byted.broadcast.lite"));
        }
    }
}
