package com.android.ttcjpaysdk.base.ui.Utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayLoadingDialog;
import com.android.ttcjpaysdk.base.ui.widget.CJPayTextLoadingView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayLoadingUtils {
    private static final String LOADING_VIEW_TAG_IN_ACTIVITY = "loading_view_in_activity";
    private static CJPayLoadingDialog cjPayLoadingDialog;
    private static int index;

    public static void showFullPageHostLoading(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(activity2.findViewById(R.id.content), FrameLayout.class, "com.byted.broadcast.lite");
        int childCount = frameLayout.getChildCount();
        if (childCount <= 1 || !LOADING_VIEW_TAG_IN_ACTIVITY.equals(frameLayout.getChildAt(childCount - 1).getTag())) {
            RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(activity2), ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.layout.cj_pay_loading_dialog, "layout", "cj_pay_loading_dialog"), frameLayout, false, "com.byted.broadcast.lite"), RelativeLayout.class, "com.byted.broadcast.lite");
            relativeLayout.getLayoutParams().height = -1;
            relativeLayout.getLayoutParams().width = -1;
            relativeLayout.setTag(LOADING_VIEW_TAG_IN_ACTIVITY);
            ((CJPayTextLoadingView) ZeusTransformUtils.preCheckCast(relativeLayout.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.cj_pay_loading_view, "id", "cj_pay_loading_view")), CJPayTextLoadingView.class, "com.byted.broadcast.lite")).show();
            frameLayout.addView(relativeLayout);
            frameLayout.invalidate();
        }
    }

    public static void dismissFullPageHostLoading(Activity activity) {
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).findViewById(R.id.content), FrameLayout.class, "com.byted.broadcast.lite");
        int childCount = frameLayout.getChildCount();
        if (childCount > 1) {
            View childAt = frameLayout.getChildAt(childCount - 1);
            if (LOADING_VIEW_TAG_IN_ACTIVITY.equals(childAt.getTag())) {
                frameLayout.removeView(childAt);
            }
        }
        frameLayout.invalidate();
    }

    public static void showFullPageHostDialogLoading(Context context) {
        Activity activity;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || (activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")) == null || activity.isFinishing()) {
            return;
        }
        if (cjPayLoadingDialog == null) {
            cjPayLoadingDialog = new CJPayLoadingDialog(activity);
        }
        if (cjPayLoadingDialog.isShowing()) {
            return;
        }
        cjPayLoadingDialog.show();
        cjPayLoadingDialog.setOwnerActivity(activity);
    }

    public static void showFullPageHostDialogLoading(Context context, int i) {
        Activity activity;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || (activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")) == null || activity.isFinishing()) {
            return;
        }
        index = i;
        if (cjPayLoadingDialog == null) {
            cjPayLoadingDialog = new CJPayLoadingDialog(context2);
        }
        if (cjPayLoadingDialog.isShowing()) {
            return;
        }
        cjPayLoadingDialog.show();
        cjPayLoadingDialog.setOwnerActivity(activity);
    }

    public static boolean isFullPageHostDialogLoadingShowing() {
        CJPayLoadingDialog cJPayLoadingDialog = cjPayLoadingDialog;
        if (cJPayLoadingDialog != null) {
            return cJPayLoadingDialog.isShowing();
        }
        return false;
    }

    public static synchronized void dismissFullPageHostDialogLoading() {
        Activity activity;
        synchronized (CJPayLoadingUtils.class) {
            int i = index - 1;
            index = i;
            if (i > 0) {
                return;
            }
            CJPayLoadingDialog cJPayLoadingDialog = cjPayLoadingDialog;
            if (cJPayLoadingDialog != null && (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayLoadingDialog.getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) != null && !activity.isFinishing()) {
                cjPayLoadingDialog.dismiss();
            }
            cjPayLoadingDialog = null;
            index = 0;
        }
    }
}
