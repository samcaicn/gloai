package com.motion.core.olive.decoder.source;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FilePathSourceImpl implements DecodeSource {
    private final File mDecodeFile;
    private final String mFilePath;
    private final String TAG = "FilePathSourceImpl";
    private final long mFileSize = computeFileSize();

    public FilePathSourceImpl(String filePath) {
        this.mFilePath = filePath;
        this.mDecodeFile = new File(filePath);
    }

    private long computeFileSize() {
        if (!this.mDecodeFile.exists()) {
            return 0L;
        }
        return this.mDecodeFile.length();
    }

    @Override // com.motion.core.olive.decoder.source.DecodeSource
    public InputStream getInputStream() {
        if (!this.mDecodeFile.exists()) {
            return null;
        }
        try {
            return new FileInputStream(this.mFilePath);
        } catch (IOException e) {
            Log.d("FilePathSourceImpl", "[getInputStream] " + e.getMessage());
            return null;
        }
    }

    @Override // com.motion.core.olive.decoder.source.DecodeSource
    public OutputStream getOutputStream() {
        if (!this.mDecodeFile.exists()) {
            return null;
        }
        try {
            return new FileOutputStream(this.mFilePath);
        } catch (IOException e) {
            Log.d("FilePathSourceImpl", "[getOutputStream] " + e.getMessage());
            return null;
        }
    }

    @Override // com.motion.core.olive.decoder.source.DecodeSource
    public long getSourceSize() {
        return this.mFileSize;
    }
}
