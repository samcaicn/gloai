package com.volcengine.zeus.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import glide.a0.a.h;
import glide.a0.a.v.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a extends BroadcastReceiver {

    /* renamed from: com.volcengine.zeus.receiver.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class RunnableC0003a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Intent b;

        public RunnableC0003a(a aVar, Context context, Intent intent) {
            this.a = context;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.c().d(this.a, this.b);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (b.c().c.contains(Integer.valueOf(hashCode()))) {
            b.c().d(context, intent);
        } else {
            h.f.d(new RunnableC0003a(this, context, intent));
        }
    }
}
