package com.bytedance.android.sodecompress.multi.filewriter;

import android.os.Handler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.model.Metadata;
import com.bytedance.android.sodecompress.model.Pair;
import com.bytedance.android.sodecompress.model.Trouple;
import com.bytedance.android.sodecompress.multi.OnFlushDiskCompleteListener;
import com.bytedance.android.sodecompress.multi.WriteObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MultiFileSplitWriter {
    private static final String TAG = "MultiFileSplitWriter";
    private File flushSpecialDir;
    private List<Trouple<Long, Long, BoundedFileWriter>> splitWriters;

    public MultiFileSplitWriter(Metadata metadata, List<Pair<Long, File>> list, Handler handler, File file) {
        List<Pair<Long, File>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.splitWriters = new ArrayList();
        this.flushSpecialDir = file;
        generateSplitWriter(metadata, list2, handler);
    }

    private void generateSplitWriter(Metadata metadata, List<Pair<Long, File>> list, Handler handler) {
        long j;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Long> list3 = metadata.decompressEndPoint;
        Iterator it = list2.iterator();
        int i = 0;
        BoundedFileWriter boundedFileWriter = null;
        long j2 = 0;
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(pair.getFirst(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            long j3 = longValue - j2;
            long j4 = 0;
            while (true) {
                if (j2 >= longValue) {
                    break;
                }
                if (longValue > ((Long) ZeusTransformUtils.preCheckCast(list3.get(i), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()) {
                    long longValue2 = ((Long) ZeusTransformUtils.preCheckCast(list3.get(i), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
                    i++;
                    j = longValue2;
                } else {
                    j = longValue;
                }
                long j5 = j - j2;
                BoundedFileWriter boundedFileWriter2 = new BoundedFileWriter((File) ZeusTransformUtils.preCheckCast(pair.getSecond(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j4, j5, j3, handler);
                if (boundedFileWriter != null) {
                    boundedFileWriter.setNext(boundedFileWriter2);
                }
                this.splitWriters.add(new Trouple<>(Long.valueOf(j2), Long.valueOf(j), boundedFileWriter2));
                j4 += j5;
                if (i >= list3.size()) {
                    boundedFileWriter = boundedFileWriter2;
                    j2 = j;
                    break;
                } else {
                    boundedFileWriter = boundedFileWriter2;
                    j2 = j;
                }
            }
        }
    }

    public void write(byte[] bArr, int i, int i2, long j) throws IOException {
        for (int i3 = 0; i3 < this.splitWriters.size(); i3++) {
            Trouple trouple = (Trouple) ZeusTransformUtils.preCheckCast(this.splitWriters.get(i3), Trouple.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(trouple.getFirst(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            long longValue2 = ((Long) ZeusTransformUtils.preCheckCast(trouple.getSecond(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            if (j >= longValue && j < longValue2) {
                ((BoundedFileWriter) ZeusTransformUtils.preCheckCast(trouple.getThird(), BoundedFileWriter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).write(bArr, i, i2);
                return;
            }
        }
    }

    public void write(WriteObject writeObject) throws IOException {
        write(writeObject.b, writeObject.off, writeObject.length, writeObject.position);
    }

    public void release() throws IOException {
        FlushDiskCompleteHandler flushDiskCompleteHandler = new FlushDiskCompleteHandler(this.splitWriters.size());
        for (int i = 0; i < this.splitWriters.size(); i++) {
            ((BoundedFileWriter) ZeusTransformUtils.preCheckCast(((Trouple) ZeusTransformUtils.preCheckCast(this.splitWriters.get(i), Trouple.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getThird(), BoundedFileWriter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).close(flushDiskCompleteHandler);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class FlushDiskCompleteHandler implements OnFlushDiskCompleteListener {
        private int flushCount;

        public FlushDiskCompleteHandler(int i) {
            this.flushCount = i;
        }

        @Override // com.bytedance.android.sodecompress.multi.OnFlushDiskCompleteListener
        public void onFlushDiskComplete() {
            int i = this.flushCount - 1;
            this.flushCount = i;
            if (i == 0) {
                doOnAllFlushToDisk();
            }
        }

        private void doOnAllFlushToDisk() {
            try {
                new File(MultiFileSplitWriter.this.flushSpecialDir, "flush.txt").createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
