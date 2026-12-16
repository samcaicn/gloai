package com.bytedance.android.livesdk.messagebox;

import com.bytedance.android.livesdk.di.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: MessageBoxProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/messagebox/MessageBoxProvider;", "", "()V", "<set-?>", "Lcom/bytedance/android/livesdk/messagebox/IMessageBox;", "messageBoxService", "getMessageBoxService", "()Lcom/bytedance/android/livesdk/messagebox/IMessageBox;", "setMessageBoxService", "(Lcom/bytedance/android/livesdk/messagebox/IMessageBox;)V", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.w.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MessageBoxProvider {
    public static final MessageBoxProvider a;
    private static IMessageBox b;

    static {
        MessageBoxProvider messageBoxProvider = new MessageBoxProvider();
        a = messageBoxProvider;
        b.a().a(messageBoxProvider);
    }

    private MessageBoxProvider() {
    }

    public final IMessageBox a() {
        return b;
    }

    @Inject
    public final void a(IMessageBox iMessageBox) {
        b = (IMessageBox) ZeusTransformUtils.wrapperContextForParams(iMessageBox, IMessageBox.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
