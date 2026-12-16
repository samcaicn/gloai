package com.bytedance.android.livesdk.gift.platform.core;

import android.view.ViewGroup;
import com.bytedance.ies.sdk.widgets.Widget;

/* compiled from: GiftPluginView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    private Widget a;
    private ViewGroup b;
    private int c;
    private boolean d;

    public d(ViewGroup viewGroup, Widget widget, int i, boolean z) {
        this.b = viewGroup;
        this.a = widget;
        this.c = i;
        this.d = z;
    }

    public Widget a() {
        return this.a;
    }

    public ViewGroup b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
