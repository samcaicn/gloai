package com.bytedance.geckox.net;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.CloseableUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.RandomAccessFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ResumeNetWork extends DefaultNetWork {
    private File breakPointDir;

    public ResumeNetWork(Context context) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFilesDir(), "gecko-resume-net-work");
        this.breakPointDir = file;
        file.mkdirs();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5 A[Catch: all -> 0x00d4, Exception -> 0x00d7, TRY_LEAVE, TryCatch #1 {all -> 0x00d4, blocks: (B:20:0x009c, B:21:0x009e, B:23:0x00a5, B:27:0x00ba, B:32:0x00c2, B:36:0x00ca), top: B:19:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca A[SYNTHETIC] */
    @Override // com.bytedance.geckox.net.DefaultNetWork, com.bytedance.geckox.net.INetWork
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void downloadFile(java.lang.String r21, long r22, com.bytedance.geckox.buffer.stream.BufferOutputStream r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.net.ResumeNetWork.downloadFile(java.lang.String, long, com.bytedance.geckox.buffer.stream.BufferOutputStream):void");
    }

    private void reset(File file, RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.writeLong(0L);
            } catch (Exception e) {
                GeckoLogger.w(GeckoClient.TAG, "resume-network-reset:", e);
            }
        }
        if (file != null && !file.delete()) {
            GeckoLogger.d(GeckoClient.TAG, "delete break point file failed", file.getAbsolutePath());
        }
        CloseableUtils.close(randomAccessFile);
    }
}
