package com.lynx.tasm.base;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.TemplateData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: PageReloadHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private final WeakReference<LynxTemplateRender> a;
    private String b = null;
    private boolean c = false;
    private boolean d = false;
    private a e;
    private b f;

    /* compiled from: PageReloadHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a {
        private byte[] b;
        private String c;
        private TemplateData d;

        private a() {
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PageReloadHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b {
        private String b;
        private TemplateData c;

        private b() {
            this.b = null;
            this.c = null;
        }
    }

    public g(LynxTemplateRender lynxTemplateRender) {
        this.a = new WeakReference<>(lynxTemplateRender);
        this.e = new a();
        this.f = new b();
    }

    public void a(String str, TemplateData templateData, Map<String, Object> map, String str2) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (templateData != null) {
            a(str, templateData);
            return;
        }
        if (map2 != null) {
            a(str, TemplateData.a((Map<String, Object>) map2));
        } else if (str2 != null) {
            a(str, TemplateData.a(str2));
        } else {
            a(str, null);
        }
    }

    public void a(String str, TemplateData templateData) {
        this.c = false;
        this.d = true;
        this.f.b = str;
        this.f.c = templateData;
        this.b = str;
    }

    public void update(TemplateData templateData) {
        this.e.d = templateData;
    }

    public void a(byte[] bArr, TemplateData templateData, String str) {
        this.d = false;
        this.c = true;
        this.e.b = bArr;
        this.e.c = str;
        this.e.d = templateData;
        this.b = str;
    }
}
