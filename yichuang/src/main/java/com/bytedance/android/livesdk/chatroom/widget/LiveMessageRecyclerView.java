package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveMessageRecyclerView extends RecyclerView {
    protected int a;
    protected WeakReference<com.bytedance.android.livesdk.chatroom.widget.a.b> b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;
    private int h;

    @Target({ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public @interface ScrollBehaviors {
    }

    public void setScrollBehavior(int i) {
        this.h = i;
    }

    public void setOverScrollTransEdge(int i) {
        this.a = i;
    }

    public void setTouchTransmitParent(com.bytedance.android.livesdk.chatroom.widget.a.b bVar) {
        this.b = new WeakReference<>((com.bytedance.android.livesdk.chatroom.widget.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.chatroom.widget.a.b.class, "com.byted.broadcast.lite"));
    }

    public void setTouchTransmitParent(WeakReference<com.bytedance.android.livesdk.chatroom.widget.a.b> weakReference) {
        this.b = weakReference;
    }

    public LiveMessageRecyclerView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.h = 0;
        this.a = 300;
    }

    private void a(MotionEvent motionEvent) {
        ViewParent parent;
        if (motionEvent.getAction() != 0 || (parent = getParent()) == null) {
            return;
        }
        parent.requestDisallowInterceptTouchEvent(true);
    }

    private boolean b(MotionEvent motionEvent) {
        WeakReference<com.bytedance.android.livesdk.chatroom.widget.a.b> weakReference;
        com.bytedance.android.livesdk.chatroom.widget.a.b bVar;
        this.d = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            this.c = y;
            this.g = y;
            this.f = 0.0f;
        } else if (motionEvent.getAction() == 2) {
            this.e = this.d - this.c;
            if (!canScrollVertically(1)) {
                this.f += this.d - this.g;
            } else {
                this.f = 0.0f;
            }
            this.g = this.d;
            if (Math.abs(this.f) > this.a && !canScrollVertically(1)) {
                a(false);
                if (getParent() != null && (weakReference = this.b) != null && (bVar = (com.bytedance.android.livesdk.chatroom.widget.a.b) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.livesdk.chatroom.widget.a.b.class, "com.byted.broadcast.lite")) != null) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    MotionEvent a = bVar.a();
                    a.setAction(0);
                    a.offsetLocation(0.0f, bVar.getViewTouchSlop() + 1.0f);
                    bVar.a(a);
                    a.recycle();
                    return dispatchTouchEvent;
                }
            } else {
                a(true);
            }
        } else {
            this.f = 0.0f;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void c(MotionEvent motionEvent) {
        this.d = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            this.c = motionEvent.getY();
            return;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.d - this.c;
            this.e = f;
            if (f > 0.0f && canScrollVertically(-1)) {
                a(true);
            } else if (this.e < 0.0f && canScrollVertically(1)) {
                a(true);
            } else {
                a(false);
            }
        }
    }

    private void a() {
        ViewParent parent = getParent();
        while (parent != null && !ZeusTransformUtils.instanceOf(parent, com.bytedance.android.livesdk.chatroom.widget.a.a.class)) {
            parent = parent.getParent();
        }
        if (parent != null) {
            ((com.bytedance.android.livesdk.chatroom.widget.a.a) ZeusTransformUtils.preCheckCast(parent, com.bytedance.android.livesdk.chatroom.widget.a.a.class, "com.byted.broadcast.lite")).setDisallowInterceptOnce(true);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            a();
        }
        int i = this.h;
        if (i == 1) {
            c(motionEvent);
        } else {
            if (i == 2) {
                return b(motionEvent);
            }
            a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    private void a(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public float getBottomFadingEdgeStrength() {
        return super.getBottomFadingEdgeStrength();
    }
}
