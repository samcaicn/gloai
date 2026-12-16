package com.bytedance.ttnet.config;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.ttnet.TTNetInit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements SsHttpCall.IHttpCallThrottleControl {
    private static final String f = "h";
    private static volatile h g;
    private boolean a = false;
    private int b = 0;
    private boolean c = false;
    private Set<String> d = new HashSet();
    private Map<String, Integer> e = new HashMap();

    private h() {
        a();
    }

    public static h b() {
        if (g == null) {
            synchronized (h.class) {
                if (g == null) {
                    g = new h();
                }
            }
        }
        return g;
    }

    public void a() {
        this.a = TTNetInit.getTTNetDepend().getProviderInt((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "app_delay_enable", 0) > 0;
        this.c = TTNetInit.getTTNetDepend().getProviderInt((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "app_delay_use_black_list", 0) > 0;
        this.b = TTNetInit.getTTNetDepend().getProviderInt((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "app_delay_whitelist_delay_time", 0);
        this.d = g.b(TTNetInit.getTTNetDepend().getProviderString((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "app_delay_white_list", ""));
        this.e = g.a(TTNetInit.getTTNetDepend().getProviderString((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "app_delay_black_list", ""));
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public int getDelayTimeByApp(String str) {
        return this.c ? ((Integer) ZeusTransformUtils.preCheckCast(this.e.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() : this.b;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean isAppDelayHandleEnable() {
        return this.a;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean isInAppDelayBlackList(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        boolean a = com.bytedance.ttnet.retrofit.a.a(str, this.e.keySet());
        boolean debug = Logger.debug();
        if (a) {
            if (debug) {
                str2 = f;
                sb = new StringBuilder();
                str3 = "app delay, subprocess, delay, matched with black list, path is ";
                sb.append(str3);
                sb.append(str);
                Logger.d(str2, sb.toString());
            }
        } else if (debug) {
            str2 = f;
            sb = new StringBuilder();
            str3 = "app delay, subprocess, not delay, not matched with black list, path is ";
            sb.append(str3);
            sb.append(str);
            Logger.d(str2, sb.toString());
        }
        return a;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean isInAppDelayWhiteList(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        boolean a = com.bytedance.ttnet.retrofit.a.a(str, this.d);
        boolean debug = Logger.debug();
        if (a) {
            if (debug) {
                str2 = f;
                sb = new StringBuilder();
                str3 = "app delay, subprocess, not delay, matched with white list, path is ";
                sb.append(str3);
                sb.append(str);
                Logger.d(str2, sb.toString());
            }
        } else if (debug) {
            str2 = f;
            sb = new StringBuilder();
            str3 = "app delay, subprocess, delay, not matched with white list, path is ";
            sb.append(str3);
            sb.append(str);
            Logger.d(str2, sb.toString());
        }
        return a;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean shouldBeDelayedByApp(String str) {
        if (this.a) {
            return this.c ? isInAppDelayBlackList(str) : !isInAppDelayWhiteList(str);
        }
        return false;
    }
}
