package gov.nist.core;

import java.util.Properties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class LogWriter implements StackLogger {
    private static final String TAG = "SIP_STACK";
    private boolean mEnabled = true;

    @Override // gov.nist.core.StackLogger
    public void disableLogging() {
        this.mEnabled = false;
    }

    @Override // gov.nist.core.StackLogger
    public void enableLogging() {
        this.mEnabled = true;
    }

    @Override // gov.nist.core.StackLogger
    public int getLineCount() {
        return 0;
    }

    @Override // gov.nist.core.StackLogger
    public String getLoggerName() {
        return "Android SIP Logger";
    }

    @Override // gov.nist.core.StackLogger
    public boolean isLoggingEnabled() {
        return this.mEnabled;
    }

    @Override // gov.nist.core.StackLogger
    public boolean isLoggingEnabled(int i2) {
        return this.mEnabled;
    }

    @Override // gov.nist.core.StackLogger
    public void logDebug(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void logError(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void logError(String str, Exception exc) {
    }

    @Override // gov.nist.core.StackLogger
    public void logException(Throwable th) {
    }

    @Override // gov.nist.core.StackLogger
    public void logFatalError(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void logInfo(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void logStackTrace() {
    }

    @Override // gov.nist.core.StackLogger
    public void logStackTrace(int i2) {
    }

    @Override // gov.nist.core.StackLogger
    public void logTrace(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void logWarning(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void setBuildTimeStamp(String str) {
    }

    @Override // gov.nist.core.StackLogger
    public void setStackProperties(Properties properties) {
    }
}
