package com.bytedance.geckox;

import android.util.Log;
import com.bytedance.geckox.exception.BytePatchException;
import com.bytedance.geckox.utils.BsPatch;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.MD5Utils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BytePatch {
    private static final int BUFFER_SIZE = 1048576;
    private static final String HEAD = "BYTEDIFF";
    private static final String PATCH_TEMP = "bytepatch_patch_temp_file";
    private static final String TAG = "BytePatch";
    private static final byte TYPE_ADD = 3;
    private static final byte TYPE_DELETE = 2;
    private static final byte TYPE_MODIFY = 1;
    private static final byte TYPE_RENAME = 4;
    private static final byte TYPE_REWRITE = 5;
    private static final byte TYPE_SAME = 6;
    private static final Map<Integer, String> TYPE_STR;
    private File mDest;
    private File mPatch;
    private RandomAccessFile mPatchRAF;
    private File mSrc;
    private int mVersion;
    private Set<String> mPathHandled = new HashSet();
    private String mErrorPrefix = "";

    static {
        HashMap hashMap = new HashMap();
        TYPE_STR = hashMap;
        hashMap.put(1, "modify");
        hashMap.put(2, "delete");
        hashMap.put(3, "add");
        hashMap.put(4, "rename");
        hashMap.put(5, "rewrite");
        hashMap.put(6, "same");
    }

    private static String getRelativePath(File file, File file2) {
        return file.getAbsolutePath().substring(file2.getAbsolutePath().length() + 1);
    }

    public void patch(File file, File file2, File file3) throws Exception {
        if (file == null || !file.exists() || file.isFile()) {
            throw new BytePatchException(1000, "param src error: " + file.getPath());
        }
        if (file3 == null || !file3.exists() || file3.isDirectory()) {
            throw new BytePatchException(1000, "param patch error: " + file3.getPath());
        }
        if (file2.exists() && file2.isFile()) {
            throw new BytePatchException(1000, "param dest error,  is a file: " + file2.getPath());
        }
        if (file2.exists() && file2.isDirectory() && !FileUtils.deleteDir(file2)) {
            throw new BytePatchException(1000, "param dest error, remove failed: " + file2.getPath());
        }
        this.mSrc = file;
        this.mDest = file2;
        this.mPatch = file3;
        doPatch();
    }

    private void doPatch() throws Exception {
        try {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.mPatch, "rw");
                this.mPatchRAF = randomAccessFile;
                byte[] bArr = new byte[8];
                randomAccessFile.readFully(bArr);
                if (!HEAD.equals(new String(bArr))) {
                    throw new BytePatchException(BytePatchException.ErrorCode.formatError, "not bytediff file: " + new String(bArr));
                }
                byte readByte = this.mPatchRAF.readByte();
                if (readByte > 1 || readByte < 0) {
                    throw new BytePatchException(BytePatchException.ErrorCode.formatError, "unsupported version: " + ((int) readByte));
                }
                this.mVersion = readByte;
                handlePatch();
                this.mErrorPrefix = "";
                if (readByte == 0) {
                    traversalSrc(this.mSrc);
                }
                Log.d(TAG, "patch success");
            } catch (BytePatchException e) {
                throw e;
            } catch (Exception e2) {
                throw new BytePatchException(BytePatchException.ErrorCode.unknown, this.mErrorPrefix + e2.getMessage());
            }
        } finally {
            CloseableUtils.close(this.mPatchRAF);
        }
    }

    private void handlePatch() throws Exception {
        while (this.mPatchRAF.getFilePointer() != this.mPatchRAF.length()) {
            String readUTF = this.mPatchRAF.readUTF();
            if (readUTF.isEmpty()) {
                throw new BytePatchException(BytePatchException.ErrorCode.dataError, "read path is empty");
            }
            this.mPathHandled.add(readUTF);
            File file = new File(this.mSrc, readUTF);
            if (!readUTF.startsWith("__MACOSX/") && !readUTF.equals(".DS_Store")) {
                byte readByte = this.mPatchRAF.readByte();
                Map<Integer, String> map = TYPE_STR;
                this.mErrorPrefix = String.format("patch failed, type:%s, path:%s, detail:", map.get(Integer.valueOf(readByte)), readUTF);
                switch (readByte) {
                    case 1:
                        handleTypeModify(readUTF, file);
                        break;
                    case 2:
                        break;
                    case 3:
                        File file2 = new File(this.mDest, readUTF);
                        createDir(file2.getParentFile());
                        writeContentToFile(file2);
                        if (this.mVersion != 0) {
                            break;
                        } else {
                            checkMD5ByRAF(file2);
                            break;
                        }
                    case 4:
                        String readUTF2 = this.mPatchRAF.readUTF();
                        if (readUTF2.isEmpty()) {
                            throw new BytePatchException(BytePatchException.ErrorCode.dataError, this.mErrorPrefix + "read path is nil");
                        }
                        handleTypeRename(readUTF2, file);
                        break;
                    case 5:
                        String readUTF3 = this.mPatchRAF.readUTF();
                        if (readUTF3.isEmpty()) {
                            throw new BytePatchException(BytePatchException.ErrorCode.dataError, this.mErrorPrefix + "read path is nil");
                        }
                        this.mErrorPrefix = String.format("patch failed, type:%s, path:%s, newPath: %s, detail:", map.get(Integer.valueOf(readByte)), readUTF, readUTF3);
                        handleTypeModify(readUTF3, file);
                        break;
                    case 6:
                        handleTypeRename(readUTF, file);
                        break;
                    default:
                        throw new BytePatchException(BytePatchException.ErrorCode.dataError, this.mErrorPrefix + "not support change type");
                }
            }
        }
    }

    private void handleTypeModify(String str, File file) throws Exception {
        if (!file.exists()) {
            throw new BytePatchException(BytePatchException.ErrorCode.dataError, this.mErrorPrefix + "path not exists: ");
        }
        File file2 = new File(this.mDest, str);
        createDir(file2.getParentFile());
        File file3 = new File(this.mPatch.getParentFile(), PATCH_TEMP);
        writeContentToFile(file3);
        try {
            BsPatch.patch(file, file3, this.mDest, str);
            file3.delete();
            String readMD5 = readMD5();
            String md5 = MD5Utils.getMD5(file2);
            if (md5.equals(readMD5)) {
                return;
            }
            if (MD5Utils.getMD5(file).equals(readMD5)) {
                throw new BytePatchException(BytePatchException.ErrorCode.modifySameFile, this.mErrorPrefix + "old file is same");
            }
            throw new BytePatchException(BytePatchException.ErrorCode.checkMd5Error, this.mErrorPrefix + "md5 check failed, local md5:" + md5 + ", expect md5:" + readMD5);
        } catch (Exception e) {
            throw new BytePatchException(BytePatchException.ErrorCode.bspatchError, this.mErrorPrefix + "bspatch error:" + e.getMessage());
        }
    }

    private void handleTypeRename(String str, File file) throws Exception {
        if (!file.exists()) {
            throw new BytePatchException(BytePatchException.ErrorCode.dataError, this.mErrorPrefix + "path not exists: ");
        }
        File file2 = new File(this.mDest, str);
        copy(file, file2);
        if (this.mVersion == 0) {
            String readMD5 = readMD5();
            String md5 = MD5Utils.getMD5(file2);
            if (md5.equals(readMD5)) {
                return;
            }
            String md52 = MD5Utils.getMD5(file);
            if (!md52.equals(md5)) {
                throw new BytePatchException(BytePatchException.ErrorCode.copyError, this.mErrorPrefix + "copy error, old file md5:" + md52 + ", new file md5:" + md5 + ", expect md5:" + readMD5);
            }
            throw new BytePatchException(BytePatchException.ErrorCode.checkMd5Error, this.mErrorPrefix + "md5 check failed, local md5:" + md5 + ", expect md5:" + readMD5);
        }
    }

    private void traversalSrc(File file) throws Exception {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                String relativePath = getRelativePath(file2, this.mSrc);
                if (!this.mPathHandled.contains(relativePath)) {
                    copy(file2, new File(this.mDest, relativePath));
                }
            } else {
                traversalSrc(file2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        r2 = (int) r7;
        r12.mPatchRAF.readFully(r0, 0, r2);
        r4.write(r0, 0, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeContentToFile(java.io.File r13) throws java.lang.Exception {
        /*
            r12 = this;
            boolean r0 = r13.exists()
            r1 = 1007(0x3ef, float:1.411E-42)
            if (r0 == 0) goto L2f
            boolean r0 = r13.delete()
            if (r0 == 0) goto Lf
            goto L2f
        Lf:
            com.bytedance.geckox.exception.BytePatchException r0 = new com.bytedance.geckox.exception.BytePatchException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r12.mErrorPrefix
            r2.append(r3)
            java.lang.String r3 = "remove old file error: "
            r2.append(r3)
            java.lang.String r13 = r13.getPath()
            r2.append(r13)
            java.lang.String r13 = r2.toString()
            r0.<init>(r1, r13)
            throw r0
        L2f:
            r0 = 0
            java.io.RandomAccessFile r2 = r12.mPatchRAF     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            long r2 = r2.readLong()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            r4.<init>(r13)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            r13 = 1048576(0x100000, float:1.469368E-39)
            byte[] r0 = new byte[r13]     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            r5 = 0
        L41:
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 >= 0) goto L60
            long r7 = r2 - r5
            long r9 = (long) r13     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 < 0) goto L56
            long r5 = r5 + r9
            java.io.RandomAccessFile r7 = r12.mPatchRAF     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            r7.readFully(r0)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            r4.write(r0)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            goto L41
        L56:
            java.io.RandomAccessFile r13 = r12.mPatchRAF     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            int r2 = (int) r7     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            r3 = 0
            r13.readFully(r0, r3, r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            r4.write(r0, r3, r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
        L60:
            com.bytedance.geckox.utils.CloseableUtils.close(r4)
            return
        L64:
            r13 = move-exception
            r0 = r4
            goto L88
        L67:
            r13 = move-exception
            r0 = r4
            goto L6d
        L6a:
            r13 = move-exception
            goto L88
        L6c:
            r13 = move-exception
        L6d:
            com.bytedance.geckox.exception.BytePatchException r2 = new com.bytedance.geckox.exception.BytePatchException     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a
            r3.<init>()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r4 = r12.mErrorPrefix     // Catch: java.lang.Throwable -> L6a
            r3.append(r4)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r13 = r13.getMessage()     // Catch: java.lang.Throwable -> L6a
            r3.append(r13)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r13 = r3.toString()     // Catch: java.lang.Throwable -> L6a
            r2.<init>(r1, r13)     // Catch: java.lang.Throwable -> L6a
            throw r2     // Catch: java.lang.Throwable -> L6a
        L88:
            com.bytedance.geckox.utils.CloseableUtils.close(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.BytePatch.writeContentToFile(java.io.File):void");
    }

    private void createDir(File file) throws Exception {
        try {
            FileUtils.createDir(file);
        } catch (Exception e) {
            throw new BytePatchException(BytePatchException.ErrorCode.fileSystemError, this.mErrorPrefix + e.getMessage());
        }
    }

    private void copy(File file, File file2) throws Exception {
        FileOutputStream fileOutputStream;
        createDir(file2.getParentFile());
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[BUFFER_SIZE];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            CloseableUtils.close(fileInputStream2);
                            CloseableUtils.close(fileOutputStream);
                            return;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    try {
                        throw new BytePatchException(BytePatchException.ErrorCode.fileSystemError, this.mErrorPrefix + e.getMessage());
                    } catch (Throwable th) {
                        th = th;
                        CloseableUtils.close(fileInputStream);
                        CloseableUtils.close(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    CloseableUtils.close(fileInputStream);
                    CloseableUtils.close(fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    private String readMD5() throws Exception {
        byte[] bArr = new byte[32];
        this.mPatchRAF.readFully(bArr);
        return new String(bArr);
    }

    private void checkMD5ByRAF(File file) throws Exception {
        String readMD5 = readMD5();
        String md5 = MD5Utils.getMD5(file);
        if (md5.equals(readMD5)) {
            return;
        }
        throw new BytePatchException(BytePatchException.ErrorCode.checkMd5Error, this.mErrorPrefix + "md5 check failed, local md5:" + md5 + ", expect md5:" + readMD5);
    }
}
