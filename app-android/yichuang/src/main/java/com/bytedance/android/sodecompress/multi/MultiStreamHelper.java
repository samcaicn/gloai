package com.bytedance.android.sodecompress.multi;

import android.os.Handler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.exception.CompressedDataBrokenException;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.model.Metadata;
import com.bytedance.android.sodecompress.model.Pair;
import com.bytedance.android.sodecompress.multi.filewriter.MultiFileSplitWriter;
import com.bytedance.android.sodecompress.utils.FileUtils;
import com.bytedance.android.sodecompress.utils.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MultiStreamHelper {
    private static final String TAG = "MultiStreamHelper";

    public static DataBlock transformToMultiStream(InputStreamProvider inputStreamProvider, Metadata metadata, MultiFileSplitWriter multiFileSplitWriter) throws CompressedDataBrokenException {
        if (inputStreamProvider == null) {
            Log.e(TAG, "InputStreamProvider is null!");
            return null;
        }
        DataBlock dataBlock = new DataBlock(multiFileSplitWriter, 0L);
        dataBlock.dataStream = new LimitedInputStream(((Long) ZeusTransformUtils.preCheckCast(metadata.blockPoint.get(0), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue(), inputStreamProvider.getNewStream());
        dataBlock.pre = null;
        Log.d(TAG, "new data block and index of0!start point: 0, limitCount: " + metadata.blockPoint.get(0));
        int i = 1;
        DataBlock dataBlock2 = dataBlock;
        while (i < metadata.blockNum) {
            int i2 = i - 1;
            DataBlock dataBlock3 = new DataBlock(multiFileSplitWriter, ((Long) ZeusTransformUtils.preCheckCast(metadata.decompressEndPoint.get(i2), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(metadata.blockPoint.get(i), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() - ((Long) ZeusTransformUtils.preCheckCast(metadata.blockPoint.get(i2), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            dataBlock3.dataStream = new LimitedInputStream(longValue, inputStreamProvider.getNewStream());
            Log.d(TAG, "new data block and index of" + i + "!start point: " + metadata.decompressEndPoint.get(i2) + ", limitCount: " + longValue);
            try {
                dataBlock3.dataStream.skip(((Long) ZeusTransformUtils.preCheckCast(metadata.blockPoint.get(i2), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                dataBlock2.next = dataBlock3;
                dataBlock3.pre = dataBlock2;
                i++;
                dataBlock2 = dataBlock3;
            } catch (IOException e) {
                throw new CompressedDataBrokenException(e);
            }
        }
        return dataBlock;
    }

    public static MultiFileSplitWriter transformMultiFileSplitWriter(Metadata metadata, File file, Handler handler) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Pair<Long, String>>> it = metadata.binaryPoint.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(entry.getValue(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFirst(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            File file2 = new File(file, str.replace("lib/", "").replace("assets/", ""));
            try {
                FileUtils.ensureFile(file2);
            } catch (IOException e) {
                Log.w(TAG, "ensure file " + file2 + " error. stack trace: " + StringUtils.stacktrace2string(e));
            }
            arrayList.add(new Pair(Long.valueOf(longValue), file2));
        }
        return new MultiFileSplitWriter(metadata, arrayList, handler, file);
    }
}
