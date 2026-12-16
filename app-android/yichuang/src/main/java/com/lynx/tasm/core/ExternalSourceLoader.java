package com.lynx.tasm.core;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.component.a;
import com.lynx.tasm.provider.f;
import com.lynx.tasm.provider.g;
import com.lynx.tasm.provider.h;
import com.lynx.tasm.provider.i;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ExternalSourceLoader {
    private final g a;
    private final g b;
    private final com.lynx.tasm.component.a c;
    private final WeakReference<LynxTemplateRender> d;
    private WeakReference<JSProxy> e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a implements Callable<byte[]> {
        private byte[] a;

        private a() {
        }

        public void a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.util.concurrent.Callable
        public byte[] call() throws Exception {
            return this.a;
        }
    }

    public ExternalSourceLoader(g gVar, g gVar2, com.lynx.tasm.component.a aVar, LynxTemplateRender lynxTemplateRender) {
        com.lynx.tasm.component.a aVar2 = (com.lynx.tasm.component.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.component.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = null;
        this.a = gVar;
        this.b = gVar2;
        this.c = aVar2;
        this.d = new WeakReference<>(lynxTemplateRender);
    }

    public void a(JSProxy jSProxy) {
        this.e = new WeakReference<>(jSProxy);
    }

    private byte[] loadExternalSource(String str) {
        byte[] bArr;
        if (this.a == null) {
            return null;
        }
        h hVar = new h(str);
        final a aVar = new a();
        final FutureTask futureTask = new FutureTask(aVar);
        this.a.a(hVar, new f<byte[]>() { // from class: com.lynx.tasm.core.ExternalSourceLoader.1
            public void a(i<byte[]> iVar) {
                super.a(iVar);
                if (iVar.c()) {
                    LLog.c("ExternalSourceLoader", "loadExternalSource onSuccess.");
                    aVar.a((byte[]) iVar.b());
                    futureTask.run();
                } else {
                    futureTask.run();
                    ExternalSourceLoader.this.a(1701, "ExternalSourceLoader loadExternalSource request failed, error:" + iVar.a());
                }
            }
        });
        try {
            bArr = (byte[]) futureTask.get(5L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            a(1701, "ExternalSourceLoader loadExternalSource request failed, error:" + e);
            bArr = null;
        }
        if (bArr != null && bArr.length != 0) {
            return bArr;
        }
        a(1701, "ExternalSourceLoader loadExternalSource failed, get null data for provider");
        return null;
    }

    private void loadExternalSourceAsync(final String str, final int i) {
        if (this.a == null) {
            return;
        }
        this.a.a(new h(str), new f<byte[]>() { // from class: com.lynx.tasm.core.ExternalSourceLoader.2
            public void a(i<byte[]> iVar) {
                super.a(iVar);
                if (iVar.c()) {
                    LLog.c("ExternalSourceLoader", "loadExternalSourceAsync onSuccess.");
                    byte[] bArr = (byte[]) iVar.b();
                    if (bArr == null || bArr.length == 0) {
                        ExternalSourceLoader.this.a(1701, "ExternalSourceLoader loadExternalSourceAsync failed, get null data for provider");
                        return;
                    }
                    JSProxy jSProxy = (JSProxy) ZeusTransformUtils.preCheckCast(ExternalSourceLoader.this.e.get(), JSProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (jSProxy != null) {
                        jSProxy.a(str, bArr, i);
                        return;
                    }
                    return;
                }
                ExternalSourceLoader.this.a(1701, "ExternalSourceLoader loadExternalSourceAsync request failed, error:" + iVar.a());
            }
        });
    }

    private void loadDynamicComponentAsync(final String str, final int i) {
        if (this.b != null) {
            this.b.a(new h(str), new f<byte[]>() { // from class: com.lynx.tasm.core.ExternalSourceLoader.3
                public void a(i<byte[]> iVar) {
                    super.a(iVar);
                    ExternalSourceLoader.this.a(str, i, (byte[]) iVar.b(), iVar.a() != null ? iVar.a().getMessage() : null);
                }
            });
            return;
        }
        com.lynx.tasm.component.a aVar = this.c;
        if (aVar != null) {
            aVar.a(str, new a.InterfaceC0169a() { // from class: com.lynx.tasm.core.ExternalSourceLoader.4
                @Override // com.lynx.tasm.component.a.InterfaceC0169a
                public void a(byte[] bArr, Throwable th) {
                    ExternalSourceLoader.this.a(str, i, bArr, th != null ? th.getMessage() : null);
                }
            });
        } else {
            a(str, i, null, "ExternalSourceLoader Load dynamic component failed, since there is no provider or fetcher.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final String str) {
        k.a(new Runnable() { // from class: com.lynx.tasm.core.ExternalSourceLoader.5
            @Override // java.lang.Runnable
            public void run() {
                LynxTemplateRender lynxTemplateRender = (LynxTemplateRender) ZeusTransformUtils.preCheckCast(ExternalSourceLoader.this.d.get(), LynxTemplateRender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxTemplateRender != null) {
                    lynxTemplateRender.a(i, str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final int i, final byte[] bArr, String str2) {
        StringBuilder sb;
        if (str2 != null || bArr == null || bArr.length == 0) {
            if (str2 != null) {
                sb = new StringBuilder();
                sb.append("ExternalSourceLoader Load dynamic component failed, the url is ");
                sb.append(str);
                sb.append(", and the error message is ");
                sb.append(str2);
            } else {
                sb = new StringBuilder();
                sb.append("ExternalSourceLoader The dynamic component's binary template is empty, the url is ");
                sb.append(str);
            }
            String sb2 = sb.toString();
            int i2 = str2 != null ? 1601 : 1602;
            a(i2, sb2);
            JSProxy jSProxy = (JSProxy) ZeusTransformUtils.preCheckCast(this.e.get(), JSProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jSProxy != null) {
                jSProxy.a(str, i, i2, sb2);
                return;
            }
            return;
        }
        k.a(new Runnable() { // from class: com.lynx.tasm.core.ExternalSourceLoader.6
            @Override // java.lang.Runnable
            public void run() {
                LynxTemplateRender lynxTemplateRender = (LynxTemplateRender) ZeusTransformUtils.preCheckCast(ExternalSourceLoader.this.d.get(), LynxTemplateRender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxTemplateRender != null) {
                    lynxTemplateRender.a(str, bArr, i);
                }
            }
        });
    }
}
