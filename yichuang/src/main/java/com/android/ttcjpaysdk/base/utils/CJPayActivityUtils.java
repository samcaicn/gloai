package com.android.ttcjpaysdk.base.utils;

import android.app.Activity;
import androidx.fragment.app.FragmentTransaction;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayActivityUtils {
    public static void executeActivityAddOrRemoveAnimation(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_ADD_IN_ANIMATION_RESOURCE) && CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_REMOVE_OUT_ANIMATION_RESOURCE)) {
                activity2.overridePendingTransition(((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_ADD_IN_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_REMOVE_OUT_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        activity2.overridePendingTransition(ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_add_in_animation, "anim", "cj_pay_activity_add_in_animation"), ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_remove_out_animation, "anim", "cj_pay_activity_remove_out_animation"));
    }

    public static void executeActivityFadeInOrOutAnimation(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_IN_ANIMATION_RESOURCE) && CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_OUT_ANIMATION_RESOURCE)) {
                activity2.overridePendingTransition(((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_IN_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_OUT_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        activity2.overridePendingTransition(ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_fade_in_animation, "anim", "cj_pay_activity_fade_in_animation"), ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_fade_out_animation, "anim", "cj_pay_activity_fade_out_animation"));
    }

    public static void executeFragmentShowOrHideAnimation(FragmentTransaction fragmentTransaction) {
        if (fragmentTransaction == null) {
            return;
        }
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_IN_ANIMATION_RESOURCE) && CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_OUT_ANIMATION_RESOURCE)) {
                fragmentTransaction.setCustomAnimations(((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_IN_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_OUT_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        fragmentTransaction.setCustomAnimations(ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_fade_in_animation, "anim", "cj_pay_activity_fade_in_animation"), ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_fade_out_animation, "anim", "cj_pay_activity_fade_out_animation"));
    }

    public static void executeFragmentAddOrRemoveAnimation(FragmentTransaction fragmentTransaction) {
        if (fragmentTransaction == null) {
            return;
        }
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_ADD_IN_ANIMATION_RESOURCE) && CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_REMOVE_OUT_ANIMATION_RESOURCE)) {
                fragmentTransaction.setCustomAnimations(((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_ADD_IN_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_REMOVE_OUT_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        fragmentTransaction.setCustomAnimations(ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_add_in_animation, "anim", "cj_pay_activity_add_in_animation"), ZeusTransformUtils.mapRes(R.anim.cj_pay_activity_remove_out_animation, "anim", "cj_pay_activity_remove_out_animation"));
    }

    public static void executeFragmentAddOrRemovePopupAnimation(FragmentTransaction fragmentTransaction) {
        if (fragmentTransaction == null) {
            return;
        }
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_FRAGMENT_UP_IN_ANIMATION_RESOURCE) && CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_FRAGMENT_DOWN_OUT_ANIMATION_RESOURCE)) {
                fragmentTransaction.setCustomAnimations(((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_FRAGMENT_UP_IN_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_FRAGMENT_DOWN_OUT_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        fragmentTransaction.setCustomAnimations(ZeusTransformUtils.mapRes(R.anim.cj_pay_fragment_up_in_animation, "anim", "cj_pay_fragment_up_in_animation"), ZeusTransformUtils.mapRes(R.anim.cj_pay_fragment_down_out_animation, "anim", "cj_pay_fragment_down_out_animation"));
    }

    public static void executeFragmentAddOrRemoveDialogAnimation(FragmentTransaction fragmentTransaction) {
        if (fragmentTransaction == null) {
            return;
        }
        if (CJPayHostInfo.animationResourceMap != null) {
            if (CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_IN_ANIMATION_RESOURCE) && CJPayHostInfo.animationResourceMap.containsKey(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_OUT_ANIMATION_RESOURCE)) {
                fragmentTransaction.setCustomAnimations(((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_IN_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(CJPayHostInfo.animationResourceMap.get(CJPayConstant.TT_CJ_PAY_KEY_ACTIVITY_FADE_OUT_ANIMATION_RESOURCE), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            }
            return;
        }
        fragmentTransaction.setCustomAnimations(ZeusTransformUtils.mapRes(R.anim.cj_pay_fragment_fade_in_animation, "anim", "cj_pay_fragment_fade_in_animation"), ZeusTransformUtils.mapRes(R.anim.cj_pay_fragment_fade_out_animation, "anim", "cj_pay_fragment_fade_out_animation"));
    }
}
