package com.bytedance.android.sodecompress.multi;

import android.os.Handler;
import com.bytedance.android.sodecompress.multi.filewriter.MultiFileSplitWriter;
import com.bytedance.android.sodecompress.utils.StreamUtils;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DataBlock {
    public InputStream dataStream;
    private long decompressStartPosition;
    public DataBlock next;
    public DataBlock pre;
    private MultiFileSplitWriter writer;

    public DataBlock(MultiFileSplitWriter multiFileSplitWriter, long j) {
        this.writer = multiFileSplitWriter;
        this.decompressStartPosition = j;
    }

    public Runnable getDecompressRunnable(Handler handler, String str) {
        return new MultiDecompressRunnable(this.dataStream, this.writer, this.decompressStartPosition, handler, str);
    }

    public void release() {
        StreamUtils.safelyCloseStream(this.dataStream);
    }
}
