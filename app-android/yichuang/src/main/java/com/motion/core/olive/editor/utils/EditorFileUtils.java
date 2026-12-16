package com.motion.core.olive.editor.utils;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class EditorFileUtils {
    public static final int BYTE_BUFFER_SIZE = 2048;
    public static final String TAG = "EditorFileUtils";

    public static long getFileSize(String path) {
        File file = new File(path);
        if (file.exists() && file.isFile()) {
            return file.length();
        }
        return 0L;
    }

    public static boolean writeDataToFile(OutputStream outputStream, InputStream inputStream) {
        byte[] buffer = new byte[8192];
        int bytesCopied = 0;
        try {
            try {
                int bytes = inputStream.read(buffer);
                while (bytes >= 0) {
                    outputStream.write(buffer, 0, bytes);
                    bytesCopied += bytes;
                    bytes = inputStream.read(buffer);
                }
                try {
                    inputStream.close();
                    outputStream.close();
                    return true;
                } catch (IOException e) {
                    Log.e(TAG, "[writeDataToFile] fail: " + e.getMessage());
                    return true;
                }
            } catch (IOException e2) {
                Log.e(TAG, "[writeDataToFile] fail: " + e2.getMessage());
                try {
                    inputStream.close();
                    outputStream.close();
                } catch (IOException e3) {
                    Log.e(TAG, "[writeDataToFile] fail: " + e3.getMessage());
                }
                return false;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                outputStream.close();
            } catch (IOException e4) {
                Log.e(TAG, "[writeDataToFile] fail: " + e4.getMessage());
            }
            throw th;
        }
    }
}
