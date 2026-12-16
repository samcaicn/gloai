package com.ss.android.socialbase.downloader.segment;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SegmentUtils {
    public static long getFirstOffset(List<Segment> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Segment segment = (Segment) ZeusTransformUtils.preCheckCast(list2.get(i), Segment.class, "com.byted.broadcast.lite");
            if (segment.getStartOffset() > j) {
                break;
            }
            if (segment.getCurrentOffsetRead() > j) {
                j = segment.getCurrentOffsetRead();
            }
        }
        return j;
    }

    public static long getDownloadedBytes(List<Segment> list) {
        long j;
        long j2;
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        long j3 = 0;
        loop0: while (true) {
            j = -1;
            j2 = -1;
            while (it.hasNext()) {
                Segment segment = (Segment) ZeusTransformUtils.preCheckCast(it.next(), Segment.class, "com.byted.broadcast.lite");
                if (j == -1) {
                    if (segment.getDownloadBytes() > 0) {
                        j = segment.getStartOffset();
                        j2 = segment.getCurrentOffset();
                    }
                } else if (segment.getStartOffset() > j2) {
                    j3 += j2 - j;
                    if (segment.getDownloadBytes() > 0) {
                        j = segment.getStartOffset();
                        j2 = segment.getCurrentOffset();
                    }
                } else if (segment.getCurrentOffset() > j2) {
                    j2 = segment.getCurrentOffset();
                }
            }
        }
        return (j < 0 || j2 <= j) ? j3 : j3 + (j2 - j);
    }
}
