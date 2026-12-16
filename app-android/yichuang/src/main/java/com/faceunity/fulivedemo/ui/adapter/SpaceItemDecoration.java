package com.faceunity.fulivedemo.ui.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class SpaceItemDecoration extends RecyclerView.ItemDecoration {
    private int additionalLT;
    private int additionalRB;
    private int horizontalSpace;
    private int verticalSpace;

    public SpaceItemDecoration(int i, int i2) {
        this.horizontalSpace = i;
        this.verticalSpace = i2;
    }

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i = this.verticalSpace;
        rect.top = i;
        int i2 = this.horizontalSpace;
        rect.left = i2;
        rect.right = i2;
        rect.bottom = i;
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
            int itemCount = recyclerView.getAdapter().getItemCount();
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (!(layoutManager instanceof GridLayoutManager)) {
                if (orientation == 1) {
                    if (childAdapterPosition == 0) {
                        rect.top += this.additionalLT;
                        return;
                    } else {
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom += this.additionalRB;
                            return;
                        }
                        return;
                    }
                }
                if (orientation == 0) {
                    if (childAdapterPosition == 0) {
                        rect.left += this.additionalLT;
                        return;
                    } else {
                        if (childAdapterPosition == itemCount - 1) {
                            rect.right += this.additionalRB;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            int spanCount = layoutManager.getSpanCount();
            if (orientation == 1) {
                if (childAdapterPosition < spanCount) {
                    rect.top += this.additionalLT;
                    return;
                } else {
                    if (childAdapterPosition + spanCount >= itemCount) {
                        rect.bottom += this.additionalRB;
                        return;
                    }
                    return;
                }
            }
            if (orientation == 0) {
                if (childAdapterPosition < spanCount) {
                    rect.left += this.additionalLT;
                } else if (childAdapterPosition + spanCount >= itemCount) {
                    rect.right += this.additionalRB;
                }
            }
        }
    }

    public SpaceItemDecoration(int i, int i2, int i3, int i4) {
        this.horizontalSpace = i;
        this.verticalSpace = i2;
        this.additionalLT = i3;
        this.additionalRB = i4;
    }
}
