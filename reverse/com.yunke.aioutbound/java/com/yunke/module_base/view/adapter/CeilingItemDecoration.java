package com.yunke.module_base.view.adapter;
public final class CeilingItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private final android.content.Context context;
    private int firstVisibleItemPosition;
    private int mItemHeaderHeight;
    private android.graphics.Paint mItemHeaderPaint;
    private int mTextPaddingLeft;
    private android.graphics.Paint mTextPaint;
    private android.graphics.Rect mTextRect;

    public CeilingItemDecoration(android.content.Context p5)
    {
        p5.getClass();
        this.context = p5;
        this.firstVisibleItemPosition = -1;
        this.mItemHeaderHeight = com.yunke.lib_common.util.DisplayUtil.dip2px(p5, 1109393408);
        this.mTextPaddingLeft = com.yunke.lib_common.util.DisplayUtil.dip2px(p5, 1084227584);
        this.mTextRect = new android.graphics.Rect();
        android.graphics.Paint v0_4 = new android.graphics.Paint(1);
        this.mItemHeaderPaint = v0_4;
        v0_4.setColor(fn0.a(p5, com.yunke.lib_common.R$color.transparent));
        android.graphics.Paint v0_6 = new android.graphics.Paint(1);
        this.mTextPaint = v0_6;
        v0_6.setTextSize(((float) p5.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.sp_14)));
        android.graphics.Paint v0_8 = this.mTextPaint;
        if (v0_8 != null) {
            v0_8.setColor(fn0.a(p5, com.yunke.lib_common.R$color.app_title_color));
        }
        android.graphics.Paint v4_1 = this.mTextPaint;
        if (v4_1 != null) {
            v4_1.setFakeBoldText(1);
        }
        return;
    }

    public void getItemOffsets(android.graphics.Rect p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        if ((p4.getAdapter() instanceof com.yunke.module_base.view.adapter.CeilingAdapter)) {
            com.yunke.module_base.view.adapter.CeilingAdapter v5_1 = ((com.yunke.module_base.view.adapter.CeilingAdapter) p4.getAdapter());
            v5_1.getClass();
            if (v5_1.getItemCount() > 0) {
                if (!v5_1.isItemHeader(p4.getChildLayoutPosition(p3))) {
                    p2.top = 0;
                } else {
                    p2.top = this.mItemHeaderHeight;
                    return;
                }
            }
        }
        return;
    }

    public void onDraw(android.graphics.Canvas p18, androidx.recyclerview.widget.RecyclerView p19, androidx.recyclerview.widget.RecyclerView$State p20)
    {
        p18.getClass();
        p19.getClass();
        p20.getClass();
        if ((p19.getAdapter() instanceof com.yunke.module_base.view.adapter.CeilingAdapter)) {
            com.yunke.module_base.view.adapter.CeilingAdapter v2_1 = ((com.yunke.module_base.view.adapter.CeilingAdapter) p19.getAdapter());
            int v3 = p19.getChildCount();
            int v5 = 0;
            while (v5 < v3) {
                float v6_0 = p19.getChildAt(v5);
                String v7_0 = p19.getChildLayoutPosition(v6_0);
                v2_1.getClass();
                float v8_0 = v2_1.isItemHeader(v7_0);
                android.graphics.Paint v9_0 = p19.getPaddingLeft();
                int v10_1 = (p19.getWidth() - p19.getPaddingRight());
                if (v8_0 != 0) {
                    String v7_1 = v2_1.getTitle(v7_0);
                    float v12 = ((float) v9_0);
                    float v13 = ((float) (v6_0.getTop() - this.mItemHeaderHeight));
                    float v14 = ((float) v10_1);
                    float v15 = ((float) v6_0.getTop());
                    float v8_4 = this.mItemHeaderPaint;
                    v8_4.getClass();
                    p18.drawRect(v12, v13, v14, v15, v8_4);
                    float v8_5 = this.mTextPaint;
                    if (v8_5 != 0) {
                        v8_5.getTextBounds(v7_1, 0, v7_1.length(), this.mTextRect);
                    }
                    float v8_7 = ((float) (v9_0 + this.mTextPaddingLeft));
                    android.graphics.Paint v9_2 = this.mItemHeaderHeight;
                    android.graphics.Paint v9_4 = ((v9_2 / 2) + (v6_0.getTop() - v9_2));
                    float v6_3 = this.mTextRect;
                    v6_3.getClass();
                    float v6_7 = ((float) ((v6_3.height() / 2) + v9_4));
                    android.graphics.Paint v9_5 = this.mTextPaint;
                    v9_5.getClass();
                    p18.drawText(v7_1, v8_7, v6_7, v9_5);
                }
                v5++;
            }
        }
        return;
    }

    public void onDrawOver(android.graphics.Canvas p13, androidx.recyclerview.widget.RecyclerView p14, androidx.recyclerview.widget.RecyclerView$State p15)
    {
        p13.getClass();
        p14.getClass();
        p15.getClass();
        if (this.firstVisibleItemPosition <= 0) {
            if ((p14.getAdapter() instanceof com.yunke.module_base.view.adapter.CeilingAdapter)) {
                android.graphics.Canvas v1_7 = ((com.yunke.module_base.view.adapter.CeilingAdapter) p14.getAdapter());
                v1_7.getClass();
                if (v1_7.getItemCount() > 0) {
                    float v2_3 = ((androidx.recyclerview.widget.LinearLayoutManager) p14.getLayoutManager());
                    v2_3.getClass();
                    float v2_4 = v2_3.findFirstVisibleItemPosition();
                    int v4_6 = p14.findViewHolderForAdapterPosition(v2_4);
                    v4_6.getClass();
                    int v4_7 = v4_6.itemView;
                    v4_7.getClass();
                    float v5_1 = v1_7.isItemHeader((v2_4 + 1));
                    int v7 = p14.getPaddingTop();
                    int v8_1 = p14.getPaddingLeft();
                    android.graphics.Paint v6_1 = (p14.getWidth() - p14.getPaddingRight());
                    String v9 = v1_7.getTitle(v2_4);
                    android.graphics.Canvas v1_9 = this.mItemHeaderHeight;
                    if (v5_1 == 0) {
                        float v2_5 = ((float) v8_1);
                        float v3_8 = ((float) v7);
                        int v4_8 = ((float) v6_1);
                        float v5_2 = ((float) (v1_9 + v7));
                        android.graphics.Paint v6_2 = this.mItemHeaderPaint;
                        v6_2.getClass();
                        p13.drawRect(v2_5, v3_8, v4_8, v5_2, v6_2);
                        float v2_6 = this.mTextPaint;
                        v2_6.getClass();
                        v2_6.getTextBounds(v9, 0, v9.length(), this.mTextRect);
                        float v2_8 = ((float) (v8_1 + this.mTextPaddingLeft));
                        float v3_12 = ((this.mItemHeaderHeight / 2) + v7);
                        int v4_10 = this.mTextRect;
                        v4_10.getClass();
                        float v3_13 = ((float) ((v4_10.height() / 2) + v3_12));
                        android.graphics.Paint v0_1 = this.mTextPaint;
                        v0_1.getClass();
                        p13.drawText(v9, v2_8, v3_13, v0_1);
                    } else {
                        int v11 = Math.min(v1_9, v4_7.getBottom());
                        float v2_10 = ((float) v8_1);
                        float v3_15 = ((float) ((v4_7.getTop() + v7) - this.mItemHeaderHeight));
                        int v4_14 = ((float) v6_1);
                        float v5_3 = ((float) (v7 + v11));
                        android.graphics.Paint v6_3 = this.mItemHeaderPaint;
                        v6_3.getClass();
                        p13.drawRect(v2_10, v3_15, v4_14, v5_3, v6_3);
                        android.graphics.Canvas v1_1 = this.mTextPaint;
                        v1_1.getClass();
                        v1_1.getTextBounds(v9, 0, v9.length(), this.mTextRect);
                        android.graphics.Canvas v1_3 = ((float) (v8_1 + this.mTextPaddingLeft));
                        float v3_3 = ((this.mItemHeaderHeight / 2) + v7);
                        int v4_1 = this.mTextRect;
                        v4_1.getClass();
                        float v3_6 = ((float) (((v4_1.height() / 2) + v3_3) - (this.mItemHeaderHeight - v11)));
                        android.graphics.Paint v0_0 = this.mTextPaint;
                        v0_0.getClass();
                        p13.drawText(v9, v1_3, v3_6, v0_0);
                    }
                    p13.save();
                }
            }
        } else {
            android.graphics.Canvas v1_12 = p14.getLayoutManager();
            v1_12.getClass();
            if (((androidx.recyclerview.widget.LinearLayoutManager) v1_12).findFirstVisibleItemPosition() >= this.firstVisibleItemPosition) {
            }
        }
        return;
    }

    public final void setFirstVisibleItemPosition(int p1)
    {
        this.firstVisibleItemPosition = p1;
        return;
    }

    public final void setItemHeaderColor(int p2)
    {
        android.graphics.Paint v0 = this.mItemHeaderPaint;
        if (v0 != null) {
            v0.setColor(fn0.a(this.context, p2));
        }
        return;
    }

    public final void setItemHeaderHeight(float p2)
    {
        this.mItemHeaderHeight = com.yunke.lib_common.util.DisplayUtil.dip2px(this.context, p2);
        return;
    }

    public final void setTextColor(int p2)
    {
        android.graphics.Paint v0 = this.mTextPaint;
        if (v0 != null) {
            v0.setColor(fn0.a(this.context, p2));
        }
        return;
    }

    public final void setTextPaddingLeft(float p2)
    {
        this.mTextPaddingLeft = com.yunke.lib_common.util.DisplayUtil.dip2px(this.context, p2);
        return;
    }
}
