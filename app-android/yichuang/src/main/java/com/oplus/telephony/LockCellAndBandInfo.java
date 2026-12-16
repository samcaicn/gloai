package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class LockCellAndBandInfo {
    public int arfcn;
    public int bandindication;
    public int cellId;
    public int enableChannelLock;
    public int enableGsm1900;
    public boolean enforce;
    public int lockMode;
    public int notStoreInNv;
    public int rat;
    public int scs;

    public LockCellAndBandInfo() {
        this.enableChannelLock = 1;
        this.rat = 0;
        this.bandindication = 0;
        this.arfcn = 0;
        this.cellId = 0;
        this.lockMode = 0;
        this.notStoreInNv = 1;
        this.scs = 0;
        this.enableGsm1900 = 0;
        this.enforce = false;
    }

    public LockCellAndBandInfo(int enableChannelLock, int rat, int bandindication, int arfcn, int cellId, int lockMode, int notStoreInNv) {
        this.enableChannelLock = enableChannelLock;
        this.rat = rat;
        this.bandindication = bandindication;
        this.arfcn = arfcn;
        this.cellId = cellId;
        this.lockMode = lockMode;
        this.notStoreInNv = notStoreInNv;
        this.scs = 0;
        this.enableGsm1900 = 0;
        this.enforce = false;
    }

    public LockCellAndBandInfo(int enableChannelLock, int rat, int bandindication, int arfcn, int cellId, int lockMode, int notStoreInNv, int enableGsm1900, int scs, boolean force) {
        this.enableChannelLock = enableChannelLock;
        this.rat = rat;
        this.bandindication = bandindication;
        this.arfcn = arfcn;
        this.cellId = cellId;
        this.lockMode = lockMode;
        this.notStoreInNv = notStoreInNv;
        this.enableGsm1900 = enableGsm1900;
        this.scs = scs;
        this.enforce = this.enforce;
    }

    public int getEnableChannelLock() {
        return this.enableChannelLock;
    }

    public int getRat() {
        return this.rat;
    }

    public int getBandindication() {
        return this.bandindication;
    }

    public int getArfcn() {
        return this.arfcn;
    }

    public int getCellId() {
        return this.cellId;
    }

    public int getLockMode() {
        return this.lockMode;
    }

    public int getNotStoreInNv() {
        return this.notStoreInNv;
    }

    public boolean getEnforce() {
        return this.enforce;
    }

    public int getScs() {
        return this.scs;
    }

    public int getEnableGsm1900() {
        return this.enableGsm1900;
    }

    public void setEnableGsm1900(int enableGsm1900) {
        this.enableGsm1900 = enableGsm1900;
    }

    public void setScs(int scs) {
        this.scs = scs;
    }

    public boolean setEnforce(boolean enforce) {
        this.enforce = enforce;
        return enforce;
    }

    public void setEnableChannelLock(int enableChannelLock) {
        this.enableChannelLock = enableChannelLock;
    }

    public void setRat(int rat) {
        this.rat = rat;
    }

    public void setBandindication(int bandindication) {
        this.bandindication = bandindication;
    }

    public void setArfcn(int arfcn) {
        this.arfcn = arfcn;
    }

    public void setCellId(int cellId) {
        this.cellId = cellId;
    }

    public void setLockMode(int lockMode) {
        this.lockMode = lockMode;
    }

    public void setNotStoreInNv(int notStoreInNv) {
        this.notStoreInNv = notStoreInNv;
    }

    public String toString() {
        return "[" + this.enableChannelLock + " " + this.rat + " " + this.bandindication + " " + this.arfcn + " " + this.cellId + " " + this.lockMode + " " + this.notStoreInNv + "]";
    }
}
