package com.bytedance.android.livesdk.gift.platform.core.ui.a;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OrientationHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b {
    protected final RecyclerView.LayoutManager a;
    final Rect b;
    private int c;

    public abstract int a();

    public abstract int a(View view);

    public abstract int b();

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    private b(RecyclerView.LayoutManager layoutManager) {
        this.c = Integer.MIN_VALUE;
        this.b = new Rect();
        this.a = layoutManager;
    }

    public static b a(RecyclerView.LayoutManager layoutManager) {
        return new b(layoutManager) { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.a.b.1
            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int b() {
                return this.a.getWidth();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int a() {
                return this.a.getPaddingLeft();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int c(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite");
                return this.a.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int b(View view) {
                return this.a.getDecoratedRight(view) + ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int a(View view) {
                return this.a.getDecoratedLeft(view) - ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int c() {
                return (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
            }
        };
    }

    public static b b(RecyclerView.LayoutManager layoutManager) {
        return new b(layoutManager) { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.a.b.2
            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int b() {
                return this.a.getHeight();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int a() {
                return this.a.getPaddingTop();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int c(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite");
                return this.a.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int b(View view) {
                return this.a.getDecoratedBottom(view) + ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int a(View view) {
                return this.a.getDecoratedTop(view) - ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite")).topMargin;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.b
            public int c() {
                return (this.a.getHeight() - this.a.getPaddingTop()) - this.a.getPaddingBottom();
            }
        };
    }
}
