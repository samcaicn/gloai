package com.bytedance.sdk.open.douyin;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JumpUtils {
    public static boolean jumpProductionManager(Activity activity, String str, String str2, String str3, String str4) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 != null && !TextUtils.isEmpty(str)) {
            com.bytedance.sdk.open.douyin.a.a a = d.a(activity2);
            if (a != null && a.a(5, 5)) {
                a.C0097a c0097a = new a.C0097a();
                c0097a.b = 3;
                c0097a.a = "jump_producation_from_sdk";
                c0097a.callerLocalEntry = str3;
                Bundle bundle = new Bundle();
                bundle.putString("launch_method", str2);
                bundle.putString("show_card_type", str4);
                c0097a.extras = bundle;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("from_open_id", str);
                } catch (JSONException e) {
                    com.bytedance.sdk.open.aweme.f.d.d("JumpUtils", "jumpProductionManager", e);
                }
                c0097a.c = jSONObject.toString();
                return a.a(c0097a);
            }
            Toast.makeText(activity2, "当前抖音版本过低，请将抖音更新到最新版本", 0).show();
        }
        return false;
    }

    public static boolean jumpToDouyinIM(Activity activity, String str, String str2, String str3, String str4) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.bytedance.sdk.open.douyin.a.a a = d.a(activity2);
            if (a != null && a.a(2)) {
                a.C0097a c0097a = new a.C0097a();
                c0097a.b = 2;
                c0097a.a = "jump_im_from_sdk";
                c0097a.callerLocalEntry = str4;
                Bundle bundle = new Bundle();
                bundle.putString("launch_method", str3);
                c0097a.extras = bundle;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("from_open_id", str);
                    jSONObject.put("target_open_id", str2);
                } catch (JSONException e) {
                    com.bytedance.sdk.open.aweme.f.d.d("JumpUtils", "jumpToDouyinIM", e);
                }
                c0097a.c = jSONObject.toString();
                return a.a(c0097a);
            }
            Toast.makeText(activity2, "当前抖音版本过低，请将抖音更新到最新版本", 0).show();
        }
        return false;
    }

    public static boolean jumpToDouyinIMV2(Activity activity, String str, String str2, String str3) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 != null && !TextUtils.isEmpty(str)) {
            com.bytedance.sdk.open.douyin.a.a a = d.a(activity2);
            if (a != null && a.a(5, 5)) {
                a.C0097a c0097a = new a.C0097a();
                c0097a.b = 2;
                c0097a.a = "jump_im_from_sdk";
                c0097a.callerLocalEntry = str3;
                c0097a.d = 5;
                Bundle bundle = new Bundle();
                bundle.putString("launch_method", str2);
                c0097a.extras = bundle;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("target_open_id", str);
                } catch (JSONException e) {
                    com.bytedance.sdk.open.aweme.f.d.d("JumpUtils", "jumpToDouyinIMV2", e);
                }
                c0097a.c = jSONObject.toString();
                return a.a(c0097a);
            }
            Toast.makeText(activity2, "当前抖音版本过低，请将抖音更新到最新版本", 0).show();
        }
        return false;
    }

    public static boolean jumpToDouyinProfile(Activity activity, String str, String str2, String str3, String str4) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.bytedance.sdk.open.douyin.a.a a = d.a(activity2);
            if (a != null && a.a(1)) {
                a.C0097a c0097a = new a.C0097a();
                c0097a.b = 1;
                c0097a.a = "jump_profile_from_sdk";
                c0097a.callerLocalEntry = str4;
                Bundle bundle = new Bundle();
                bundle.putString("launch_method", str3);
                c0097a.extras = bundle;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("from_open_id", str);
                    jSONObject.put("target_open_id", str2);
                } catch (JSONException e) {
                    com.bytedance.sdk.open.aweme.f.d.d("JumpUtils", "jumpToDouyinProfile", e);
                }
                c0097a.c = jSONObject.toString();
                return a.a(c0097a);
            }
            Toast.makeText(activity2, "当前抖音版本过低，请将抖音更新到最新版本", 0).show();
        }
        return false;
    }

    public static boolean jumpToDouyinProfileV2(Activity activity, String str, String str2, String str3) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 != null && !TextUtils.isEmpty(str)) {
            com.bytedance.sdk.open.douyin.a.a a = d.a(activity2);
            if (a != null && a.a(5, 5)) {
                a.C0097a c0097a = new a.C0097a();
                c0097a.b = 1;
                c0097a.a = "jump_profile_from_sdk";
                c0097a.callerLocalEntry = str3;
                c0097a.d = 5;
                Bundle bundle = new Bundle();
                bundle.putString("launch_method", str2);
                c0097a.extras = bundle;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("target_open_id", str);
                } catch (JSONException e) {
                    com.bytedance.sdk.open.aweme.f.d.d("JumpUtils", "jumpToDouyinProfileV2", e);
                }
                c0097a.c = jSONObject.toString();
                return a.a(c0097a);
            }
            Toast.makeText(activity2, "当前抖音版本过低，请将抖音更新到最新版本", 0).show();
        }
        return false;
    }
}
