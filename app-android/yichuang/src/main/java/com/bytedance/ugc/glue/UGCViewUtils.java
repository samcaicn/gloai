package com.bytedance.ugc.glue;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UGCViewUtils {
    public static Activity getActivity(View view) {
        return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().getActivity(view), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static Activity getActivity(Context context) {
        return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().getActivity((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static FragmentActivity getFragmentActivity(View view) {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(view), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(activity, FragmentActivity.class)) {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(activity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public static String getDisplayNum(int i) {
        return a.a().a(String.valueOf(i));
    }

    public static String getDisplayNum(String str) {
        return a.a().a(str);
    }

    public static String getDiggText(int i) {
        return a.a().a(i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private static a a;

        static /* synthetic */ a a() {
            return b();
        }

        private static a b() {
            if (a == null) {
                com.bytedance.ugc.glue.a.a(0);
                if (a == null) {
                    a = new a();
                }
            }
            return a;
        }

        public Activity getActivity(View view) {
            Activity activity = null;
            while (view != null) {
                activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (activity != null) {
                    break;
                }
                ViewParent parent = view.getParent();
                view = ZeusTransformUtils.instanceOf(parent, View.class) ? (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            }
            return activity;
        }

        public Activity getActivity(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return null;
        }

        public String a(String str) {
            return String.valueOf(str);
        }

        public String a(int i) {
            return a(String.valueOf(i));
        }
    }
}
