package com.oplus.evolution;

import android.os.Message;
import android.os.OutcomeReceiver;
import android.os.PersistableBundle;
import android.telephony.BinderCacheManager;
import com.oplus.internal.evolution.IEvolution;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteProxy {
    public void updateWhileReConnected(BinderCacheManager<IEvolution> cache) {
    }

    public void sendSatelliteRequestRaw(byte[] data, Message result) throws EvolutionException {
    }

    public void sendFactoryRequestRaw(byte[] data, Message result) throws EvolutionException {
    }

    public boolean registerStatelliteCallback(Executor executor, SatelliteCallback callback) throws EvolutionException {
        return false;
    }

    public boolean unregisterSatelliteCallback() throws EvolutionException {
        return false;
    }

    public boolean setSatelliteReadyCallback(SatelliteReadyCallback callback) throws EvolutionException {
        return false;
    }

    public boolean removeSatelliteReadyCallback() throws EvolutionException {
        return false;
    }

    public void setSatelliteEnable(int satelliteMode, boolean enable) throws EvolutionException {
    }

    public boolean isSatelliteEnable() throws EvolutionException {
        return false;
    }

    public int getSatelliteMode() throws EvolutionException {
        return 0;
    }

    public void setSatelliteActiveSlotId(int slotId) throws EvolutionException {
    }

    public void resetSatelliteLocation() throws EvolutionException {
    }

    public void setSatellitePower(boolean on) throws EvolutionException {
    }

    public void requestSatelliteSearchNetwork() throws EvolutionException {
    }

    public void stopSatelliteSearchNetwork() throws EvolutionException {
    }

    public boolean isSatelliteSupport() throws EvolutionException {
        return false;
    }

    public boolean isSatelliteInCall() throws EvolutionException {
        return false;
    }

    public boolean isSatelliteInSms() throws EvolutionException {
        return false;
    }

    public SatelliteSignalStrength getSatelliteSignalStrength() throws EvolutionException {
        return null;
    }

    public SatelliteServiceState getSatelliteServiceState() throws EvolutionException {
        return null;
    }

    public int getAudioAntennaType() throws EvolutionException {
        return 0;
    }

    public void setAudioAntennaType(int type) throws EvolutionException {
    }

    public void requestSetPriorArfcns(String arfcns, Message result) throws EvolutionException {
    }

    public boolean isRsmcEnabled() {
        return false;
    }

    public boolean setRsmcEnabled(boolean enabled) {
        return false;
    }

    public int getRsmcOperator() {
        return 0;
    }

    public void setRsmcOperator(int opr) {
    }

    public void requestRsmcUpdateEphemeris() {
    }

    public void requestRsmcKeyAuthResult(int operator, int param, Executor executor, OutcomeReceiver<RsmcKeyAuthResult, EvolutionException> callback) throws EvolutionException {
    }

    public void startRsmcService(Executor executor, OutcomeReceiver<Boolean, EvolutionException> callback) throws EvolutionException {
    }

    public void stopRsmcService(Executor executor, OutcomeReceiver<Boolean, EvolutionException> callback) throws EvolutionException {
    }

    public RsmcProductCapability queryRsmcProductCapability() {
        return null;
    }

    public RsmcAllowQueryResult queryRsmcAllowedSendState(int operator, int param) {
        return null;
    }

    public RsmcAllowQueryResult queryRsmcAllowedReceiveState(int operator, int param) {
        return null;
    }

    public void sendRsmcMessage(int operator, RsmcMessage message, Executor executor, OutcomeReceiver<Integer, EvolutionException> callback) throws EvolutionException {
    }

    public void receiveRsmcMessage(int operator, int idx, int param, Executor executor, OutcomeReceiver<Integer, EvolutionException> callback) throws EvolutionException {
    }

    public void syncRsmcMessageWhenOnline(int operator, int param, Executor executor, OutcomeReceiver<Integer, EvolutionException> callback) throws EvolutionException {
    }

    public int getCurrentTemperature(int type) throws EvolutionException {
        return 0;
    }

    public void notifyOperateStatus(int operate) throws EvolutionException {
    }

    public boolean setSmcCallback(SatelliteRsmcClientCallback cb) throws EvolutionException {
        return false;
    }

    public void querySmcState() throws EvolutionException {
    }

    public boolean removeSmcCallback() throws EvolutionException {
        return false;
    }

    public void writeRsmcFile(int pathType, int len, byte[] data) throws EvolutionException {
    }

    public void readRsmcFile(int pathType) throws EvolutionException {
    }

    public void sendSmcData(int type, int len, byte[] val) throws EvolutionException {
    }

    public PersistableBundle getSatelliteConfig() throws EvolutionException {
        return null;
    }
}
