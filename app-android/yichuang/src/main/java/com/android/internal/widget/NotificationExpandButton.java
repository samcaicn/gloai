package com.android.internal.widget;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.RemotableViewMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RemoteViews;
import android.widget.TextView;
import java.util.Locale;

@RemoteViews.RemoteView
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class NotificationExpandButton extends FrameLayout {
    private int mDefaultPillColor;
    private int mDefaultTextColor;
    private boolean mExpanded;
    private int mHighlightPillColor;
    private int mHighlightTextColor;
    private ImageView mIconView;
    private int mNumber;
    private TextView mNumberView;
    private Drawable mPillDrawable;

    public NotificationExpandButton(Context context) {
        this(context, null, 0, 0);
    }

    public NotificationExpandButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public NotificationExpandButton(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public NotificationExpandButton(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View pillView = findViewById(R.id.floatType);
        LayerDrawable layeredPill = (LayerDrawable) pillView.getBackground();
        this.mPillDrawable = layeredPill.findDrawableByLayerId(R.id.floating);
        this.mNumberView = (TextView) findViewById(R.id.flagServiceHandlesDoubleTap);
        this.mIconView = (ImageView) findViewById(R.id.flagRetrieveInteractiveWindows);
    }

    public void getBoundsOnScreen(Rect outRect, boolean clipToParent) {
        ViewGroup parent = (ViewGroup) getParent();
        if (parent != null && parent.getId() == 16909007) {
            parent.getBoundsOnScreen(outRect, clipToParent);
        } else {
            super.getBoundsOnScreen(outRect, clipToParent);
        }
    }

    public boolean pointInView(float localX, float localY, float slop) {
        ViewGroup parent = (ViewGroup) getParent();
        if (parent != null && parent.getId() == 16909007) {
            return true;
        }
        return super.pointInView(localX, localY, slop);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName(Button.class.getName());
    }

    @RemotableViewMethod
    public void setExpanded(boolean expanded) {
        this.mExpanded = expanded;
        updateExpandedState();
    }

    private void updateExpandedState() {
        int drawableId;
        int contentDescriptionId;
        if (this.mExpanded) {
            drawableId = R.drawable.ic_jog_dial_decline;
            contentDescriptionId = R.string.image_wallpaper_component;
        } else {
            drawableId = R.drawable.ic_lockscreens_now_button;
            contentDescriptionId = R.string.imTypeWork;
        }
        setContentDescription(this.mContext.getText(contentDescriptionId));
        this.mIconView.setImageDrawable(getContext().getDrawable(drawableId));
        updateNumber();
    }

    private void updateNumber() {
        CharSequence text;
        if (shouldShowNumber()) {
            if (this.mNumber >= 100) {
                text = getResources().getString(17041950, 99);
            } else {
                text = String.format(Locale.getDefault(), "%d", Integer.valueOf(this.mNumber));
            }
            this.mNumberView.setText(text);
            this.mNumberView.setVisibility(0);
            this.mIconView.setVisibility(8);
        } else {
            this.mNumberView.setVisibility(8);
            this.mIconView.setVisibility(0);
        }
        updateColors();
    }

    private void updateColors() {
        if (shouldShowNumber()) {
            this.mIconView.setColorFilter(this.mHighlightTextColor);
            if (this.mHighlightTextColor != 0) {
                this.mNumberView.setTextColor(this.mHighlightTextColor);
                return;
            }
            return;
        }
        this.mIconView.setColorFilter(this.mDefaultTextColor);
        if (this.mDefaultTextColor != 0) {
            this.mNumberView.setTextColor(this.mDefaultTextColor);
        }
    }

    private boolean shouldShowNumber() {
        return !this.mExpanded && this.mNumber > 1;
    }

    @RemotableViewMethod
    public void setDefaultTextColor(int color) {
        this.mDefaultTextColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setDefaultPillColor(int color) {
        this.mDefaultPillColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setHighlightTextColor(int color) {
        this.mHighlightTextColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setHighlightPillColor(int color) {
        this.mHighlightPillColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setNumber(int number) {
        if (this.mNumber != number) {
            this.mNumber = number;
            updateNumber();
        }
    }
}
