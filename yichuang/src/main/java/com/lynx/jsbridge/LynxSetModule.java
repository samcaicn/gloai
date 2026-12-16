package com.lynx.jsbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.h;
import com.lynx.tasm.behavior.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxSetModule extends LynxContextModule {
    public static final String NAME = "LynxSetModule";

    public LynxSetModule(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxMethod
    public void switchDevtoolDebug(Boolean bool) {
        LynxEnv.e().b(bool.booleanValue());
    }

    @LynxMethod
    public boolean getDevtoolDebug() {
        return LynxEnv.e().m();
    }

    @LynxMethod
    public void switchRedBoxSupport(Boolean bool) {
        LynxEnv.e().c(bool.booleanValue());
    }

    @LynxMethod
    public boolean getRedBoxSupport() {
        return LynxEnv.e().n();
    }

    @LynxMethod
    public boolean getPerfMonitorDebug() {
        return LynxEnv.e().o();
    }

    @LynxMethod
    public void switchPerfMonitorDebug(Boolean bool) {
        LynxEnv.e().d(bool.booleanValue());
    }

    @LynxMethod
    public void switchDevtoolNextSupport(Boolean bool) {
        LynxEnv.e().a("enable_devtool_next", bool.booleanValue());
    }

    @LynxMethod
    public boolean getDevtoolNextSupport() {
        return LynxEnv.e().b("enable_devtool_next", true);
    }

    @LynxMethod
    public void switchKeyBoardDetect(boolean z) {
        if (z) {
            h.a().a(this.mLynxContext);
        } else {
            h.a().b(this.mLynxContext);
        }
    }

    @LynxMethod
    public void switchDevtoolBadge(Boolean bool) {
        LynxEnv.e().a("show_devtool_badge", bool.booleanValue());
    }

    @LynxMethod
    public boolean isDevtoolBadgeEnabled() {
        return LynxEnv.e().b("show_devtool_badge", false);
    }

    @LynxMethod
    public void switchLogToSystem(boolean z) {
        try {
            ZeusTransformUtils.forName("com.ss.android.agilelogger.ALog", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("setDebug", Boolean.TYPE).invoke(null, Boolean.valueOf(z));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    @LynxMethod
    public boolean getLogToSystemStatus() {
        try {
            Class forName = ZeusTransformUtils.forName("com.ss.android.agilelogger.ALog", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Field declaredField = forName.getDeclaredField("sDebug");
            declaredField.setAccessible(true);
            return declaredField.getBoolean(forName);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    @LynxMethod
    public void switchQuickjsCache(Boolean bool) {
        LynxEnv.e().a("enable_quickjs_cache", bool.booleanValue());
    }

    @LynxMethod
    public boolean isQuickjsCacheEnabled() {
        return LynxEnv.e().b("enable_quickjs_cache", true);
    }

    @LynxMethod
    public void invokeCdp(String str, String str2, Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.devtoolwrapper.a q = this.mLynxContext.q();
        if (ZeusTransformUtils.instanceOf(q, com.lynx.devtoolwrapper.b.class)) {
            ((com.lynx.devtoolwrapper.b) ZeusTransformUtils.preCheckCast(q, com.lynx.devtoolwrapper.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, str2, callback2);
        }
    }

    @LynxMethod
    public boolean isDebugModeEnabled() {
        return LynxEnv.e().p();
    }

    @LynxMethod
    public void switchDebugModeEnable(Boolean bool) {
        LynxEnv.e().e(bool.booleanValue());
    }

    @LynxMethod
    public void switchV8(Boolean bool) {
        LynxEnv.e().a("enable_v8", bool.booleanValue());
    }

    @LynxMethod
    public boolean isV8Enabled() {
        return LynxEnv.e().b("enable_v8", true);
    }

    @LynxMethod
    public void enableDomTree(Boolean bool) {
        LynxEnv.e().a("enable_dom_tree", bool.booleanValue());
    }

    @LynxMethod
    public boolean isDomTreeEnabled() {
        return LynxEnv.e().b("enable_dom_tree", true);
    }

    @LynxMethod
    public void switchLongPressMenu(Boolean bool) {
        LynxEnv.e().a("enable_long_press_menu", bool.booleanValue());
    }

    @LynxMethod
    public boolean isLongPressMenuEnabled() {
        return LynxEnv.e().b("enable_long_press_menu", true);
    }

    @LynxMethod
    public void switchIgnorePropErrors(Boolean bool) {
        LynxEnv.e().a("error_code_css", bool.booleanValue());
    }

    @LynxMethod
    public boolean isIgnorePropErrorsEnabled() {
        return LynxEnv.e().b("error_code_css", false);
    }

    @LynxMethod
    public void switchEnableLayoutOnly(Boolean bool) {
        LynxEnv.e().f(bool.booleanValue());
    }

    @LynxMethod
    public boolean getEnableLayoutOnly() {
        return LynxEnv.e().q();
    }

    @LynxMethod
    public void switchPixelCopy(Boolean bool) {
        LynxEnv.e().a("enable_pixel_copy", bool.booleanValue());
    }

    @LynxMethod
    public boolean isPixelCopyEnabled() {
        return LynxEnv.e().b("enable_pixel_copy", false);
    }

    @LynxMethod
    public void switchQuickjsDebug(Boolean bool) {
        LynxEnv.e().a("enable_quickjs_debug", bool.booleanValue());
    }

    @LynxMethod
    public boolean isQuickjsDebugEnabled() {
        return LynxEnv.e().b("enable_quickjs_debug", true);
    }

    @LynxMethod
    public void switchUseNewImage(Boolean bool) {
        LynxEnv.e().g(bool.booleanValue());
    }
}
