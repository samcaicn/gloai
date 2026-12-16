package com.bytedance.android.livesdk.feed.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OpenItemDecoration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends RecyclerView.ItemDecoration {
    int a;
    int b;
    int c;
    int d;
    int e;

    public e(int i, int i2, int i3, int i4, int i5) {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.e;
        if (i > 0 && (childAdapterPosition == 0 || childAdapterPosition == 1)) {
            rect.top = i;
        } else {
            rect.top = this.b;
        }
        if (childAdapterPosition % 2 == 0) {
            rect.right = this.c;
        } else {
            rect.left = this.a;
        }
        rect.bottom = this.d;
    }
}
