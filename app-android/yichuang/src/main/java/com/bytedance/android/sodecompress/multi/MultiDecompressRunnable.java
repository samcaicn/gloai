package com.bytedance.android.sodecompress.multi;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.sodecompress.constant.Constant;
import com.bytedance.android.sodecompress.error.MetadataError;
import com.bytedance.android.sodecompress.factory.DecompressInputStreamFactory;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.multi.filewriter.MultiFileSplitWriter;
import com.bytedance.android.sodecompress.utils.StreamUtils;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MultiDecompressRunnable implements Runnable {
    private InputStream dataStream;
    private Handler mHandler;
    private String mMethod;
    private long mStartPosition;
    private MultiFileSplitWriter mWriter;

    public MultiDecompressRunnable(InputStream inputStream, MultiFileSplitWriter multiFileSplitWriter, long j, Handler handler, String str) {
        this.dataStream = inputStream;
        this.mWriter = multiFileSplitWriter;
        this.mStartPosition = j;
        this.mHandler = handler;
        this.mMethod = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v(getClass().getSimpleName(), "Decompress runnable start!");
        long j = this.mStartPosition;
        InputStream inputStream = null;
        try {
            try {
                inputStream = DecompressInputStreamFactory.getStream(this.mMethod, this.dataStream);
            } catch (Exception e) {
                e.printStackTrace();
                sendUnexpectedExceptionMessage(e);
                if (0 == 0) {
                    return;
                }
            }
            if (inputStream == null) {
                sendUnexpectedExceptionMessage(new RuntimeException("UnSupport method!"));
                if (inputStream != null) {
                    StreamUtils.safelyCloseStream(inputStream);
                    return;
                }
                return;
            }
            byte[] bArr = new byte[Constant.BUFFER_SIZE];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                this.mWriter.write(bArr, 0, read, j);
                j += read;
            }
            sendDecompressOkMessage();
            if (inputStream == null) {
                return;
            }
            StreamUtils.safelyCloseStream(inputStream);
        } catch (Throwable th) {
            if (0 != 0) {
                StreamUtils.safelyCloseStream((InputStream) null);
            }
            throw th;
        }
    }

    private void sendUnexpectedExceptionMessage(Exception exc) {
        Message obtain = Message.obtain(this.mHandler);
        obtain.what = 0;
        obtain.obj = new MetadataError(6, "Exception while decompress!", exc);
        this.mHandler.sendMessage(obtain);
    }

    private void sendDecompressOkMessage() {
        Message obtain = Message.obtain(this.mHandler);
        obtain.what = 1;
        this.mHandler.sendMessage(obtain);
    }
}
