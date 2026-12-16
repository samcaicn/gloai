package android.icu.impl;

import android.icu.impl.ICUBinary;
import android.icu.impl.UCharacterName;
import android.icu.lang.UCharacterEnums;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
final class UCharacterNameReader implements ICUBinary.Authenticate {
    private static final int ALG_INFO_SIZE_ = 12;
    private static final int DATA_FORMAT_ID_ = 1970168173;
    private static final int GROUP_INFO_SIZE_ = 3;
    private int m_algnamesindex_;
    private ByteBuffer m_byteBuffer_;
    private int m_groupindex_;
    private int m_groupstringindex_;
    private int m_tokenstringindex_;

    @Override // android.icu.impl.ICUBinary.Authenticate
    public boolean isDataVersionAcceptable(byte[] version) {
        return version[0] == 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public UCharacterNameReader(ByteBuffer bytes) throws IOException {
        ICUBinary.readHeader(bytes, DATA_FORMAT_ID_, this);
        this.m_byteBuffer_ = bytes;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void read(UCharacterName data) throws IOException {
        this.m_tokenstringindex_ = this.m_byteBuffer_.getInt();
        this.m_groupindex_ = this.m_byteBuffer_.getInt();
        this.m_groupstringindex_ = this.m_byteBuffer_.getInt();
        this.m_algnamesindex_ = this.m_byteBuffer_.getInt();
        char[] token = ICUBinary.getChars(this.m_byteBuffer_, this.m_byteBuffer_.getChar(), 0);
        int size = this.m_groupindex_ - this.m_tokenstringindex_;
        byte[] tokenstr = new byte[size];
        this.m_byteBuffer_.get(tokenstr);
        data.setToken(token, tokenstr);
        int count = this.m_byteBuffer_.getChar();
        data.setGroupCountSize(count, 3);
        char[] group = ICUBinary.getChars(this.m_byteBuffer_, count * 3, 0);
        int size2 = this.m_algnamesindex_ - this.m_groupstringindex_;
        byte[] groupstring = new byte[size2];
        this.m_byteBuffer_.get(groupstring);
        data.setGroup(group, groupstring);
        int count2 = this.m_byteBuffer_.getInt();
        UCharacterName.AlgorithmName[] alg = new UCharacterName.AlgorithmName[count2];
        for (int i = 0; i < count2; i++) {
            UCharacterName.AlgorithmName an = readAlg();
            if (an == null) {
                throw new IOException("unames.icu read error: Algorithmic names creation error");
            }
            alg[i] = an;
        }
        data.setAlgorithm(alg);
    }

    protected boolean authenticate(byte[] dataformatid, byte[] dataformatversion) {
        return Arrays.equals(ICUBinary.getVersionByteArrayFromCompactInt(DATA_FORMAT_ID_), dataformatid) && isDataVersionAcceptable(dataformatversion);
    }

    private UCharacterName.AlgorithmName readAlg() throws IOException {
        UCharacterName.AlgorithmName result = new UCharacterName.AlgorithmName();
        int rangestart = this.m_byteBuffer_.getInt();
        int rangeend = this.m_byteBuffer_.getInt();
        byte type = this.m_byteBuffer_.get();
        byte variant = this.m_byteBuffer_.get();
        if (!result.setInfo(rangestart, rangeend, type, variant)) {
            return null;
        }
        int size = this.m_byteBuffer_.getChar();
        if (type == 1) {
            char[] factor = ICUBinary.getChars(this.m_byteBuffer_, variant, 0);
            result.setFactor(factor);
            size -= variant << 1;
        }
        StringBuilder prefix = new StringBuilder();
        char c = (char) (this.m_byteBuffer_.get() & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED);
        while (c != 0) {
            prefix.append(c);
            c = (char) (this.m_byteBuffer_.get() & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED);
        }
        result.setPrefix(prefix.toString());
        int size2 = size - ((prefix.length() + 12) + 1);
        if (size2 > 0) {
            byte[] string = new byte[size2];
            this.m_byteBuffer_.get(string);
            result.setFactorString(string);
        }
        return result;
    }
}
