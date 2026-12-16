package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.TraceEvent;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class TraceEventJni implements TraceEvent.Natives {
    public static final JniStaticTestMocker<TraceEvent.Natives> TEST_HOOKS = new JniStaticTestMocker<TraceEvent.Natives>() { // from class: android.net.connectivity.org.chromium.base.TraceEventJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(TraceEvent.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            TraceEventJni.testInstance = instance;
        }
    };
    private static TraceEvent.Natives testInstance;

    TraceEventJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void addViewDump(int id, int parentId, boolean isShown, boolean isDirty, String className, String resourceName, long activityProtoPtr) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_addViewDump(id, parentId, isShown, isDirty, className, resourceName, activityProtoPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void begin(String name, String arg) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_begin(name, arg);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void beginToplevel(String target) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_beginToplevel(target);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void beginWithIntArg(String name, int arg) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_beginWithIntArg(name, arg);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void end(String name, String arg, long flow) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_end(name, arg, flow);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void endToplevel(String target) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_endToplevel(target);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void finishAsync(String name, long id) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_finishAsync(name, id);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void initViewHierarchyDump(long id, Object list) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_initViewHierarchyDump(id, list);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void instant(String name, String arg) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_instant(name, arg);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void instantAndroidIPC(String name, long durMs) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_instantAndroidIPC(name, durMs);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void instantAndroidToolbar(int blockReason, int allowReason, int snapshotDiff) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_instantAndroidToolbar(blockReason, allowReason, snapshotDiff);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void registerEnabledObserver() {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_registerEnabledObserver();
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public long startActivityDump(String name, long dumpProtoPtr) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_startActivityDump(name, dumpProtoPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void startAsync(String name, long id) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_startAsync(name, id);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void startupLaunchCause(long activityId, int launchCause) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_startupLaunchCause(activityId, launchCause);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void startupTimeToFirstVisibleContent2(long activityId, long startTimeMs, long durationMs) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_startupTimeToFirstVisibleContent2(activityId, startTimeMs, durationMs);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public boolean viewHierarchyDumpEnabled() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_viewHierarchyDumpEnabled();
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void webViewStartupStage1(long startTimeMs, long durationMs) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_webViewStartupStage1(startTimeMs, durationMs);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void webViewStartupStage2(long startTimeMs, long durationMs, boolean isColdStartup) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_webViewStartupStage2(startTimeMs, durationMs, isColdStartup);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void webViewStartupTotalFactoryInit(long startTimeMs, long durationMs) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_webViewStartupTotalFactoryInit(startTimeMs, durationMs);
    }

    public static TraceEvent.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of TraceEvent.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new TraceEventJni();
    }
}
