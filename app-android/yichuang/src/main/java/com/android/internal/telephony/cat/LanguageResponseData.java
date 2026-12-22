package com.android.internal.telephony.cat;

import com.android.internal.telephony.GsmAlphabet;
import java.io.ByteArrayOutputStream;

/* compiled from: ResponseData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
class LanguageResponseData extends ResponseData {
    private String mLang;

    public LanguageResponseData(String str) {
        this.mLang = str;
    }

    @Override // com.android.internal.telephony.cat.ResponseData
    public void format(ByteArrayOutputStream byteArrayOutputStream) {
        byte[] bArr;
        if (byteArrayOutputStream == null) {
            return;
        }
        byteArrayOutputStream.write(ComprehensionTlvTag.LANGUAGE.value() | 128);
        String str = this.mLang;
        if (str != null && str.length() > 0) {
            bArr = GsmAlphabet.stringToGsm8BitPacked(this.mLang);
        } else {
            bArr = new byte[0];
        }
        byteArrayOutputStream.write(bArr.length);
        for (byte b : bArr) {
            byteArrayOutputStream.write(b);
        }
    }
}
