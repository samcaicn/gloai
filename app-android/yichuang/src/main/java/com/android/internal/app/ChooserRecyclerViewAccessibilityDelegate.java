package com.android.internal.app;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.android.internal.widget.RecyclerView;
import com.android.internal.widget.RecyclerViewAccessibilityDelegate;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ChooserRecyclerViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
    private final int[] mConsumed;
    private final Rect mTempRect;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChooserRecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        super(recyclerView);
        this.mTempRect = new Rect();
        this.mConsumed = new int[2];
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup host, View view, AccessibilityEvent event) {
        boolean result = super.onRequestSendAccessibilityEvent(host, view, event);
        if (result && event.getEventType() == 32768) {
            ensureViewOnScreenVisibility((RecyclerView) host, view);
        }
        return result;
    }

    private void ensureViewOnScreenVisibility(RecyclerView recyclerView, View view) {
        View child = recyclerView.findContainingItemView(view);
        if (child == null) {
            return;
        }
        recyclerView.getBoundsOnScreen(this.mTempRect, true);
        int recyclerOnScreenTop = this.mTempRect.top;
        int recyclerOnScreenBottom = this.mTempRect.bottom;
        child.getBoundsOnScreen(this.mTempRect);
        int dy = 0;
        if (this.mTempRect.top < recyclerOnScreenTop) {
            dy = this.mTempRect.bottom - recyclerOnScreenBottom;
        } else if (this.mTempRect.bottom > recyclerOnScreenBottom) {
            dy = this.mTempRect.top - recyclerOnScreenTop;
        }
        nestedVerticalScrollBy(recyclerView, dy);
    }

    private void nestedVerticalScrollBy(RecyclerView recyclerView, int dy) {
        if (dy == 0) {
            return;
        }
        recyclerView.startNestedScroll(2);
        if (recyclerView.dispatchNestedPreScroll(0, dy, this.mConsumed, (int[]) null)) {
            dy -= this.mConsumed[1];
        }
        recyclerView.scrollBy(0, dy);
        recyclerView.stopNestedScroll();
    }
}
