package com.android.internal.telephony.satellite.metrics;

import androidx.annotation.NonNull;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.telephony.satellite.SatelliteSessionStats;
import android.util.Log;
import com.android.internal.telephony.metrics.SatelliteStats;
import com.android.internal.telephony.satellite.DatagramDispatcher;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SessionMetricsStats {
    private static final String TAG = "SessionMetricsStats";
    private static SessionMetricsStats sInstance;
    private int mCountOfFailedOutgoingDatagram;
    private int mCountOfIncomingDatagramFailed;
    private int mCountOfSuccessfulIncomingDatagram;
    private int mCountOfSuccessfulOutgoingDatagram;
    private int mCountOfTimedOutUserMessagesWaitingForAck;
    private int mCountOfTimedOutUserMessagesWaitingForConnection;
    private long mInitializationProcessingTimeMillis;
    private int mInitializationResult;
    private boolean mIsDemoMode;
    private int mMaxNtnSignalStrengthLevel;
    private int mRadioTechnology;
    private int mSessionDurationSec;
    private long mTerminationProcessingTimeMillis;
    private int mTerminationResult;

    private static void logd(@NonNull String str) {
    }

    private SessionMetricsStats() {
        initializeSessionMetricsParam();
    }

    public static SessionMetricsStats getInstance() {
        if (sInstance == null) {
            loge("create new SessionMetricsStats.");
            sInstance = new SessionMetricsStats();
        }
        return sInstance;
    }

    public SessionMetricsStats setInitializationResult(int i) {
        logd("setInitializationResult(" + i + ")");
        this.mInitializationResult = i;
        return this;
    }

    public SessionMetricsStats setSatelliteTechnology(int i) {
        logd("setSatelliteTechnology(" + i + ")");
        this.mRadioTechnology = i;
        return this;
    }

    public SessionMetricsStats setTerminationResult(int i) {
        logd("setTerminationResult(" + i + ")");
        this.mTerminationResult = i;
        return this;
    }

    public SessionMetricsStats setInitializationProcessingTime(long j) {
        logd("setInitializationProcessingTime(" + j + ")");
        this.mInitializationProcessingTimeMillis = j;
        return this;
    }

    public SessionMetricsStats setTerminationProcessingTime(long j) {
        logd("setTerminationProcessingTime(" + j + ")");
        this.mTerminationProcessingTimeMillis = j;
        return this;
    }

    public SessionMetricsStats setSessionDurationSec(int i) {
        logd("setSessionDuration(" + i + ")");
        this.mSessionDurationSec = i;
        return this;
    }

    public SessionMetricsStats addCountOfSuccessfulOutgoingDatagram(@NonNull int i) {
        if (i == 3) {
            return this;
        }
        this.mCountOfSuccessfulOutgoingDatagram++;
        logd("addCountOfSuccessfulOutgoingDatagram: current count=" + this.mCountOfSuccessfulOutgoingDatagram);
        return this;
    }

    public SessionMetricsStats addCountOfFailedOutgoingDatagram(@NonNull int i, @NonNull int i2) {
        if (i == 3) {
            return this;
        }
        this.mCountOfFailedOutgoingDatagram++;
        logd("addCountOfFailedOutgoingDatagram: current count=" + this.mCountOfFailedOutgoingDatagram);
        if (i2 == 18) {
            addCountOfTimedOutUserMessagesWaitingForConnection(i);
        } else if (i2 == 24) {
            addCountOfTimedOutUserMessagesWaitingForAck(i);
        }
        return this;
    }

    private SessionMetricsStats addCountOfTimedOutUserMessagesWaitingForConnection(@NonNull int i) {
        if (i == 3) {
            return this;
        }
        this.mCountOfTimedOutUserMessagesWaitingForConnection++;
        logd("addCountOfTimedOutUserMessagesWaitingForConnection: current count=" + this.mCountOfTimedOutUserMessagesWaitingForConnection);
        return this;
    }

    private SessionMetricsStats addCountOfTimedOutUserMessagesWaitingForAck(@NonNull int i) {
        if (i == 3) {
            return this;
        }
        this.mCountOfTimedOutUserMessagesWaitingForAck++;
        logd("addCountOfTimedOutUserMessagesWaitingForAck: current count=" + this.mCountOfTimedOutUserMessagesWaitingForAck);
        return this;
    }

    public SessionMetricsStats addCountOfSuccessfulIncomingDatagram() {
        this.mCountOfSuccessfulIncomingDatagram++;
        logd("addCountOfSuccessfulIncomingDatagram: current count=" + this.mCountOfSuccessfulIncomingDatagram);
        return this;
    }

    public SessionMetricsStats addCountOfFailedIncomingDatagram() {
        this.mCountOfIncomingDatagramFailed++;
        logd("addCountOfFailedIncomingDatagram: current count=" + this.mCountOfIncomingDatagramFailed);
        return this;
    }

    public SessionMetricsStats setIsDemoMode(boolean z) {
        this.mIsDemoMode = z;
        logd("setIsDemoMode(" + this.mIsDemoMode + ")");
        return this;
    }

    public SessionMetricsStats updateMaxNtnSignalStrengthLevel(int i) {
        if (i > this.mMaxNtnSignalStrengthLevel) {
            this.mMaxNtnSignalStrengthLevel = i;
        }
        logd("updateMaxNtnSignalsStrength: latest signal strength=" + i + ", max signal strength=" + this.mMaxNtnSignalStrengthLevel);
        return this;
    }

    public void reportSessionMetrics() {
        SatelliteStats.SatelliteSessionParams build = new SatelliteStats.SatelliteSessionParams.Builder().setSatelliteServiceInitializationResult(this.mInitializationResult).setSatelliteTechnology(this.mRadioTechnology).setTerminationResult(this.mTerminationResult).setInitializationProcessingTime(this.mInitializationProcessingTimeMillis).setTerminationProcessingTime(this.mTerminationProcessingTimeMillis).setSessionDuration(this.mSessionDurationSec).setCountOfOutgoingDatagramSuccess(this.mCountOfSuccessfulOutgoingDatagram).setCountOfOutgoingDatagramFailed(this.mCountOfFailedOutgoingDatagram).setCountOfIncomingDatagramSuccess(this.mCountOfSuccessfulIncomingDatagram).setCountOfIncomingDatagramFailed(this.mCountOfIncomingDatagramFailed).setIsDemoMode(this.mIsDemoMode).setMaxNtnSignalStrengthLevel(this.mMaxNtnSignalStrengthLevel).build();
        logd("reportSessionMetrics: " + build.toString());
        SatelliteStats.getInstance().onSatelliteSessionMetrics(build);
        initializeSessionMetricsParam();
    }

    public void requestSatelliteSessionStats(int i, @NonNull ResultReceiver resultReceiver) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("session_stats", new SatelliteSessionStats.Builder().setCountOfSuccessfulUserMessages(this.mCountOfSuccessfulOutgoingDatagram).setCountOfUnsuccessfulUserMessages(this.mCountOfFailedOutgoingDatagram).setCountOfTimedOutUserMessagesWaitingForConnection(this.mCountOfTimedOutUserMessagesWaitingForConnection).setCountOfTimedOutUserMessagesWaitingForAck(this.mCountOfTimedOutUserMessagesWaitingForAck).setCountOfUserMessagesInQueueToBeSent(DatagramDispatcher.getInstance().getPendingUserMessagesCount()).build());
        resultReceiver.send(0, bundle);
    }

    public long getSessionInitializationProcessingTimeMillis() {
        return this.mInitializationProcessingTimeMillis;
    }

    public long getSessionTerminationProcessingTimeMillis() {
        return this.mTerminationProcessingTimeMillis;
    }

    private void initializeSessionMetricsParam() {
        this.mInitializationResult = 0;
        this.mRadioTechnology = 0;
        this.mTerminationResult = 0;
        this.mInitializationProcessingTimeMillis = 0L;
        this.mTerminationProcessingTimeMillis = 0L;
        this.mSessionDurationSec = 0;
        this.mCountOfSuccessfulOutgoingDatagram = 0;
        this.mCountOfFailedOutgoingDatagram = 0;
        this.mCountOfTimedOutUserMessagesWaitingForConnection = 0;
        this.mCountOfTimedOutUserMessagesWaitingForAck = 0;
        this.mCountOfSuccessfulIncomingDatagram = 0;
        this.mCountOfIncomingDatagramFailed = 0;
        this.mIsDemoMode = false;
        this.mMaxNtnSignalStrengthLevel = 0;
    }

    private static void loge(@NonNull String str) {
        Log.e(TAG, str);
    }
}
