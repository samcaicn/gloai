package com.bytedance.sdk.open.aweme.f;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class j {
    public static final int a = ZeusTransformUtils.mapRes(R.id.statusbar_status_bar_view, "id", "statusbar_status_bar_view");
    public static final int b = ZeusTransformUtils.mapRes(R.id.statusbar_image_view_offset, "id", "statusbar_image_view_offset");

    public static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), AppConstants.BUNDLE_STATUS_BAR_HEIGHT, "dimen", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 23) {
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDecorView().setSystemUiVisibility(9216);
        }
    }

    public static void a(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).addFlags(Integer.MIN_VALUE);
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).clearFlags(67108864);
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).setStatusBarColor(i);
        } else if (i2 >= 19) {
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDecorView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View findViewById = viewGroup.findViewById(a);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(b(activity2, i));
            }
            b(activity2);
        }
    }

    private static View b(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View view = new View(activity2);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, a((Context) activity2)));
        view.setBackgroundColor(i);
        view.setId(a);
        return view;
    }

    private static void b(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).findViewById(android.R.id.content), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                childAt.setFitsSystemWindows(true);
                ((ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setClipToPadding(true);
            }
        }
    }
}
