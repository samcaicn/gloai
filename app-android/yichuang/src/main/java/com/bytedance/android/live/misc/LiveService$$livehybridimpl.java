package com.bytedance.android.live.misc;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.m.a.a;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveService$$livehybridimpl {
    public static void oldRegisterService() {
    }

    public static void registerService() {
        if (LiveSdkInitHelper.isEnableServiceOpt()) {
            lazyRegisterService();
        } else {
            innerRegisterService();
        }
        oldRegisterService();
    }

    public static void innerRegisterService() {
        e.a((Class<BrowserServiceImpl>) IBrowserService.class, new BrowserServiceImpl());
    }

    public static void lazyRegisterService() {
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livehybridimpl.1
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new BrowserServiceImpl());
            }
        }, IBrowserService.class);
    }
}
