package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent2;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GestureDetectLayout extends FrameLayout implements NestedScrollingParent2 {
    private List<View.OnTouchListener> a;
    private List<View.OnTouchListener> b;
    private a c;
    private float d;
    private boolean e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void onSlide(int i);
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
    }

    public void onStopNestedScroll(View view, int i) {
    }

    public GestureDetectLayout(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = 35.0f;
        this.e = false;
        this.d = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getScaledTouchSlop();
    }

    public void setSlideAction(a aVar) {
        this.c = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(View.OnTouchListener onTouchListener) {
        View.OnTouchListener onTouchListener2 = (View.OnTouchListener) ZeusTransformUtils.wrapperContextForParams(onTouchListener, View.OnTouchListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (onTouchListener2 == null) {
            return;
        }
        this.b.add(onTouchListener2);
    }

    public void setEnableSlide(boolean z) {
        this.e = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            ((View.OnTouchListener) ZeusTransformUtils.preCheckCast(this.a.get(size), View.OnTouchListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onTouch(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        for (int size = this.b.size() - 1; size >= 0; size--) {
            ((View.OnTouchListener) ZeusTransformUtils.preCheckCast(this.b.get(size), View.OnTouchListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onTouch(this, motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return this.e && ZeusTransformUtils.instanceOf(view2, LiveMessageRecyclerView.class) && this.c != null;
    }

    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        if (!this.e || Math.abs(i) <= this.d || Math.abs(i2) >= this.d || i3 != 0 || (aVar = this.c) == null) {
            return;
        }
        aVar.onSlide(i);
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        iArr[0] = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        try {
            return super.onNestedFling(view, f, f2, z);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + this + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        try {
            return super.onNestedPreFling(view, f, f2);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + this + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }
}
