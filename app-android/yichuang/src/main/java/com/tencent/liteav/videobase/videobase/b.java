package com.tencent.liteav.videobase.videobase;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class b implements Runnable {
    private final View a;
    private final int b;

    private b(View view, int i) {
        this.a = view;
        this.b = i;
    }

    public static Runnable a(View view, int i) {
        return new b(view, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setVisibility(this.b);
    }
}
