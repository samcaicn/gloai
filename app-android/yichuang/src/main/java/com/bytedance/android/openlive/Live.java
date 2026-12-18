package com.bytedance.android.openlive;

import android.app.Application;
import android.content.Context;
import android.ss.com.vboost.e;
import android.util.Log;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.live.base.sp.TTOpenLiveSettingUtil;
import com.bytedance.android.live.saas.middleware.BDLiveSdkConfig;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.AdaptiveThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import e.a.a.a.a_.a;
import java.io.File;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: Live.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J2\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ$\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\b\u0010!\u001a\u00020\fH\u0002J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/openlive/Live;", "", "()V", "enableGcVBoost", "", "getEnableGcVBoost", "()Z", "setEnableGcVBoost", "(Z)V", "internalLive", "Lcom/bytedance/android/openlive/InternalLive;", "checkLowScoreDowngrade", "", "param", "Lcom/bytedance/android/live/base/api/ILiveHostContextParamWrapper;", "checkMetaSecLicenseFile", "rootFile", "Ljava/io/File;", "checkTobAsyncSettingEnable", "getMaterialDownloadPath", "", "context", "Landroid/content/Context;", "init", "liveContext", "Lcom/bytedance/android/openlive/LiveContext;", "initCallback", "Lcom/bytedance/android/live/base/api/ILiveInitCallbackWrapper;", "sdkConfigBuilder", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig$Builder;", "hostServiceTransformer", "Lcom/bytedance/android/openlive/IHostServiceTransformer;", "initLivePlugin", "initSuperThreadPool", "initVBoost", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Live {
    private static boolean enableGcVBoost;
    public static final Live INSTANCE = new Live();
    private static final InternalLive internalLive = new InternalLive();

    private Live() {
    }

    public final boolean getEnableGcVBoost() {
        return enableGcVBoost;
    }

    public final void setEnableGcVBoost(boolean z) {
        enableGcVBoost = z;
    }

    public static /* synthetic */ void init$default(Live live, LiveContext liveContext, ILiveInitCallbackWrapper iLiveInitCallbackWrapper, BDLiveSdkConfig.Builder builder, IHostServiceTransformer iHostServiceTransformer, int i, Object obj) {
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(iHostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.preCheckCast((Object) null, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i & 4) != 0) {
            builder = (BDLiveSdkConfig.Builder) ZeusTransformUtils.preCheckCast((Object) null, BDLiveSdkConfig.Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i & 8) != 0) {
            iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.preCheckCast((Object) null, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        live.init(liveContext, iLiveInitCallbackWrapper2, builder, iHostServiceTransformer2);
    }

    public final void init(LiveContext liveContext, ILiveInitCallbackWrapper initCallback, BDLiveSdkConfig.Builder sdkConfigBuilder, IHostServiceTransformer hostServiceTransformer) {
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(initCallback, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(hostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(liveContext, "liveContext");
        if (checkMetaSecLicenseFile(new File(getMaterialDownloadPath((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))))) {
            internalLive.init(liveContext, iLiveInitCallbackWrapper, sdkConfigBuilder, iHostServiceTransformer);
            return;
        }
        Log.e("live init", "metaSecLicenseFile is not exist !!!");
        if (iLiveInitCallbackWrapper != null) {
            iLiveInitCallbackWrapper.onLiveInitFailed("metaSecLicenseFile is not exist !!!");
        }
    }

    private final boolean checkMetaSecLicenseFile(File rootFile) {
        File[] listFiles;
        if (!rootFile.exists() || (listFiles = rootFile.listFiles()) == null) {
            return false;
        }
        if (listFiles.length == 0) {
            return false;
        }
        File file = (File) ZeusTransformUtils.preCheckCast((Object) null, File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = listFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            File file2 = listFiles[i];
            l.b(file2, "file");
            if (file2.isFile()) {
                String absolutePath = file2.getAbsolutePath();
                l.b(absolutePath, "file.absolutePath");
                if (n.c(absolutePath, ".msext", false, 2, (Object) null)) {
                    file = file2;
                    break;
                }
            }
            i++;
        }
        return file != null && file.exists() && file.length() > 0;
    }

    public final String getMaterialDownloadPath(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        return context2.getFilesDir().toString() + File.separator + ".msdata_lc" + File.separator;
    }

    public static /* synthetic */ void initLivePlugin$default(Live live, ILiveHostContextParamWrapper iLiveHostContextParamWrapper, ILiveInitCallbackWrapper iLiveInitCallbackWrapper, IHostServiceTransformer iHostServiceTransformer, int i, Object obj) {
        ILiveHostContextParamWrapper iLiveHostContextParamWrapper2 = (ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveHostContextParamWrapper, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(iHostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 4) != 0) {
            iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.preCheckCast((Object) null, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        live.initLivePlugin(iLiveHostContextParamWrapper2, iLiveInitCallbackWrapper2, iHostServiceTransformer2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:1|(1:3)|4|(1:6)|7|(1:76)(1:11)|12|(1:75)(1:16)|17|(2:71|72)|19|20|21|(1:23)(1:69)|24|(2:26|(24:28|29|31|32|33|(1:35)(1:65)|36|(1:38)|39|(1:41)(1:64)|42|(1:44)|45|(1:47)(1:63)|48|(1:50)|51|(1:53)|54|(1:56)|57|(1:59)|60|61))|68|29|31|32|33|(0)(0)|36|(0)|39|(0)(0)|42|(0)|45|(0)(0)|48|(0)|51|(0)|54|(0)|57|(0)|60|61) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x017c, code lost:
    
        android.util.Log.i("live init", "initLivePlugin: appLogConfig.isStopOnEnterBackground error");
        r11 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initLivePlugin(com.bytedance.android.live.base.api.ILiveHostContextParamWrapper r37, com.bytedance.android.live.base.api.ILiveInitCallbackWrapper r38, com.bytedance.android.openlive.IHostServiceTransformer r39) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.openlive.Live.initLivePlugin(com.bytedance.android.live.base.api.ILiveHostContextParamWrapper, com.bytedance.android.live.base.api.ILiveInitCallbackWrapper, com.bytedance.android.openlive.IHostServiceTransformer):void");
    }

    private final void initVBoost(ILiveHostContextParamWrapper param) {
        ILiveHostContextParamWrapper iLiveHostContextParamWrapper = (ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(param, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(!l.a("1", iLiveHostContextParamWrapper.getHostInitExtra() != null ? (String) ZeusTransformUtils.preCheckCast(r0.get("live_tob_gc_vboost_enable"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null))) {
            c cVar = b.gS;
            l.b(cVar, "LivePluginProperties.LIVE_TOB_GC_VBOOST_ENABLE");
            if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                enableGcVBoost = true;
                Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iLiveHostContextParamWrapper.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Jato.init((Context) ZeusTransformUtils.preCheckCast(application, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true, (com.bytedance.common.jato.c) ZeusTransformUtils.preCheckCast(new com.bytedance.common.jato.c() { // from class: com.bytedance.android.openlive.Live$initVBoost$1
                    @Override // com.bytedance.common.jato.c
                    public void onDebugInfo(String p0) {
                    }

                    @Override // com.bytedance.common.jato.c
                    public void onErrorInfo(String p0, Throwable p1) {
                    }
                }, com.bytedance.common.jato.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), TTExecutors.getIOThreadPool());
                Jato.disableClassVerify();
                if (a.b((Context) ZeusTransformUtils.preCheckCast(application, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    try {
                        android.ss.com.vboost.b.a((Context) ZeusTransformUtils.preCheckCast(application, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        HashSet hashSet = new HashSet();
                        hashSet.add(Integer.valueOf(e.B.a()));
                        hashSet.add(Integer.valueOf(e.g.a()));
                        hashSet.add(Integer.valueOf(e.u.a()));
                        hashSet.add(Integer.valueOf(e.v.a()));
                        hashSet.add(Integer.valueOf(e.w.a()));
                        android.ss.com.vboost.b.a(hashSet);
                        return;
                    } catch (Exception unused) {
                        android.ss.com.vboost.b.a(false);
                        return;
                    }
                }
                return;
            }
        }
        enableGcVBoost = false;
    }

    private final void checkTobAsyncSettingEnable(ILiveHostContextParamWrapper param) {
        if (!(!l.a("1", ((ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(param, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHostInitExtra() != null ? (String) ZeusTransformUtils.preCheckCast(r4.get("live_tob_async_settings_enable"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null))) {
            c cVar = b.gT;
            l.b(cVar, "LivePluginProperties.LIVE_TOB_ASYNC_SETTING_ENABLE");
            if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                TTOpenLiveSettingUtil.TOB_ASYNC_SETTING_ENABLE = true;
                return;
            }
        }
        TTOpenLiveSettingUtil.TOB_ASYNC_SETTING_ENABLE = false;
    }

    private final void checkLowScoreDowngrade(ILiveHostContextParamWrapper param) {
        if (!l.a("1", ((ILiveHostContextParamWrapper) ZeusTransformUtils.wrapperContextForParams(param, ILiveHostContextParamWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHostInitExtra() != null ? (String) ZeusTransformUtils.preCheckCast(r3.get("live_tob_low_score_downgrade"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null)) {
            c cVar = b.gU;
            l.b(cVar, "LivePluginProperties.LIV…OW_SCORE_DOWNGRADE_ENABLE");
            cVar.setValue(-1);
        } else {
            c cVar2 = b.gU;
            l.b(cVar2, "LivePluginProperties.LIV…OW_SCORE_DOWNGRADE_ENABLE");
            cVar2.setValue(0);
        }
    }

    private final void initSuperThreadPool() {
        SuperThreadPool.INSTANCE.setEnablePriority(true);
        SuperThreadPool.INSTANCE.setEnableBlockFetchTask(false);
        DredgeHandler dredgeHandler = new DredgeHandler();
        dredgeHandler.setInterval(100L);
        dredgeHandler.setEnable(true);
        SuperThreadPool.INSTANCE.setExecutor((IExecutor) ZeusTransformUtils.preCheckCast(new AdaptiveThreadPoolExecutor(30, 50, dredgeHandler), IExecutor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        SuperThreadPool.INSTANCE.setEnableType(10);
    }
}
