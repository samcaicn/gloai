package com.bytedance.applog.monitor;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.IAppLogLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Store {
    private static final String CHARSET = "UTF-8";
    private static final String FILE_NAME = "monitor_file";
    private final String FILE_PATH;
    private final IAppLogLogger mLogger;
    private static final String TAG = "Store";
    private static final List<String> logTags = Collections.singletonList(TAG);
    private static final String LINE_SEPARATOR = System.getProperty("line.separator", "\n");

    public Store(Context context, String str, IAppLogLogger iAppLogLogger) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mLogger = (IAppLogLogger) ZeusTransformUtils.wrapperContextForParams(iAppLogLogger, IAppLogLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.FILE_PATH = context2.getFilesDir() + "/" + str + FILE_NAME;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void delete() {
        File file = new File(this.FILE_PATH);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StoreDataWrapper load() {
        StoreDataWrapper loadByLine = loadByLine(this.FILE_PATH);
        this.mLogger.info(8, logTags, "[loadRecords]: ts:" + loadByLine.lastReportTS + ",jsonObjects:" + loadByLine.jsonObjects.size(), new Object[0]);
        return loadByLine;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void save(long j, List<JSONObject> list) {
        List<JSONObject> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mLogger.info(8, logTags, "[saveRecords]: lastReportTS:" + j + ",jsonObjects:" + list2.size(), new Object[0]);
        saveByLine(this.FILE_PATH, j, list2);
    }

    private void saveByLine(String str, long j, List<JSONObject> list) {
        Throwable th;
        OutputStreamWriter outputStreamWriter;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        BufferedWriter bufferedWriter;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Closeable closeable2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                outputStreamWriter = new OutputStreamWriter(fileOutputStream, "UTF-8");
                try {
                    bufferedWriter = new BufferedWriter(outputStreamWriter);
                } catch (Throwable th2) {
                    th = th2;
                    closeable = null;
                    closeable2 = fileOutputStream;
                    try {
                        this.mLogger.error(8, logTags, "saveByLine error ", th, new Object[0]);
                    } finally {
                        close(closeable);
                        close(outputStreamWriter);
                        close(closeable2);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter = null;
                closeable = null;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = null;
            closeable = null;
        }
        try {
            bufferedWriter.write(j + LINE_SEPARATOR);
            if (list2 != null && list2.size() != 0) {
                for (int i = 0; i < list2.size(); i++) {
                    bufferedWriter.write(((JSONObject) ZeusTransformUtils.preCheckCast(list2.get(i), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString() + LINE_SEPARATOR);
                }
                close(bufferedWriter);
                close(outputStreamWriter);
                close(fileOutputStream);
                return;
            }
            close(bufferedWriter);
            close(outputStreamWriter);
            close(fileOutputStream);
        } catch (Throwable th5) {
            th = th5;
            closeable2 = fileOutputStream;
            closeable = bufferedWriter;
            this.mLogger.error(8, logTags, "saveByLine error ", th, new Object[0]);
        }
    }

    private StoreDataWrapper loadByLine(String str) {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        Exception exc;
        FileInputStream fileInputStream2;
        StoreDataWrapper storeDataWrapper = new StoreDataWrapper();
        if (!new File(str).exists()) {
            this.mLogger.error(8, logTags, "[loadByLine] not exists file: {}", str);
            return storeDataWrapper;
        }
        Closeable closeable = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream, "UTF-8");
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    int i = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                Log.d(TAG, "[loadByLine]:lineIndex:" + i + ",line:" + readLine);
                                if (i == 0) {
                                    storeDataWrapper.lastReportTS = Long.parseLong(readLine);
                                } else {
                                    storeDataWrapper.jsonObjects.add(new JSONObject(readLine));
                                }
                                i++;
                            } else {
                                close(bufferedReader);
                                close(inputStreamReader);
                                close(fileInputStream);
                                return storeDataWrapper;
                            }
                        } catch (Exception e) {
                            exc = e;
                            fileInputStream2 = fileInputStream;
                            closeable = bufferedReader;
                            try {
                                this.mLogger.error(8, logTags, "load lines error ", exc, new Object[0]);
                                close(closeable);
                                close(inputStreamReader);
                                close(fileInputStream2);
                                return storeDataWrapper;
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                close(closeable);
                                close(inputStreamReader);
                                close(fileInputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = bufferedReader;
                            close(closeable);
                            close(inputStreamReader);
                            close(fileInputStream);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    fileInputStream2 = fileInputStream;
                    exc = e2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e3) {
                exc = e3;
                inputStreamReader = null;
                fileInputStream2 = fileInputStream;
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader = null;
            }
        } catch (Exception e4) {
            exc = e4;
            inputStreamReader = null;
            fileInputStream2 = null;
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
            fileInputStream = null;
        }
    }

    private void close(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Throwable th) {
                this.mLogger.error(8, logTags, "[close] error ", th, new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class StoreDataWrapper {
        long lastReportTS = 0;
        ArrayList<JSONObject> jsonObjects = new ArrayList<>();

        StoreDataWrapper() {
        }
    }
}
