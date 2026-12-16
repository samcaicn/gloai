package com.ss.android.socialbase.downloader.monitor;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.android.socialbase.downloader.depend.AbsDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IMonitorConfig;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.segment.Segment;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadMonitorHelper {
    private static final String DEFAULT_MONITOR_SCENE = "default";

    public static void monitorSend(DownloadTask downloadTask, BaseException baseException, int i) {
        if (downloadTask == null) {
            return;
        }
        try {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo == null) {
                return;
            }
            IDownloadMonitorDepend monitorDepend = downloadTask.getMonitorDepend();
            boolean isMonitorStatus = DownloadStatus.isMonitorStatus(i);
            if (!isMonitorStatus && !(isMonitorStatus = isMonitorStatus(downloadInfo.getExtraMonitorStatus(), i)) && monitorDepend != null && ZeusTransformUtils.instanceOf(monitorDepend, AbsDownloadMonitorDepend.class)) {
                isMonitorStatus = isMonitorStatus(((AbsDownloadMonitorDepend) ZeusTransformUtils.preCheckCast(monitorDepend, AbsDownloadMonitorDepend.class, "com.byted.broadcast.lite")).getAdditionalMonitorStatus(), i);
            }
            if (isMonitorStatus) {
                try {
                    IDownloadDepend depend = downloadTask.getDepend();
                    if (depend != null) {
                        depend.monitorLogSend(downloadInfo, baseException, i);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                monitorSendWithTaskMonitor(monitorDepend, downloadInfo, baseException, i);
                monitorSendWithGlobalSdkMonitor(DownloadComponentManager.getDownloadMonitorListener(), downloadInfo, baseException, i);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private static boolean isMonitorStatus(int[] iArr, int i) {
        if (iArr != null && iArr.length > 0) {
            for (int i2 : iArr) {
                if (i == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void monitorSendWithTaskMonitor(IDownloadMonitorDepend iDownloadMonitorDepend, DownloadInfo downloadInfo, BaseException baseException, int i) {
        IDownloadMonitorDepend iDownloadMonitorDepend2 = (IDownloadMonitorDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadMonitorDepend, IDownloadMonitorDepend.class, "com.byted.broadcast.lite");
        if (iDownloadMonitorDepend2 == null) {
            return;
        }
        try {
            String eventPage = iDownloadMonitorDepend2.getEventPage();
            if (TextUtils.isEmpty(eventPage)) {
                eventPage = "default";
            }
            JSONObject monitorJson = getMonitorJson(eventPage, downloadInfo, baseException, i);
            if (monitorJson == null) {
                monitorJson = new JSONObject();
            }
            iDownloadMonitorDepend2.monitorLogSend(monitorJson);
        } catch (Throwable unused) {
        }
    }

    public static void monitorSendWithGlobalSdkMonitor(IDownloadMonitorListener iDownloadMonitorListener, DownloadInfo downloadInfo, BaseException baseException, int i) {
        IDownloadMonitorListener iDownloadMonitorListener2 = (IDownloadMonitorListener) ZeusTransformUtils.wrapperContextForParams(iDownloadMonitorListener, IDownloadMonitorListener.class, "com.byted.broadcast.lite");
        if (iDownloadMonitorListener2 == null || !downloadInfo.isNeedSDKMonitor() || TextUtils.isEmpty(downloadInfo.getMonitorScene())) {
            return;
        }
        try {
            JSONObject monitorJson = getMonitorJson(downloadInfo.getMonitorScene(), downloadInfo, baseException, i);
            if (monitorJson == null) {
                monitorJson = new JSONObject();
            }
            if (i == -1) {
                monitorJson.put("status", baseException.getErrorCode());
                monitorJson.put(MonitorConstants.NET_CONNECTED, DownloadUtils.isNetworkConnected((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DownloadComponentManager.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? 1 : 0);
                iDownloadMonitorListener2.monitorEvent("download_failed", monitorJson, null, null);
            } else {
                putMonitorJsonStatus(i, monitorJson, downloadInfo);
                iDownloadMonitorListener2.monitorEvent("download_common", monitorJson, null, null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void putMonitorJsonStatus(int i, JSONObject jSONObject, DownloadInfo downloadInfo) throws JSONException {
        String str;
        if (i == -5) {
            str = "download_uncomplete";
        } else if (i == -4) {
            str = "download_cancel";
        } else if (i != -3) {
            str = i != -2 ? i != 0 ? i != 2 ? i != 6 ? "" : "download_first_start" : "download_start" : "download_create" : "download_pause";
        } else {
            double downloadSpeed = downloadInfo.getDownloadSpeed();
            if (downloadSpeed >= 0.0d) {
                jSONObject.put(MonitorConstants.DOWNLOAD_SPEED, downloadSpeed);
            }
            jSONObject.put(MonitorConstants.THROTTLE_SPEED, downloadInfo.getThrottleNetSpeed());
            str = "download_success";
        }
        jSONObject.put("status", str);
    }

    public static String parseDevicePostfix(String str) {
        try {
            return (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str)) ? "" : String.valueOf(Long.valueOf(str).longValue() % 100);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private static JSONObject getMonitorJson(String str, DownloadInfo downloadInfo, BaseException baseException, int i) {
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        String str6;
        String str7;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                IMonitorConfig monitorConfig = DownloadComponentManager.getMonitorConfig();
                if (monitorConfig != null) {
                    str2 = monitorConfig.getDeviceId();
                    str3 = parseDevicePostfix(str2);
                    str4 = monitorConfig.getAppId();
                    i2 = monitorConfig.getUpdateVersion();
                } else {
                    str2 = "";
                    str3 = str2;
                    str4 = str3;
                    i2 = 0;
                }
                String requestLog = (baseException == null || !ZeusTransformUtils.instanceOf(baseException, DownloadTTNetException.class)) ? "" : ((DownloadTTNetException) ZeusTransformUtils.preCheckCast(baseException, DownloadTTNetException.class, "com.byted.broadcast.lite")).getRequestLog();
                jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_PAGE, str);
                jSONObject2.put(MonitorConstants.EXTRA_APP_ID, str4);
                jSONObject2.put(MonitorConstants.EXTRA_DEVICE_ID, str2);
                jSONObject2.put(MonitorConstants.EXTRA_DEVICE_ID_POSTFIX, str3);
                jSONObject2.put(MonitorConstants.EXTRA_UPDATE_VERSION, i2);
                jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_STATUS, i);
                if (downloadInfo != null) {
                    jSONObject2.put(DownloadSettingKeys.SETTING_TAG, DownloadSetting.obtain(downloadInfo.getId()).optString(DownloadSettingKeys.SETTING_TAG));
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_ID, downloadInfo.getId());
                    jSONObject2.put("name", downloadInfo.getName());
                    jSONObject2.put("url", downloadInfo.getUrl());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_SAVE_PATH, downloadInfo.getSavePath());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_TIME, downloadInfo.getDownloadTime());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_CUR_BYTES, downloadInfo.getCurBytes());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_TOTAL_BYTES, downloadInfo.getTotalBytes());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_NETWORK_QUALITY, downloadInfo.getNetworkQuality());
                    int i3 = 1;
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_ONLY_WIFI, downloadInfo.isOnlyWifi() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_NEED_HTTPS_DEGRADE, downloadInfo.isNeedHttpsToHttpRetry() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_HTTPS_DEGRADE_RETRY_USED, downloadInfo.isHttpsToHttpRetryUsed() ? 1 : 0);
                    jSONObject2.put("md5", downloadInfo.getMd5() == null ? "" : downloadInfo.getMd5());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_CHUNK_COUNT, downloadInfo.getChunkCount());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_IS_FORCE, downloadInfo.isForce() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_RETRY_COUNT, downloadInfo.getRetryCount());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_NEED_RETRY_DELAY, downloadInfo.isNeedRetryDelay() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_NEED_REUSE_FIRST_CONNECTION, downloadInfo.isNeedReuseFirstConnection() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_DEFAULT_HTTP_SERVICE_BACKUP, downloadInfo.isNeedDefaultHttpServiceBackUp() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_RETRY_DELAY_STATUS, downloadInfo.getRetryDelayStatus().ordinal());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_BYTE_ERROR_RETRY_STATUS, downloadInfo.getByteInvalidRetryStatus().ordinal());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_FORBIDDEN_HANDLER_STATUS, downloadInfo.getAsyncHandleStatus().ordinal());
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_NEED_INDEPENDENT_PROCESS, downloadInfo.isNeedIndependentProcess() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_HEAD_CONNECTION_ERROR_MSG, downloadInfo.getHeadConnectionException() != null ? downloadInfo.getHeadConnectionException() : "");
                    jSONObject2.put("extra", downloadInfo.getExtra() != null ? downloadInfo.getExtra() : "");
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_ADD_LISTENER_TO_SAME_TASK, downloadInfo.isAddListenerToSameTask() ? 1 : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_BACKUP_URL_COUNT, downloadInfo.getBackUpUrls() != null ? downloadInfo.getBackUpUrls().size() : 0);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_CUR_BACKUP_URL_INDEX, downloadInfo.getBackUpUrls() != null ? downloadInfo.getCurBackUpUrlIndex() : -1);
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_FORBIDDEN_URLS, downloadInfo.getForbiddenBackupUrls() != null ? downloadInfo.getForbiddenBackupUrls().toString() : "");
                    jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_TASK_ID, TextUtils.isEmpty(downloadInfo.getTaskId()) ? "" : downloadInfo.getTaskId());
                    if (i == -3 || i == -1 || i == -2) {
                        jSONObject2.put(MonitorConstants.ALL_CONNECT_TIME, downloadInfo.getAllConnectTime());
                        jSONObject2.put(MonitorConstants.FIRST_SPEED_TIME, downloadInfo.getFirstSpeedTime());
                        jSONObject2.put("real_download_time", downloadInfo.getRealDownloadTime());
                        jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_TIME, downloadInfo.getDownloadTime());
                        jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_HTTPS_DEGRADE_RETRY_USED, downloadInfo.isHttpsToHttpRetryUsed() ? 1 : 0);
                        if (!downloadInfo.isBackUpUrlUsed()) {
                            i3 = 0;
                        }
                        jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_BACKUP_URL_USED, i3);
                        jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_CUR_RETRY_TIME, downloadInfo.getCurRetryTime());
                        jSONObject2.put(MonitorConstants.EXTRA_CUR_RETRY_TIME_IN_TOTAL, downloadInfo.getCurRetryTimeInTotal());
                    }
                    try {
                        String url = downloadInfo.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            str5 = "";
                            str6 = str5;
                            str7 = str6;
                        } else {
                            Uri parse = Uri.parse(url);
                            str6 = parse.getHost();
                            str7 = parse.getPath();
                            str5 = parse.getLastPathSegment();
                            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str5)) {
                                try {
                                    str7 = str7.substring(0, str7.length() - str5.length());
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                }
                            }
                        }
                        jSONObject2.put(MonitorConstants.URL_HOST, str6);
                        jSONObject2.put(MonitorConstants.URL_PATH, str7);
                        jSONObject2.put(MonitorConstants.URL_LAST_PATH_SEGMENT, str5);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, baseException != null ? baseException.getErrorCode() : 0);
                jSONObject2.put("error_msg", baseException != null ? baseException.getErrorMessage() : "");
                jSONObject2.put(MonitorConstants.REQUEST_LOG, requestLog);
                return jSONObject2;
            } catch (JSONException e2) {
                e = e2;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:12|(4:68|69|70|(16:72|73|15|(2:49|(1:(2:57|(1:59)(2:60|61)))(1:54))|18|19|(2:23|24)|27|28|29|(1:31)|32|33|(1:45)|36|(2:40|42)(1:39)))|14|15|(0)|49|(1:51)|(0)|18|19|(3:21|23|24)|27|28|29|(0)|32|33|(0)|43|45|36|(0)|40|42) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x013e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013f, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0113 A[Catch: JSONException -> 0x013e, all -> 0x0164, TryCatch #4 {JSONException -> 0x013e, blocks: (B:29:0x00d7, B:31:0x0113, B:32:0x0124), top: B:28:0x00d7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006c A[Catch: all -> 0x0164, TRY_LEAVE, TryCatch #1 {all -> 0x0164, blocks: (B:70:0x003a, B:72:0x0042, B:19:0x00a9, B:21:0x00bf, B:27:0x00d2, B:29:0x00d7, B:31:0x0113, B:32:0x0124, B:40:0x0158, B:43:0x014a, B:45:0x0150, B:48:0x013f, B:49:0x005b, B:51:0x0061, B:57:0x006c, B:61:0x0085, B:65:0x008b, B:67:0x009b, B:77:0x0037, B:69:0x0030), top: B:12:0x002e, inners: #2, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void monitorDownloadConnect(com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection r14, java.lang.String r15, java.lang.String r16, long r17, java.lang.String r19, int r20, java.io.IOException r21, com.ss.android.socialbase.downloader.model.DownloadInfo r22) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection, java.lang.String, java.lang.String, long, java.lang.String, int, java.io.IOException, com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    public static void monitorDownloadIO(DownloadSetting downloadSetting, DownloadInfo downloadInfo, String str, IDownloadHttpConnection iDownloadHttpConnection, boolean z, boolean z2, BaseException baseException, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        monitorIO(MonitorConstants.DOWNLOAD_IO, downloadSetting.optInt(DownloadSettingKeys.MONITOR_DOWNLOAD_IO), downloadSetting, downloadInfo, str, null, null, (IDownloadHttpConnection) ZeusTransformUtils.wrapperContextForParams(iDownloadHttpConnection, IDownloadHttpConnection.class, "com.byted.broadcast.lite"), z, z2, baseException, j, j2, z3, j3, j4, j5, null);
    }

    public static void monitorSegmentIO(DownloadSetting downloadSetting, DownloadInfo downloadInfo, String str, String str2, String str3, boolean z, IDownloadHttpConnection iDownloadHttpConnection, BaseException baseException, long j, long j2) {
        monitorIO(MonitorConstants.SEGMENT_IO, downloadSetting.optInt(DownloadSettingKeys.MONITOR_SEGMENT_IO), downloadSetting, downloadInfo, str, str2, str3, (IDownloadHttpConnection) ZeusTransformUtils.wrapperContextForParams(iDownloadHttpConnection, IDownloadHttpConnection.class, "com.byted.broadcast.lite"), z, false, baseException, j, j2, false, -1L, -1L, -1L, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0086 A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:6:0x0020, B:8:0x0037, B:17:0x007b, B:19:0x0086, B:22:0x0091, B:24:0x009d, B:25:0x00ae, B:29:0x00bb, B:31:0x00c3, B:32:0x00cf, B:34:0x00d7, B:36:0x00f2, B:38:0x013f, B:39:0x0150, B:41:0x0162, B:43:0x016b, B:44:0x0186, B:53:0x01b9, B:56:0x01a5, B:58:0x01ab, B:67:0x0057, B:70:0x0074, B:71:0x0070), top: B:5:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013f A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:6:0x0020, B:8:0x0037, B:17:0x007b, B:19:0x0086, B:22:0x0091, B:24:0x009d, B:25:0x00ae, B:29:0x00bb, B:31:0x00c3, B:32:0x00cf, B:34:0x00d7, B:36:0x00f2, B:38:0x013f, B:39:0x0150, B:41:0x0162, B:43:0x016b, B:44:0x0186, B:53:0x01b9, B:56:0x01a5, B:58:0x01ab, B:67:0x0057, B:70:0x0074, B:71:0x0070), top: B:5:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0162 A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:6:0x0020, B:8:0x0037, B:17:0x007b, B:19:0x0086, B:22:0x0091, B:24:0x009d, B:25:0x00ae, B:29:0x00bb, B:31:0x00c3, B:32:0x00cf, B:34:0x00d7, B:36:0x00f2, B:38:0x013f, B:39:0x0150, B:41:0x0162, B:43:0x016b, B:44:0x0186, B:53:0x01b9, B:56:0x01a5, B:58:0x01ab, B:67:0x0057, B:70:0x0074, B:71:0x0070), top: B:5:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016b A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:6:0x0020, B:8:0x0037, B:17:0x007b, B:19:0x0086, B:22:0x0091, B:24:0x009d, B:25:0x00ae, B:29:0x00bb, B:31:0x00c3, B:32:0x00cf, B:34:0x00d7, B:36:0x00f2, B:38:0x013f, B:39:0x0150, B:41:0x0162, B:43:0x016b, B:44:0x0186, B:53:0x01b9, B:56:0x01a5, B:58:0x01ab, B:67:0x0057, B:70:0x0074, B:71:0x0070), top: B:5:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ab A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:6:0x0020, B:8:0x0037, B:17:0x007b, B:19:0x0086, B:22:0x0091, B:24:0x009d, B:25:0x00ae, B:29:0x00bb, B:31:0x00c3, B:32:0x00cf, B:34:0x00d7, B:36:0x00f2, B:38:0x013f, B:39:0x0150, B:41:0x0162, B:43:0x016b, B:44:0x0186, B:53:0x01b9, B:56:0x01a5, B:58:0x01ab, B:67:0x0057, B:70:0x0074, B:71:0x0070), top: B:5:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void monitorIO(java.lang.String r19, int r20, com.ss.android.socialbase.downloader.setting.DownloadSetting r21, com.ss.android.socialbase.downloader.model.DownloadInfo r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, com.ss.android.socialbase.downloader.network.IDownloadHttpConnection r26, boolean r27, boolean r28, com.ss.android.socialbase.downloader.exception.BaseException r29, long r30, long r32, boolean r34, long r35, long r37, long r39, org.json.JSONObject r41) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorIO(java.lang.String, int, com.ss.android.socialbase.downloader.setting.DownloadSetting, com.ss.android.socialbase.downloader.model.DownloadInfo, java.lang.String, java.lang.String, java.lang.String, com.ss.android.socialbase.downloader.network.IDownloadHttpConnection, boolean, boolean, com.ss.android.socialbase.downloader.exception.BaseException, long, long, boolean, long, long, long, org.json.JSONObject):void");
    }

    public static void monitorSegmentsError(DownloadInfo downloadInfo, List<Segment> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(DBDefinition.SEGMENT_TABLE_NAME, Segment.toString(list2));
            jSONObject.put(MonitorConstants.EXTRA_DOWNLOAD_CUR_BYTES, downloadInfo.getCurBytes());
            jSONObject.put(MonitorConstants.EXTRA_DOWNLOAD_TOTAL_BYTES, downloadInfo.getTotalBytes());
            InnerEventListener eventListener = DownloadComponentManager.getEventListener();
            if (eventListener != null) {
                eventListener.onEvent(downloadInfo.getId(), "segments_error", jSONObject);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
