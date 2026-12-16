package com.meicam.sdk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.meicam.sdk.NvsWaveformDataGenerator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsWaveformView extends View implements NvsWaveformDataGenerator.WaveformDataCallback {
    private long m_audioFileDuration;
    private String m_audioFilePath;
    private long m_audioFileSampleCount;
    private long m_currentTaskId;
    private byte[] m_leftWaveformData;
    private boolean m_needUpdateWaveformData;
    private byte[] m_rightWaveformData;
    private long m_samplesPerGroup;
    private boolean m_singleChannelMode;
    private long m_trimIn;
    private long m_trimOut;
    private int m_waveformColor;
    private NvsWaveformDataGenerator m_waveformDataGenerator;

    public NvsWaveformView(Context context) {
        super(context);
        this.m_audioFileDuration = 0L;
        this.m_audioFileSampleCount = 0L;
        this.m_trimIn = 0L;
        this.m_trimOut = 0L;
        this.m_waveformColor = -16777216;
        this.m_singleChannelMode = false;
        this.m_needUpdateWaveformData = false;
        this.m_currentTaskId = 0L;
        this.m_samplesPerGroup = 0L;
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsWaveformView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_audioFileDuration = 0L;
        this.m_audioFileSampleCount = 0L;
        this.m_trimIn = 0L;
        this.m_trimOut = 0L;
        this.m_waveformColor = -16777216;
        this.m_singleChannelMode = false;
        this.m_needUpdateWaveformData = false;
        this.m_currentTaskId = 0L;
        this.m_samplesPerGroup = 0L;
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsWaveformView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m_audioFileDuration = 0L;
        this.m_audioFileSampleCount = 0L;
        this.m_trimIn = 0L;
        this.m_trimOut = 0L;
        this.m_waveformColor = -16777216;
        this.m_singleChannelMode = false;
        this.m_needUpdateWaveformData = false;
        this.m_currentTaskId = 0L;
        this.m_samplesPerGroup = 0L;
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsWaveformView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.m_audioFileDuration = 0L;
        this.m_audioFileSampleCount = 0L;
        this.m_trimIn = 0L;
        this.m_trimOut = 0L;
        this.m_waveformColor = -16777216;
        this.m_singleChannelMode = false;
        this.m_needUpdateWaveformData = false;
        this.m_currentTaskId = 0L;
        this.m_samplesPerGroup = 0L;
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    private float GetFloatWaveformDataValue(byte b) {
        return b / 128.0f;
    }

    private long calcExpectedSamplesPerGroup() {
        long j = (long) (this.m_audioFileSampleCount * ((this.m_trimOut - this.m_trimIn) / this.m_audioFileDuration));
        int width = getWidth();
        if (width <= 0) {
            return 1L;
        }
        return Math.max((j + (width / 2)) / width, 1L);
    }

    private void cancelCurrentTask() {
        if (isInEditMode()) {
            return;
        }
        long j = this.m_currentTaskId;
        if (j != 0) {
            NvsWaveformDataGenerator nvsWaveformDataGenerator = this.m_waveformDataGenerator;
            if (nvsWaveformDataGenerator != null) {
                nvsWaveformDataGenerator.cancelTask(j);
            }
            this.m_currentTaskId = 0L;
        }
    }

    private void init() {
        if (!isInEditMode()) {
            NvsWaveformDataGenerator nvsWaveformDataGenerator = new NvsWaveformDataGenerator();
            this.m_waveformDataGenerator = nvsWaveformDataGenerator;
            nvsWaveformDataGenerator.setWaveformDataCallback(this);
        }
        setBackgroundColor(-1);
    }

    private void validateWaveformData() {
        if (this.m_samplesPerGroup <= 0) {
            this.m_needUpdateWaveformData = true;
            cancelCurrentTask();
        } else if (calcExpectedSamplesPerGroup() != this.m_samplesPerGroup) {
            this.m_needUpdateWaveformData = true;
            cancelCurrentTask();
            invalidate();
        }
    }

    public String getAudioFilePath() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_audioFilePath;
    }

    public boolean getSingleChannelMode() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_singleChannelMode;
    }

    public long getTrimIn() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_trimIn;
    }

    public long getTrimOut() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_trimOut;
    }

    public int getWaveformColor() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_waveformColor;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        cancelCurrentTask();
        NvsWaveformDataGenerator nvsWaveformDataGenerator = this.m_waveformDataGenerator;
        if (nvsWaveformDataGenerator != null) {
            nvsWaveformDataGenerator.setWaveformDataCallback(null);
            this.m_waveformDataGenerator.release();
            this.m_waveformDataGenerator = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        byte[] bArr;
        Rect rect;
        Paint paint;
        int i;
        NvsWaveformDataGenerator nvsWaveformDataGenerator;
        super.onDraw(canvas);
        if (!isInEditMode() && this.m_audioFileDuration > 0) {
            if (this.m_needUpdateWaveformData && (nvsWaveformDataGenerator = this.m_waveformDataGenerator) != null) {
                this.m_needUpdateWaveformData = false;
                this.m_currentTaskId = nvsWaveformDataGenerator.generateWaveformData(this.m_audioFilePath, calcExpectedSamplesPerGroup(), 0L, 0L, 0);
            }
            if (this.m_samplesPerGroup <= 0 || (bArr = this.m_leftWaveformData) == null) {
                return;
            }
            int length = bArr.length / 2;
            byte[] bArr2 = this.m_rightWaveformData;
            int length2 = (bArr2 == null || this.m_singleChannelMode) ? 0 : bArr2.length / 2;
            if (length == 0) {
                return;
            }
            int width = getWidth();
            int height = getHeight();
            if (length2 != 0) {
                height /= 2;
            }
            Rect rect2 = new Rect();
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(false);
            paint2.setColor(this.m_waveformColor);
            Color.alpha(this.m_waveformColor);
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
            long j = this.m_trimIn;
            long j2 = this.m_audioFileDuration;
            int i2 = length2;
            long j3 = this.m_audioFileSampleCount;
            Rect rect3 = rect2;
            Paint paint3 = paint2;
            long j4 = (long) ((j / j2) * j3);
            long j5 = (long) (((this.m_trimOut - j) / j2) * j3);
            if (j5 == 0) {
                return;
            }
            int i3 = 0;
            while (i3 < width) {
                int i4 = (int) ((((long) ((i3 / width) * j5)) + j4) / this.m_samplesPerGroup);
                if (i4 < length) {
                    float f2 = height;
                    int i5 = i4 * 2;
                    int GetFloatWaveformDataValue = (int) ((1.0f - ((GetFloatWaveformDataValue(this.m_leftWaveformData[i5 + 1]) + 1.0f) / 2.0f)) * f2);
                    int GetFloatWaveformDataValue2 = (int) (f2 * (1.0f - ((GetFloatWaveformDataValue(this.m_leftWaveformData[i5]) + 1.0f) / 2.0f)));
                    rect = rect3;
                    rect.set(i3, GetFloatWaveformDataValue, i3 + 1, GetFloatWaveformDataValue2);
                    paint = paint3;
                    canvas.drawRect(rect, paint);
                } else {
                    rect = rect3;
                    paint = paint3;
                }
                int i6 = i2;
                if (i4 < i6) {
                    float f3 = height;
                    int i7 = i4 * 2;
                    i = length;
                    rect.set(i3, ((int) ((1.0f - ((GetFloatWaveformDataValue(this.m_rightWaveformData[i7 + 1]) + 1.0f) / 2.0f)) * f3)) + height, i3 + 1, ((int) (f3 * (1.0f - ((GetFloatWaveformDataValue(this.m_rightWaveformData[i7]) + 1.0f) / 2.0f)))) + height);
                    canvas.drawRect(rect, paint);
                } else {
                    i = length;
                }
                i3++;
                paint3 = paint;
                i2 = i6;
                rect3 = rect;
                length = i;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i3 != i) {
            validateWaveformData();
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
    public void onWaveformDataGenerationFailed(long j, String str, long j2) {
    }

    @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
    public void onWaveformDataReady(long j, String str, long j2, long j3, byte[] bArr, byte[] bArr2) {
        this.m_leftWaveformData = bArr;
        this.m_rightWaveformData = bArr2;
        this.m_samplesPerGroup = j3;
        this.m_currentTaskId = 0L;
        invalidate();
    }

    public void setAudioFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        String str2 = this.m_audioFilePath;
        if (str2 == null || !str2.equals(str)) {
            if (str == null) {
                this.m_audioFilePath = null;
                this.m_audioFileSampleCount = 0L;
            } else {
                NvsWaveformDataGenerator nvsWaveformDataGenerator = this.m_waveformDataGenerator;
                if (nvsWaveformDataGenerator == null) {
                    return;
                }
                long audioFileDuration = nvsWaveformDataGenerator.getAudioFileDuration(str);
                long audioFileSampleCount = this.m_waveformDataGenerator.getAudioFileSampleCount(str);
                if (audioFileDuration <= 0 || audioFileSampleCount <= 0) {
                    return;
                }
                this.m_audioFilePath = str;
                this.m_audioFileDuration = audioFileDuration;
                this.m_audioFileSampleCount = audioFileSampleCount;
                this.m_trimIn = 0L;
                this.m_trimOut = audioFileDuration;
                this.m_needUpdateWaveformData = true;
            }
            cancelCurrentTask();
            invalidate();
        }
    }

    public void setSingleChannelMode(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        if (z == this.m_singleChannelMode) {
            return;
        }
        this.m_singleChannelMode = z;
        invalidate();
    }

    public void setTrimIn(long j) {
        NvsUtils.checkFunctionInMainThread();
        long max = Math.max(j, 0L);
        if (max == this.m_trimIn) {
            return;
        }
        this.m_trimIn = max;
        validateWaveformData();
    }

    public void setTrimOut(long j) {
        NvsUtils.checkFunctionInMainThread();
        long min = Math.min(Math.max(j, this.m_trimIn + 1), this.m_audioFileDuration);
        if (min == this.m_trimOut) {
            return;
        }
        this.m_trimOut = min;
        validateWaveformData();
    }

    public void setWaveformColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i == this.m_waveformColor) {
            return;
        }
        this.m_waveformColor = i;
        invalidate();
    }
}
