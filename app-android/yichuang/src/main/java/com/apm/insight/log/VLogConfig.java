package com.apm.insight.log;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class VLogConfig {
    private String bufferDirPath;
    private boolean compress;
    private Context context;
    private boolean encrypt;
    private int level;
    private String logDirPath;
    private int logFileExpDays;
    private boolean mainThreadSpeedUp;
    private int maxDirSize;
    private boolean offloadMainThreadWrite;
    private int perSize;
    private String pubKey;
    private float subProcessMaxDirSizeRatio;

    private VLogConfig() {
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public int getLogFileExpDays() {
        return this.logFileExpDays;
    }

    public void setLogFileExpDays(int i) {
        this.logFileExpDays = i;
    }

    public int getMaxDirSize() {
        return this.maxDirSize;
    }

    public void setMaxDirSize(int i) {
        this.maxDirSize = i;
    }

    public void setSubProcessMaxDirSizeRatio(float f) {
        this.subProcessMaxDirSizeRatio = f;
    }

    public float getSubProcessMaxDirSizeRatio() {
        return this.subProcessMaxDirSizeRatio;
    }

    public int getPerSize() {
        return this.perSize;
    }

    public void setPerSize(int i) {
        this.perSize = i;
    }

    public String getBufferDirPath() {
        return this.bufferDirPath;
    }

    public void setBufferDirPath(String str) {
        this.bufferDirPath = str;
    }

    public String getLogDirPath() {
        return this.logDirPath;
    }

    public void setLogDirPath(String str) {
        this.logDirPath = str;
    }

    public boolean isCompress() {
        return this.compress;
    }

    public void setCompress(boolean z) {
        this.compress = z;
    }

    public boolean isEncrypt() {
        return this.encrypt;
    }

    public void setEncrypt(boolean z) {
        this.encrypt = z;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public String getPubKey() {
        return this.pubKey;
    }

    public void setPubKey(String str) {
        this.pubKey = str;
    }

    public boolean isMainThreadSpeedUp() {
        return this.mainThreadSpeedUp;
    }

    public void setMainThreadSpeedUp(boolean z) {
        this.mainThreadSpeedUp = z;
    }

    public void setOffloadMainThreadWrite(boolean z) {
        this.offloadMainThreadWrite = z;
    }

    public boolean isOffloadMainThreadWrite() {
        return this.offloadMainThreadWrite;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Builder {
        private String bufferDirPath;
        private boolean compress;
        private Context context;
        private boolean encrypt;
        private int level;
        private String logDirPath;
        private int logFileExpDays;
        private boolean mainThreadSpeedUp;
        private int maxDirSize;
        private boolean offloadMainThreadWrite;
        private int perSize;
        private String pubKey;
        private float subProcessMaxDirSizeRatio;

        public Builder(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.logFileExpDays = 14;
            this.maxDirSize = 20971520;
            this.subProcessMaxDirSizeRatio = 0.1f;
            this.perSize = 2097152;
            this.compress = true;
            this.encrypt = true;
            this.level = 2;
            this.pubKey = "44817d17adcfd1bc735c022b368acfe0465c4bdbc5c77ca8efd6b578dad1177a65f83813d3f3da839778719efbb83d982737c55597b1a074f105d828a8163b42";
            this.mainThreadSpeedUp = true;
            this.offloadMainThreadWrite = false;
            if (context2 == null) {
                throw new RuntimeException("context must not be null");
            }
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            this.context = ZeusTransformUtils.wrapperContext(context3 != null ? context3 : context2, "com.byted.broadcast.lite");
        }

        public Builder setLogFileExpDays(int i) {
            this.logFileExpDays = i;
            return this;
        }

        public Builder setMaxDirSize(int i) {
            this.maxDirSize = i;
            return this;
        }

        public Builder setSubProcessMaxDirSizeRatio(float f) {
            this.subProcessMaxDirSizeRatio = f;
            return this;
        }

        public Builder setPerSize(int i) {
            this.perSize = i;
            return this;
        }

        public Builder setBufferDirPath(String str) {
            this.bufferDirPath = str;
            return this;
        }

        public Builder setLogDirPath(String str) {
            this.logDirPath = str;
            return this;
        }

        public Builder setCompress(boolean z) {
            this.compress = z;
            return this;
        }

        public Builder setEncrypt(boolean z) {
            this.encrypt = z;
            return this;
        }

        public Builder setLevel(int i) {
            this.level = i;
            return this;
        }

        public Builder setPubKey(String str) {
            this.pubKey = str;
            return this;
        }

        public Builder setMainThreadSpeedUp(boolean z) {
            this.mainThreadSpeedUp = z;
            return this;
        }

        public Builder setOffloadMainThreadWrite(boolean z) {
            this.offloadMainThreadWrite = z;
            return this;
        }

        public VLogConfig build() {
            VLogConfig vLogConfig = new VLogConfig();
            vLogConfig.setContext(this.context);
            vLogConfig.setLogFileExpDays(this.logFileExpDays);
            vLogConfig.setMaxDirSize(this.maxDirSize);
            vLogConfig.setSubProcessMaxDirSizeRatio(this.subProcessMaxDirSizeRatio);
            vLogConfig.setPerSize(this.perSize);
            vLogConfig.setBufferDirPath(TextUtils.isEmpty(this.bufferDirPath) ? c.d(this.context) : this.bufferDirPath);
            vLogConfig.setLogDirPath(TextUtils.isEmpty(this.logDirPath) ? c.c(this.context).getAbsolutePath() : this.logDirPath);
            vLogConfig.setCompress(this.compress);
            vLogConfig.setEncrypt(this.encrypt);
            vLogConfig.setLevel(this.level);
            vLogConfig.setPubKey(this.pubKey);
            vLogConfig.setMainThreadSpeedUp(this.mainThreadSpeedUp);
            vLogConfig.setOffloadMainThreadWrite(this.offloadMainThreadWrite);
            return vLogConfig;
        }
    }
}
