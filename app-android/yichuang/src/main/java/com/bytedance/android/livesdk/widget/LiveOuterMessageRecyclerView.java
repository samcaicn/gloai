package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveOuterMessageRecyclerView extends LiveOuterRecyclerView {
    private float O;
    private float P;
    private float Q;
    private float R;
    private float S;
    private int T;
    protected int a;
    protected WeakReference<com.bytedance.android.livesdk.chatroom.widget.a.b> b;

    @Target({ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface ScrollBehaviors {
    }

    public void setScrollBehavior(int i) {
        this.T = i;
    }

    public void setOverScrollTransEdge(int i) {
        this.a = i;
    }

    public void setTouchTransmitParent(com.bytedance.android.livesdk.chatroom.widget.a.b bVar) {
        this.b = new WeakReference<>((com.bytedance.android.livesdk.chatroom.widget.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.chatroom.widget.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void setTouchTransmitParent(WeakReference<com.bytedance.android.livesdk.chatroom.widget.a.b> weakReference) {
        this.b = weakReference;
    }

    public LiveOuterMessageRecyclerView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.T = 0;
        this.a = 300;
    }

    public LiveOuterMessageRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        this.T = 0;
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
        this.P = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            this.O = y;
            this.S = y;
            this.R = 0.0f;
        } else if (motionEvent.getAction() == 2) {
            this.Q = this.P - this.O;
            if (!canScrollVertically(1)) {
                this.R += this.P - this.S;
            } else {
                this.R = 0.0f;
            }
            this.S = this.P;
            if (Math.abs(this.R) > this.a && !canScrollVertically(1)) {
                d(false);
                if (getParent() != null && (weakReference = this.b) != null && (bVar = (com.bytedance.android.livesdk.chatroom.widget.a.b) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.livesdk.chatroom.widget.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    MotionEvent a = bVar.a();
                    a.setAction(0);
                    a.offsetLocation(0.0f, bVar.getViewTouchSlop() + 1.0f);
                    bVar.a(a);
                    a.recycle();
                    return dispatchTouchEvent;
                }
            } else {
                d(true);
            }
        } else {
            this.R = 0.0f;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void c(MotionEvent motionEvent) {
        this.P = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            this.O = motionEvent.getY();
            return;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.P - this.O;
            this.Q = f;
            if (f > 0.0f && canScrollVertically(-1)) {
                d(true);
            } else if (this.Q < 0.0f && canScrollVertically(1)) {
                d(true);
            } else {
                d(false);
            }
        }
    }

    private void y() {
        ViewParent parent = getParent();
        while (parent != null && !ZeusTransformUtils.instanceOf(parent, com.bytedance.android.livesdk.chatroom.widget.a.a.class)) {
            parent = parent.getParent();
        }
        if (parent != null) {
            ((com.bytedance.android.livesdk.chatroom.widget.a.a) ZeusTransformUtils.preCheckCast(parent, com.bytedance.android.livesdk.chatroom.widget.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setDisallowInterceptOnce(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            y();
        }
        int i = this.T;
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

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    private void d(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return super.getBottomFadingEdgeStrength();
    }
}
