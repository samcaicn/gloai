package com.motion.core.olive.decoder.fileextender;

import android.text.TextUtils;
import android.util.Log;
import com.motion.core.olive.decoder.utils.ArraysExt;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FileExtender {
    private static final int FILE_EXTENDER_REVERSE_OFFSET_SIZE = 4;
    private static final int FILE_EXTENDER_TAG_SIZE = 4;
    private static final String KEY_HDR_TRANSFORM_DATA = "hdr.transform.data";
    private static final String KEY_WATERMARK_MASTER_PARAMS = "watermark.master.params";
    private static final String KEY_WATERMARK_PARAMS = "watermark.params";
    private static final String TAG = "FileExtender";
    private boolean mFileExtenderExist = false;
    private long mFileExtenderOffset = 0;
    private long mFileExtenderLength = 0;
    private long mFileExtenderIndexOffset = 0;
    private long mFileExtenderIndexLength = 0;
    private byte[] mData = new byte[0];
    private List<TableInfo> mTableInfos = new ArrayList();

    public boolean setDataSource(String path) {
        RandomAccessFile file;
        Throwable th;
        long fileLength;
        long endOffset;
        this.mTableInfos.clear();
        try {
            RandomAccessFile file2 = new RandomAccessFile(path, "r");
            try {
                fileLength = file2.length();
                endOffset = fileLength - 8;
            } catch (Throwable th2) {
                file = file2;
                th = th2;
            }
            if (endOffset > 0) {
                byte[] endByte = new byte[8];
                file2.seek(endOffset);
                int readNum = file2.read(endByte, 0, 8);
                if (readNum <= 0) {
                    try {
                        Log.e(TAG, "read end bytes error: no enough data, " + readNum);
                        file2.close();
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        file = file2;
                    }
                } else {
                    String tag = new String(endByte, 0, 4);
                    long indexLength = ArraysExt.toInt(Arrays.copyOfRange(endByte, 4, 8), true);
                    if (isAllLowerCase(tag)) {
                        file = file2;
                        if (8 < indexLength && indexLength < fileLength) {
                            int indexDataLength = (int) (indexLength - 8);
                            int indexOffset = (int) (fileLength - indexLength);
                            try {
                                byte[] indexByte = new byte[indexDataLength];
                                file.seek(indexOffset);
                                int readNum2 = file.read(indexByte, 0, indexDataLength);
                                if (readNum2 <= 0) {
                                    Log.e(TAG, "read index bytes error: no enough data, " + readNum2);
                                    file.close();
                                    return false;
                                }
                                String jsonStr = new String(indexByte);
                                JSONArray jsonArray = new JSONArray(jsonStr);
                                int endLength = 0;
                                int indexDataLength2 = 0;
                                while (true) {
                                    byte[] indexByte2 = indexByte;
                                    if (indexDataLength2 >= jsonArray.length()) {
                                        break;
                                    }
                                    int readNum3 = readNum2;
                                    TableInfo tableInfo = new TableInfo();
                                    JSONObject item = (JSONObject) jsonArray.get(indexDataLength2);
                                    tableInfo.name = item.getString("name");
                                    tableInfo.offset = item.getInt("offset");
                                    tableInfo.length = item.getInt("length");
                                    tableInfo.version = item.getInt("version");
                                    endLength += tableInfo.length;
                                    this.mTableInfos.add(tableInfo);
                                    indexDataLength2++;
                                    indexByte = indexByte2;
                                    readNum2 = readNum3;
                                    jsonStr = jsonStr;
                                }
                                if (endLength + indexLength < fileLength) {
                                    this.mFileExtenderIndexOffset = indexOffset;
                                    this.mFileExtenderIndexLength = indexLength;
                                    this.mFileExtenderLength = endLength + indexLength;
                                    this.mFileExtenderOffset = fileLength - this.mFileExtenderLength;
                                    file.seek(this.mFileExtenderOffset);
                                    this.mData = new byte[(int) this.mFileExtenderLength];
                                    int readNum4 = file.read(this.mData, 0, (int) this.mFileExtenderLength);
                                    if (readNum4 <= 0) {
                                        Log.e(TAG, "read extender data error: no enough data, " + readNum4);
                                        file.close();
                                        return false;
                                    }
                                    this.mFileExtenderExist = true;
                                    file.close();
                                    return true;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    } else {
                        file = file2;
                    }
                }
                try {
                    file.close();
                    throw th;
                } catch (Throwable th5) {
                    th.addSuppressed(th5);
                    throw th;
                }
            }
            file = file2;
            file.close();
            return false;
        } catch (Throwable e) {
            Log.d(TAG, "[parse]: exception : " + e.getMessage());
            return false;
        }
    }

    public byte[] getWatermarkData() {
        return getTableContent(KEY_WATERMARK_PARAMS);
    }

    public byte[] getMasterWatermarkData() {
        return getTableContent(KEY_WATERMARK_MASTER_PARAMS);
    }

    public byte[] getHdrTransformData() {
        return getTableContent(KEY_HDR_TRANSFORM_DATA);
    }

    public byte[] getTableContent(String name) {
        if (this.mFileExtenderExist) {
            for (TableInfo tableInfo : this.mTableInfos) {
                if (TextUtils.equals(tableInfo.name, name)) {
                    if (tableInfo.data == null) {
                        int offset = (this.mData.length - ((int) this.mFileExtenderIndexLength)) - tableInfo.offset;
                        tableInfo.data = Arrays.copyOfRange(this.mData, offset, tableInfo.length + offset);
                    }
                    return tableInfo.data;
                }
            }
            return null;
        }
        return null;
    }

    private boolean isAllLowerCase(String str) {
        for (char c : str.toCharArray()) {
            if (!Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class TableInfo {
        public byte[] data;
        public int length;
        public String name;
        public int offset;
        public int version;

        private TableInfo() {
            this.name = "";
            this.offset = 0;
            this.length = 0;
            this.version = 1;
        }
    }
}
