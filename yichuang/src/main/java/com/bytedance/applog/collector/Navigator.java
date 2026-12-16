package com.bytedance.applog.collector;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.store.Page;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Navigator implements Application.ActivityLifecycleCallbacks {
    public static final int DELAY_MULTY_PROC = 500;
    private final AppLogInstance appLogInstance;
    private Page sCurActPage;
    private String sLastActivity;
    private long sLastActivityPauseTs;
    private int sActiveCount = 0;
    private final HashSet<Integer> sNewActivity = new HashSet<>(8);
    private boolean isCodeLaunch = true;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public Navigator(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    public Page getCurPage() {
        return this.sCurActPage;
    }

    public String getPageName() {
        Page curPage = getCurPage();
        return curPage != null ? curPage.name : "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long currentTimeMillis = System.currentTimeMillis();
        this.appLogInstance.getLogger().debug("onActivityResumed: {}", activity2.getClass().getName());
        Page resumePage = resumePage(activity2.getClass().getName(), "", currentTimeMillis, this.sLastActivity);
        this.sCurActPage = resumePage;
        resumePage.back = !this.sNewActivity.remove(Integer.valueOf(activity2.hashCode())) ? 1 : 0;
    }

    public void onActivityResumed(String str, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        this.appLogInstance.getLogger().debug("onActivityResumed: {}", str);
        Page resumePage = resumePage(str, "", currentTimeMillis, this.sLastActivity);
        this.sCurActPage = resumePage;
        resumePage.back = !this.sNewActivity.remove(Integer.valueOf(i)) ? 1 : 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long currentTimeMillis = System.currentTimeMillis();
        IAppLogLogger logger = this.appLogInstance.getLogger();
        Object[] objArr = new Object[1];
        objArr[0] = activity2 != null ? activity2.getClass().getName() : "";
        logger.debug("onActivityPaused:{}", objArr);
        Page page = this.sCurActPage;
        if (page != null) {
            this.sLastActivity = page.name;
            this.sLastActivityPauseTs = currentTimeMillis;
            pausePage(page, currentTimeMillis);
            this.sCurActPage = null;
        }
    }

    public Page resumePage(String str, String str2, long j, String str3) {
        Page page = new Page();
        if (!TextUtils.isEmpty(str2)) {
            page.name = str + ":" + str2;
        } else {
            page.name = str;
        }
        page.setTs(j);
        page.duration = -1L;
        if (str3 == null) {
            str3 = "";
        }
        page.last = str3;
        this.appLogInstance.receive(page);
        return page;
    }

    public Page pausePage(Page page, long j) {
        Page page2 = (Page) ZeusTransformUtils.preCheckCast(page.m62clone(), Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        page2.setTs(j);
        long j2 = j - page.ts;
        if (j2 <= 0) {
            j2 = 1000;
        }
        page2.duration = j2;
        this.appLogInstance.receive(page2);
        return page2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.sActiveCount == 0) {
            if (!this.isCodeLaunch) {
                onAppHotLaunch();
            } else {
                onAppColdLaunch();
            }
        }
        this.sActiveCount++;
        this.isCodeLaunch = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.sLastActivity != null) {
            int i = this.sActiveCount - 1;
            this.sActiveCount = i;
            if (i <= 0) {
                this.sLastActivity = null;
                this.sLastActivityPauseTs = 0L;
                onAppToBackground();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.sNewActivity.remove(Integer.valueOf(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.sNewActivity.add(Integer.valueOf(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hashCode()));
    }

    private void onAppHotLaunch() {
        this.appLogInstance.getLogger().debug("App back to frontend...", new Object[0]);
        if (this.appLogInstance.getInitConfig() == null || !this.appLogInstance.getInitConfig().isStopOnEnterBackgroundEnabled()) {
            return;
        }
        this.appLogInstance.start();
    }

    private void onAppColdLaunch() {
        this.appLogInstance.getLogger().debug("App first to frontend...", new Object[0]);
    }

    private void onAppToBackground() {
        this.appLogInstance.getLogger().debug("App enter to background...", new Object[0]);
        if (this.appLogInstance.getInitConfig() != null && this.appLogInstance.getInitConfig().isFlushOnEnterBackgroundEnabled()) {
            this.appLogInstance.flush();
        }
        if (this.appLogInstance.getInitConfig() == null || !this.appLogInstance.getInitConfig().isStopOnEnterBackgroundEnabled()) {
            return;
        }
        this.appLogInstance.stop();
    }
}
