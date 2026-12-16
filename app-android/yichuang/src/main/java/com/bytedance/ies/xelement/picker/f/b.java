package com.bytedance.ies.xelement.picker.f;

import android.os.Handler;
import android.os.Message;
import com.bytedance.ies.xelement.picker.view.WheelView;

/* compiled from: MessageHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b extends Handler {
    private final WheelView a;

    public b(WheelView wheelView) {
        this.a = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1000) {
            this.a.invalidate();
        } else if (i == 2000) {
            this.a.a(WheelView.a.FLING);
        } else {
            if (i != 3000) {
                return;
            }
            this.a.b();
        }
    }
}
