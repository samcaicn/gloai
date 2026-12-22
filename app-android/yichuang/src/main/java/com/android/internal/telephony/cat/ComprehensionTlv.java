package com.android.internal.telephony.cat;

import android.compat.annotation.UnsupportedAppUsage;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ComprehensionTlv {
    private boolean mCr;
    private int mLength;
    private byte[] mRawValue;
    private int mTag;
    private int mValueIndex;

    public ComprehensionTlv(int i, boolean z, int i2, byte[] bArr, int i3) {
        this.mTag = i;
        this.mCr = z;
        this.mLength = i2;
        this.mValueIndex = i3;
        this.mRawValue = bArr;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int getTag() {
        return this.mTag;
    }

    public boolean isComprehensionRequired() {
        return this.mCr;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int getLength() {
        return this.mLength;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int getValueIndex() {
        return this.mValueIndex;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public byte[] getRawValue() {
        return this.mRawValue;
    }

    public static List<ComprehensionTlv> decodeMany(byte[] bArr, int i) throws ResultException {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        while (true) {
            if (i < length) {
                ComprehensionTlv decode = decode(bArr, i);
                if (decode != null) {
                    arrayList.add(decode);
                    i = decode.mLength + decode.mValueIndex;
                } else {
                    CatLog.d("ComprehensionTlv", "decodeMany: ctlv is null, stop decoding");
                    break;
                }
            } else {
                break;
            }
        }
        return arrayList;
    }

    public static ComprehensionTlv decode(byte[] bArr, int i) throws ResultException {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int length = bArr.length;
        int i6 = i + 1;
        try {
            byte b = bArr[i];
            int i7 = b & 255;
            if (i7 != 0 && i7 != 255) {
                if (i7 == 127) {
                    int i8 = (bArr[i + 2] & 255) | ((bArr[i6] & 255) << 8);
                    z = (32768 & i8) != 0;
                    i2 = i8 & (-32769);
                    i6 = i + 3;
                } else if (i7 != 128) {
                    boolean z2 = (b & 128) != 0;
                    i2 = b & Byte.MAX_VALUE;
                    z = z2;
                }
                int i9 = i6 + 1;
                try {
                    int i10 = bArr[i6] & 255;
                    if (i10 < 128) {
                        i3 = i10;
                        i5 = i9;
                    } else {
                        if (i10 == 129) {
                            i4 = i6 + 2;
                            i3 = 255 & bArr[i9];
                            if (i3 < 128) {
                                throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD, "length < 0x80 length=" + Integer.toHexString(i3) + " startIndex=" + i + " curIndex=" + i4 + " endIndex=" + length);
                            }
                        } else if (i10 == 130) {
                            i3 = (255 & bArr[i6 + 2]) | ((bArr[i9] & 255) << 8);
                            i4 = i6 + 3;
                            if (i3 < 256) {
                                throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD, "two byte length < 0x100 length=" + Integer.toHexString(i3) + " startIndex=" + i + " curIndex=" + i4 + " endIndex=" + length);
                            }
                        } else {
                            if (i10 != 131) {
                                throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD, "Bad length modifer=" + i10 + " startIndex=" + i + " curIndex=" + i9 + " endIndex=" + length);
                            }
                            i3 = (255 & bArr[i6 + 3]) | ((bArr[i9] & 255) << 16) | ((bArr[i6 + 2] & 255) << 8);
                            i4 = i6 + 4;
                            if (i3 < 65536) {
                                throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD, "three byte length < 0x10000 length=0x" + Integer.toHexString(i3) + " startIndex=" + i + " curIndex=" + i4 + " endIndex=" + length);
                            }
                        }
                        i5 = i4;
                    }
                    try {
                        return new ComprehensionTlv(i2, z, i3, bArr, i5);
                    } catch (IndexOutOfBoundsException unused) {
                        i6 = i5;
                        throw new ResultException(ResultCode.CMD_DATA_NOT_UNDERSTOOD, "IndexOutOfBoundsException startIndex=" + i + " curIndex=" + i6 + " endIndex=" + length);
                    }
                } catch (IndexOutOfBoundsException unused2) {
                    i6 = i9;
                }
            }
            Rlog.d("CAT     ", "decode: unexpected first tag byte=" + Integer.toHexString(i7) + ", startIndex=" + i + " curIndex=" + i6 + " endIndex=" + length);
            return null;
        } catch (IndexOutOfBoundsException unused3) {
        }
    }
}
