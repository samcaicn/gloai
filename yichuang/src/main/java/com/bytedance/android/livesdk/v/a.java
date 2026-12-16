package com.bytedance.android.livesdk.v;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;

/* compiled from: LoginWithTimeHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements DialogInterface.OnCancelListener, WeakHandler.IHandler {
    private Handler a;
    private boolean b;
    private boolean c;

    public void a() {
        this.a.removeCallbacksAndMessages(null);
        if (this.b || TTLiveSDKContext.getHostService().g().d()) {
            return;
        }
        this.a.sendEmptyMessageDelayed(1, 180000L);
        this.c = true;
    }

    public void b() {
        this.a.removeCallbacksAndMessages(null);
    }

    public void a(boolean z) {
        this.b = z;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 1) {
            Logger.d("jiabujia:", "LoginEvent_TimeHelper");
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a();
    }
}
