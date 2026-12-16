package com.bytedance.android.sodecompress.utils;

import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CleanDirRunnable implements Runnable {
    private File[] shouldClean;

    public CleanDirRunnable(File[] fileArr) {
        this.shouldClean = fileArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArr = this.shouldClean;
        if (fileArr == null) {
            return;
        }
        for (File file : fileArr) {
            deleteDirAndItself(file);
        }
    }

    public void deleteDirAndItself(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (!file.isDirectory()) {
            file.delete();
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            file.delete();
        }
        for (File file2 : listFiles) {
            if (file2 != null) {
                if (file2.isDirectory()) {
                    deleteDirAndItself(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }
}
