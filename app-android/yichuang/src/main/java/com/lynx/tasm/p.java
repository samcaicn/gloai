package com.lynx.tasm;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PageConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    private boolean a;
    private boolean b;
    private boolean c;
    private String d;
    private Boolean e;
    private boolean f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private String k;
    private String l;
    private boolean m;
    private String n;
    private String o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private String t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;

    public p(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = true;
        this.b = false;
        this.d = PlayerMonitorEvent.LEVEL_ERROR;
        if (readableMap2 != null) {
            if (readableMap2.hasKey("autoExpose")) {
                this.a = readableMap2.getBoolean("autoExpose");
            }
            if (readableMap2.hasKey("pageVersion")) {
                this.d = readableMap2.getString("pageVersion");
            }
            if (readableMap2.hasKey("enableEventThrough")) {
                this.b = readableMap2.getBoolean("enableEventThrough");
            }
            if (readableMap2.hasKey("defaultOverflowVisible")) {
                this.c = readableMap2.getBoolean("defaultOverflowVisible");
            }
            if (readableMap2.hasKey("useNewImage")) {
                this.e = Boolean.valueOf(readableMap2.getBoolean("useNewImage"));
            }
            if (readableMap2.hasKey("asyncRedirect")) {
                this.f = readableMap2.getBoolean("asyncRedirect");
            }
            if (readableMap2.hasKey("pageType")) {
                this.g = readableMap2.getString("pageType");
            }
            if (readableMap2.hasKey("cliVersion")) {
                this.h = readableMap2.getString("cliVersion");
            }
            if (readableMap2.hasKey("customData")) {
                this.i = readableMap2.getString("customData");
            }
            if (readableMap2.hasKey("useNewSwiper")) {
                this.j = readableMap2.getBoolean("useNewSwiper");
            }
            if (readableMap2.hasKey("targetSdkVersion")) {
                String string = readableMap2.getString("targetSdkVersion");
                this.k = string;
                try {
                    this.x = Float.parseFloat(string) >= 2.4f;
                } catch (NumberFormatException unused) {
                    LLog.e("PageConfig", "NumberFormatException: " + this.k);
                }
            }
            if (readableMap2.hasKey("lepusVersion")) {
                this.l = readableMap2.getString("lepusVersion");
            }
            if (readableMap2.hasKey("enableLepusNG")) {
                this.m = readableMap2.getBoolean("enableLepusNG");
            }
            if (readableMap2.hasKey("radonMode")) {
                this.n = readableMap2.getString("radonMode");
            }
            if (readableMap2.hasKey("tapSlop")) {
                this.o = readableMap2.getString("tapSlop");
            }
            if (readableMap2.hasKey("enableCreateViewAsync")) {
                this.p = readableMap2.getBoolean("enableCreateViewAsync");
            }
            if (readableMap2.hasKey("cssAlignWithLegacyW3c")) {
                this.q = readableMap2.getBoolean("cssAlignWithLegacyW3c");
            }
            if (readableMap2.hasKey("enableAccessibilityElement")) {
                this.r = readableMap2.getBoolean("enableAccessibilityElement");
            }
            this.s = readableMap2.getBoolean("enableOverlapForAccessibilityElement", true);
            if (readableMap2.hasKey("reactVersion")) {
                this.t = readableMap2.getString("reactVersion");
            }
            if (readableMap2.hasKey("enableTextRefactor")) {
                this.u = readableMap2.getBoolean("enableTextRefactor");
            }
            if (readableMap2.hasKey("keyboardCallbackPassRelativeHeight")) {
                this.v = readableMap2.getBoolean("keyboardCallbackPassRelativeHeight");
            }
            if (readableMap2.hasKey("enableCSSParser")) {
                this.w = readableMap2.getBoolean("enableCSSParser");
            }
        }
    }

    public boolean a() {
        return this.q;
    }

    public boolean b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public String d() {
        return this.d;
    }

    public boolean e() {
        return this.c;
    }

    public Boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.f;
    }

    public boolean h() {
        return this.j;
    }

    public String i() {
        return this.g;
    }

    public String j() {
        return this.h;
    }

    public String k() {
        return this.i;
    }

    public String l() {
        return this.k;
    }

    public String m() {
        return this.l;
    }

    public boolean n() {
        return this.m;
    }

    public String o() {
        return this.n;
    }

    public String p() {
        return this.o;
    }

    public boolean q() {
        return this.p;
    }

    public boolean r() {
        return this.r;
    }

    public boolean s() {
        return this.s;
    }

    public String t() {
        return this.t;
    }

    public boolean u() {
        return this.u;
    }

    public boolean v() {
        return this.v;
    }

    public boolean w() {
        return this.w;
    }

    public boolean x() {
        return this.x;
    }

    public String toString() {
        return "PageConfig{autoExpose=" + this.a + ", pageVersion='" + this.d + '}';
    }
}
