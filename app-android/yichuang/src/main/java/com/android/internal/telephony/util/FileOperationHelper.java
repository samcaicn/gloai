package com.android.internal.telephony.util;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FileOperationHelper {
    private static final String TAG = "FileOperationHelper";

    private static boolean writeStringToFileImpl(String logTag, String path, String value, boolean debug) {
        boolean result = false;
        FileWriter writer = null;
        try {
            try {
                try {
                    File file = new File(path);
                    writer = new FileWriter(file);
                    writer.write(String.valueOf(value));
                    result = true;
                    if (debug) {
                        Log.d(logTag, "writeStringToFile write " + value + " to " + path);
                    }
                    writer.close();
                } catch (Throwable th) {
                    if (writer != null) {
                        try {
                            writer.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                Log.e(logTag, "writeStringToFile sorry write wrong");
                e2.printStackTrace();
                if (writer != null) {
                    writer.close();
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return result;
    }

    public static boolean writeStringToFile(String logTag, String path, String value) {
        return writeStringToFileImpl(logTag, path, value, true);
    }

    public static boolean writeStringToFileSilent(String logTag, String path, String value) {
        return writeStringToFileImpl(logTag, path, value, false);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0038 -> B:6:0x004e). Please report as a decompilation issue!!! */
    public static boolean writeintToFile(String logTag, String nodePath, int value) {
        boolean result = false;
        FileWriter writer = null;
        try {
            try {
                try {
                    File file = new File(nodePath);
                    writer = new FileWriter(file);
                    writer.write(value);
                    result = true;
                    Log.d(logTag, "writeintToFile write " + value + " to " + nodePath);
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                Log.e(logTag, "writeintToFile sorry write wrong");
                e2.printStackTrace();
                if (writer != null) {
                    writer.close();
                }
            }
            return result;
        } catch (Throwable th) {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int readIntFromFile(java.lang.String r8, java.lang.String r9, int r10) {
        /*
            java.lang.String r0 = "readIntFromFile io close exception :"
            java.io.File r1 = new java.io.File
            r1.<init>(r9)
            r2 = 0
            r3 = r10
            r4 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.io.FileReader r6 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r2 = r5
            java.lang.String r5 = r2.readLine()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r4 = r5
            r2.close()     // Catch: java.io.IOException -> L20
        L1f:
            goto L67
        L20:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
        L26:
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.String r6 = r5.getMessage()
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r8, r0)
            goto L1f
        L3a:
            r5 = move-exception
            goto Lbf
        L3d:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3a
            r6.<init>()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r7 = "readIntFromFile io exception:"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r7 = r5.getMessage()     // Catch: java.lang.Throwable -> L3a
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L3a
            android.util.Log.e(r8, r6)     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L67
            r2.close()     // Catch: java.io.IOException -> L60
            goto L1f
        L60:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            goto L26
        L67:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L93
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L77
            int r0 = r0.intValue()     // Catch: java.lang.NumberFormatException -> L77
            r3 = r0
            goto L93
        L77:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "readIntFromFile NumberFormatException:"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = r0.getMessage()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r8, r5)
        L93:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "readIntFromFile path:"
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r5 = ", result:"
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r5 = ", defaultValue:"
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r8, r0)
            return r3
        Lbf:
            if (r2 == 0) goto Lde
            r2.close()     // Catch: java.io.IOException -> Lc5
            goto Lde
        Lc5:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r0 = r7.append(r0)
            java.lang.String r7 = r6.getMessage()
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r8, r0)
        Lde:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.util.FileOperationHelper.readIntFromFile(java.lang.String, java.lang.String, int):int");
    }

    public static int readIntFromFileSilent(String path, int defaultValue) {
        File file = new File(path);
        String tempString = null;
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            try {
                tempString = reader.readLine();
                reader.close();
            } finally {
            }
        } catch (Exception e) {
        }
        if (TextUtils.isEmpty(tempString)) {
            return defaultValue;
        }
        try {
            int result = Integer.valueOf(tempString).intValue();
            return result;
        } catch (NumberFormatException e2) {
            return defaultValue;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String readStringFromFileImpl(java.lang.String r7, java.lang.String r8, boolean r9) {
        /*
            java.lang.String r0 = "readStringFromFile io close exception :"
            r1 = 0
            if (r8 == 0) goto Ldb
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto Le
            goto Ldb
        Le:
            if (r7 != 0) goto L12
            java.lang.String r7 = "FileOperationHelper"
        L12:
            java.io.File r2 = new java.io.File
            r2.<init>(r8)
            r3 = 0
            r4 = 0
            java.io.File r5 = new java.io.File
            r5.<init>(r8)
            boolean r5 = r5.exists()
            if (r5 != 0) goto L3c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "readStringFromFile file not exists : "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r7, r0)
            return r1
        L3c:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            r3 = r1
            java.lang.String r1 = r3.readLine()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            r4 = r1
            r3.close()     // Catch: java.io.IOException -> L51
        L50:
            goto L97
        L51:
            r1 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L57:
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.String r5 = r1.getMessage()
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r7, r0)
            goto L50
        L6b:
            r1 = move-exception
            goto Lbb
        L6d:
            r1 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b
            r5.<init>()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r6 = "readStringFromFile io exception:"
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r6 = r1.getMessage()     // Catch: java.lang.Throwable -> L6b
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L6b
            android.util.Log.e(r7, r5)     // Catch: java.lang.Throwable -> L6b
            if (r3 == 0) goto L97
            r3.close()     // Catch: java.io.IOException -> L90
            goto L50
        L90:
            r1 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L57
        L97:
            if (r9 == 0) goto Lba
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "readStringFromFile path:"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r1 = ", result:"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r7, r0)
        Lba:
            return r4
        Lbb:
            if (r3 == 0) goto Lda
            r3.close()     // Catch: java.io.IOException -> Lc1
            goto Lda
        Lc1:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.String r6 = r5.getMessage()
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r7, r0)
        Lda:
            throw r1
        Ldb:
            java.lang.String r0 = "readStringFromFile invalid file path"
            android.util.Log.i(r7, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.util.FileOperationHelper.readStringFromFileImpl(java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    public static String readStringFromFile(String logTag, String path) {
        return readStringFromFileImpl(logTag, path, true);
    }

    public static String readStringFromFileSilent(String logTag, String path) {
        return readStringFromFileImpl(logTag, path, false);
    }

    private static void copy(InputStream input, OutputStream output, int length) throws IOException {
        byte[] buf = new byte[length];
        while (true) {
            int bytesRead = input.read(buf);
            if (bytesRead != -1) {
                output.write(buf, 0, bytesRead);
            } else {
                return;
            }
        }
    }

    public static byte[] readByteFromFile(String logTag, String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            Log.i(logTag, "readByteFromFile invalid file path");
            return null;
        }
        File sourceFile = new File(fileName);
        InputStream input = null;
        ByteArrayOutputStream output = null;
        if (!sourceFile.isFile() || !sourceFile.exists()) {
            return null;
        }
        long fileLength = sourceFile.length();
        Log.i(logTag, "readByteFromFile file length : " + fileLength);
        try {
            try {
                try {
                    input = new FileInputStream(fileName);
                    output = new ByteArrayOutputStream();
                    copy(input, output, (int) fileLength);
                    input.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    if (input != null) {
                        input.close();
                    }
                }
            } catch (Throwable th) {
                if (input != null) {
                    try {
                        input.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        if (output == null) {
            return null;
        }
        byte[] ret = output.toByteArray();
        try {
            output.close();
        } catch (IOException e4) {
        }
        return ret;
    }
}
