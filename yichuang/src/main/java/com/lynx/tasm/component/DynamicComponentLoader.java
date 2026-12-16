package com.lynx.tasm.component;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.component.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DynamicComponentLoader {
    private a a;
    private WeakReference<LynxTemplateRender> b;

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeLoadComponent(long j, String str, byte[] bArr, boolean z, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSendDynamicComponentEvent(long j, String str, int i, String str2, boolean z, int i2);

    public DynamicComponentLoader(a aVar, LynxTemplateRender lynxTemplateRender) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = null;
        this.b = null;
        this.a = aVar2;
        this.b = new WeakReference<>(lynxTemplateRender);
    }

    void requireTemplate(final String str, final int i, final long j) {
        a aVar = this.a;
        if (aVar != null) {
            final boolean[] zArr = {true};
            aVar.a(str, new a.InterfaceC0169a() { // from class: com.lynx.tasm.component.DynamicComponentLoader.1
                private boolean f = false;

                @Override // com.lynx.tasm.component.a.InterfaceC0169a
                public synchronized void a(byte[] bArr, Throwable th) {
                    if (this.f) {
                        LLog.f("DynamicComponent", "Illegal callback invocation from native. The loaded callback can only be invoked once! The url is " + str);
                        return;
                    }
                    this.f = true;
                    if (th != null) {
                        String str2 = "Load dynamic component failed, the url is " + str + ", and the error message is " + th.getMessage();
                        DynamicComponentLoader.this.a(1601, str2);
                        DynamicComponentLoader.this.nativeSendDynamicComponentEvent(j, str, 1601, str2, zArr[0], i);
                        return;
                    }
                    if (bArr != null && bArr.length != 0) {
                        DynamicComponentLoader.this.nativeLoadComponent(j, str, bArr, zArr[0], i);
                        return;
                    }
                    String str3 = "The dynamic component's binary template is empty, the url is " + str;
                    DynamicComponentLoader.this.a(1602, str3);
                    DynamicComponentLoader.this.nativeSendDynamicComponentEvent(j, str, 1602, str3, zArr[0], i);
                }
            });
            zArr[0] = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lynx.tasm.component.DynamicComponentLoader.2
            @Override // java.lang.Runnable
            public void run() {
                LynxTemplateRender lynxTemplateRender = (LynxTemplateRender) ZeusTransformUtils.preCheckCast(DynamicComponentLoader.this.b.get(), LynxTemplateRender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxTemplateRender == null) {
                    return;
                }
                lynxTemplateRender.a(i, str);
            }
        });
    }
}
