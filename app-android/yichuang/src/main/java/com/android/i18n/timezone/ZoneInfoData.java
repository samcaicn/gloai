package com.android.i18n.timezone;

import android.icu.lang.UCharacterEnums;
import com.android.i18n.timezone.internal.BufferIterator;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ZoneInfoData {
    public static final ObjectStreamField[] ZONEINFO_SERIALIZED_FIELDS = {new ObjectStreamField("mRawOffset", Integer.TYPE), new ObjectStreamField("mEarliestRawOffset", Integer.TYPE), new ObjectStreamField("mTransitions", long[].class), new ObjectStreamField("mTypes", byte[].class), new ObjectStreamField("mOffsets", int[].class), new ObjectStreamField("mIsDsts", byte[].class)};
    private final int mEarliestRawOffset;
    private final String mId;
    final byte[] mIsDsts;
    final int[] mOffsets;
    private final int mRawOffset;
    final long[] mTransitions;
    final byte[] mTypes;

    private ZoneInfoData(String id, int rawOffset, int earliestRawOffset, long[] transitions, byte[] types, int[] offsets, byte[] isDsts) {
        this.mId = id;
        this.mRawOffset = rawOffset;
        this.mEarliestRawOffset = earliestRawOffset;
        this.mTransitions = transitions;
        this.mTypes = types;
        this.mOffsets = offsets;
        this.mIsDsts = isDsts;
    }

    private ZoneInfoData(ZoneInfoData that) {
        this(that, that.mRawOffset);
    }

    private ZoneInfoData(ZoneInfoData that, int newRawOffset) {
        this.mRawOffset = newRawOffset;
        this.mId = that.mId;
        this.mEarliestRawOffset = that.mEarliestRawOffset;
        this.mTransitions = that.mTransitions == null ? null : (long[]) that.mTransitions.clone();
        this.mTypes = that.mTypes == null ? null : (byte[]) that.mTypes.clone();
        this.mOffsets = that.mOffsets == null ? null : (int[]) that.mOffsets.clone();
        this.mIsDsts = that.mIsDsts != null ? (byte[]) that.mIsDsts.clone() : null;
    }

    public static ZoneInfoData readTimeZone(String id, BufferIterator it) throws IOException {
        skipOver32BitData(id, it);
        return read64BitData(id, it);
    }

    private static void skipOver32BitData(String id, BufferIterator it) throws IOException {
        int tzh_magic = it.readInt();
        if (tzh_magic != 1415211366) {
            throw new IOException("Timezone id=" + id + " has an invalid header=" + tzh_magic);
        }
        byte tzh_version = it.readByte();
        checkTzifVersionAcceptable(id, tzh_version);
        it.skip(15);
        int tzh_ttisgmtcnt = it.readInt();
        int tzh_ttisstdcnt = it.readInt();
        int tzh_leapcnt = it.readInt();
        int tzh_timecnt = it.readInt();
        int tzh_typecnt = it.readInt();
        int tzh_charcnt = it.readInt();
        it.skip(tzh_timecnt * 5);
        it.skip(tzh_typecnt * 6);
        it.skip(tzh_charcnt);
        it.skip(tzh_leapcnt * 8);
        it.skip(tzh_ttisstdcnt + tzh_ttisgmtcnt);
    }

    private static ZoneInfoData read64BitData(String id, BufferIterator it) throws IOException {
        int tzh_magic = it.readInt();
        if (tzh_magic != 1415211366) {
            throw new IOException("Timezone id=" + id + " has an invalid header=" + tzh_magic);
        }
        byte tzh_version = it.readByte();
        checkTzifVersionAcceptable(id, tzh_version);
        it.skip(27);
        int tzh_timecnt = it.readInt();
        if (tzh_timecnt < 0 || tzh_timecnt > 2000) {
            throw new IOException("Timezone id=" + id + " has an invalid number of transitions=" + tzh_timecnt);
        }
        int tzh_typecnt = it.readInt();
        if (tzh_typecnt < 1) {
            throw new IOException("ZoneInfo requires at least one type to be provided for each timezone but could not find one for '" + id + "'");
        }
        if (tzh_typecnt > 256) {
            throw new IOException("Timezone with id " + id + " has too many types=" + tzh_typecnt);
        }
        it.skip(4);
        long[] transitions64 = new long[tzh_timecnt];
        it.readLongArray(transitions64, 0, transitions64.length);
        for (int i = 0; i < tzh_timecnt; i++) {
            if (i > 0 && transitions64[i] <= transitions64[i - 1]) {
                throw new IOException(id + " transition at " + i + " is not sorted correctly, is " + transitions64[i] + ", previous is " + transitions64[i - 1]);
            }
        }
        byte[] types = new byte[tzh_timecnt];
        it.readByteArray(types, 0, types.length);
        for (int i2 = 0; i2 < types.length; i2++) {
            int typeIndex = types[i2] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
            if (typeIndex >= tzh_typecnt) {
                throw new IOException(id + " type at " + i2 + " is not < " + tzh_typecnt + ", is " + typeIndex);
            }
        }
        int[] gmtOffsets = new int[tzh_typecnt];
        byte[] isDsts = new byte[tzh_typecnt];
        int i3 = 0;
        while (i3 < tzh_typecnt) {
            gmtOffsets[i3] = it.readInt();
            byte isDst = it.readByte();
            if (isDst != 0 && isDst != 1) {
                throw new IOException(id + " dst at " + i3 + " is not 0 or 1, is " + ((int) isDst));
            }
            isDsts[i3] = isDst;
            it.skip(1);
            i3++;
            tzh_version = tzh_version;
        }
        return new ZoneInfoData(id, transitions64, types, gmtOffsets, isDsts);
    }

    private static void checkTzifVersionAcceptable(String id, byte tzh_version) throws IOException {
        char tzh_version_char = (char) tzh_version;
        if (tzh_version_char != '2' && tzh_version_char != '3') {
            throw new IOException("Timezone id=" + id + " has an invalid format version='" + tzh_version_char + "' (" + ((int) tzh_version) + ")");
        }
    }

    private ZoneInfoData(String name, long[] transitions, byte[] types, int[] gmtOffsets, byte[] isDsts) {
        int rawOffsetInSeconds;
        if (gmtOffsets.length == 0) {
            throw new IllegalArgumentException("ZoneInfo requires at least one offset to be provided for each timezone but could not find one for '" + name + "'");
        }
        this.mTransitions = transitions;
        this.mTypes = types;
        this.mIsDsts = isDsts;
        this.mId = name;
        int lastStdTransitionIndex = -1;
        int i = this.mTransitions.length;
        while (true) {
            i--;
            if (lastStdTransitionIndex != -1 || i < 0) {
                break;
            }
            int typeIndex = this.mTypes[i] & 255;
            if (lastStdTransitionIndex == -1 && this.mIsDsts[typeIndex] == 0) {
                lastStdTransitionIndex = i;
            }
        }
        if (this.mTransitions.length == 0) {
            rawOffsetInSeconds = gmtOffsets[0];
        } else {
            if (lastStdTransitionIndex == -1) {
                throw new IllegalStateException("ZoneInfo requires at least one non-DST transition to be provided for each timezone that has at least one transition but could not find one for '" + name + "'");
            }
            rawOffsetInSeconds = gmtOffsets[this.mTypes[lastStdTransitionIndex] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED];
        }
        int firstStdTypeIndex = -1;
        int i2 = 0;
        while (true) {
            if (i2 >= this.mIsDsts.length) {
                break;
            }
            if (this.mIsDsts[i2] != 0) {
                i2++;
            } else {
                firstStdTypeIndex = i2;
                break;
            }
        }
        int earliestRawOffset = firstStdTypeIndex != -1 ? gmtOffsets[firstStdTypeIndex] : rawOffsetInSeconds;
        this.mOffsets = gmtOffsets;
        for (int i3 = 0; i3 < this.mOffsets.length; i3++) {
            int[] iArr = this.mOffsets;
            iArr[i3] = iArr[i3] - rawOffsetInSeconds;
        }
        int i4 = rawOffsetInSeconds * 1000;
        this.mRawOffset = i4;
        this.mEarliestRawOffset = earliestRawOffset * 1000;
    }

    public static ZoneInfoData createFromSerializationFields(String id, ObjectInputStream.GetField getField) throws IOException {
        int rawOffset = getField.get("mRawOffset", 0);
        int earliestRawOffset = getField.get("mEarliestRawOffset", 0);
        long[] transitions = (long[]) getField.get("mTransitions", (Object) null);
        byte[] types = (byte[]) getField.get("mTypes", (Object) null);
        int[] offsets = (int[]) getField.get("mOffsets", (Object) null);
        byte[] isDsts = (byte[]) getField.get("mIsDsts", (Object) null);
        return new ZoneInfoData(id, rawOffset, earliestRawOffset, transitions, types, offsets, isDsts);
    }

    public void writeToSerializationFields(ObjectOutputStream.PutField putField) {
        putField.put("mRawOffset", this.mRawOffset);
        putField.put("mEarliestRawOffset", this.mEarliestRawOffset);
        putField.put("mTransitions", this.mTransitions);
        putField.put("mTypes", this.mTypes);
        putField.put("mOffsets", this.mOffsets);
        putField.put("mIsDsts", this.mIsDsts);
    }

    public int findTransitionIndex(long seconds) {
        int transition = Arrays.binarySearch(this.mTransitions, seconds);
        if (transition < 0 && (~transition) - 1 < 0) {
            return -1;
        }
        return transition;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int findOffsetIndexForTimeInSeconds(long seconds) {
        int transition = findTransitionIndex(seconds);
        if (transition < 0) {
            return -1;
        }
        return this.mTypes[transition] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
    }

    int findOffsetIndexForTimeInMilliseconds(long millis) {
        return findOffsetIndexForTimeInSeconds(roundDownMillisToSeconds(millis));
    }

    static long roundDownMillisToSeconds(long millis) {
        if (millis < 0) {
            return (millis - 999) / 1000;
        }
        return millis / 1000;
    }

    static long roundUpMillisToSeconds(long millis) {
        if (millis > 0) {
            return (999 + millis) / 1000;
        }
        return millis / 1000;
    }

    public int getOffsetsByUtcTime(long unixEpochTimeInMillis, int[] offsets) {
        int totalOffset;
        int rawOffset;
        int type;
        int transitionIndex = findTransitionIndex(roundDownMillisToSeconds(unixEpochTimeInMillis));
        if (transitionIndex == -1) {
            rawOffset = this.mEarliestRawOffset;
            type = 0;
            totalOffset = rawOffset;
        } else {
            int type2 = this.mTypes[transitionIndex] & 255;
            totalOffset = this.mRawOffset + (this.mOffsets[type2] * 1000);
            if (this.mIsDsts[type2] == 0) {
                rawOffset = totalOffset;
                type = 0;
            } else {
                int rawOffset2 = -1;
                while (true) {
                    transitionIndex--;
                    if (transitionIndex < 0) {
                        break;
                    }
                    int type3 = this.mTypes[transitionIndex] & 255;
                    if (this.mIsDsts[type3] == 0) {
                        rawOffset2 = this.mRawOffset + (this.mOffsets[type3] * 1000);
                        break;
                    }
                }
                if (rawOffset2 != -1) {
                    rawOffset = rawOffset2;
                } else {
                    rawOffset = this.mEarliestRawOffset;
                }
                type = totalOffset - rawOffset;
            }
        }
        offsets[0] = rawOffset;
        offsets[1] = type;
        return totalOffset;
    }

    public int getOffset(long whenMillis) {
        int offsetIndex = findOffsetIndexForTimeInMilliseconds(whenMillis);
        if (offsetIndex == -1) {
            return this.mEarliestRawOffset;
        }
        return this.mRawOffset + (this.mOffsets[offsetIndex] * 1000);
    }

    public boolean isInDaylightTime(long whenMillis) {
        int offsetIndex = findOffsetIndexForTimeInMilliseconds(whenMillis);
        return offsetIndex != -1 && this.mIsDsts[offsetIndex] == 1;
    }

    public int getRawOffset() {
        return this.mRawOffset;
    }

    public Integer getLatestDstSavingsMillis(long whenMillis) {
        int lastStdTransitionIndex = -1;
        int lastDstTransitionIndex = -1;
        int i = this.mTransitions.length;
        while (true) {
            i--;
            if ((lastStdTransitionIndex == -1 || lastDstTransitionIndex == -1) && i >= 0) {
                int typeIndex = this.mTypes[i] & 255;
                if (lastStdTransitionIndex == -1 && this.mIsDsts[typeIndex] == 0) {
                    lastStdTransitionIndex = i;
                }
                if (lastDstTransitionIndex == -1 && this.mIsDsts[typeIndex] != 0) {
                    lastDstTransitionIndex = i;
                }
            }
        }
        if (lastDstTransitionIndex != -1) {
            long lastDSTTransitionTime = this.mTransitions[lastDstTransitionIndex];
            long currentUnixTimeSeconds = roundUpMillisToSeconds(whenMillis);
            if (lastDSTTransitionTime < currentUnixTimeSeconds) {
                lastDstTransitionIndex = -1;
            }
        }
        if (lastDstTransitionIndex == -1) {
            return null;
        }
        int lastGmtOffset = this.mOffsets[this.mTypes[lastStdTransitionIndex] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED];
        int lastDstOffset = this.mOffsets[this.mTypes[lastDstTransitionIndex] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED];
        Integer dstSavings = Integer.valueOf((lastDstOffset - lastGmtOffset) * 1000);
        return dstSavings;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getEarliestRawOffset() {
        return this.mEarliestRawOffset;
    }

    public boolean hasSameRules(ZoneInfoData other) {
        return this.mRawOffset == other.mRawOffset && Arrays.equals(this.mOffsets, other.mOffsets) && Arrays.equals(this.mIsDsts, other.mIsDsts) && Arrays.equals(this.mTypes, other.mTypes) && Arrays.equals(this.mTransitions, other.mTransitions);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ZoneInfoData)) {
            return false;
        }
        ZoneInfoData other = (ZoneInfoData) obj;
        return getID().equals(other.getID()) && hasSameRules(other);
    }

    public int hashCode() {
        int result = (1 * 31) + getID().hashCode();
        return (((((((((result * 31) + Arrays.hashCode(this.mOffsets)) * 31) + Arrays.hashCode(this.mIsDsts)) * 31) + this.mRawOffset) * 31) + Arrays.hashCode(this.mTransitions)) * 31) + Arrays.hashCode(this.mTypes);
    }

    public String toString() {
        return "[id=\"" + getID() + "\",mRawOffset=" + this.mRawOffset + ",mEarliestRawOffset=" + this.mEarliestRawOffset + ",transitions=" + this.mTransitions.length + "]";
    }

    public String getID() {
        return this.mId;
    }

    public ZoneInfoData createCopyWithRawOffset(int newRawOffset) {
        return new ZoneInfoData(this, newRawOffset);
    }

    public long[] getTransitions() {
        if (this.mTransitions == null) {
            return null;
        }
        return (long[]) this.mTransitions.clone();
    }

    public static ZoneInfoData createInstance(String id, long[] transitions, byte[] types, int[] offsets, boolean[] isDsts) {
        return new ZoneInfoData(id, transitions, types, offsets, toByteArray(isDsts));
    }

    private static byte[] toByteArray(boolean[] zArr) {
        byte[] bArr = new byte[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            bArr[i] = zArr[i] ? (byte) 1 : (byte) 0;
        }
        return bArr;
    }
}
