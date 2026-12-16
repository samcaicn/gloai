package com.motion.core.utils;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FileUtils {
    private static final int BUFFER_SIZE = 4096;
    private static final String TAG = "FileUtils";

    public static byte[] sliceInputStream(InputStream inputStream, long start, int count) {
        long skipped = 0;
        while (skipped < start) {
            try {
                try {
                    skipped += inputStream.skip(start - skipped);
                } catch (IOException e) {
                    Log.e(TAG, "[sliceInputStream] fail: " + e.getMessage());
                    try {
                        inputStream.close();
                        return null;
                    } catch (IOException e2) {
                        Log.e(TAG, "[sliceInputStream] fail: " + e2.getMessage());
                        return null;
                    }
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    Log.e(TAG, "[sliceInputStream] fail: " + e3.getMessage());
                }
                throw th;
            }
        }
        byte[] buffer = new byte[count];
        int bytesRead = 0;
        int bytesLeftToRead = count;
        while (bytesRead < count) {
            int result = inputStream.read(buffer, bytesRead, bytesLeftToRead);
            if (result == -1) {
                break;
            }
            bytesRead += result;
            bytesLeftToRead -= result;
        }
        byte[] copyOfRange = Arrays.copyOfRange(buffer, 0, bytesRead);
        try {
            inputStream.close();
        } catch (IOException e4) {
            Log.e(TAG, "[sliceInputStream] fail: " + e4.getMessage());
        }
        return copyOfRange;
    }

    public static void writePartToFile(InputStream inputStream, long start, long length, OutputStream outputStream) {
        StringBuilder sb;
        long skipped = 0;
        while (skipped < start) {
            try {
                try {
                    skipped += inputStream.skip(start - skipped);
                } catch (IOException e) {
                    Log.e(TAG, "[writePartToFile] fail: " + e.getMessage());
                    try {
                        inputStream.close();
                        outputStream.close();
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        sb = new StringBuilder();
                        Log.e(TAG, sb.append("[writePartToFile] fail: ").append(e.getMessage()).toString());
                    }
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    outputStream.close();
                } catch (IOException e3) {
                    Log.e(TAG, "[writePartToFile] fail: " + e3.getMessage());
                }
                throw th;
            }
        }
        byte[] buffer = new byte[4096];
        long bytesRemaining = length;
        while (bytesRemaining > 0) {
            int bytesRead = inputStream.read(buffer, 0, Math.min(buffer.length, (int) bytesRemaining));
            if (bytesRead == -1) {
                break;
            }
            outputStream.write(buffer, 0, bytesRead);
            bytesRemaining -= bytesRead;
        }
        try {
            inputStream.close();
            outputStream.close();
        } catch (IOException e4) {
            e = e4;
            sb = new StringBuilder();
            Log.e(TAG, sb.append("[writePartToFile] fail: ").append(e.getMessage()).toString());
        }
    }

    public static void copyFile(File srcFile, File dstFile) {
        OutputStream out;
        try {
            InputStream in = Files.newInputStream(srcFile.toPath(), new OpenOption[0]);
            try {
                try {
                    out = Files.newOutputStream(dstFile.toPath(), new OpenOption[0]);
                } catch (IOException e) {
                    Log.e(TAG, "[copyFile] exception: " + e.getMessage());
                }
                try {
                    byte[] buf = new byte[4096];
                    while (true) {
                        int len = in.read(buf);
                        if (len <= 0) {
                            break;
                        } else {
                            out.write(buf, 0, len);
                        }
                    }
                    if (out != null) {
                        out.close();
                    }
                    if (in != null) {
                        in.close();
                    }
                } catch (Throwable th) {
                    if (out != null) {
                        try {
                            out.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } finally {
            }
        } catch (IOException e2) {
            Log.e(TAG, "[copyFile] exception: " + e2.getMessage());
        }
    }

    public static void deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }
}
