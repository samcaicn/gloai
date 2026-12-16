package com.bytedance.android.livesdk.messagebox;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: MessageBoxProvider_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c implements b<MessageBoxProvider> {
    public static void a(MessageBoxProvider messageBoxProvider, IMessageBox iMessageBox) {
        messageBoxProvider.a((IMessageBox) ZeusTransformUtils.wrapperContextForParams(iMessageBox, IMessageBox.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
