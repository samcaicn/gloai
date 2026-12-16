package com.bytedance.android.livesdk.provideservices;

import android.view.KeyEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.depend.live.IEventService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EventService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements IEventService {
    private static volatile a a;
    private static com.bytedance.ies.sdk.widgets.a b;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void a(ViewModel viewModel) {
        if (ZeusTransformUtils.instanceOf(viewModel, com.bytedance.ies.sdk.widgets.a.class)) {
            b = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(viewModel, com.bytedance.ies.sdk.widgets.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IEventService
    public boolean postKeyEvent(int i, int i2, KeyEvent keyEvent) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.event.a(i, i2, keyEvent));
        return !(b != null ? ((Boolean) ZeusTransformUtils.preCheckCast(r3.b("data_is_portrait", (String) true), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() : true);
    }
}
