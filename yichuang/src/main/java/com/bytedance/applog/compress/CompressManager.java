package com.bytedance.applog.compress;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.compression.zstd.ZstdCompress;
import com.bytedance.compression.zstd.ZstdDictCompress;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CompressManager implements Handler.Callback {
    public static final String DEFAULT_SP_NAME = "sp_tea_log_compress";
    private static final int DICTIONARY_SIZE = 49152;
    private static final int MAX_DATA_LEVEL = 12;
    private static final int MAX_ENCODE_TYPE = 3;
    private static final int MAX_WAIT_INIT_COUNT = 10;
    private static final int MSG_INIT = 3;
    private static final int MSG_RECORD = 0;
    private static final int MSG_REPORT = 2;
    private static final int MSG_SAVE = 1;
    private static final long REPORT_INTERVAL = 86400000;
    private static final long SAVE_INTERVAL = 60000;
    private static final String SP_EVENT_RECORD_KEY = "sp_tea_log_compress_record";
    private static final String SP_REPORT_TIME_KEY = "sp_tea_log_compress_report";
    private static final String TAG = "CompressManager";
    public static final int TYPE_EMPTY = -1;
    public static final int TYPE_GZIP = 0;
    public static final int TYPE_ZSTD = 1;
    public static final int TYPE_ZSTD_DICT = 2;
    private static final int WAIT_INIT_INTERVAL = 500;
    private static volatile boolean reportStatsEnabled = true;
    private volatile boolean dictionaryInitialized;
    private final Context mContext;
    private byte[] mDictionary;
    private CompressRecord[][] mEventRecord;
    private Handler mHandler;
    private final IAppLogLogger mLogger;
    private final ICompressReporter mReporter;
    private final SharedPreferences mSp;

    public CompressManager(Context context, String str, ICompressReporter iCompressReporter, IAppLogLogger iAppLogLogger) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ICompressReporter iCompressReporter2 = (ICompressReporter) ZeusTransformUtils.wrapperContextForParams(iCompressReporter, ICompressReporter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IAppLogLogger iAppLogLogger2 = (IAppLogLogger) ZeusTransformUtils.wrapperContextForParams(iAppLogLogger, IAppLogLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.dictionaryInitialized = false;
        this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mSp = context2.getSharedPreferences(TextUtils.isEmpty(str) ? DEFAULT_SP_NAME : str, 0);
        this.mReporter = iCompressReporter2;
        iAppLogLogger2 = iAppLogLogger2 == null ? LoggerImpl.global() : iAppLogLogger2;
        this.mLogger = iAppLogLogger2;
        iAppLogLogger2.debug(14, "Init compress manager...", new Object[0]);
        try {
            resetEventRecord();
            HandlerThread handlerThread = new HandlerThread("tea_log_compress");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper(), this);
            this.mHandler = handler;
            handler.sendEmptyMessage(3);
            this.mHandler.sendEmptyMessageDelayed(1, 60000L);
            this.mHandler.sendEmptyMessageDelayed(2, 86400000L);
            iAppLogLogger2.debug(14, "Compress manager init end.", new Object[0]);
        } catch (Throwable th) {
            this.mLogger.error(14, "Init compress manager failed", th, new Object[0]);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            record((CompressRecord) ZeusTransformUtils.preCheckCast(message.obj, CompressRecord.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (i == 1) {
            doSave();
        } else if (i == 2) {
            report();
            this.mHandler.sendEmptyMessageDelayed(2, 86400000L);
        } else if (i == 3) {
            initDictionary(this.mContext);
            initEventRecord();
        }
        return true;
    }

    private void initEventRecord() {
        if (reportStatsEnabled) {
            String string = this.mSp.getString(SP_EVENT_RECORD_KEY, "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            readDataFromJson(string);
            if (System.currentTimeMillis() - this.mSp.getLong(SP_REPORT_TIME_KEY, 0L) > 86400000) {
                report();
            }
        }
    }

    private void readDataFromJson(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < 3; i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                for (int i2 = 0; i2 < 12; i2++) {
                    JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                    CompressRecord compressRecord = this.mEventRecord[i][i2];
                    compressRecord.compressSize = jSONObject.optInt("compressSize", 0);
                    compressRecord.dataSize = jSONObject.optInt("dataSize", 0);
                    compressRecord.encodeType = jSONObject.optInt("encodeType", 0);
                    compressRecord.result = jSONObject.optInt("result", 0);
                    compressRecord.token = jSONObject.optInt("token", 0);
                    compressRecord.compressTime = jSONObject.optLong("compressTime", 0L);
                }
            }
        } catch (Throwable th) {
            this.mLogger.error(14, "Read data from json failed", th, new Object[0]);
        }
    }

    private void resetEventRecord() {
        this.mEventRecord = (CompressRecord[][]) Array.newInstance((Class<?>) CompressRecord.class, 3, 12);
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 12; i2++) {
                this.mEventRecord[i][i2] = new CompressRecord();
            }
        }
    }

    private void initDictionary(Context context) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.dictionaryInitialized) {
            return;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                inputStream = context2.getAssets().open("log_tea_dict.txt");
                try {
                    byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                    String[] keyIv = getKeyIv(context2);
                    if (keyIv != null && keyIv.length == 2) {
                        this.mDictionary = gzipUncompress(decryptAesCbc(byteArrayOutputStream.toByteArray(), keyIv[0], keyIv[1]));
                    }
                    byte[] bArr2 = this.mDictionary;
                    if (bArr2 != null && bArr2.length != DICTIONARY_SIZE) {
                        this.mDictionary = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        this.mDictionary = null;
                        this.mLogger.error(14, "load zstd dict failed", th, new Object[0]);
                    } finally {
                        this.dictionaryInitialized = true;
                        safeClose(byteArrayOutputStream);
                        safeClose(inputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            inputStream = null;
        }
    }

    public byte[] gzipUncompress(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        GZIPInputStream gZIPInputStream;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[BytePatchException.ErrorCode.modifySameFile];
                    while (true) {
                        int read = gZIPInputStream.read(bArr2);
                        if (read < 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        this.mLogger.error(14, "uncompress gzip failed", th, new Object[0]);
                        safeClose(gZIPInputStream);
                        safeClose(byteArrayInputStream);
                        return byteArrayOutputStream.toByteArray();
                    } catch (Throwable th3) {
                        safeClose(gZIPInputStream);
                        safeClose(byteArrayInputStream);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream = null;
            }
        } catch (Throwable th5) {
            byteArrayInputStream = null;
            th = th5;
            gZIPInputStream = null;
        }
        safeClose(gZIPInputStream);
        safeClose(byteArrayInputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] decryptAesCbc(byte[] bArr, String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            cipher.init(2, new SecretKeySpec(transStrCharToByte(str), "AES"), new IvParameterSpec(transStrCharToByte(str2)));
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            this.mLogger.error(14, "decryptAesCbc failed", th, new Object[0]);
            return null;
        }
    }

    private String[] getKeyIv(Context context) {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                inputStream = context2.getAssets().open("log_tea_dict.kv");
                try {
                    byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            return byteArrayOutputStream.toString("UTF-8").split("\\|");
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        this.mLogger.error(14, "get key iv failed", th, new Object[0]);
                        return null;
                    } finally {
                        safeClose(byteArrayOutputStream);
                        safeClose(inputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            byteArrayOutputStream = null;
        }
    }

    private static byte[] transStrCharToByte(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) str.charAt(i);
        }
        return bArr;
    }

    private static void safeClose(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Throwable unused) {
            }
        }
    }

    private int getEncodeType(int i) {
        if (i == 2 && this.mDictionary == null) {
            return 1;
        }
        return i;
    }

    private void recordEvent(CompressRecord compressRecord) {
        Handler handler;
        if (!reportStatsEnabled || (handler = this.mHandler) == null || compressRecord == null) {
            return;
        }
        handler.obtainMessage(0, compressRecord).sendToTarget();
    }

    private void doSave() {
        CompressRecord[][] compressRecordArr;
        if (!reportStatsEnabled || (compressRecordArr = this.mEventRecord) == null || compressRecordArr.length == 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < 3; i++) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < 12; i2++) {
                    JSONObject jSONObject = new JSONObject();
                    CompressRecord compressRecord = this.mEventRecord[i][i2];
                    jSONObject.put("compressSize", compressRecord.compressSize);
                    jSONObject.put("dataSize", compressRecord.dataSize);
                    jSONObject.put("encodeType", compressRecord.encodeType);
                    jSONObject.put("result", compressRecord.result);
                    jSONObject.put("token", compressRecord.token);
                    jSONObject.put("compressTime", compressRecord.compressTime);
                    jSONArray2.put(jSONObject);
                }
                jSONArray.put(jSONArray2);
            }
            String jSONArray3 = jSONArray.toString();
            this.mSp.edit().putString(SP_EVENT_RECORD_KEY, jSONArray3).apply();
            this.mLogger.debug(14, "compress monitor data saved: {}", jSONArray3);
        } finally {
            try {
            } finally {
            }
        }
    }

    private void record(CompressRecord compressRecord) {
        try {
            int i = compressRecord.dataSize / BytePatchException.ErrorCode.modifySameFile;
            if (i > 0) {
                i = ((int) Math.floor(Math.log(i) / Math.log(2.0d))) + 1;
            }
            if (i >= 12) {
                i = 11;
            }
            CompressRecord compressRecord2 = this.mEventRecord[compressRecord.encodeType][i];
            if (compressRecord.result == 0) {
                compressRecord2.dataSize += compressRecord.dataSize;
                compressRecord2.compressTime += compressRecord.compressTime;
                compressRecord2.compressSize += compressRecord.compressSize;
            }
            compressRecord2.result += compressRecord.result;
            compressRecord2.token++;
            this.mHandler.removeMessages(1);
            this.mHandler.sendEmptyMessageDelayed(1, 1000L);
        } catch (Throwable th) {
            this.mLogger.error(14, "record data failed", th, new Object[0]);
        }
    }

    private void report() {
        if (reportStatsEnabled) {
            for (int i = 0; i < 3; i++) {
                for (int i2 = 0; i2 < 12; i2++) {
                    try {
                        CompressRecord compressRecord = this.mEventRecord[i][i2];
                        if (compressRecord.token > 0) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("encode_type", i);
                            int i3 = compressRecord.token - compressRecord.result;
                            jSONObject.put("compress_time", compressRecord.compressTime);
                            jSONObject.put("compress_ratio", String.format("%.2f", Double.valueOf((compressRecord.dataSize * 1.0d) / compressRecord.compressSize)));
                            jSONObject.put("data_size", compressRecord.dataSize);
                            jSONObject.put("compress_size", compressRecord.compressSize);
                            jSONObject.put("success_count", i3);
                            jSONObject.put("count", compressRecord.token);
                            jSONObject.put("data_level", i2 + 1);
                            this.mReporter.reportEvent("log_encode_result", jSONObject);
                            this.mSp.edit().remove(SP_EVENT_RECORD_KEY).putLong(SP_REPORT_TIME_KEY, System.currentTimeMillis()).apply();
                        }
                    } catch (Throwable th) {
                        this.mLogger.error(14, "report data failed", th, new Object[0]);
                    }
                }
            }
            this.mLogger.debug(14, "report data completed", new Object[0]);
            resetEventRecord();
        }
    }

    public byte[] compress(byte[] bArr, int i, CompressRecord compressRecord) {
        waitDictionaryLoad(i);
        int encodeType = getEncodeType(i);
        if (encodeType == 0) {
            bArr = compressUsingGzip(bArr, compressRecord);
        } else if (encodeType == 1 || encodeType == 2) {
            bArr = compressUsingZstd(bArr, compressRecord, i);
        }
        if (bArr == null || bArr.length == 0) {
            recordEvent(compressRecord);
            bArr = compressUsingGzip(bArr, compressRecord);
        }
        recordEvent(compressRecord);
        return bArr;
    }

    public byte[] compressUsingGzip(byte[] bArr, CompressRecord compressRecord) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        compressRecord.dataSize = bArr == null ? 0 : bArr.length;
        compressRecord.encodeType = 0;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(8192);
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                if (bArr != null) {
                    try {
                        gZIPOutputStream.write(bArr);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            this.mLogger.error(14, "compress with gzip failed", th, new Object[0]);
                            compressRecord.result = 1;
                            return null;
                        } finally {
                            safeClose(gZIPOutputStream);
                            safeClose(byteArrayOutputStream);
                        }
                    }
                }
                safeClose(gZIPOutputStream);
                safeClose(byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                long currentTimeMillis2 = System.currentTimeMillis();
                compressRecord.result = 0;
                compressRecord.compressTime = currentTimeMillis2 - currentTimeMillis;
                compressRecord.compressSize = byteArray.length;
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    public byte[] compressUsingZstd(byte[] bArr, CompressRecord compressRecord, int i) {
        byte[] compress;
        byte[] bArr2;
        compressRecord.dataSize = bArr.length;
        compressRecord.encodeType = i;
        compressRecord.token = 0;
        byte[] bArr3 = null;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 2 && (bArr2 = this.mDictionary) != null) {
                compress = ZstdCompress.compress(bArr, new ZstdDictCompress(bArr2, 15));
            } else {
                compress = ZstdCompress.compress(bArr, 15);
            }
            bArr3 = compress;
            compressRecord.compressTime = System.currentTimeMillis() - currentTimeMillis;
            compressRecord.compressSize = bArr3.length;
            compressRecord.result = 0;
            return bArr3;
        } catch (Throwable th) {
            this.mLogger.error(14, "compress with zstd failed", th, new Object[0]);
            compressRecord.result = 1;
            return bArr3;
        }
    }

    public static void setReportStatsEnabled(boolean z) {
        reportStatsEnabled = z;
    }

    private void waitDictionaryLoad(int i) {
        if (this.dictionaryInitialized) {
            return;
        }
        if (i == 2 || i == 1) {
            int i2 = 0;
            while (!this.dictionaryInitialized) {
                int i3 = i2 + 1;
                if (i2 >= 10) {
                    break;
                }
                this.mLogger.debug(14, "Wait dictionary initializing for 500ms... Try:{}", Integer.valueOf(i3));
                try {
                    Thread.sleep(500L);
                } catch (Throwable unused) {
                }
                i2 = i3;
            }
            if (this.dictionaryInitialized) {
                return;
            }
            this.mLogger.error(14, "Zstd dictionary init timeout.", new Object[0]);
        }
    }
}
