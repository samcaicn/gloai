package com.oplus.telephony;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NvItems {
    public static final int GET_CALIBRATION_STATUS = 6860;
    public static final byte INVALID_NV_INDEX = -1;
    static final String LOG_TAG = "NvItems";
    public static final byte UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH = 57;
    public static final byte UIM_CONFIG_PARAMS_REAR_BYTE_LENGTH = 22;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv5 {
        public byte mSlotCycleIndex;

        public Nv5(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mSlotCycleIndex = byteBuffer.get();
        }

        public Nv5(byte slotCycleIndex) {
            this.mSlotCycleIndex = slotCycleIndex;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mSlotCycleIndex);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv10 {
        public short mMode;
        public byte mNam;

        public Nv10(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNam = byteBuffer.get();
            this.mMode = byteBuffer.getShort();
        }

        public Nv10(byte nam, short mode) {
            this.mNam = nam;
            this.mMode = mode;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(3);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mNam);
            byteBuffer.putShort(this.mMode);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv34 {
        public byte mMobTermHome;

        public Nv34(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mMobTermHome = byteBuffer.get();
        }

        public Nv34(byte mobTermHome) {
            this.mMobTermHome = mobTermHome;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mMobTermHome);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv35 {
        public byte mMobTermForSid;

        public Nv35(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mMobTermForSid = byteBuffer.get();
        }

        public Nv35(byte mobTermForSid) {
            this.mMobTermForSid = mobTermForSid;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mMobTermForSid);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv36 {
        public byte mMobTermForNid;

        public Nv36(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mMobTermForNid = byteBuffer.get();
        }

        public Nv36(byte mobTermForNid) {
            this.mMobTermForNid = mobTermForNid;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mMobTermForNid);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv67 {
        public byte mConfKeyDtmf;

        public Nv67(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mConfKeyDtmf = byteBuffer.get();
        }

        public Nv67(byte confKeyDtmf) {
            this.mConfKeyDtmf = confKeyDtmf;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mConfKeyDtmf);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv82 {
        public byte[] digits;

        public Nv82(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.digits = byteBuffer.array();
        }

        public byte[] toByteArray() {
            return this.digits;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv85 {
        public byte[] digits;

        public Nv85(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.digits = byteBuffer.array();
        }

        public byte[] toByteArray() {
            return this.digits;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv179 {
        public byte mVoicePriv;

        public Nv179(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mVoicePriv = byteBuffer.get();
        }

        public Nv179(byte voicePriv) {
            this.mVoicePriv = voicePriv;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mVoicePriv);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv219 {
        public byte[] digits;

        public Nv219(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.digits = byteBuffer.array();
        }

        public byte[] toByteArray() {
            return this.digits;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv405 {
        public short mField;

        public Nv405(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mField = byteBuffer.getShort();
        }

        public Nv405(short field) {
            this.mField = field;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mField);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv441 {
        public short mBand;
        public byte mNam;

        public Nv441(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mNam = byteBuffer.get();
            this.mBand = byteBuffer.getShort();
        }

        public Nv441(byte nam, short band) {
            this.mNam = nam;
            this.mBand = band;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(3);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mNam);
            byteBuffer.putShort(this.mBand);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv818 {
        public byte mHdrRxDiversity;

        public Nv818(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mHdrRxDiversity = byteBuffer.get();
        }

        public Nv818(byte diversity) {
            this.mHdrRxDiversity = diversity;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mHdrRxDiversity);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv1014 {
        public byte mIndex;
        public byte[] mItems;

        public Nv1014(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mIndex = byteBuffer.get();
            this.mItems = new byte[byteBuffer.remaining()];
            byteBuffer.get(this.mItems);
        }

        public Nv1014(byte index, byte[] items) {
            this.mIndex = index;
            this.mItems = items;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.mItems.length + 1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mIndex);
            byteBuffer.put(this.mItems);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv1015 {
        public short mSize;

        public Nv1015(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mSize = byteBuffer.getShort();
        }

        public Nv1015(short size) {
            this.mSize = size;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mSize);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv1018 {
        public short mHdrRxDiversity;

        public Nv1018(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mHdrRxDiversity = byteBuffer.getShort();
        }

        public Nv1018(short diversity) {
            this.mHdrRxDiversity = diversity;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mHdrRxDiversity);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv3634 {
        public short mDdtm_act;
        public short mDdtm_pref;
        public short mNum_srv_opt;
        public short[] mSrv_opt_list;

        public Nv3634(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mDdtm_pref = byteBuffer.getShort();
            this.mDdtm_act = byteBuffer.getShort();
            this.mNum_srv_opt = byteBuffer.getShort();
            this.mSrv_opt_list = new short[this.mNum_srv_opt];
            for (int i = 0; i < this.mNum_srv_opt; i++) {
                this.mSrv_opt_list[i] = byteBuffer.getShort();
            }
        }

        public Nv3634(short ddtm_pref, short ddtm_act, short num_srv_opt, short[] srv_opt_list) {
            this.mDdtm_pref = ddtm_pref;
            this.mDdtm_act = ddtm_act;
            this.mNum_srv_opt = num_srv_opt;
            this.mSrv_opt_list = srv_opt_list;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate((this.mNum_srv_opt + 3) * 2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mDdtm_pref);
            byteBuffer.putShort(this.mDdtm_act);
            byteBuffer.putShort(this.mNum_srv_opt);
            for (int i = 0; i < this.mNum_srv_opt; i++) {
                byteBuffer.putShort(this.mSrv_opt_list[i]);
            }
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv4102 {
        public byte mCdmaSo68Enabled;

        public Nv4102(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mCdmaSo68Enabled = byteBuffer.get();
        }

        public Nv4102(byte enabled) {
            this.mCdmaSo68Enabled = enabled;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mCdmaSo68Enabled);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv4193 {
        public byte mEnabled;
        public byte mSlotCycle1;
        public byte mSlotCycle2;
        public byte mSlotCycle3;
        public byte mWakeCount1;
        public byte mWakeCount2;

        public Nv4193(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mEnabled = byteBuffer.get();
            this.mSlotCycle1 = byteBuffer.get();
            this.mSlotCycle2 = byteBuffer.get();
            this.mSlotCycle3 = byteBuffer.get();
            this.mWakeCount1 = byteBuffer.get();
            this.mWakeCount2 = byteBuffer.get();
        }

        public Nv4193(byte enabled, byte slotCycle1, byte slotCycle2, byte slotCycle3, byte wakeCount1, byte wakeCount2) {
            this.mEnabled = enabled;
            this.mSlotCycle1 = slotCycle1;
            this.mSlotCycle2 = slotCycle2;
            this.mSlotCycle3 = slotCycle3;
            this.mWakeCount1 = wakeCount1;
            this.mWakeCount2 = wakeCount2;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(6);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mEnabled);
            byteBuffer.put(this.mSlotCycle1);
            byteBuffer.put(this.mSlotCycle2);
            byteBuffer.put(this.mSlotCycle3);
            byteBuffer.put(this.mWakeCount1);
            byteBuffer.put(this.mWakeCount2);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv4964 {
        public short mHdrscpForceAtConfigType;

        public Nv4964(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mHdrscpForceAtConfigType = byteBuffer.getShort();
        }

        public Nv4964(short type) {
            this.mHdrscpForceAtConfigType = type;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(2);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mHdrscpForceAtConfigType);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class ImeiSvn {
        public byte mUeImeiSvn;

        public ImeiSvn(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mUeImeiSvn = byteBuffer.get();
        }

        public ImeiSvn(byte svn) {
            this.mUeImeiSvn = svn;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mUeImeiSvn);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv7166 {
        public byte mCdmaSo73Enabled;

        public Nv7166(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mCdmaSo73Enabled = byteBuffer.get();
        }

        public Nv7166(Byte type) {
            this.mCdmaSo73Enabled = type.byteValue();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mCdmaSo73Enabled);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Nv6 {
        public byte mMobCaiRev;

        public Nv6(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mMobCaiRev = byteBuffer.get();
        }

        public Nv6(Byte type) {
            this.mMobCaiRev = type.byteValue();
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mMobCaiRev);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class GpsoneSeedposOption {
        public short mValue;

        public GpsoneSeedposOption(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getShort();
        }

        public GpsoneSeedposOption(short value) {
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
    public static class CgpsDpoControl {
        public byte mValue;

        public CgpsDpoControl(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.get();
        }

        public CgpsDpoControl(byte value) {
            this.mValue = value;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(1);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put(this.mValue);
            return byteBuffer.array();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class CgpsMinimumGpsWeekNumber {
        public int mValue;

        public CgpsMinimumGpsWeekNumber(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mValue = byteBuffer.getInt();
        }

        public CgpsMinimumGpsWeekNumber(int value) {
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
    public static class PowerUpDelayValue {
        public short mAdditionalDelay;
        public byte mPowerUpDelayValue;
        public byte[] mUim_config_params_front_byte_list;
        public byte[] mUim_config_params_rear_byte_list;

        public PowerUpDelayValue(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.mAdditionalDelay = byteBuffer.getShort();
            this.mUim_config_params_front_byte_list = new byte[57];
            for (int i = 0; i < 57; i++) {
                this.mUim_config_params_front_byte_list[i] = byteBuffer.get();
            }
            this.mPowerUpDelayValue = byteBuffer.get();
            Log.d(NvItems.LOG_TAG, "NvItems mPowerUpDelayValue = " + ((int) this.mPowerUpDelayValue));
            this.mUim_config_params_rear_byte_list = new byte[22];
            for (int j = 0; j < 22; j++) {
                this.mUim_config_params_rear_byte_list[j] = byteBuffer.get();
            }
        }

        public PowerUpDelayValue(short additionalDelay, byte[] params_front_list, byte powerUpDelayValue, byte[] params_rear_list) {
            this.mAdditionalDelay = additionalDelay;
            this.mUim_config_params_front_byte_list = params_front_list;
            this.mPowerUpDelayValue = powerUpDelayValue;
            this.mUim_config_params_rear_byte_list = params_rear_list;
        }

        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(82);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.putShort(this.mAdditionalDelay);
            for (int i = 0; i < 57; i++) {
                byteBuffer.put(this.mUim_config_params_front_byte_list[i]);
            }
            byteBuffer.put(this.mPowerUpDelayValue);
            for (int j = 0; j < 22; j++) {
                byteBuffer.put(this.mUim_config_params_rear_byte_list[j]);
            }
            return byteBuffer.array();
        }
    }
}
