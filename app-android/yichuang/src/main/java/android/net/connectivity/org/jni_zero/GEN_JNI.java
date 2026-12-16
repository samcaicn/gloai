package android.net.connectivity.org.jni_zero;

import android.net.connectivity.J.N;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class GEN_JNI {
    public static final boolean REQUIRE_MOCK = false;
    public static final boolean TESTING_ENABLED = false;

    public static void android_net_connectivity_org_chromium_base_ApplicationStatus_onApplicationStateChange(int newState) {
        N.Mfrpejoi(newState);
    }

    public static long android_net_connectivity_org_chromium_base_BaseFeatureMap_getNativeMap() {
        return N.M4CBnF70();
    }

    public static void android_net_connectivity_org_chromium_base_CommandLine_appendSwitch(String switchString) {
        N.MtAJxOnD(switchString);
    }

    public static void android_net_connectivity_org_chromium_base_CommandLine_appendSwitchWithValue(String switchString, String value) {
        N.MNKGeq4d(switchString, value);
    }

    public static void android_net_connectivity_org_chromium_base_CommandLine_appendSwitchesAndArguments(String[] array) {
        N.MRGgm0Xm(array);
    }

    public static String android_net_connectivity_org_chromium_base_CommandLine_getSwitchValue(String switchString) {
        return N.MpKDqvJc(switchString);
    }

    public static String[] android_net_connectivity_org_chromium_base_CommandLine_getSwitchesFlattened() {
        return N.M0RvGqaj();
    }

    public static boolean android_net_connectivity_org_chromium_base_CommandLine_hasSwitch(String switchString) {
        return N.MPiiSiez(switchString);
    }

    public static void android_net_connectivity_org_chromium_base_CommandLine_init(String[] args) {
        N.Mp_Bf7qr(args);
    }

    public static void android_net_connectivity_org_chromium_base_CommandLine_removeSwitch(String switchString) {
        N.MrLIIZN_(switchString);
    }

    public static int android_net_connectivity_org_chromium_base_CpuFeatures_getCoreCount() {
        return N.M58U6lZz();
    }

    public static long android_net_connectivity_org_chromium_base_CpuFeatures_getCpuFeatures() {
        return N.MXUVvXga();
    }

    public static void android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyAsyncBeginEvent(String name, long id, long timeNanos) {
        N.Mhdyh0WN(name, id, timeNanos);
    }

    public static void android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyAsyncEndEvent(long id, long timeNanos) {
        N.MmH1F_vE(id, timeNanos);
    }

    public static void android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyBeginEvent(String name, long timeNanos, int threadId, long threadMillis) {
        N.MaQDSkvN(name, timeNanos, threadId, threadMillis);
    }

    public static void android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyEndEvent(String name, long timeNanos, int threadId, long threadMillis) {
        N.MdiVY7jZ(name, timeNanos, threadId, threadMillis);
    }

    public static void android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyToplevelBeginEvent(String name, long timeNanos, int threadId, long threadMillis) {
        N.MvrncgGn(name, timeNanos, threadId, threadMillis);
    }

    public static void android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyToplevelEndEvent(String name, long timeNanos, int threadId, long threadMillis) {
        N.MubkdyjU(name, timeNanos, threadId, threadMillis);
    }

    public static boolean android_net_connectivity_org_chromium_base_FeatureList_isInitialized() {
        return N.M8oCuMGH();
    }

    public static String android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeature(long featureMap, String featureName, String paramName) {
        return N.Mc9lzSch(featureMap, featureName, paramName);
    }

    public static boolean android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsBoolean(long featureMap, String featureName, String paramName, boolean defaultValue) {
        return N.M_oXU5o3(featureMap, featureName, paramName, defaultValue);
    }

    public static double android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsDouble(long featureMap, String featureName, String paramName, double defaultValue) {
        return N.MbvuHUnn(featureMap, featureName, paramName, defaultValue);
    }

    public static int android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsInt(long featureMap, String featureName, String paramName, int defaultValue) {
        return N.MjllYAze(featureMap, featureName, paramName, defaultValue);
    }

    public static String[] android_net_connectivity_org_chromium_base_FeatureMap_getFlattedFieldTrialParamsForFeature(long featureMap, String featureName) {
        return N.MouNn1zW(featureMap, featureName);
    }

    public static boolean android_net_connectivity_org_chromium_base_FeatureMap_isEnabled(long featureMap, String featureName) {
        return N.MQjWFQBa(featureMap, featureName);
    }

    public static boolean android_net_connectivity_org_chromium_base_Features_getFieldTrialParamByFeatureAsBoolean(long featurePointer, String paramName, boolean defaultValue) {
        return N.Mvs8D0NM(featurePointer, paramName, defaultValue);
    }

    public static String android_net_connectivity_org_chromium_base_Features_getFieldTrialParamByFeatureAsString(long featurePointer, String paramName) {
        return N.MEUFDkLn(featurePointer, paramName);
    }

    public static boolean android_net_connectivity_org_chromium_base_Features_isEnabled(long featurePointer) {
        return N.MWihnjab(featurePointer);
    }

    public static boolean android_net_connectivity_org_chromium_base_FieldTrialList_createFieldTrial(String trialName, String groupName) {
        return N.MeuypufV(trialName, groupName);
    }

    public static String android_net_connectivity_org_chromium_base_FieldTrialList_findFullName(String trialName) {
        return N.MlRxL19I(trialName);
    }

    public static String android_net_connectivity_org_chromium_base_FieldTrialList_getVariationParameter(String trialName, String parameterKey) {
        return N.MR6yK_wY(trialName, parameterKey);
    }

    public static void android_net_connectivity_org_chromium_base_FieldTrialList_logActiveTrials() {
        N.Mxmj6HmS();
    }

    public static boolean android_net_connectivity_org_chromium_base_FieldTrialList_trialExists(String trialName) {
        return N.MQvsrB2i(trialName);
    }

    public static String android_net_connectivity_org_chromium_base_FileUtils_getAbsoluteFilePath(String filePath) {
        return N.M9MfP_AJ(filePath);
    }

    public static boolean android_net_connectivity_org_chromium_base_ImportantFileWriterAndroid_writeFileAtomically(String fileName, byte[] data) {
        return N.M0dSdOEw(fileName, data);
    }

    public static void android_net_connectivity_org_chromium_base_JavaExceptionReporter_reportJavaException(boolean crashAfterReport, Throwable e) {
        N.MXovmqyB(crashAfterReport, e);
    }

    public static void android_net_connectivity_org_chromium_base_JavaExceptionReporter_reportJavaStackTrace(String stackTrace) {
        N.M4b2KkIz(stackTrace);
    }

    public static void android_net_connectivity_org_chromium_base_JavaHandlerThread_initializeThread(long nativeJavaHandlerThread, long nativeEvent) {
        N.M_Z7ceOr(nativeJavaHandlerThread, nativeEvent);
    }

    public static void android_net_connectivity_org_chromium_base_JavaHandlerThread_onLooperStopped(long nativeJavaHandlerThread) {
        N.MHuj_tLF(nativeJavaHandlerThread);
    }

    public static void android_net_connectivity_org_chromium_base_MemoryPressureListener_onMemoryPressure(int pressure) {
        N.MnsLrJNb(pressure);
    }

    public static void android_net_connectivity_org_chromium_base_PathService_override(int what, String path) {
        N.M25V0rgQ(what, path);
    }

    public static void android_net_connectivity_org_chromium_base_PowerMonitor_onBatteryChargingChanged() {
        N.MCGdxnWU();
    }

    public static void android_net_connectivity_org_chromium_base_PowerMonitor_onThermalStatusChanged(int thermalStatus) {
        N.MeY5ulzW(thermalStatus);
    }

    public static void android_net_connectivity_org_chromium_base_SysUtils_logPageFaultCountToTracing() {
        N.MZfdBYbM();
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_addViewDump(int id, int parentId, boolean isShown, boolean isDirty, String className, String resourceName, long activityProtoPtr) {
        N.M41oo8U_(id, parentId, isShown, isDirty, className, resourceName, activityProtoPtr);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_begin(String name, String arg) {
        N.M_DzpvzS(name, arg);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_beginToplevel(String target) {
        N.MXRoygkr(target);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_beginWithIntArg(String name, int arg) {
        N.MeTMqUQM(name, arg);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_end(String name, String arg, long flow) {
        N.MI7UuZsh(name, arg, flow);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_endToplevel(String target) {
        N.M3E_y9Z0(target);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_finishAsync(String name, long id) {
        N.Mh7vu_jl(name, id);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_initViewHierarchyDump(long id, Object list) {
        N.MfLE3FDi(id, list);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_instant(String name, String arg) {
        N.MSA5B7ai(name, arg);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_instantAndroidIPC(String name, long durMs) {
        N.M0flZQsx(name, durMs);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_instantAndroidToolbar(int blockReason, int allowReason, int snapshotDiff) {
        N.MWQIBkUV(blockReason, allowReason, snapshotDiff);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_registerEnabledObserver() {
        N.Mpv4ixjM();
    }

    public static long android_net_connectivity_org_chromium_base_TraceEvent_startActivityDump(String name, long dumpProtoPtr) {
        return N.MeYEuvyU(name, dumpProtoPtr);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_startAsync(String name, long id) {
        N.M2Uq19aD(name, id);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_startupLaunchCause(long activityId, int launchCause) {
        N.MMXDXWdW(activityId, launchCause);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_startupTimeToFirstVisibleContent2(long activityId, long startTimeMs, long durationMs) {
        N.MfPu4ddG(activityId, startTimeMs, durationMs);
    }

    public static boolean android_net_connectivity_org_chromium_base_TraceEvent_viewHierarchyDumpEnabled() {
        return N.MEqw2S0B();
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_webViewStartupStage1(long startTimeMs, long durationMs) {
        N.M8maPXkg(startTimeMs, durationMs);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_webViewStartupStage2(long startTimeMs, long durationMs, boolean isColdStartup) {
        N.MLe5$ZGj(startTimeMs, durationMs, isColdStartup);
    }

    public static void android_net_connectivity_org_chromium_base_TraceEvent_webViewStartupTotalFactoryInit(long startTimeMs, long durationMs) {
        N.MYRqQsc8(startTimeMs, durationMs);
    }

    public static void android_net_connectivity_org_chromium_base_jank_1tracker_JankMetricUMARecorder_recordJankMetrics(long[] durationsNs, int[] missedVsyncs, long reportingIntervalStartTime, long reportingIntervalDuration, int scenario) {
        N.MW_d8G9n(durationsNs, missedVsyncs, reportingIntervalStartTime, reportingIntervalDuration, scenario);
    }

    public static boolean android_net_connectivity_org_chromium_base_library_1loader_LibraryLoader_libraryLoaded(int processType) {
        return N.MT5tbLSv(processType);
    }

    public static void android_net_connectivity_org_chromium_base_library_1loader_LibraryPrefetcher_forkAndPrefetchNativeLibrary() {
        N.M2btokUl();
    }

    public static int android_net_connectivity_org_chromium_base_library_1loader_LibraryPrefetcher_percentageOfResidentNativeLibraryCode() {
        return N.MLqDiN3g();
    }

    public static void android_net_connectivity_org_chromium_base_library_1loader_LibraryPrefetcher_periodicallyCollectResidency() {
        N.M5yGJUDX();
    }

    public static long android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_addActionCallbackForTesting(Object callback) {
        return N.MKu5opmB_ForTesting(callback);
    }

    public static long android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_createHistogramSnapshotForTesting() {
        return N.MEvjgs$z_ForTesting();
    }

    public static void android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_destroyHistogramSnapshotForTesting(long snapshotPtr) {
        N.Ms$kNROT_ForTesting(snapshotPtr);
    }

    public static long[] android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramSamplesForTesting(String name) {
        return N.MG7Fp_PX_ForTesting(name);
    }

    public static int android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramTotalCountForTesting(String name, long snapshotPtr) {
        return N.MAEQJXoB_ForTesting(name, snapshotPtr);
    }

    public static int android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramValueCountForTesting(String name, int sample, long snapshotPtr) {
        return N.MK_v14VX_ForTesting(name, sample, snapshotPtr);
    }

    public static long android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordBooleanHistogram(String name, long nativeHint, boolean sample) {
        return N.MzWzwuwB(name, nativeHint, sample);
    }

    public static long android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordExponentialHistogram(String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return N.MuJ4GoFy(name, nativeHint, sample, min, max, numBuckets);
    }

    public static long android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordLinearHistogram(String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return N.M1BeiK0T(name, nativeHint, sample, min, max, numBuckets);
    }

    public static long android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordSparseHistogram(String name, long nativeHint, int sample) {
        return N.MYt28aIK(name, nativeHint, sample);
    }

    public static void android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordUserAction(String name, long millisSinceEvent) {
        N.MiZ3fGIS(name, millisSinceEvent);
    }

    public static void android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_removeActionCallbackForTesting(long callbackId) {
        N.MQ6A3Yuy_ForTesting(callbackId);
    }

    public static String android_net_connectivity_org_chromium_base_metrics_StatisticsRecorderAndroid_toJson(int verbosityLevel) {
        return N.MgDR$ZqU(verbosityLevel);
    }

    public static boolean android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_belongsToCurrentThread(long nativeTaskRunnerAndroid) {
        return N.MZRJRaN$(nativeTaskRunnerAndroid);
    }

    public static void android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_destroy(long nativeTaskRunnerAndroid) {
        N.M00zN9h9(nativeTaskRunnerAndroid);
    }

    public static long android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_init(int taskRunnerType, int taskTraits) {
        return N.MdNofz7Z(taskRunnerType, taskTraits);
    }

    public static void android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_postDelayedTask(long nativeTaskRunnerAndroid, Object task, long delay, String runnableClassName) {
        N.MdtDn8B1(nativeTaskRunnerAndroid, task, delay, runnableClassName);
    }

    public static String android_net_connectivity_org_chromium_net_GURLUtils_getOrigin(String url) {
        return N.MMZmegZ6(url);
    }

    public static void android_net_connectivity_org_chromium_net_HttpNegotiateAuthenticator_setResult(long nativeJavaNegotiateResultWrapper, Object caller, int status, String authToken) {
        N.MjziZhxX(nativeJavaNegotiateResultWrapper, caller, status, authToken);
    }

    public static boolean android_net_connectivity_org_chromium_net_HttpUtil_isAllowedHeader(String headerName, String headerValue) {
        return N.M5ID1qiR(headerName, headerValue);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkActiveNotifier_notifyOfDefaultNetworkActive(long nativePtr) {
        N.MxPcGW8_(nativePtr);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyConnectionCostChanged(long nativePtr, Object caller, int newConnectionCost) {
        N.MqtHu5YI(nativePtr, caller, newConnectionCost);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyConnectionTypeChanged(long nativePtr, Object caller, int newConnectionType, long defaultNetId) {
        N.MKvWH5iI(nativePtr, caller, newConnectionType, defaultNetId);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyMaxBandwidthChanged(long nativePtr, Object caller, int subType) {
        N.MIOACUAc(nativePtr, caller, subType);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyOfNetworkConnect(long nativePtr, Object caller, long netId, int connectionType) {
        N.MzCImUcu(nativePtr, caller, netId, connectionType);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyOfNetworkDisconnect(long nativePtr, Object caller, long netId) {
        N.MMe9mIyq(nativePtr, caller, netId);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyOfNetworkSoonToDisconnect(long nativePtr, Object caller, long netId) {
        N.MOFU0znc(nativePtr, caller, netId);
    }

    public static void android_net_connectivity_org_chromium_net_NetworkChangeNotifier_notifyPurgeActiveNetworkList(long nativePtr, Object caller, long[] activeNetIds) {
        N.MmdqE1Yd(nativePtr, caller, activeNetIds);
    }

    public static void android_net_connectivity_org_chromium_net_ProxyChangeListener_proxySettingsChanged(long nativePtr, Object caller) {
        N.MsBGsdrx(nativePtr, caller);
    }

    public static void android_net_connectivity_org_chromium_net_ProxyChangeListener_proxySettingsChangedTo(long nativePtr, Object caller, String host, int port, String pacUrl, String[] exclusionList) {
        N.Mu_vv8fI(nativePtr, caller, host, port, pacUrl, exclusionList);
    }

    public static void android_net_connectivity_org_chromium_net_X509Util_notifyClientCertStoreChanged() {
        N.MYouFkpm();
    }

    public static void android_net_connectivity_org_chromium_net_X509Util_notifyTrustStoreChanged() {
        N.MjPnG3OS();
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_createBidirectionalStream(Object caller, long urlRequestContextAdapter, boolean sendRequestHeadersAutomatically, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) {
        return N.MmcHPrML(caller, urlRequestContextAdapter, sendRequestHeadersAutomatically, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, networkHandle);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_destroy(long nativePtr, Object caller, boolean sendOnCanceled) {
        N.MfKLon3Z(nativePtr, caller, sendOnCanceled);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_readData(long nativePtr, Object caller, Object byteBuffer, int position, int limit) {
        return N.Mii781MA(nativePtr, caller, byteBuffer, position, limit);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_sendRequestHeaders(long nativePtr, Object caller) {
        N.Ml$I$FoI(nativePtr, caller);
    }

    public static int android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_start(long nativePtr, Object caller, String url, int priority, String method, String[] headers, boolean endOfStream) {
        return N.MtMMqY08(nativePtr, caller, url, priority, method, headers, endOfStream);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_writevData(long nativePtr, Object caller, Object[] buffers, int[] positions, int[] limits, boolean endOfStream) {
        return N.MRxvUykw(nativePtr, caller, buffers, positions, limits, endOfStream);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_cronetInitOnInitThread() {
        N.MJyiCQCu();
    }

    public static String android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_getCronetVersion() {
        return N.Mo_Vqdle();
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_setMinLogLevel(int loggingLevel) {
        N.MdZpiqDR(loggingLevel);
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_attachUploadDataToRequest(Object caller, long urlRequestAdapter, long length) {
        return N.MWTaR$k2(caller, urlRequestAdapter, length);
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_createAdapterForTesting(Object caller) {
        return N.Mp2IXjpG_ForTesting(caller);
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_createUploadDataStreamForTesting(Object caller, long length, long adapter) {
        return N.Mg_bd8Ro_ForTesting(caller, length, adapter);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_destroy(long nativePtr) {
        N.MYiWO19g(nativePtr);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_onReadSucceeded(long nativePtr, Object caller, int bytesRead, boolean finalChunk) {
        N.MbUU7LW2(nativePtr, caller, bytesRead, finalChunk);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_onRewindSucceeded(long nativePtr, Object caller) {
        N.MzjkTAnn(nativePtr, caller);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_addRequestHeader(long nativePtr, Object caller, String name, String value) {
        return N.MSjljk0f(nativePtr, caller, name, value);
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_createRequestAdapter(Object caller, long urlRequestContextAdapter, String url, int priority, boolean disableCache, boolean disableConnectionMigration, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, int idempotency, long networkHandle) {
        return N.MFGBnxaV(caller, urlRequestContextAdapter, url, priority, disableCache, disableConnectionMigration, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, idempotency, networkHandle);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_destroy(long nativePtr, Object caller, boolean sendOnCanceled) {
        N.Mfotd4Ob(nativePtr, caller, sendOnCanceled);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_followDeferredRedirect(long nativePtr, Object caller) {
        N.MSplFy9$(nativePtr, caller);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_getStatus(long nativePtr, Object caller, Object listener) {
        N.MVbDDTbK(nativePtr, caller, listener);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_readData(long nativePtr, Object caller, Object byteBuffer, int position, int capacity) {
        return N.MjZZaeHU(nativePtr, caller, byteBuffer, position, capacity);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_setHttpMethod(long nativePtr, Object caller, String method) {
        return N.MdjgNOi3(nativePtr, caller, method);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_start(long nativePtr, Object caller) {
        N.Mw8upc4T(nativePtr, caller);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_addPkp(long urlRequestContextConfig, String host, byte[][] hashes, boolean includeSubdomains, long expirationTime) {
        N.MB198bG8(urlRequestContextConfig, host, hashes, includeSubdomains, expirationTime);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_addQuicHint(long urlRequestContextConfig, String host, int port, int alternatePort) {
        N.M2KdtUrg(urlRequestContextConfig, host, port, alternatePort);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_configureNetworkQualityEstimatorForTesting(long nativePtr, Object caller, boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck) {
        N.Mj6B5jcc_ForTesting(nativePtr, caller, useLocalHostRequests, useSmallerResponses, disableOfflineCheck);
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_createRequestContextAdapter(long urlRequestContextConfig) {
        return N.MM9GSMn8(urlRequestContextConfig);
    }

    public static long android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_createRequestContextConfig(byte[] serializedRequestContextConfigOptions) {
        return N.MdJIXtYk(serializedRequestContextConfigOptions);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_destroy(long nativePtr, Object caller) {
        N.M19ulJHr(nativePtr, caller);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_getEnableTelemetry(long nativePtr, Object caller) {
        return N.MqeULATd(nativePtr, caller);
    }

    public static byte[] android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_getHistogramDeltas() {
        return N.MbrYstV8();
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_initRequestContextOnInitThread(long nativePtr, Object caller) {
        N.MA$0Atjo(nativePtr, caller);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_provideRTTObservations(long nativePtr, Object caller, boolean should) {
        N.MpnFUGkW(nativePtr, caller, should);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_provideThroughputObservations(long nativePtr, Object caller, boolean should) {
        N.MMi3i5BF(nativePtr, caller, should);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_startNetLogToDisk(long nativePtr, Object caller, String dirPath, boolean logAll, int maxSize) {
        N.MQxqWopQ(nativePtr, caller, dirPath, logAll, maxSize);
    }

    public static boolean android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_startNetLogToFile(long nativePtr, Object caller, String fileName, boolean logAll) {
        return N.MnbMPIwt(nativePtr, caller, fileName, logAll);
    }

    public static void android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_stopNetLog(long nativePtr, Object caller) {
        N.Mx6Z5XzS(nativePtr, caller);
    }
}
