package com.bytedance.android.livesdk.widget.recyclerview;

import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;

/* compiled from: AdapterListUpdateCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b implements l {
    private final LiveOuterRecyclerView.a a;

    public b(LiveOuterRecyclerView.a aVar) {
        this.a = aVar;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void a(int i, int i2) {
        this.a.b(i, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void b(int i, int i2) {
        this.a.c(i, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void c(int i, int i2) {
        this.a.a(i, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void a(int i, int i2, Object obj) {
        this.a.a(i, i2, obj);
    }
}
