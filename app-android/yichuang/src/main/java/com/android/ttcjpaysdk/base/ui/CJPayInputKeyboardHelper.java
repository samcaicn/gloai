package com.android.ttcjpaysdk.base.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.ui.widget.CJPayKeyboardView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayInputKeyboardHelper {
    private static boolean sIsInAnimation;
    private CJPayKeyboardView mCustomKeyboard;
    private OnDeleteListener mOnDeleteListener;
    private OnShowHideListener mOnShowHideListener;
    private boolean mShowCustomKeyboard;
    private boolean mShowXInKeyboard;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnDeleteListener {
        void onDelete();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnShowHideListener {
        void onShow(boolean z);
    }

    public CJPayInputKeyboardHelper(boolean z, CJPayKeyboardView cJPayKeyboardView) {
        this(z, cJPayKeyboardView, false);
    }

    public CJPayInputKeyboardHelper(boolean z, CJPayKeyboardView cJPayKeyboardView, boolean z2) {
        this.mShowCustomKeyboard = z;
        this.mCustomKeyboard = cJPayKeyboardView;
        this.mShowXInKeyboard = z2;
    }

    public void showKeyboard(Context context, EditText editText) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.mShowCustomKeyboard) {
            showCustomKeyboard(context2, editText);
        } else {
            hideCustomKeyboard(context2, this.mCustomKeyboard, this.mOnShowHideListener);
            showSystemKeyboard(context2, editText);
        }
    }

    public static boolean hideCustomKeyboard(Context context, CJPayKeyboardView cJPayKeyboardView) {
        return hideCustomKeyboard((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), cJPayKeyboardView, null);
    }

    public static boolean hideCustomKeyboard(Context context, CJPayKeyboardView cJPayKeyboardView, OnShowHideListener onShowHideListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        OnShowHideListener onShowHideListener2 = (OnShowHideListener) ZeusTransformUtils.wrapperContextForParams(onShowHideListener, OnShowHideListener.class, "com.byted.broadcast.lite");
        if (cJPayKeyboardView == null || cJPayKeyboardView.getVisibility() == 8 || cJPayKeyboardView.getAnimation() != null || sIsInAnimation) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 21) {
            cJPayKeyboardView.setVisibility(8);
            return true;
        }
        return hideCustomKeyboardAnimated(context2, cJPayKeyboardView, onShowHideListener2);
    }

    public void showCustomKeyboard(Context context, final EditText editText) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        hideSystemKeyboard(context2, editText);
        showCustomKeyboardAnimated(context2);
        this.mCustomKeyboard.setOnKeyListener(new CJPayKeyboardView.OnKeyListener() { // from class: com.android.ttcjpaysdk.base.ui.CJPayInputKeyboardHelper.1
            @Override // com.android.ttcjpaysdk.base.ui.widget.CJPayKeyboardView.OnKeyListener
            public void onInput(String str) {
                int min = Math.min(editText.getSelectionStart(), editText.getSelectionEnd());
                int max = Math.max(editText.getSelectionStart(), editText.getSelectionEnd());
                if (min >= 0) {
                    editText.getText().replace(min, max, str);
                }
            }

            @Override // com.android.ttcjpaysdk.base.ui.widget.CJPayKeyboardView.OnKeyListener
            public void onDelete() {
                int min = Math.min(editText.getSelectionStart(), editText.getSelectionEnd());
                int max = Math.max(editText.getSelectionStart(), editText.getSelectionEnd());
                if (min != max) {
                    editText.getText().delete(min, max);
                } else {
                    editText.getText().delete(Math.max(0, min - 1), min);
                }
                if (CJPayInputKeyboardHelper.this.mOnDeleteListener != null) {
                    CJPayInputKeyboardHelper.this.mOnDeleteListener.onDelete();
                }
            }
        });
    }

    public static void showSystemKeyboard(Context context, View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 0);
            }
        } catch (Exception unused) {
        }
    }

    public static void hideSystemKeyboard(Context context, EditText editText) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        } catch (Exception unused) {
        }
        String str = null;
        int i = Build.VERSION.SDK_INT;
        if (i >= 16) {
            str = "setShowSoftInputOnFocus";
        } else if (i >= 14) {
            str = "setSoftInputShownOnFocus";
        }
        if (str == null) {
            editText.setInputType(0);
            return;
        }
        try {
            Method method = EditText.class.getMethod(str, Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(editText, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void hideSystemKeyboard(Context context) {
        View currentFocus;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite");
            if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    public void setOnDeleteListener(OnDeleteListener onDeleteListener) {
        this.mOnDeleteListener = (OnDeleteListener) ZeusTransformUtils.wrapperContextForParams(onDeleteListener, OnDeleteListener.class, "com.byted.broadcast.lite");
    }

    public void setOnExpandCollapseListener(OnShowHideListener onShowHideListener) {
        this.mOnShowHideListener = (OnShowHideListener) ZeusTransformUtils.wrapperContextForParams(onShowHideListener, OnShowHideListener.class, "com.byted.broadcast.lite");
    }

    private void showCustomKeyboardAnimated(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CJPayKeyboardView cJPayKeyboardView = this.mCustomKeyboard;
        if (cJPayKeyboardView == null) {
            return;
        }
        if (this.mShowXInKeyboard) {
            cJPayKeyboardView.showX();
        } else {
            cJPayKeyboardView.hideX();
        }
        if (this.mCustomKeyboard.getVisibility() == 0) {
            return;
        }
        this.mCustomKeyboard.setVisibility(0);
        sIsInAnimation = true;
        this.mCustomKeyboard.postDelayed(new Runnable() { // from class: com.android.ttcjpaysdk.base.ui.CJPayInputKeyboardHelper.2
            @Override // java.lang.Runnable
            public void run() {
                boolean unused = CJPayInputKeyboardHelper.sIsInAnimation = false;
            }
        }, 500L);
        if (Build.VERSION.SDK_INT >= 21) {
            if (CJPayHostInfo.animationResourceMap != null) {
                if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_SLIDE_IN_FROM_BOTTOM_ANIMATION_RESOURCE)) {
                    this.mCustomKeyboard.startAnimation(AnimationUtils.loadAnimation(context2, ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_SLIDE_IN_FROM_BOTTOM_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue()));
                }
            } else {
                this.mCustomKeyboard.startAnimation(AnimationUtils.loadAnimation(context2, ZeusTransformUtils.mapRes(R.anim.cj_pay_slide_in_from_bottom_with_bezier, "anim", "cj_pay_slide_in_from_bottom_with_bezier")));
            }
        }
        OnShowHideListener onShowHideListener = this.mOnShowHideListener;
        if (onShowHideListener != null) {
            onShowHideListener.onShow(true);
        }
    }

    private static boolean hideCustomKeyboardAnimated(Context context, final CJPayKeyboardView cJPayKeyboardView, OnShowHideListener onShowHideListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        OnShowHideListener onShowHideListener2 = (OnShowHideListener) ZeusTransformUtils.wrapperContextForParams(onShowHideListener, OnShowHideListener.class, "com.byted.broadcast.lite");
        if (cJPayKeyboardView == null || cJPayKeyboardView.getVisibility() == 8 || cJPayKeyboardView.getAnimation() != null) {
            return false;
        }
        Animation animation = null;
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_SLIDE_OUT_TO_BOTTOM_ANIMATION_RESOURCE)) {
                animation = AnimationUtils.loadAnimation(context2, ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_SLIDE_OUT_TO_BOTTOM_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        } else {
            animation = AnimationUtils.loadAnimation(context2, ZeusTransformUtils.mapRes(R.anim.cj_pay_slide_out_to_bottom_with_bezier, "anim", "cj_pay_slide_out_to_bottom_with_bezier"));
        }
        if (animation != null) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.android.ttcjpaysdk.base.ui.CJPayInputKeyboardHelper.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    CJPayKeyboardView.this.setVisibility(8);
                    CJPayKeyboardView.this.clearAnimation();
                }
            });
        }
        if (onShowHideListener2 != null) {
            onShowHideListener2.onShow(false);
        }
        if (animation == null) {
            return true;
        }
        cJPayKeyboardView.startAnimation(animation);
        return true;
    }

    public void setShowCustomKeyboard(boolean z) {
        this.mShowCustomKeyboard = z;
    }

    public void setShowXInKeyboard(boolean z) {
        this.mShowXInKeyboard = z;
    }
}
