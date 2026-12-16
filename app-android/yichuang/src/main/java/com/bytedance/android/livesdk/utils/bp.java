package com.bytedance.android.livesdk.utils;

import android.view.View;

/* compiled from: TTLiveDebouncingOnClickListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class bp implements View.OnClickListener {
    static boolean a = true;
    private static final Runnable c = new Runnable() { // from class: com.bytedance.android.livesdk.utils.bp.1
        @Override // java.lang.Runnable
        public void run() {
            bp.a = true;
        }
    };
    private long b;

    public abstract void a(View view);

    public bp() {
        this(500L);
    }

    public bp(long j) {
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
