package com.bytedance.android.sodecompress.multi.filewriter;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.error.MetadataError;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.multi.DirectBufferCleaner;
import com.bytedance.android.sodecompress.multi.OnFlushDiskCompleteListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SeekableFileWrite {
    private static final String TAG = "SeekableFileWrite";
    private static Method mCleanMethod;
    private Handler mCallbackHandler;
    private File mData;
    private FileChannel mFileChannel;
    private MappedByteBuffer mMappedByteBuffer;
    private RandomAccessFile mRandomAccessFile;

    public SeekableFileWrite(File file, long j, long j2, long j3, Handler handler) {
        this.mData = file;
        this.mCallbackHandler = handler;
        init(j, j2, j3);
    }

    private void init(long j, long j2, long j3) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.mData, "rw");
            this.mRandomAccessFile = randomAccessFile;
            if (randomAccessFile.length() != j2) {
                this.mRandomAccessFile.setLength(j2);
            }
            FileChannel channel = this.mRandomAccessFile.getChannel();
            this.mFileChannel = channel;
            this.mMappedByteBuffer = channel.map(FileChannel.MapMode.READ_WRITE, j, j3);
        } catch (IOException e) {
            e.printStackTrace();
            sendUnexpectedExceptionMessage(e);
            RandomAccessFile randomAccessFile2 = this.mRandomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.mMappedByteBuffer.put(bArr, i, i2);
    }

    public void close(OnFlushDiskCompleteListener onFlushDiskCompleteListener) throws IOException {
        OnFlushDiskCompleteListener onFlushDiskCompleteListener2 = (OnFlushDiskCompleteListener) ZeusTransformUtils.wrapperContextForParams(onFlushDiskCompleteListener, OnFlushDiskCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Log.d(TAG, "try to close file " + this.mData.getAbsolutePath());
        this.mFileChannel.close();
        this.mRandomAccessFile.close();
        releaseMap(onFlushDiskCompleteListener2);
    }

    private void releaseMap(OnFlushDiskCompleteListener onFlushDiskCompleteListener) {
        DirectBufferCleaner.clean(this.mMappedByteBuffer, this.mData.getAbsolutePath(), (OnFlushDiskCompleteListener) ZeusTransformUtils.wrapperContextForParams(onFlushDiskCompleteListener, OnFlushDiskCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void sendUnexpectedExceptionMessage(Exception exc) {
        Message obtain = Message.obtain(this.mCallbackHandler);
        obtain.what = 0;
        obtain.obj = new MetadataError(6, "error while init RandomAccessFile", exc);
        this.mCallbackHandler.sendMessage(obtain);
    }
}
