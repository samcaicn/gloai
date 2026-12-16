package com.bytedance.android.livesdk.chatroom.utils;

import android.view.View;

/* compiled from: DebouncingOnClickListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b implements View.OnClickListener {
    private static boolean a = true;
    private static final Runnable c = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$b$_qMsxoyUEGHCtp_fpvFw9UfcCj4
        @Override // java.lang.Runnable
        public final void run() {
            b.a = true;
        }
    };
    private long b;

    public abstract void a(View view);

    public b() {
        this(1500L);
    }

    public b(long j) {
        this.b = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (a) {
            a = false;
            view.postDelayed(c, this.b);
            a(view);
        }
    }
}
