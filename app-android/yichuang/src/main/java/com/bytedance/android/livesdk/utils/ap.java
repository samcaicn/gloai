package com.bytedance.android.livesdk.utils;

import android.telephony.PhoneStateListener;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: LivePhoneStateReceiver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ap extends PhoneStateListener {
    private WeakReference<a> a;

    /* compiled from: LivePhoneStateReceiver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(int i);
    }

    public ap(a aVar) {
        this.a = new WeakReference<>((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        super.onCallStateChanged(i, str);
        WeakReference<a> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i);
    }
}
