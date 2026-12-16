package com.oplus.telephony;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class EfsItems {
    static final String LOG_TAG = "EfsItems";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nr5gRrcPciLockInfo {
        public short mBand;
        public int mFrequency;
        public int mPci;
        public short mScs;

        public Nr5gRrcPciLockInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mPci = byteBuffer.getInt();
            this.mFrequency = byteBuffer.getInt();
            this.mScs = byteBuffer.getShort();
            this.mBand = byteBuffer.getShort();
        }

        public Nr5gRrcPciLockInfo(int pci, int frequency, short scs, short band) {
            this.mPci = pci;
            this.mFrequency = frequency;
            this.mScs = scs;
            this.mBand = band;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(12);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mPci);
            byteBuffer.putInt(this.mFrequency);
            byteBuffer.putShort(this.mScs);
            byteBuffer.putShort(this.mBand);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class SaBandInfo {
        public int mN25Band;
        public int mN2Band;
        public int mN41Band;
        public int mN66N71Band;

        public SaBandInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mN2Band = byteBuffer.getInt();
            this.mN41Band = byteBuffer.getInt();
            this.mN66N71Band = byteBuffer.getInt();
            this.mN25Band = byteBuffer.getInt();
        }

        public SaBandInfo(int n2Band, int n41Band, int n66N71Band, int n25Band) {
            this.mN2Band = n2Band;
            this.mN41Band = n41Band;
            this.mN66N71Band = n66N71Band;
            this.mN25Band = n25Band;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(64);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            Log.d(EfsItems.LOG_TAG, "SaBandInfo byteBuffer= " + byteBuffer.array());
            if (this.mN2Band != -1) {
                byteBuffer.putInt(0, this.mN2Band);
            }
            if (this.mN41Band != -1) {
                byteBuffer.putInt(5, this.mN41Band);
            }
            if (this.mN66N71Band != -1) {
                byteBuffer.putInt(8, this.mN66N71Band);
            }
            if (this.mN25Band != -1) {
                byteBuffer.putInt(3, this.mN25Band);
            }
            Log.d(EfsItems.LOG_TAG, "SaBandInfo= " + Arrays.toString(byteBuffer.array()));
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NSABandInfo {
        public int mNSA258Band;

        public NSABandInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNSA258Band = byteBuffer.getInt();
        }

        public NSABandInfo(int nsa258Band) {
            this.mNSA258Band = nsa258Band;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(64);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(32, this.mNSA258Band);
            Log.d(EfsItems.LOG_TAG, "NSABandInfo= " + Arrays.toString(byteBuffer.array()));
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class DSSBandInfo {
        public byte mDSSBand;

        public DSSBandInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mDSSBand = byteBuffer.get();
        }

        public DSSBandInfo(byte dssBand) {
            this.mDSSBand = dssBand;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mDSSBand);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NRCAInfo {
        public byte mNRCAInfo;

        public NRCAInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNRCAInfo = byteBuffer.get();
        }

        public NRCAInfo(byte nrcaInfo) {
            this.mNRCAInfo = nrcaInfo;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mNRCAInfo);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NRCARatScanInfo {
        public byte mNRCAValue;
        public byte mSetNRCAOrderValue1;
        public byte mSetNRCAOrderValue2;
        public byte mSetNRCAOrderValue3;
        public byte mSetNRCAOrderValue4;

        public NRCARatScanInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNRCAValue = byteBuffer.get();
            this.mSetNRCAOrderValue1 = byteBuffer.get();
            this.mSetNRCAOrderValue2 = byteBuffer.get();
            this.mSetNRCAOrderValue3 = byteBuffer.get();
            this.mSetNRCAOrderValue4 = byteBuffer.get();
        }

        public NRCARatScanInfo(byte nrcaValue, byte nrcaOrder1, byte nrcaOrder2, byte nrcaOrder3, byte nrcaOrder4) {
            this.mNRCAValue = nrcaValue;
            this.mSetNRCAOrderValue1 = nrcaOrder1;
            this.mSetNRCAOrderValue2 = nrcaOrder2;
            this.mSetNRCAOrderValue3 = nrcaOrder3;
            this.mSetNRCAOrderValue4 = nrcaOrder4;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(5);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(0, this.mNRCAValue);
            byteBuffer.put(1, this.mSetNRCAOrderValue1);
            byteBuffer.put(2, this.mSetNRCAOrderValue2);
            byteBuffer.put(3, this.mSetNRCAOrderValue3);
            byteBuffer.put(4, this.mSetNRCAOrderValue4);
            Log.d(EfsItems.LOG_TAG, "NRCARatScanInfo= " + Arrays.toString(byteBuffer.array()));
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class TFNRCAInfo {
        public byte mMutileSimValue;
        public byte mSetNRCANSAValue;
        public byte mSetNRCASAValue;
        public byte mSingleSimValue;

        public TFNRCAInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mSingleSimValue = byteBuffer.get();
            this.mMutileSimValue = byteBuffer.get();
            this.mSetNRCASAValue = byteBuffer.get();
            this.mSetNRCANSAValue = byteBuffer.get();
        }

        public TFNRCAInfo(byte singleSimValue, byte mutileSimValue, byte setNRCASAValue, byte setNRCANSAValue) {
            this.mSingleSimValue = singleSimValue;
            this.mMutileSimValue = mutileSimValue;
            this.mSetNRCASAValue = setNRCASAValue;
            this.mSetNRCANSAValue = setNRCANSAValue;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(0, this.mSingleSimValue);
            byteBuffer.put(1, this.mMutileSimValue);
            byteBuffer.put(2, this.mSetNRCASAValue);
            byteBuffer.put(3, this.mSetNRCANSAValue);
            Log.d(EfsItems.LOG_TAG, "TFNRCAInfo= " + Arrays.toString(byteBuffer.array()));
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NonNRCARatScanInfo {
        public byte mNonNRCAValue;
        public byte mSetNonNRCAOrderValue1;
        public byte mSetNonNRCAOrderValue2;
        public byte mSetNonNRCAOrderValue3;
        public byte mSetNonNRCAOrderValue4;

        public NonNRCARatScanInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNonNRCAValue = byteBuffer.get();
            this.mSetNonNRCAOrderValue1 = byteBuffer.get();
            this.mSetNonNRCAOrderValue2 = byteBuffer.get();
            this.mSetNonNRCAOrderValue3 = byteBuffer.get();
            this.mSetNonNRCAOrderValue4 = byteBuffer.get();
        }

        public NonNRCARatScanInfo(byte nonNrcaValue, byte nonNrcaOrder1, byte nonNrcaOrder2, byte nonNrcaOrder3, byte nonNrcaOrder4) {
            this.mNonNRCAValue = nonNrcaValue;
            this.mSetNonNRCAOrderValue1 = nonNrcaOrder1;
            this.mSetNonNRCAOrderValue2 = nonNrcaOrder2;
            this.mSetNonNRCAOrderValue3 = nonNrcaOrder3;
            this.mSetNonNRCAOrderValue4 = nonNrcaOrder4;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(5);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(0, this.mNonNRCAValue);
            byteBuffer.put(1, this.mSetNonNRCAOrderValue1);
            byteBuffer.put(2, this.mSetNonNRCAOrderValue2);
            byteBuffer.put(3, this.mSetNonNRCAOrderValue3);
            byteBuffer.put(4, this.mSetNonNRCAOrderValue4);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GrrCsfbFilterArfcn {
        public short mArfcn;

        public GrrCsfbFilterArfcn(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mArfcn = byteBuffer.getShort();
        }

        public GrrCsfbFilterArfcn(short arfcn) {
            this.mArfcn = arfcn;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mArfcn);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GrrCellLockList {
        public short mArfcn;

        public GrrCellLockList(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mArfcn = byteBuffer.getShort();
        }

        public GrrCellLockList(short arfcn) {
            this.mArfcn = arfcn;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mArfcn);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GeranGrrGeranFakeBsWeight {
        public int mWeight;

        public GeranGrrGeranFakeBsWeight(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mWeight = byteBuffer.getInt();
        }

        public GeranGrrGeranFakeBsWeight(int weight) {
            this.mWeight = weight;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mWeight);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nr5gRrcCapLteUlCaControl {
        public byte mFlag;

        public Nr5gRrcCapLteUlCaControl(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mFlag = byteBuffer.get();
        }

        public Nr5gRrcCapLteUlCaControl(byte flag) {
            this.mFlag = flag;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mFlag);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteRrcCellLockList {
        private final int MAX_CELL_LIST = 30;
        public int mEarfcn;
        public int mNums;
        public int mPci;

        public LteRrcCellLockList(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNums = byteBuffer.getInt();
            this.mPci = byteBuffer.getInt();
            this.mEarfcn = byteBuffer.getInt();
        }

        public LteRrcCellLockList(int nums, int pci, int earfcn) {
            this.mNums = nums;
            this.mPci = pci;
            this.mEarfcn = earfcn;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(244);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mNums);
            byteBuffer.putInt(this.mPci);
            byteBuffer.putInt(this.mEarfcn);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteMl1RxSelect {
        public byte mCcIndex;

        public LteMl1RxSelect(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mCcIndex = byteBuffer.get();
        }

        public LteMl1RxSelect(byte ccIndex) {
            this.mCcIndex = ccIndex;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mCcIndex);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class MmodeDownGradeSa {
        public byte mMode;

        public MmodeDownGradeSa(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mMode = byteBuffer.get();
        }

        public MmodeDownGradeSa(byte mode) {
            this.mMode = mode;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mMode);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteBsrTimerConfig {
        public int mBsr_max_timer;
        public int mBsr_timer;
        public int mItem0;
        public int mItem1;
        public int mItem3;
        public int mItem5;
        public int mNext_lte_scan;
        public byte[] mRemainingtBytes;
        public short mValid_count;
        public short mVersion;

        public LteBsrTimerConfig(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mVersion = byteBuffer.getShort();
            this.mValid_count = byteBuffer.getShort();
            this.mItem0 = byteBuffer.getInt();
            this.mItem1 = byteBuffer.getInt();
            this.mNext_lte_scan = byteBuffer.getInt();
            this.mItem3 = byteBuffer.getInt();
            this.mBsr_max_timer = byteBuffer.getInt();
            this.mItem5 = byteBuffer.getInt();
            this.mBsr_timer = byteBuffer.getInt();
            this.mRemainingtBytes = new byte[byteBuffer.remaining()];
            byteBuffer.get(this.mRemainingtBytes);
        }

        public LteBsrTimerConfig(short version, short valid_count, int item0, int item1, int next_lte_scan, int item3, int bsr_max_timer, int item5, int bsr_timer, byte[] remainingtBytes) {
            this.mVersion = version;
            this.mValid_count = valid_count;
            this.mItem0 = item0;
            this.mItem1 = item1;
            this.mNext_lte_scan = next_lte_scan;
            this.mItem3 = item3;
            this.mBsr_max_timer = bsr_max_timer;
            this.mItem5 = item5;
            this.mBsr_timer = bsr_timer;
            this.mRemainingtBytes = Arrays.copyOf(remainingtBytes, remainingtBytes.length);
        }

        public LteBsrTimerConfig(LteBsrTimerConfig s) {
            copyFrom(s);
        }

        private void copyFrom(LteBsrTimerConfig s) {
            this.mVersion = s.mVersion;
            this.mValid_count = s.mValid_count;
            this.mItem0 = s.mItem0;
            this.mItem1 = s.mItem1;
            this.mNext_lte_scan = s.mNext_lte_scan;
            this.mItem3 = s.mItem3;
            this.mBsr_max_timer = s.mBsr_max_timer;
            this.mItem5 = s.mItem5;
            this.mBsr_timer = s.mBsr_timer;
            this.mRemainingtBytes = Arrays.copyOf(s.mRemainingtBytes, s.mRemainingtBytes.length);
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mRemainingtBytes.length + 32);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mVersion);
            byteBuffer.putShort(this.mValid_count);
            byteBuffer.putInt(this.mItem0);
            byteBuffer.putInt(this.mItem1);
            byteBuffer.putInt(this.mNext_lte_scan);
            byteBuffer.putInt(this.mItem3);
            byteBuffer.putInt(this.mBsr_max_timer);
            byteBuffer.putInt(this.mItem5);
            byteBuffer.putInt(this.mBsr_timer);
            byteBuffer.put(this.mRemainingtBytes);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteBandPref {
        byte[] mLteBandPref;

        public LteBandPref(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mLteBandPref = byteBuffer.array();
        }

        public byte[] toByteArray() {
            return this.mLteBandPref;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteRoamingSettings {
        short mEnable;

        public LteRoamingSettings(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnable = byteBuffer.getShort();
        }

        public LteRoamingSettings(short enable) {
            this.mEnable = enable;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mEnable);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class ModemPc2WhiteList {
        Byte mEnable;

        public ModemPc2WhiteList(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnable = Byte.valueOf(byteBuffer.get());
        }

        public ModemPc2WhiteList(byte enable) {
            this.mEnable = Byte.valueOf(enable);
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnable.byteValue());
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Lte44MimoSetting {
        byte[] mLte44Mimo;

        public Lte44MimoSetting(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mLte44Mimo = byteBuffer.array();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mLte44Mimo.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mLte44Mimo);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteFeatureEnableSetting {
        byte[] mEnableBytes;

        public LteFeatureEnableSetting(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnableBytes = byteBuffer.array();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mEnableBytes.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnableBytes);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteFeatureDisableSetting {
        byte[] mDisableBytes;

        public LteFeatureDisableSetting(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mDisableBytes = byteBuffer.array();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mDisableBytes.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mDisableBytes);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class CellRestrictOptParams {
        byte[] mCellRestrictOptParams;

        public CellRestrictOptParams(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mCellRestrictOptParams = byteBuffer.array();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mCellRestrictOptParams.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mCellRestrictOptParams);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NasT3402 {
        int mNasT3402;

        public NasT3402(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNasT3402 = byteBuffer.getInt();
        }

        public NasT3402(int t3402) {
            this.mNasT3402 = t3402;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mNasT3402);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class OemMcfgItem {
        public byte mOemMcfgLoggerEnable;
        public byte mOemMcfgRecyclePartitionRam;
        public byte mOemMcfgUpdateFlag;

        public OemMcfgItem(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mOemMcfgUpdateFlag = byteBuffer.get();
            this.mOemMcfgLoggerEnable = byteBuffer.get();
            this.mOemMcfgRecyclePartitionRam = byteBuffer.get();
        }

        public OemMcfgItem(byte oemMcfgUpdateFlag, byte oemMcfgLoggerEnable, byte oemMcfgRecyclePartitionRam) {
            this.mOemMcfgUpdateFlag = oemMcfgUpdateFlag;
            this.mOemMcfgLoggerEnable = oemMcfgLoggerEnable;
            this.mOemMcfgRecyclePartitionRam = oemMcfgRecyclePartitionRam;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(3);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mOemMcfgUpdateFlag);
            byteBuffer.put(this.mOemMcfgLoggerEnable);
            byteBuffer.put(this.mOemMcfgRecyclePartitionRam);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class HangupEnabled {
        public byte mHangupEnabled;

        public HangupEnabled(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mHangupEnabled = byteBuffer.get();
        }

        public HangupEnabled(byte hangupEnabled) {
            this.mHangupEnabled = hangupEnabled;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mHangupEnabled);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class PsActiveDuration {
        public short mPsActiveDuration;

        public PsActiveDuration(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mPsActiveDuration = byteBuffer.getShort();
        }

        public PsActiveDuration(short psActiveDuration) {
            this.mPsActiveDuration = psActiveDuration;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mPsActiveDuration);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class PsDormancy {
        public short mPsDormancy;

        public PsDormancy(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mPsDormancy = byteBuffer.getShort();
        }

        public PsDormancy(short psDormancy) {
            this.mPsDormancy = psDormancy;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mPsDormancy);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class MaxScanTime {
        public short mMaxScanTime;

        public MaxScanTime(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mMaxScanTime = byteBuffer.getShort();
        }

        public MaxScanTime(short maxScanTime) {
            this.mMaxScanTime = maxScanTime;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mMaxScanTime);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class CustomScanEnabled {
        public byte mCustomScanEnabled;

        public CustomScanEnabled(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mCustomScanEnabled = byteBuffer.get();
        }

        public CustomScanEnabled(byte customScanEnabled) {
            this.mCustomScanEnabled = customScanEnabled;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mCustomScanEnabled);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteHdrScanInterval {
        public short mLteHdrScanInterval;

        public LteHdrScanInterval(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mLteHdrScanInterval = byteBuffer.getShort();
        }

        public LteHdrScanInterval(short lteHdrScanInterval) {
            this.mLteHdrScanInterval = lteHdrScanInterval;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mLteHdrScanInterval);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Cdma1xAdvanceCapability {
        public byte mEnabled;

        public Cdma1xAdvanceCapability(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnabled = byteBuffer.get();
        }

        public Cdma1xAdvanceCapability(byte enabled) {
            this.mEnabled = enabled;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnabled);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class PubkeyIndex {
        Byte mIndex;

        public PubkeyIndex(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mIndex = Byte.valueOf(byteBuffer.get());
        }

        public PubkeyIndex(byte index) {
            this.mIndex = Byte.valueOf(index);
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mIndex.byteValue());
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsCgpsMeGnssConfig {
        public int mValue;

        public GpsCgpsMeGnssConfig(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getInt();
        }

        public GpsCgpsMeGnssConfig(int value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsCgpsPeGnssNvVehicleDrTimeout {
        public int mValue;

        public GpsCgpsPeGnssNvVehicleDrTimeout(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getInt();
        }

        public GpsCgpsPeGnssNvVehicleDrTimeout(int value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsCgpsSmGnssLmHepeThresholdDrFixes {
        public int mValue;

        public GpsCgpsSmGnssLmHepeThresholdDrFixes(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getInt();
        }

        public GpsCgpsSmGnssLmHepeThresholdDrFixes(int value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsCgpsMeGnssMeForcedMbEngagementConfig {
        public short mValue;

        public GpsCgpsMeGnssMeForcedMbEngagementConfig(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getShort();
        }

        public GpsCgpsMeGnssMeForcedMbEngagementConfig(short value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsCgpsMeGnssMultibandConfiguration {
        public int mValue;

        public GpsCgpsMeGnssMultibandConfiguration(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getInt();
        }

        public GpsCgpsMeGnssMultibandConfiguration(int value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsCgpsMeGnssPowerOptimizationControl {
        public byte mValue;
        public byte mVersion;

        public GpsCgpsMeGnssPowerOptimizationControl(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mVersion = byteBuffer.get();
            this.mValue = byteBuffer.get();
        }

        public GpsCgpsMeGnssPowerOptimizationControl(byte version, byte powerOptimization) {
            this.mVersion = version;
            this.mValue = powerOptimization;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mVersion);
            byteBuffer.put(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class UeUsageSettingConfg {
        public int mValue;

        public UeUsageSettingConfg(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getInt();
        }

        public UeUsageSettingConfg(int value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(4);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NRCATTValueInfo {
        public byte mSetNRCAValue1;
        public byte mSetNRCAValue2;
        public byte mSetNRCAValue3;

        public NRCATTValueInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mSetNRCAValue1 = byteBuffer.get();
            this.mSetNRCAValue2 = byteBuffer.get();
            this.mSetNRCAValue3 = byteBuffer.get();
        }

        public NRCATTValueInfo(byte ttValue1, byte ttValue2, byte ttValue3) {
            this.mSetNRCAValue1 = ttValue1;
            this.mSetNRCAValue2 = ttValue2;
            this.mSetNRCAValue3 = ttValue3;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(3);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(0, this.mSetNRCAValue1);
            byteBuffer.put(1, this.mSetNRCAValue2);
            byteBuffer.put(2, this.mSetNRCAValue3);
            Log.d(EfsItems.LOG_TAG, "NRCATTValueInfo= " + Arrays.toString(byteBuffer.array()));
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NRCAFFValueInfo {
        public byte mSetNRCAValue1;
        public byte mSetNRCAValue2;

        public NRCAFFValueInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mSetNRCAValue1 = byteBuffer.get();
            this.mSetNRCAValue2 = byteBuffer.get();
        }

        public NRCAFFValueInfo(byte ttValue1, byte ttValue2) {
            this.mSetNRCAValue1 = ttValue1;
            this.mSetNRCAValue2 = ttValue2;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(0, this.mSetNRCAValue1);
            byteBuffer.put(1, this.mSetNRCAValue2);
            Log.d(EfsItems.LOG_TAG, "NRCAFFValueInfo= " + Arrays.toString(byteBuffer.array()));
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class ImsServiceEnablementConfig {
        public byte mAutoConfigEnabled;
        public int mCallModePref;
        public int mCallModePrefRoam;
        public byte mDanEnabled;
        public byte mImsServiceEnabled;
        public byte mMobileDataEnabled;
        public byte mMwiEnabled;
        public byte mPresenceEnabled;
        public byte mRcsMessagingEnabled;
        public byte[] mReservedBytes;
        public byte mRttEnabled;
        public int mServicesMaskEnabledbyNetwork;
        public byte mSmsEnabled;
        public byte mUssdEnabled;
        public byte mUtEnabled;
        public byte mVersion;
        public byte mVideoTelephonyEnabled;
        public byte mVoLTEEnabled;
        public byte mWifiCallingEnabled;
        public byte mWifiCallingEnabledinRoaming;
        public byte[] mWifiProvisioningID;
        public byte mXdmClientEnabled;

        public ImsServiceEnablementConfig(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mVersion = byteBuffer.get();
            this.mVoLTEEnabled = byteBuffer.get();
            this.mVideoTelephonyEnabled = byteBuffer.get();
            this.mMobileDataEnabled = byteBuffer.get();
            this.mServicesMaskEnabledbyNetwork = byteBuffer.getInt();
            this.mWifiCallingEnabled = byteBuffer.get();
            this.mCallModePref = byteBuffer.getInt();
            this.mWifiCallingEnabledinRoaming = byteBuffer.get();
            this.mWifiProvisioningID = new byte[20];
            byteBuffer.get(this.mWifiProvisioningID);
            this.mImsServiceEnabled = byteBuffer.get();
            this.mUtEnabled = byteBuffer.get();
            this.mSmsEnabled = byteBuffer.get();
            this.mDanEnabled = byteBuffer.get();
            this.mUssdEnabled = byteBuffer.get();
            this.mMwiEnabled = byteBuffer.get();
            this.mPresenceEnabled = byteBuffer.get();
            this.mAutoConfigEnabled = byteBuffer.get();
            this.mXdmClientEnabled = byteBuffer.get();
            this.mRcsMessagingEnabled = byteBuffer.get();
            this.mCallModePrefRoam = byteBuffer.getInt();
            this.mRttEnabled = byteBuffer.get();
            this.mReservedBytes = new byte[byteBuffer.remaining()];
            byteBuffer.get(this.mReservedBytes);
        }

        public ImsServiceEnablementConfig(byte version, byte voLTEenabled, byte videoTelephonyEnabled, byte mobileDataEnabled, int servicesMaskEnabledbyNetwork, byte wifiCallingEnabled, int callModePref, byte wifiCallingEnabledinRoaming, byte[] wifiProvisioningID, byte imsServiceEnabled, byte utEnabled, byte smsEnabled, byte danEnabled, byte ussdEnabled, byte mwiEnabled, byte presenceEnabled, byte autoConfigEnabled, byte xdmClientEnabled, byte rcsMessagingEnabled, int callModePrefRoam, byte rttEnabled, byte[] reservedBytes) {
            this.mVersion = version;
            this.mVoLTEEnabled = voLTEenabled;
            this.mVideoTelephonyEnabled = videoTelephonyEnabled;
            this.mMobileDataEnabled = mobileDataEnabled;
            this.mServicesMaskEnabledbyNetwork = servicesMaskEnabledbyNetwork;
            this.mWifiCallingEnabled = wifiCallingEnabled;
            this.mCallModePref = callModePref;
            this.mWifiCallingEnabledinRoaming = wifiCallingEnabledinRoaming;
            this.mWifiProvisioningID = wifiProvisioningID;
            this.mImsServiceEnabled = imsServiceEnabled;
            this.mUtEnabled = utEnabled;
            this.mSmsEnabled = smsEnabled;
            this.mDanEnabled = danEnabled;
            this.mUssdEnabled = ussdEnabled;
            this.mMwiEnabled = mwiEnabled;
            this.mPresenceEnabled = presenceEnabled;
            this.mAutoConfigEnabled = autoConfigEnabled;
            this.mXdmClientEnabled = xdmClientEnabled;
            this.mRcsMessagingEnabled = rcsMessagingEnabled;
            this.mCallModePrefRoam = callModePrefRoam;
            this.mRttEnabled = rttEnabled;
            this.mReservedBytes = Arrays.copyOf(reservedBytes, reservedBytes.length);
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mWifiProvisioningID.length + 29 + this.mReservedBytes.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mVersion);
            byteBuffer.put(this.mVoLTEEnabled);
            byteBuffer.put(this.mVideoTelephonyEnabled);
            byteBuffer.put(this.mMobileDataEnabled);
            byteBuffer.putInt(this.mServicesMaskEnabledbyNetwork);
            byteBuffer.put(this.mWifiCallingEnabled);
            byteBuffer.putInt(this.mCallModePref);
            byteBuffer.put(this.mWifiCallingEnabledinRoaming);
            byteBuffer.put(this.mWifiProvisioningID);
            byteBuffer.put(this.mImsServiceEnabled);
            byteBuffer.put(this.mUtEnabled);
            byteBuffer.put(this.mSmsEnabled);
            byteBuffer.put(this.mDanEnabled);
            byteBuffer.put(this.mUssdEnabled);
            byteBuffer.put(this.mMwiEnabled);
            byteBuffer.put(this.mPresenceEnabled);
            byteBuffer.put(this.mAutoConfigEnabled);
            byteBuffer.put(this.mXdmClientEnabled);
            byteBuffer.put(this.mRcsMessagingEnabled);
            byteBuffer.putInt(this.mCallModePrefRoam);
            byteBuffer.put(this.mRttEnabled);
            byteBuffer.put(this.mReservedBytes);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class ModePref {
        public byte mModePref;

        public ModePref(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mModePref = byteBuffer.get();
        }

        public ModePref(byte modePref) {
            this.mModePref = modePref;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mModePref);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class ImsServiceEnablementConfigV4 {
        public byte mAutoConfigEnabled;
        public int mCallModePref;
        public int mCallModePrefRoam;
        public byte mCarrierConfigEnabled;
        public byte mDanEnabled;
        public byte mImsServiceEnabled;
        public byte mMmtelCallComposerEnabled;
        public byte mMobileDataEnabled;
        public byte mMwiEnabled;
        public byte mOptionsEnabled;
        public byte mPresenceEnabled;
        public byte mRcsMessagingEnabled;
        public byte[] mReservedBytes;
        public byte mRttEnabled;
        public int mServicesMaskEnabledbyNetwork;
        public byte mSmsEnabled;
        public byte mUssdEnabled;
        public byte mUtEnabled;
        public byte mVersion;
        public byte mVideoTelephonyEnabled;
        public byte mVoLTEEnabled;
        public byte mWifiCallingEnabled;
        public byte mWifiCallingEnabledinRoaming;
        public byte[] mWifiProvisioningID;
        public byte mXdmClientEnabled;

        public ImsServiceEnablementConfigV4(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mVersion = byteBuffer.get();
            this.mVoLTEEnabled = byteBuffer.get();
            this.mVideoTelephonyEnabled = byteBuffer.get();
            this.mMobileDataEnabled = byteBuffer.get();
            this.mServicesMaskEnabledbyNetwork = byteBuffer.getInt();
            this.mWifiCallingEnabled = byteBuffer.get();
            this.mCallModePref = byteBuffer.getInt();
            this.mWifiCallingEnabledinRoaming = byteBuffer.get();
            this.mWifiProvisioningID = new byte[20];
            byteBuffer.get(this.mWifiProvisioningID);
            this.mImsServiceEnabled = byteBuffer.get();
            this.mUtEnabled = byteBuffer.get();
            this.mSmsEnabled = byteBuffer.get();
            this.mDanEnabled = byteBuffer.get();
            this.mUssdEnabled = byteBuffer.get();
            this.mMwiEnabled = byteBuffer.get();
            this.mPresenceEnabled = byteBuffer.get();
            this.mAutoConfigEnabled = byteBuffer.get();
            this.mXdmClientEnabled = byteBuffer.get();
            this.mRcsMessagingEnabled = byteBuffer.get();
            this.mCallModePrefRoam = byteBuffer.getInt();
            this.mRttEnabled = byteBuffer.get();
            this.mCarrierConfigEnabled = byteBuffer.get();
            this.mMmtelCallComposerEnabled = byteBuffer.get();
            this.mOptionsEnabled = byteBuffer.get();
            this.mReservedBytes = new byte[byteBuffer.remaining()];
            byteBuffer.get(this.mReservedBytes);
        }

        public ImsServiceEnablementConfigV4(byte version, byte voLTEenabled, byte videoTelephonyEnabled, byte mobileDataEnabled, int servicesMaskEnabledbyNetwork, byte wifiCallingEnabled, int callModePref, byte wifiCallingEnabledinRoaming, byte[] wifiProvisioningID, byte imsServiceEnabled, byte utEnabled, byte smsEnabled, byte danEnabled, byte ussdEnabled, byte mwiEnabled, byte presenceEnabled, byte autoConfigEnabled, byte xdmClientEnabled, byte rcsMessagingEnabled, int callModePrefRoam, byte rttEnabled, byte carrierConfigEnabled, byte mmtelCallComposerEnabled, byte optionsEnabled, byte[] reservedBytes) {
            this.mVersion = version;
            this.mVoLTEEnabled = voLTEenabled;
            this.mVideoTelephonyEnabled = videoTelephonyEnabled;
            this.mMobileDataEnabled = mobileDataEnabled;
            this.mServicesMaskEnabledbyNetwork = servicesMaskEnabledbyNetwork;
            this.mWifiCallingEnabled = wifiCallingEnabled;
            this.mCallModePref = callModePref;
            this.mWifiCallingEnabledinRoaming = wifiCallingEnabledinRoaming;
            this.mWifiProvisioningID = wifiProvisioningID;
            this.mImsServiceEnabled = imsServiceEnabled;
            this.mUtEnabled = utEnabled;
            this.mSmsEnabled = smsEnabled;
            this.mDanEnabled = danEnabled;
            this.mUssdEnabled = ussdEnabled;
            this.mMwiEnabled = mwiEnabled;
            this.mPresenceEnabled = presenceEnabled;
            this.mAutoConfigEnabled = autoConfigEnabled;
            this.mXdmClientEnabled = xdmClientEnabled;
            this.mRcsMessagingEnabled = rcsMessagingEnabled;
            this.mCallModePrefRoam = callModePrefRoam;
            this.mRttEnabled = rttEnabled;
            this.mCarrierConfigEnabled = carrierConfigEnabled;
            this.mMmtelCallComposerEnabled = mmtelCallComposerEnabled;
            this.mOptionsEnabled = optionsEnabled;
            this.mReservedBytes = Arrays.copyOf(reservedBytes, reservedBytes.length);
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mWifiProvisioningID.length + 32 + this.mReservedBytes.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mVersion);
            byteBuffer.put(this.mVoLTEEnabled);
            byteBuffer.put(this.mVideoTelephonyEnabled);
            byteBuffer.put(this.mMobileDataEnabled);
            byteBuffer.putInt(this.mServicesMaskEnabledbyNetwork);
            byteBuffer.put(this.mWifiCallingEnabled);
            byteBuffer.putInt(this.mCallModePref);
            byteBuffer.put(this.mWifiCallingEnabledinRoaming);
            byteBuffer.put(this.mWifiProvisioningID);
            byteBuffer.put(this.mImsServiceEnabled);
            byteBuffer.put(this.mUtEnabled);
            byteBuffer.put(this.mSmsEnabled);
            byteBuffer.put(this.mDanEnabled);
            byteBuffer.put(this.mUssdEnabled);
            byteBuffer.put(this.mMwiEnabled);
            byteBuffer.put(this.mPresenceEnabled);
            byteBuffer.put(this.mAutoConfigEnabled);
            byteBuffer.put(this.mXdmClientEnabled);
            byteBuffer.put(this.mRcsMessagingEnabled);
            byteBuffer.putInt(this.mCallModePrefRoam);
            byteBuffer.put(this.mRttEnabled);
            byteBuffer.put(this.mCarrierConfigEnabled);
            byteBuffer.put(this.mMmtelCallComposerEnabled);
            byteBuffer.put(this.mOptionsEnabled);
            byteBuffer.put(this.mReservedBytes);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class OemNvRestoreDisable {
        Byte mOemNvRestoreDisable;

        public OemNvRestoreDisable(byte index) {
            this.mOemNvRestoreDisable = Byte.valueOf(index);
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mOemNvRestoreDisable.byteValue());
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class RFHWID {
        public byte[] mHwid;

        public RFHWID(byte[] data) {
            this.mHwid = data;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class RfFeature {
        byte[] mRfFeature;

        public RfFeature(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mRfFeature = byteBuffer.array();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mRfFeature.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mRfFeature);
            return byteBuffer.array();
        }

        public String toLongString() {
            int NUM_OF_MAX_MOVE = 8 < this.mRfFeature.length ? 8 : this.mRfFeature.length;
            long rfFeatureDec = 0;
            for (int i = 0; i < NUM_OF_MAX_MOVE; i++) {
                long rfFeatureDecTemp = this.mRfFeature[i];
                rfFeatureDec |= rfFeatureDecTemp << (i * 8);
            }
            return String.valueOf(rfFeatureDec);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class WcdmaRRCDormancyValue {
        public byte mWcdmaDormancy;

        public WcdmaRRCDormancyValue(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mWcdmaDormancy = byteBuffer.get();
        }

        public WcdmaRRCDormancyValue(byte value) {
            this.mWcdmaDormancy = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mWcdmaDormancy);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class ImsXCAPGbaConfigValue {
        public byte[] mCAPNWLAN;
        public byte[] mCAPNWWAN;
        public byte mEGBAMode;
        public byte mEGBAUaTLSMode;
        public int mIRATMaskValue;
        public byte mIlPTypeWLAN;
        public byte mIlPTypeWWAN;
        public byte mVersion;

        public ImsXCAPGbaConfigValue(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mVersion = byteBuffer.get();
            this.mCAPNWWAN = new byte[100];
            byteBuffer.get(this.mCAPNWWAN);
            this.mIlPTypeWWAN = byteBuffer.get();
            this.mCAPNWLAN = new byte[100];
            byteBuffer.get(this.mCAPNWLAN);
            this.mIlPTypeWLAN = byteBuffer.get();
            this.mIRATMaskValue = byteBuffer.getInt();
            this.mEGBAMode = byteBuffer.get();
            this.mEGBAUaTLSMode = byteBuffer.get();
        }

        public ImsXCAPGbaConfigValue(byte version, byte[] cAPNWWAN, byte ilPTypeWWAN, byte[] cAPNWLAN, byte ilPTypeWLAN, int iRATMASKValue, byte eGBAMode, byte eGBAUATLSMode) {
            this.mVersion = version;
            this.mCAPNWWAN = cAPNWWAN;
            this.mIlPTypeWWAN = ilPTypeWWAN;
            this.mCAPNWLAN = cAPNWLAN;
            this.mIlPTypeWLAN = ilPTypeWLAN;
            this.mIRATMaskValue = iRATMASKValue;
            this.mEGBAMode = eGBAMode;
            this.mEGBAUaTLSMode = eGBAUATLSMode;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mCAPNWWAN.length + 9 + this.mCAPNWLAN.length);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mVersion);
            byteBuffer.put(this.mCAPNWWAN);
            byteBuffer.put(this.mIlPTypeWWAN);
            byteBuffer.put(this.mCAPNWLAN);
            byteBuffer.put(this.mIlPTypeWLAN);
            byteBuffer.putInt(this.mIRATMaskValue);
            byteBuffer.put(this.mEGBAMode);
            byteBuffer.put(this.mEGBAUaTLSMode);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class RRCPseudoMeasInfo {
        public byte mFeatureEnable;
        public byte mFreqT1;
        public byte mFreqT2;
        public byte mFreqT3;
        public byte mFreqT4;
        public short mTime1;
        public short mTime2;
        public short mTime3;

        public RRCPseudoMeasInfo(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mFeatureEnable = byteBuffer.get();
            this.mTime1 = byteBuffer.getShort();
            this.mTime2 = byteBuffer.getShort();
            this.mTime3 = byteBuffer.getShort();
            this.mFreqT1 = byteBuffer.get();
            this.mFreqT2 = byteBuffer.get();
            this.mFreqT3 = byteBuffer.get();
            this.mFreqT4 = byteBuffer.get();
        }

        public RRCPseudoMeasInfo(byte featureEnale, short timer1, short time2, short timer3, byte freqT1, byte freqT2, byte freqT3, byte freqT4) {
            this.mFeatureEnable = featureEnale;
            this.mTime1 = timer1;
            this.mTime2 = time2;
            this.mTime3 = timer3;
            this.mFreqT1 = freqT1;
            this.mFreqT2 = freqT2;
            this.mFreqT3 = freqT3;
            this.mFreqT4 = freqT4;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(11);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mFeatureEnable);
            byteBuffer.putShort(this.mTime1);
            byteBuffer.putShort(this.mTime2);
            byteBuffer.putShort(this.mTime3);
            byteBuffer.put(this.mFreqT1);
            byteBuffer.put(this.mFreqT2);
            byteBuffer.put(this.mFreqT3);
            byteBuffer.put(this.mFreqT4);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class EnableCMRatQcqOrder {
        public byte mEnableCMRatAcq;

        public EnableCMRatQcqOrder(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnableCMRatAcq = byteBuffer.get();
        }

        public EnableCMRatQcqOrder(byte value) {
            this.mEnableCMRatAcq = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnableCMRatAcq);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class WcdmaToLTEValue {
        public byte mEnable;

        public WcdmaToLTEValue(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnable = byteBuffer.get();
        }

        public WcdmaToLTEValue(byte value) {
            this.mEnable = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnable);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class LteToNRReturn {
        public byte mL2NrEnable;
        public int mTputThreshold;
        public short mTuptDurantion;

        public LteToNRReturn(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mTputThreshold = byteBuffer.getInt();
            this.mTuptDurantion = byteBuffer.getShort();
            this.mL2NrEnable = byteBuffer.get();
        }

        public LteToNRReturn(int tputThreshold, short tputDurantion, byte l2NrEnable) {
            this.mTputThreshold = tputThreshold;
            this.mTuptDurantion = tputDurantion;
            this.mL2NrEnable = l2NrEnable;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(7);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putInt(this.mTputThreshold);
            byteBuffer.putShort(this.mTuptDurantion);
            byteBuffer.put(this.mL2NrEnable);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NR5GNumRXCFG {
        public byte mEnable;
        public byte mRxNumber;

        public NR5GNumRXCFG(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnable = byteBuffer.get();
            this.mRxNumber = byteBuffer.get();
        }

        public NR5GNumRXCFG(byte enable, byte rxNumber) {
            this.mEnable = enable;
            this.mRxNumber = rxNumber;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnable);
            byteBuffer.put(this.mRxNumber);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class NR5GCapFeatureMeasAndMobs {
        public byte mEutraCgiReporting;
        public byte mEventMeasandreportFdd;
        public byte mEventMeasandreportTdd;
        public byte mGnssLocationR16;
        public byte mHandoverFddTdd;
        public byte mHandoverInterFFdd;
        public byte mHandoverInterFFr1;
        public byte mHandoverInterFFr2;
        public byte mHandoverInterFTdd;
        public byte mIntraAndInterFMeasandreportFdd;
        public byte mIntraAndInterFMeasandreportTdd;
        public byte mLoggedMeasurementsR16;
        public byte mNrCgiReporting;
        public byte mNrCgiReportingEndc;
        public byte mNrCgiReportingNpnR16;
        public byte mSftdMeasNrCellFdd;
        public byte mSftdMeasNrCellTdd;
        public byte mSftdMeasPscellFdd;
        public byte mSftdMeasPscellTdd;
        public byte mSimultaneousRxDataSsbDiffNumerologyFr1;
        public byte mSimultaneousRxDataSsbDiffNumerologyFr2;
        public byte mSupportedGapPatternNrOnlyR16Gp10ToGp11;
        public byte mSupportedGapPatternNrOnlyR16Gp2ToGp9;

        public NR5GCapFeatureMeasAndMobs(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mHandoverFddTdd = byteBuffer.get();
            this.mHandoverInterFTdd = byteBuffer.get();
            this.mHandoverInterFFdd = byteBuffer.get();
            this.mHandoverInterFFr1 = byteBuffer.get();
            this.mHandoverInterFFr2 = byteBuffer.get();
            this.mEventMeasandreportTdd = byteBuffer.get();
            this.mEventMeasandreportFdd = byteBuffer.get();
            this.mIntraAndInterFMeasandreportTdd = byteBuffer.get();
            this.mIntraAndInterFMeasandreportFdd = byteBuffer.get();
            this.mSimultaneousRxDataSsbDiffNumerologyFr1 = byteBuffer.get();
            this.mSimultaneousRxDataSsbDiffNumerologyFr2 = byteBuffer.get();
            this.mSftdMeasPscellTdd = byteBuffer.get();
            this.mSftdMeasPscellFdd = byteBuffer.get();
            this.mSftdMeasNrCellTdd = byteBuffer.get();
            this.mSftdMeasNrCellFdd = byteBuffer.get();
            this.mNrCgiReporting = byteBuffer.get();
            this.mEutraCgiReporting = byteBuffer.get();
            this.mNrCgiReportingEndc = byteBuffer.get();
            this.mGnssLocationR16 = byteBuffer.get();
            this.mNrCgiReportingNpnR16 = byteBuffer.get();
            this.mSupportedGapPatternNrOnlyR16Gp10ToGp11 = byteBuffer.get();
            this.mSupportedGapPatternNrOnlyR16Gp2ToGp9 = byteBuffer.get();
            this.mLoggedMeasurementsR16 = byteBuffer.get();
        }

        public NR5GCapFeatureMeasAndMobs(byte HandoverFddTdd, byte HandoverInterFTdd, byte HandoverInterFFdd, byte HandoverInterFFr1, byte HandoverInterFFr2, byte EventMeasandreportTdd, byte EventMeasandreportFdd, byte IntraAndInterFMeasandreportTdd, byte IntraAndInterFMeasandreportFdd, byte SimultaneousRxDataSsbDiffNumerologyFr1, byte SimultaneousRxDataSsbDiffNumerologyFr2, byte SftdMeasPscellTdd, byte SftdMeasPscellFdd, byte SftdMeasNrCellTdd, byte SftdMeasNrCellFdd, byte NrCgiReporting, byte EutraCgiReporting, byte NrCgiReportingEndc, byte GnssLocationR16, byte NrCgiReportingNpnR16, byte SupportedGapPatternNrOnlyR16Gp10ToGp11, byte SupportedGapPatternNrOnlyR16Gp2ToGp9, byte LoggedMeasurementsR16) {
            this.mHandoverFddTdd = HandoverFddTdd;
            this.mHandoverInterFTdd = HandoverInterFTdd;
            this.mHandoverInterFFdd = HandoverInterFFdd;
            this.mHandoverInterFFr1 = HandoverInterFFr1;
            this.mHandoverInterFFr2 = HandoverInterFFr2;
            this.mEventMeasandreportTdd = EventMeasandreportTdd;
            this.mEventMeasandreportFdd = EventMeasandreportFdd;
            this.mIntraAndInterFMeasandreportTdd = IntraAndInterFMeasandreportTdd;
            this.mIntraAndInterFMeasandreportFdd = IntraAndInterFMeasandreportFdd;
            this.mSimultaneousRxDataSsbDiffNumerologyFr1 = SimultaneousRxDataSsbDiffNumerologyFr1;
            this.mSimultaneousRxDataSsbDiffNumerologyFr2 = SimultaneousRxDataSsbDiffNumerologyFr2;
            this.mSftdMeasPscellTdd = SftdMeasPscellTdd;
            this.mSftdMeasPscellFdd = SftdMeasPscellFdd;
            this.mSftdMeasNrCellTdd = SftdMeasNrCellTdd;
            this.mSftdMeasNrCellFdd = SftdMeasNrCellFdd;
            this.mNrCgiReporting = NrCgiReporting;
            this.mEutraCgiReporting = EutraCgiReporting;
            this.mNrCgiReportingEndc = NrCgiReportingEndc;
            this.mGnssLocationR16 = GnssLocationR16;
            this.mNrCgiReportingNpnR16 = NrCgiReportingNpnR16;
            this.mSupportedGapPatternNrOnlyR16Gp10ToGp11 = SupportedGapPatternNrOnlyR16Gp10ToGp11;
            this.mSupportedGapPatternNrOnlyR16Gp2ToGp9 = SupportedGapPatternNrOnlyR16Gp2ToGp9;
            this.mLoggedMeasurementsR16 = LoggedMeasurementsR16;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(23);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mHandoverFddTdd);
            byteBuffer.put(this.mHandoverInterFTdd);
            byteBuffer.put(this.mHandoverInterFFdd);
            byteBuffer.put(this.mHandoverInterFFr1);
            byteBuffer.put(this.mHandoverInterFFr2);
            byteBuffer.put(this.mEventMeasandreportTdd);
            byteBuffer.put(this.mEventMeasandreportFdd);
            byteBuffer.put(this.mIntraAndInterFMeasandreportTdd);
            byteBuffer.put(this.mIntraAndInterFMeasandreportFdd);
            byteBuffer.put(this.mSimultaneousRxDataSsbDiffNumerologyFr1);
            byteBuffer.put(this.mSimultaneousRxDataSsbDiffNumerologyFr2);
            byteBuffer.put(this.mSftdMeasPscellTdd);
            byteBuffer.put(this.mSftdMeasPscellFdd);
            byteBuffer.put(this.mSftdMeasNrCellTdd);
            byteBuffer.put(this.mSftdMeasNrCellFdd);
            byteBuffer.put(this.mNrCgiReporting);
            byteBuffer.put(this.mEutraCgiReporting);
            byteBuffer.put(this.mNrCgiReportingEndc);
            byteBuffer.put(this.mGnssLocationR16);
            byteBuffer.put(this.mNrCgiReportingNpnR16);
            byteBuffer.put(this.mSupportedGapPatternNrOnlyR16Gp10ToGp11);
            byteBuffer.put(this.mSupportedGapPatternNrOnlyR16Gp2ToGp9);
            byteBuffer.put(this.mLoggedMeasurementsR16);
            return byteBuffer.array();
        }
    }
}
