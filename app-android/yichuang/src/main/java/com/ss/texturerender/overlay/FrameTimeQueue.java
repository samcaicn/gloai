package com.ss.texturerender.overlay;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FrameTimeQueue {
    private LinkedList<FrameTime> mTimeQueue = new LinkedList<>();

    public void add(FrameTime frameTime) {
        this.mTimeQueue.offer(frameTime);
    }

    public FrameTime poll(long j) {
        FrameTime frameTime = null;
        while (!this.mTimeQueue.isEmpty()) {
            FrameTime frameTime2 = (FrameTime) ZeusTransformUtils.preCheckCast(this.mTimeQueue.element(), FrameTime.class, "com.byted.broadcast.lite");
            if (j <= frameTime2.updateClockTime) {
                if (frameTime == null) {
                    return (FrameTime) ZeusTransformUtils.preCheckCast(this.mTimeQueue.poll(), FrameTime.class, "com.byted.broadcast.lite");
                }
                if (j > frameTime.updateClockTime) {
                    return j - frameTime.updateClockTime < frameTime2.updateClockTime - j ? frameTime : (FrameTime) ZeusTransformUtils.preCheckCast(this.mTimeQueue.poll(), FrameTime.class, "com.byted.broadcast.lite");
                }
            }
            frameTime = (FrameTime) ZeusTransformUtils.preCheckCast(this.mTimeQueue.poll(), FrameTime.class, "com.byted.broadcast.lite");
            if (this.mTimeQueue.isEmpty()) {
                return frameTime;
            }
        }
        return null;
    }

    public FrameTime getLast() {
        return (FrameTime) ZeusTransformUtils.preCheckCast(this.mTimeQueue.getLast(), FrameTime.class, "com.byted.broadcast.lite");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class FrameTime implements Serializable {
        public long pts;
        public long updateClockTime;

        public FrameTime(long j, long j2) {
            this.pts = j;
            this.updateClockTime = j2;
        }
    }

    public int getSize() {
        return this.mTimeQueue.size();
    }

    public String toString() {
        String str = "";
        for (int i = 0; i < this.mTimeQueue.size(); i++) {
            str = str + "pts[" + i + "]:" + ((FrameTime) ZeusTransformUtils.preCheckCast(this.mTimeQueue.get(i), FrameTime.class, "com.byted.broadcast.lite")).pts + ";";
        }
        return str;
    }

    public void clear() {
        this.mTimeQueue.clear();
    }
}
