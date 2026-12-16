package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: KeyBoardUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ae {
    public static void a(Context context, EditText editText) {
        ((InputMethodManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("input_method"), InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showSoftInput(editText, 1);
    }

    public static void b(Context context, EditText editText) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            ((InputMethodManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("input_method"), InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public static boolean c(Context context, EditText editText) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            return ((InputMethodManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("input_method"), InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isActive(editText);
        }
        return false;
    }
}
