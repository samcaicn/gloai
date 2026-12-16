package com.bytedance.android.live.textmessage.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SpaceItemDecoration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends RecyclerView.ItemDecoration {
    private int a;
    private int b;

    public c(int i, int i2) {
        this.b = i;
        this.a = i2;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childPosition = recyclerView.getChildPosition(view);
        int i = this.b;
        if (i == 0) {
            if (childPosition != 0) {
                rect.left = this.a;
            }
        } else if (1 == i) {
            rect.top = this.a;
        }
    }
}
