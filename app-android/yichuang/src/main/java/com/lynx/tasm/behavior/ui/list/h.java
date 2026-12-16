package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ListViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends RecyclerView.ViewHolder {
    final a a;

    public h(a aVar) {
        super(aVar);
        this.a = aVar;
    }

    public void a(int i) {
        if (i > 0) {
            this.a.e = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View] */
    public void a(UIComponent uIComponent) {
        this.a.c = uIComponent;
        this.a.addView((View) uIComponent.getView(), new FrameLayout.LayoutParams(-1, -2));
        this.a.d = getAdapterPosition();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.a.c != null) {
            this.a.removeAllViews();
            this.a.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UIComponent b() {
        return this.a.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends FrameLayout {
        int a;
        int b;
        private UIComponent c;
        private int d;
        private int e;

        public a(Context context) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a = 0;
            this.e = 400;
            this.b = 0;
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            int measuredWidth;
            int measuredHeight;
            if (this.a == 0) {
                measuredWidth = View.MeasureSpec.getSize(i);
                measuredHeight = this.e;
            } else {
                UIComponent uIComponent = this.c;
                if (uIComponent != null) {
                    uIComponent.measure();
                    if (2 == this.a) {
                        this.a = 3;
                    }
                    measuredWidth = this.c.getWidth() + this.c.getMarginLeft() + this.c.getMarginRight();
                    measuredHeight = this.c.getHeight() + this.c.getMarginTop() + this.c.getMarginBottom() + this.b;
                } else {
                    measuredWidth = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                }
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
            if (UIList.f) {
                LLog.c("UIList", String.format("WrapView %d (w %d, h %d), mLayoutStatus %d", Integer.valueOf(this.d), Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getMeasuredHeight()), Integer.valueOf(this.a)));
            }
        }

        /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            UIComponent uIComponent = this.c;
            if (uIComponent != null) {
                uIComponent.setTop(0);
                this.c.setLeft(0);
                this.c.layout();
                int marginLeft = this.c.getMarginLeft();
                int marginTop = this.c.getMarginTop();
                ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.c.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout(marginLeft, marginTop, this.c.getWidth() + marginLeft, this.c.getHeight() + marginTop);
                if (this.c.getOverflow() != 0) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setClipChildren(false);
                }
                Rect clipBounds = ViewCompat.getClipBounds((View) this.c.getView());
                if (clipBounds != null) {
                    clipBounds.set(Math.min(clipBounds.left, i), Math.min(clipBounds.top, i2), Math.max(clipBounds.right, i3), Math.max(clipBounds.bottom, i4));
                    ViewCompat.setClipBounds(this, clipBounds);
                }
            }
        }
    }
}
