package com.yunke.lib_common.view;
public final class ClassicsTextFooter extends com.scwang.smart.refresh.footer.ClassicsFooter {

    public ClassicsTextFooter(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public ClassicsTextFooter(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public ClassicsTextFooter(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2);
        return;
    }

    public int onFinish(com.scwang.smart.refresh.layout.api.RefreshLayout p4, boolean p5)
    {
        p4.getClass();
        android.widget.TextView v4_1 = this.mProgressView;
        v4_1.getClass();
        int v0_5 = this.mProgressView.getDrawable();
        if (!(v0_5 instanceof android.graphics.drawable.Animatable)) {
            v4_1.animate().rotation(0).setDuration(0).getClass();
        } else {
            int v0_2 = ((android.graphics.drawable.Animatable) v0_5);
            if (v0_2.isRunning()) {
                v0_2.stop();
            }
        }
        v4_1.setVisibility(8);
        if (this.mNoMoreData) {
            return 0;
        } else {
            String v5_1;
            if (p5 == null) {
                v5_1 = this.mTextFailed;
            } else {
                v5_1 = this.mTextFinish;
            }
            this.mTitleText.setText(v5_1);
            return this.mFinishDuration;
        }
    }

    public final void setFinishText(String p1)
    {
        p1.getClass();
        this.mTextFinish = p1;
        return;
    }
}
