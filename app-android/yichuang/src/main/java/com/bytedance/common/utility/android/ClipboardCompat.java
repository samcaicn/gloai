package com.bytedance.common.utility.android;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.text.ClipboardManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ClipboardCompat {
    private static final ClipboardImpl IMPL;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface ClipboardImpl {
        void setText(Context context, CharSequence charSequence, CharSequence charSequence2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class BaseClipboardImpl implements ClipboardImpl {
        BaseClipboardImpl() {
        }

        @Override // com.bytedance.common.utility.android.ClipboardCompat.ClipboardImpl
        public void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ((ClipboardManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("clipboard"), ClipboardManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setText((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class HoneycombClipboardImpl implements ClipboardImpl {
        HoneycombClipboardImpl() {
        }

        @Override // com.bytedance.common.utility.android.ClipboardCompat.ClipboardImpl
        public void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
            ((android.content.ClipboardManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("clipboard"), android.content.ClipboardManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPrimaryClip(ClipData.newPlainText((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            IMPL = new HoneycombClipboardImpl();
        } else {
            IMPL = new BaseClipboardImpl();
        }
    }

    public static void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CharSequence charSequence4 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null && charSequence3 != null && charSequence4 != null) {
            try {
                IMPL.setText(context2, charSequence3, charSequence4);
            } catch (Throwable unused) {
            }
        }
    }
}
