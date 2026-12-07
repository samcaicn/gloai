package com.yunke.shenlanvoice.Utils;
public class GlobalLayoutUtil {
    private android.app.Activity activity;
    private android.widget.FrameLayout$LayoutParams frameLayoutParams;
    private boolean isImmersed;
    private android.view.View mChildOfContent;
    private int usableHeightPrevious;

    public GlobalLayoutUtil(android.app.Activity p2)
    {
        this.isImmersed = 0;
        this.usableHeightPrevious = 0;
        this.activity = p2;
        this.init();
        return;
    }

    private int computeUsableHeight()
    {
        int v0_1 = new android.graphics.Rect();
        this.mChildOfContent.getWindowVisibleDisplayFrame(v0_1);
        if (!this.isImmersed) {
            return (v0_1.bottom - v0_1.top);
        } else {
            return v0_1.bottom;
        }
    }

    private int getNavigationBarHeight(android.content.Context p4)
    {
        int v4_2;
        int v4_1 = p4.getResources();
        int v0_1 = v4_1.getIdentifier("navigation_bar_height", "dimen", "android");
        if (v0_1 <= 0) {
            v4_2 = 0;
        } else {
            v4_2 = v4_1.getDimensionPixelSize(v0_1);
        }
        return v4_2;
    }

    private void possiblyResizeChildOfContent(android.app.Activity p5)
    {
        int v0 = this.computeUsableHeight();
        if (v0 != this.usableHeightPrevious) {
            int v1_2 = this.mChildOfContent.getRootView().getHeight();
            android.widget.FrameLayout$LayoutParams v2_0 = (v1_2 - v0);
            if (v2_0 < null) {
                v1_2 = this.mChildOfContent.getRootView().getWidth();
                v2_0 = (v1_2 - v0);
            }
            if (v2_0 <= (v1_2 / 4)) {
                if (v2_0 < this.getNavigationBarHeight(p5)) {
                    this.frameLayoutParams.height = v0;
                } else {
                    this.frameLayoutParams.height = ((v1_2 - this.getNavigationBarHeight(p5)) - 70);
                }
            } else {
                this.frameLayoutParams.height = ((v1_2 - v2_0) - 70);
            }
        }
        this.mChildOfContent.requestLayout();
        this.usableHeightPrevious = v0;
        return;
    }

    public void init()
    {
        android.widget.FrameLayout$LayoutParams v0_7 = ((android.widget.FrameLayout) this.activity.findViewById(16908290)).getChildAt(0);
        this.mChildOfContent = v0_7;
        v0_7.getViewTreeObserver().addOnGlobalLayoutListener(new com.yunke.shenlanvoice.Utils.GlobalLayoutUtil$$ExternalSyntheticLambda0(this));
        this.frameLayoutParams = ((android.widget.FrameLayout$LayoutParams) this.mChildOfContent.getLayoutParams());
        return;
    }

    public synthetic void lambda$init$0$GlobalLayoutUtil()
    {
        this.possiblyResizeChildOfContent(this.activity);
        return;
    }
}
