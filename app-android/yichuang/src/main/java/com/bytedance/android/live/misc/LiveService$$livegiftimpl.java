package com.bytedance.android.live.misc;

import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.gift.platform.core.GiftService;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveGiftService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveService$$livegiftimpl {
    public static void innerRegisterService() {
    }

    public static void lazyRegisterService() {
    }

    public static void registerService() {
        if (LiveSdkInitHelper.isEnableServiceOpt()) {
            lazyRegisterService();
        } else {
            innerRegisterService();
        }
        oldRegisterService();
    }

    public static void oldRegisterService() {
        e.a((Class<GiftService>) IGiftService.class, new GiftService());
        e.a((Class<GiftService>) ILiveGiftService.class, new GiftService());
    }
}
