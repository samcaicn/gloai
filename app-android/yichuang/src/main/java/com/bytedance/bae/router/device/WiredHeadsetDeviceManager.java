package com.bytedance.bae.router.device;

import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.bae.router.device.base.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WiredHeadsetDeviceManager extends b {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface WiredHeadsetType {
        public static final int USB = 2;
        public static final int W = 0;
        public static final int WO = 1;
    }

    @Override // com.bytedance.bae.router.device.base.b
    public void a(Intent intent) {
    }

    @Override // com.bytedance.bae.router.device.base.b
    public IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        return intentFilter;
    }
}
