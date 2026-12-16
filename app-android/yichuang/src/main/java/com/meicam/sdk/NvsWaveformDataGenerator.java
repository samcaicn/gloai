package com.meicam.sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsWaveformDataGenerator {
    private byte[] m_tmpLeftWaveformData;
    private byte[] m_tmpRightWaveformData;
    private WaveformDataCallback m_waveformDataCallback;
    private long m_waveformDataGenerator;
    private final String TAG = "Meicam";
    private long m_nextTaskId = 1;
    private boolean m_fetchingWaveformData = false;
    private long m_tmpWaveformTaskId = 0;
    private long m_tmpSamplesPerGroup = 0;
    private HashMap<Long, Task> m_taskMap = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Task {
        public String m_audioFilePath;
        public long m_audioFileSampleCount;
        private byte[] m_leftWaveformData;
        private byte[] m_rightWaveformData;
        private long m_samplesPerGroup;
        public long taskId;
        public long waveformTaskId;

        private Task() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface WaveformDataCallback {
        void onWaveformDataGenerationFailed(long j, String str, long j2);

        void onWaveformDataReady(long j, String str, long j2, long j3, byte[] bArr, byte[] bArr2);
    }

    public NvsWaveformDataGenerator() {
        this.m_waveformDataGenerator = 0L;
        NvsUtils.checkFunctionInMainThread();
        this.m_waveformDataGenerator = nativeInit();
    }

    private void finishWaveformDataFetchingTask(final long j, boolean z) {
        final WaveformDataCallback waveformDataCallback;
        Task task = this.m_taskMap.get(Long.valueOf(j));
        this.m_taskMap.remove(Long.valueOf(j));
        if (task == null || (waveformDataCallback = this.m_waveformDataCallback) == null) {
            return;
        }
        final String str = task.m_audioFilePath;
        final long j2 = task.m_audioFileSampleCount;
        final long j3 = task.m_samplesPerGroup;
        final byte[] bArr = task.m_leftWaveformData;
        final byte[] bArr2 = task.m_rightWaveformData;
        if (z) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.meicam.sdk.NvsWaveformDataGenerator.1
                @Override // java.lang.Runnable
                public void run() {
                    waveformDataCallback.onWaveformDataReady(j, str, j2, j3, bArr, bArr2);
                }
            });
        } else {
            waveformDataCallback.onWaveformDataReady(j, str, j2, j3, bArr, bArr2);
        }
    }

    private native void nativeCancelTask(long j);

    private native void nativeClose(long j);

    private native long nativeFetchWaveformData(long j, String str, long j2, long j3, long j4);

    private native long nativeGetAudioFileDuration(String str);

    private native long nativeGetAudioFileSampleCount(String str);

    private native long nativeInit();

    public void cancelTask(long j) {
        NvsUtils.checkFunctionInMainThread();
        Task task = this.m_taskMap.get(Long.valueOf(j));
        if (task != null) {
            if (!isReleased()) {
                nativeCancelTask(task.waveformTaskId);
            }
            this.m_taskMap.remove(Long.valueOf(j));
        }
    }

    public long generateWaveformData(String str, long j, long j2, long j3, int i) {
        NvsUtils.checkFunctionInMainThread();
        if (isReleased() || str == null || j <= 0) {
            return 0L;
        }
        long nativeGetAudioFileSampleCount = nativeGetAudioFileSampleCount(str);
        if (nativeGetAudioFileSampleCount <= 0) {
            return 0L;
        }
        this.m_fetchingWaveformData = true;
        long nativeFetchWaveformData = nativeFetchWaveformData(this.m_waveformDataGenerator, str, j, j2, j3);
        this.m_fetchingWaveformData = false;
        if (nativeFetchWaveformData == 0) {
            return 0L;
        }
        Task task = new Task();
        long j4 = this.m_nextTaskId;
        this.m_nextTaskId = 1 + j4;
        task.taskId = j4;
        task.waveformTaskId = nativeFetchWaveformData;
        task.m_audioFilePath = str;
        task.m_audioFileSampleCount = nativeGetAudioFileSampleCount;
        this.m_taskMap.put(Long.valueOf(j4), task);
        if (this.m_tmpWaveformTaskId > 0) {
            Iterator<Map.Entry<Long, Task>> it = this.m_taskMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Task value = it.next().getValue();
                if (value.waveformTaskId == this.m_tmpWaveformTaskId) {
                    value.m_samplesPerGroup = this.m_tmpSamplesPerGroup;
                    value.m_leftWaveformData = this.m_tmpLeftWaveformData;
                    value.m_rightWaveformData = this.m_tmpRightWaveformData;
                    finishWaveformDataFetchingTask(value.taskId, true);
                    break;
                }
            }
            this.m_tmpWaveformTaskId = 0L;
            this.m_tmpLeftWaveformData = null;
            this.m_tmpRightWaveformData = null;
            this.m_tmpSamplesPerGroup = 0L;
        }
        return task.taskId;
    }

    public long getAudioFileDuration(String str) {
        NvsUtils.checkFunctionInMainThread();
        if (str == null) {
            return 0L;
        }
        return nativeGetAudioFileDuration(str);
    }

    public long getAudioFileSampleCount(String str) {
        NvsUtils.checkFunctionInMainThread();
        if (str == null) {
            return 0L;
        }
        return nativeGetAudioFileSampleCount(str);
    }

    public boolean isReleased() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_waveformDataGenerator == 0;
    }

    public void notifyWaveformDataFailed(long j, long j2) {
        String str;
        long j3;
        Iterator<Map.Entry<Long, Task>> it = this.m_taskMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                j3 = 0;
                break;
            }
            Task value = it.next().getValue();
            if (value.waveformTaskId == j) {
                long j4 = value.taskId;
                String str2 = value.m_audioFilePath;
                this.m_taskMap.remove(Long.valueOf(j4));
                j3 = j4;
                str = str2;
                break;
            }
        }
        WaveformDataCallback waveformDataCallback = this.m_waveformDataCallback;
        if (waveformDataCallback == null || j3 == 0 || str == null) {
            return;
        }
        waveformDataCallback.onWaveformDataGenerationFailed(j3, str, j2);
    }

    public void notifyWaveformDataReady(long j, long j2, long j3, byte[] bArr, byte[] bArr2) {
        long j4;
        if (this.m_fetchingWaveformData) {
            this.m_tmpWaveformTaskId = j;
            this.m_tmpSamplesPerGroup = j2;
            this.m_tmpLeftWaveformData = bArr;
            this.m_tmpRightWaveformData = bArr2;
            return;
        }
        Iterator<Map.Entry<Long, Task>> it = this.m_taskMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                j4 = 0;
                break;
            }
            Task value = it.next().getValue();
            if (value.waveformTaskId == j) {
                value.m_samplesPerGroup = j2;
                value.m_leftWaveformData = bArr;
                value.m_rightWaveformData = bArr2;
                j4 = value.taskId;
                break;
            }
        }
        if (j4 != 0) {
            finishWaveformDataFetchingTask(j4, false);
        }
    }

    public void release() {
        NvsUtils.checkFunctionInMainThread();
        if (isReleased()) {
            return;
        }
        Iterator<Map.Entry<Long, Task>> it = this.m_taskMap.entrySet().iterator();
        while (it.hasNext()) {
            nativeCancelTask(it.next().getValue().waveformTaskId);
        }
        this.m_taskMap.clear();
        this.m_waveformDataCallback = null;
        nativeClose(this.m_waveformDataGenerator);
        this.m_waveformDataGenerator = 0L;
    }

    public void setWaveformDataCallback(WaveformDataCallback waveformDataCallback) {
        NvsUtils.checkFunctionInMainThread();
        this.m_waveformDataCallback = waveformDataCallback;
    }
}
