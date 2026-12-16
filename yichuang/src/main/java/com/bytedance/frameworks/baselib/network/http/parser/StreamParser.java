package com.bytedance.frameworks.baselib.network.http.parser;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.RequestHandler;
import com.bytedance.frameworks.baselib.network.http.util.ByteArrayBuffer;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StreamParser {
    private static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_TYPE_OCTET = "application/octet-stream";
    private static final String KEY_READ_RESPONSE_BUFF_INCREASE_SIZE = "read_response_buff_increase_size";
    private static final String KEY_READ_RESPONSE_BUFF_INIT_SIZE = "read_response_buff_init_size";
    private static final int MAX_API_RESPONSE_LENGTH = 5242880;
    private static final int READ_RESPONSE_FIRST_INCREASE_SIZE = 102400;
    private static final int READ_RESPONSE_FREE_MIN_BUFF_SIZE = 4096;
    private static final int READ_RESPONSE_INIT_BUFF_SIZE = 32768;
    private static final String TAG = "StreamParser";
    private static volatile int sReadBodyBuffFirstIncreaseSize;
    private static volatile int sReadBodyBuffInitSize;

    public static String bytesToString(byte[] bArr, String str) throws Exception {
        if (bArr == null) {
            return null;
        }
        String parseCharset = MimeUtil.parseCharset(str, "UTF-8");
        return new String(bArr, parseCharset != null ? parseCharset : "UTF-8");
    }

    public static String bytesToString(byte[] bArr, Map<String, String> map) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bArr == null) {
            return null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(map2.get(UrlUtils.CONTENT_TYPE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            str = (String) ZeusTransformUtils.preCheckCast(map2.get(UrlUtils.CONTENT_TYPE.toLowerCase()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return bytesToString(bArr, str);
    }

    public static void decodeSSBinary(byte[] bArr, int i) throws IOException {
        if (bArr == null || i <= 0) {
            return;
        }
        byte[] bArr2 = {-99, -114, Byte.MAX_VALUE, 90};
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % 4]);
        }
    }

    private static boolean isBuffSizeValid(int i) {
        return i >= READ_RESPONSE_FREE_MIN_BUFF_SIZE && i <= MAX_API_RESPONSE_LENGTH;
    }

    public static void onConfigUpdate(SharedPreferences sharedPreferences) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        sReadBodyBuffInitSize = sharedPreferences2.getInt(KEY_READ_RESPONSE_BUFF_INIT_SIZE, 0);
        sReadBodyBuffFirstIncreaseSize = sharedPreferences2.getInt(KEY_READ_RESPONSE_BUFF_INCREASE_SIZE, 0);
    }

    public static void onSaveConfigToSP(SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        editor2.putInt(KEY_READ_RESPONSE_BUFF_INIT_SIZE, sReadBodyBuffInitSize);
        editor2.putInt(KEY_READ_RESPONSE_BUFF_INCREASE_SIZE, sReadBodyBuffFirstIncreaseSize);
    }

    public static void onServerConfigUpdate(JSONObject jSONObject) {
        sReadBodyBuffInitSize = jSONObject.optInt(KEY_READ_RESPONSE_BUFF_INIT_SIZE, 0);
        sReadBodyBuffFirstIncreaseSize = jSONObject.optInt(KEY_READ_RESPONSE_BUFF_INCREASE_SIZE, 0);
    }

    public static InputStream processInputStream(InputStream inputStream, Map<String, List<String>> map, boolean z, RetrofitMetrics retrofitMetrics) throws IOException {
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z) {
            return new GZIPInputStream(inputStream);
        }
        NetworkParams.StreamProcessor streamProcessor = NetworkParams.getStreamProcessor();
        return streamProcessor == null ? inputStream : streamProcessor.processInputStream(inputStream, map2, retrofitMetrics);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] readResponse(boolean r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, int r11, java.io.InputStream r12, int[] r13, com.bytedance.retrofit2.RetrofitMetrics r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.parser.StreamParser.readResponse(boolean, java.util.Map, int, java.io.InputStream, int[], com.bytedance.retrofit2.RetrofitMetrics):byte[]");
    }

    public static byte[] response2buf(boolean z, Map<String, List<String>> map, int i, InputStream inputStream, int[] iArr, RequestHandler requestHandler) throws IOException {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RequestHandler requestHandler2 = (RequestHandler) ZeusTransformUtils.wrapperContextForParams(requestHandler, RequestHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] readResponse = readResponse(z, map2, i, inputStream, iArr, null);
            if (readResponse == null || iArr[0] <= 0) {
                return null;
            }
            return readResponse;
        } catch (Exception e) {
            if (requestHandler2 != null) {
                try {
                    requestHandler2.abort();
                } catch (Throwable unused) {
                }
            }
            throw e;
        }
    }

    public static void safeClose(Closeable closeable) {
        safeClose((Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    private static void safeClose(Closeable closeable, String str) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Exception e) {
                if (!Logger.debug() || str == null) {
                    return;
                }
                Logger.d(TAG, str + " " + e);
            }
        }
    }

    public static byte[] stream2ByteArray(int i, InputStream inputStream, long j, RequestHandler requestHandler) throws IOException {
        RequestHandler requestHandler2 = (RequestHandler) ZeusTransformUtils.wrapperContextForParams(requestHandler, RequestHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                if (j > 2147483647L) {
                    Logger.w(TAG, "HTTP entity too large to be buffered in memory");
                    return null;
                }
                if (j < 0) {
                    j = 4096;
                } else if (i > 0 && j > i) {
                    Logger.w(TAG, "entity length exceed given maxLength: " + i + " " + j);
                    return null;
                }
                ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer((int) j);
                byte[] bArr = new byte[READ_RESPONSE_FREE_MIN_BUFF_SIZE];
                int i2 = 0;
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        return byteArrayBuffer.toByteArray();
                    }
                    byteArrayBuffer.append(bArr, 0, read);
                    i2 += read;
                    if (i > 0 && i2 > i) {
                        Logger.w(TAG, "entity length did exceed given maxLength");
                        return null;
                    }
                }
            } finally {
                safeClose(inputStream);
            }
        } catch (Exception e) {
            if (requestHandler2 != null) {
                try {
                    requestHandler2.abort();
                } catch (Throwable unused) {
                }
            }
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0103, code lost:
    
        if (r11 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0105, code lost:
    
        r0 = r11.getURI();
        r11.abort();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x010e, code lost:
    
        com.bytedance.common.utility.Logger.v(com.bytedance.frameworks.baselib.network.http.parser.StreamParser.TAG, "download file canceled " + r0);
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0127, code lost:
    
        safeClose(r1, "close instream exception ");
        safeClose(null, "close outstream exception ");
        safeClose(null, "close random file exception ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0131, code lost:
    
        if (r6 == null) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0133, code lost:
    
        r6.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0137, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0138, code lost:
    
        com.bytedance.common.utility.Logger.d(com.bytedance.frameworks.baselib.network.http.parser.StreamParser.TAG, "delete temp file exception " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x014d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x010d, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01d9, code lost:
    
        r31 = r6;
        r21 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01dd, code lost:
    
        r29.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01e4, code lost:
    
        if (r8 <= 0) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01e6, code lost:
    
        r7.seek(0);
        r1 = new java.io.FileOutputStream(new java.io.File(r30, r36));
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01f7, code lost:
    
        r2 = r7.read(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01fb, code lost:
    
        if (r2 == (-1)) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01fd, code lost:
    
        r1.write(r0, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0202, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x020e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x020f, code lost:
    
        r2 = null;
        r7 = r1;
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0247, code lost:
    
        r3 = r1;
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0277, code lost:
    
        r2 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0206, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0207, code lost:
    
        r3 = r7;
        r2 = null;
        r7 = r1;
        r1 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0219, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x021a, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0261, code lost:
    
        r3 = r7;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0216, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0217, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0251, code lost:
    
        r3 = r7;
        r7 = r31;
        r2 = r0;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x021c, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x021f, code lost:
    
        r31.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0222, code lost:
    
        safeClose(null, "close instream exception ");
        safeClose(null, "close outstream exception ");
        safeClose(null, "close random file exception ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x022d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0236, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0237, code lost:
    
        r2 = null;
        r1 = null;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x022e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x022f, code lost:
    
        r2 = null;
        r1 = r31;
        r3 = null;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0243, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0244, code lost:
    
        r2 = null;
        r1 = r7;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x023b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x023c, code lost:
    
        r2 = null;
        r1 = r31;
        r3 = r7;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x024c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x024a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0167, code lost:
    
        com.bytedance.common.utility.Logger.w(com.bytedance.frameworks.baselib.network.http.parser.StreamParser.TAG, "entity length did exceed given maxLength");
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0176, code lost:
    
        throw new com.bytedance.frameworks.baselib.network.http.util.DownloadFileTooLargeException(r33, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017d, code lost:
    
        r31 = r6;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0177, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0178, code lost:
    
        r31 = r6;
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13, types: [long] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean stream2File(java.io.InputStream r29, long r30, com.bytedance.frameworks.baselib.network.http.RequestHandler r32, int r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher<java.lang.String> r37, java.lang.String r38, com.bytedance.frameworks.baselib.network.http.util.TaskInfo r39) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.parser.StreamParser.stream2File(java.io.InputStream, long, com.bytedance.frameworks.baselib.network.http.RequestHandler, int, java.lang.String, java.lang.String, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.TaskInfo):boolean");
    }

    public static boolean testIsSSBinary(String str) {
        if (str == null) {
            return false;
        }
        int indexOf = str.indexOf(CONTENT_TYPE_OCTET);
        if (indexOf >= 0) {
            indexOf = str.indexOf("ssmix=", indexOf + 24);
        }
        return indexOf > 0;
    }
}
