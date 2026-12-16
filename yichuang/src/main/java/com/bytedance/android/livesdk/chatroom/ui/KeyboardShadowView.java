package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class KeyboardShadowView extends View {
    private static final String TAG = "KeyboardShadowView";
    private Activity activity;
    private a mCallback;
    private boolean mEnableDispatchTouchEventToActivity;
    private boolean mIsAnchor;
    private boolean mIsDigHole;
    private boolean mIsPortrait;
    private boolean mShowStatusBar;
    private int statusBarHeight;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();
    }

    public KeyboardShadowView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.mIsPortrait = false;
        this.mIsAnchor = false;
        this.mEnableDispatchTouchEventToActivity = true;
    }

    public KeyboardShadowView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.mIsPortrait = false;
        this.mIsAnchor = false;
        this.mEnableDispatchTouchEventToActivity = true;
    }

    public KeyboardShadowView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.mIsPortrait = false;
        this.mIsAnchor = false;
        this.mEnableDispatchTouchEventToActivity = true;
    }

    public KeyboardShadowView(Context context, AttributeSet attributeSet, int i, int i2) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i, i2);
        this.mIsPortrait = false;
        this.mIsAnchor = false;
        this.mEnableDispatchTouchEventToActivity = true;
    }

    public void setActivity(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        this.activity = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        this.mIsDigHole = com.bytedance.android.live.core.utils.n.a(activity2, this.mIsPortrait, this.mIsAnchor);
        this.statusBarHeight = UIUtils.getStatusBarHeight(activity2);
    }

    void setIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public void setIsPortrait(boolean z) {
        this.mIsPortrait = z;
    }

    public void setShowStatusBar(boolean z) {
        this.mShowStatusBar = z;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Dialog dialog;
        if (!this.mEnableDispatchTouchEventToActivity) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.activity != null) {
            if (this.mShowStatusBar || this.mIsDigHole) {
                motionEvent.offsetLocation(0.0f, this.statusBarHeight);
            }
            Fragment findFragmentByTag = ((FragmentActivity) ZeusTransformUtils.preCheckCast(this.activity, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager().findFragmentByTag("AbsInteractionFragment");
            boolean z = false;
            if (findFragmentByTag == null) {
                a aVar = this.mCallback;
                if (aVar != null) {
                    aVar.a();
                }
                return this.activity.dispatchTouchEvent(motionEvent);
            }
            Window window = null;
            if (ZeusTransformUtils.instanceOf(findFragmentByTag, DialogFragment.class) && (dialog = ((DialogFragment) ZeusTransformUtils.preCheckCast(findFragmentByTag, DialogFragment.class, "com.byted.broadcast.lite")).getDialog()) != null && (window = dialog.getWindow()) != null) {
                z = window.superDispatchTouchEvent(motionEvent);
            }
            return window != ZeusTransformUtils.getWindow(this.activity, "com.byted.broadcast.lite") ? this.activity.dispatchTouchEvent(motionEvent) : z;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCallback(a aVar) {
        this.mCallback = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void enableDispatchTouchEventToActivity(boolean z) {
        this.mEnableDispatchTouchEventToActivity = z;
    }
}
