package com.android.internal.widget;

import android.view.View;
import android.widget.AbsListView;
import com.android.internal.widget.ResolverDrawerLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IResolverDrawerLayoutExt {
    public static final IResolverDrawerLayoutExt DEFAULT = new IResolverDrawerLayoutExt() { // from class: com.android.internal.widget.IResolverDrawerLayoutExt.1
    };

    default boolean isNestedScrollChildScrolled(boolean upToDown, float mCollapseOffset) {
        return false;
    }

    default boolean shouldHookOnTouchEventMove() {
        return false;
    }

    default void customOnTouchEventMove(float dy, AbsListView mNestedListChild, RecyclerView mNestedRecyclerChild, float mCollapseOffset) {
    }

    default boolean shouldHookOnTouchEventUpScrollBack() {
        return false;
    }

    default void customOnTouchEventUpScrollBack(float mCollapseOffset, int mCollapsibleHeight, int mUncollapsibleHeight) {
    }

    default boolean shouldHookOnTouchEventUpFling() {
        return false;
    }

    default void customOnTouchEventUpFling(float yvel, float mCollapseOffset, int mCollapsibleHeight, int mUncollapsibleHeight) {
    }

    default boolean shouldHookonNestedScroll() {
        return false;
    }

    default void customOnNestedScroll(float velocityY, int mCollapsibleHeight, int mUncollapsibleHeight) {
    }

    default void hookresetTouch() {
    }

    default void hooksmoothScrollTo(boolean mDismissOnScrollerFinished, ResolverDrawerLayout.OnDismissedListener mOnDismissedListener) {
    }

    default void hookonStartNestedScroll(View targetView) {
    }

    default boolean shouldHookonStopNestedScroll() {
        return false;
    }

    default void customOnStopNestedScroll(float mCollapseOffset, int mCollapsibleHeight, int mUncollapsibleHeight) {
    }

    default void setOffsetXY(int offsetX, int offsetY, int anchorHeight, int anchorWidth) {
    }

    default int calculateOffsetX(int leftEdge, int widthAvailable, int childWidth) {
        return (widthAvailable - childWidth) / 2;
    }

    default int calculateOffsetY(int topOffset, float collapseOffset) {
        return topOffset;
    }

    default int calculateUnCollapsibleHeight(int heightUsed, int collapsibleHeight, int totalHeight) {
        return heightUsed - collapsibleHeight;
    }
}
