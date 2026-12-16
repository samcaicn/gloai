package com.bytedance.geckox.loader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FileLoader {
    private File mRoot;

    public FileLoader(File file) {
        this.mRoot = file;
    }

    public final InputStream load(String str) throws IOException {
        return load(this.mRoot, str);
    }

    public final boolean exist(String str) throws IOException {
        return exist(this.mRoot, str);
    }

    public InputStream load(File file, String str) throws IOException {
        File file2 = new File(file, "res" + File.separator + str);
        if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            throw new IOException("file not found");
        }
        return new FileInputStream(file2.getCanonicalFile());
    }

    public boolean exist(File file, String str) throws IOException {
        return new File(file, "res" + File.separator + str).exists();
    }
}
