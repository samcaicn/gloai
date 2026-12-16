package com.bytedance.android.sodecompress.multi.filewriter;

import android.os.Handler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.multi.OnFlushDiskCompleteListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BoundedFileWriter extends SeekableFileWrite {
    private Handler mCallbackHandler;
    private long mCurrent;
    private long mTotalLength;
    private BoundedFileWriter next;

    public BoundedFileWriter(File file, long j, long j2, long j3, Handler handler) {
        super(file, j, j3, j2, handler);
        this.mTotalLength = j2;
        this.mCurrent = 0L;
        this.mCallbackHandler = handler;
    }

    @Override // com.bytedance.android.sodecompress.multi.filewriter.SeekableFileWrite
    public void write(byte[] bArr, int i, int i2) throws IOException {
        long j = this.mTotalLength;
        long j2 = this.mCurrent;
        long j3 = i2;
        if ((j - j2) - j3 >= 0) {
            this.mCurrent = j2 + j3;
            super.write(bArr, i, i2);
            return;
        }
        int i3 = (int) (j - j2);
        this.mCurrent = j2 + i3;
        super.write(bArr, i, i3);
        BoundedFileWriter boundedFileWriter = this.next;
        if (boundedFileWriter != null) {
            boundedFileWriter.write(bArr, i + i3, i2 - i3);
        }
    }

    @Override // com.bytedance.android.sodecompress.multi.filewriter.SeekableFileWrite
    public void close(OnFlushDiskCompleteListener onFlushDiskCompleteListener) throws IOException {
        super.close((OnFlushDiskCompleteListener) ZeusTransformUtils.wrapperContextForParams(onFlushDiskCompleteListener, OnFlushDiskCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void setNext(BoundedFileWriter boundedFileWriter) {
        this.next = boundedFileWriter;
    }
}
