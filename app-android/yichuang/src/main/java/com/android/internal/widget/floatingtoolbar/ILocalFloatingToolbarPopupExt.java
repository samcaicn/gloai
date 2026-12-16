package com.android.internal.widget.floatingtoolbar;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface ILocalFloatingToolbarPopupExt {
    public static final int MAX_OVERFLOW_SIZE = 4;
    public static final int MIN_OVERFLOW_SIZE = 2;
    public static final float NUM_0_5 = 0.5f;
    public static final float NUM_1_5 = 1.5f;

    default Integer hookMinOverflowSize() {
        return 2;
    }

    default Integer hookMaxOverflowSize() {
        return 4;
    }

    default int hookFloatingToolbarPopupForLineHeight(Context context, int defaultFloatingToolBarHeightRes) {
        return context.getResources().getDimensionPixelSize(defaultFloatingToolBarHeightRes);
    }

    default Drawable hookFloatingToolbarPopupForArrow(Context context, int defaultArrowDrawableId) {
        return context.getResources().getDrawable(defaultArrowDrawableId, context.getTheme());
    }

    default Drawable hookFloatingToolbarPopupForOverflow(Context context, int defaultOverflowDrawableId) {
        return context.getResources().getDrawable(defaultOverflowDrawableId, context.getTheme());
    }

    default AnimatedVectorDrawable hookFloatingToolbarPopupForToArrow(Context context, int defaultToArrowAnimId) {
        return (AnimatedVectorDrawable) context.getResources().getDrawable(defaultToArrowAnimId, context.getTheme());
    }

    default AnimatedVectorDrawable hookFloatingToolbarPopupForToOverflow(Context context, int defaultToOverflowAnimId) {
        return (AnimatedVectorDrawable) context.getResources().getDrawable(defaultToOverflowAnimId, context.getTheme());
    }

    default void hookFloatingToolbarPopupAfterOverflowPanelViewHelper(IOverflowPanelViewHelperExt overflowPanelViewHelperExt) {
    }

    default int hookGetFirstItemPaddingStart(Context context, int paddingStart) {
        return (int) (paddingStart * 1.5f);
    }

    default int hookGetLastItemPaddingEnd(Context context, int paddingEnd) {
        return (int) (paddingEnd * 1.5f);
    }

    default void hookLayoutOverflowPanelItems(int overflowMenuCount) {
    }

    default void hookClearPanels(int overflowMenuCount) {
    }

    default int hookCalculateOverflowExtension(ViewGroup contentContainerView, int lineHeight) {
        return (int) (lineHeight * 0.5f);
    }

    default ImageButton hookCreateOverflowButton(Context context, int defaultOverflowButtonRes) {
        return (ImageButton) LayoutInflater.from(context).inflate(defaultOverflowButtonRes, (ViewGroup) null);
    }

    default void hookCreateOverflowPanelAfterOverflowPanel(ListView listview) {
    }

    default void hookCreateOverflowPanelAtAdapterGetView(int position, boolean upward) {
    }

    default int hookGetMarginVertical(int defaultValue) {
        return defaultValue;
    }

    default int hookGetOverflowBtnExtraStartX(View overflowButton) {
        return 0;
    }

    default int hookCalOverflowTotalItemHeight(Context context, int itemCount, int itemHeight) {
        return itemCount * itemHeight;
    }

    default void hookSetElevation(View view) {
    }

    default int hookCalOverflowGridMaximumWidth(Context context, int screenWidth) {
        return screenWidth;
    }

    default View hookCreateMenuItemButton(Context context) {
        return null;
    }

    default TextView hookUpdateMenuItemButtonForText(View menuItemButton) {
        return null;
    }

    default ImageView hookUpdateMenuItemButtonForIcon(View menuItemButton) {
        return null;
    }

    default ViewGroup hookCreateContentContainer(Context context) {
        return null;
    }

    default void loadAppIcon(MenuItem menuItem, ImageView imageView, TextView textView) {
    }

    default void addRoundCornerAnimation(AnimationSet animationSet, Interpolator interpolator, int duration, boolean isOpening, ViewGroup container) {
    }

    default void hookSetBlurDrawable(View view) {
    }

    default int hookGetShadowSize(Context context) {
        return 0;
    }

    default int hookGetMarginHorizontal(int defaultValue) {
        return defaultValue;
    }
}
