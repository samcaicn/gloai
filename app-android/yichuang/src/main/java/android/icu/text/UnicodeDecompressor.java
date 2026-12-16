package android.icu.text;

import android.icu.impl.UCharacterProperty;
import android.icu.lang.UCharacter;
import android.icu.lang.UCharacterEnums;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class UnicodeDecompressor implements SCSU {
    private static final int BUFSIZE = 3;
    private int fCurrentWindow = 0;
    private int[] fOffsets = new int[8];
    private int fMode = 0;
    private byte[] fBuffer = new byte[3];
    private int fBufferLength = 0;

    public UnicodeDecompressor() {
        reset();
    }

    public static String decompress(byte[] buffer) {
        char[] buf = decompress(buffer, 0, buffer.length);
        return new String(buf);
    }

    public static char[] decompress(byte[] buffer, int start, int limit) {
        UnicodeDecompressor comp = new UnicodeDecompressor();
        int len = Math.max(2, (limit - start) * 2);
        char[] temp = new char[len];
        int charCount = comp.decompress(buffer, start, limit, null, temp, 0, len);
        char[] result = new char[charCount];
        System.arraycopy(temp, 0, result, 0, charCount);
        return result;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0073. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:66:0x0154. Please report as an issue. */
    public int decompress(byte[] byteBuffer, int byteBufferStart, int byteBufferLimit, int[] bytesRead, char[] charBuffer, int charBufferStart, int charBufferLimit) {
        int i;
        int i2;
        int newBytes;
        int newBytes2;
        int bytePos = byteBufferStart;
        int ucPos = charBufferStart;
        if (charBuffer.length < 2 || charBufferLimit - charBufferStart < 2) {
            throw new IllegalArgumentException("charBuffer.length < 2");
        }
        if (this.fBufferLength <= 0) {
            i = 0;
        } else {
            if (this.fBufferLength != 3) {
                int newBytes3 = this.fBuffer.length - this.fBufferLength;
                int newBytes4 = byteBufferLimit - byteBufferStart;
                if (newBytes4 >= newBytes3) {
                    newBytes2 = newBytes3;
                } else {
                    newBytes2 = byteBufferLimit - byteBufferStart;
                }
                System.arraycopy(byteBuffer, byteBufferStart, this.fBuffer, this.fBufferLength, newBytes2);
                newBytes = newBytes2;
            } else {
                newBytes = 0;
            }
            this.fBufferLength = 0;
            i = 0;
            int count = decompress(this.fBuffer, 0, this.fBuffer.length, null, charBuffer, charBufferStart, charBufferLimit);
            ucPos += count;
            bytePos += newBytes;
        }
        while (true) {
            if (bytePos < byteBufferLimit && ucPos < charBufferLimit) {
                switch (this.fMode) {
                    case 0:
                        while (true) {
                            if (bytePos < byteBufferLimit && ucPos < charBufferLimit) {
                                int bytePos2 = bytePos + 1;
                                int aByte = byteBuffer[bytePos] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
                                switch (aByte) {
                                    case 0:
                                    case 9:
                                    case 10:
                                    case 13:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                    case 56:
                                    case 57:
                                    case 58:
                                    case 59:
                                    case 60:
                                    case 61:
                                    case 62:
                                    case 63:
                                    case 64:
                                    case 65:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case 70:
                                    case 71:
                                    case 72:
                                    case 73:
                                    case 74:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case 81:
                                    case 82:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case 89:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case 93:
                                    case 94:
                                    case 95:
                                    case 96:
                                    case 97:
                                    case 98:
                                    case 99:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                    case 110:
                                    case 111:
                                    case 112:
                                    case 113:
                                    case 114:
                                    case 115:
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 120:
                                    case 121:
                                    case 122:
                                    case 123:
                                    case 124:
                                    case 125:
                                    case 126:
                                    case 127:
                                        charBuffer[ucPos] = (char) aByte;
                                        bytePos = bytePos2;
                                        ucPos++;
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        if (bytePos2 >= byteBufferLimit) {
                                            int bytePos3 = bytePos2 - 1;
                                            System.arraycopy(byteBuffer, bytePos3, this.fBuffer, i, byteBufferLimit - bytePos3);
                                            this.fBufferLength = byteBufferLimit - bytePos3;
                                            bytePos = bytePos3 + this.fBufferLength;
                                            break;
                                        } else {
                                            int bytePos4 = bytePos2 + 1;
                                            int dByte = byteBuffer[bytePos2] & 255;
                                            int ucPos2 = ucPos + 1;
                                            if (dByte >= 0 && dByte < 128) {
                                                i2 = sOffsets[aByte - 1];
                                            } else {
                                                i2 = this.fOffsets[aByte - 1] - 128;
                                            }
                                            charBuffer[ucPos] = (char) (i2 + dByte);
                                            bytePos = bytePos4;
                                            ucPos = ucPos2;
                                        }
                                    case 11:
                                        if (bytePos2 + 1 >= byteBufferLimit) {
                                            int bytePos5 = bytePos2 - 1;
                                            System.arraycopy(byteBuffer, bytePos5, this.fBuffer, i, byteBufferLimit - bytePos5);
                                            this.fBufferLength = byteBufferLimit - bytePos5;
                                            bytePos = bytePos5 + this.fBufferLength;
                                            break;
                                        } else {
                                            int bytePos6 = bytePos2 + 1;
                                            int aByte2 = byteBuffer[bytePos2] & 255;
                                            this.fCurrentWindow = (aByte2 & 224) >> 5;
                                            this.fOffsets[this.fCurrentWindow] = (((byteBuffer[bytePos6] & 255) | ((aByte2 & 31) << 8)) * 128) + 65536;
                                            bytePos = bytePos6 + 1;
                                        }
                                    case 12:
                                    default:
                                        bytePos = bytePos2;
                                    case 14:
                                        if (bytePos2 + 1 >= byteBufferLimit) {
                                            int bytePos7 = bytePos2 - 1;
                                            System.arraycopy(byteBuffer, bytePos7, this.fBuffer, i, byteBufferLimit - bytePos7);
                                            this.fBufferLength = byteBufferLimit - bytePos7;
                                            bytePos = bytePos7 + this.fBufferLength;
                                            break;
                                        } else {
                                            int bytePos8 = bytePos2 + 1;
                                            charBuffer[ucPos] = (char) ((byteBuffer[bytePos8] & 255) | (byteBuffer[bytePos2] << 8));
                                            ucPos++;
                                            bytePos = bytePos8 + 1;
                                        }
                                    case 15:
                                        this.fMode = 1;
                                        bytePos = bytePos2;
                                        break;
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                        this.fCurrentWindow = aByte - 16;
                                        bytePos = bytePos2;
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                        if (bytePos2 < byteBufferLimit) {
                                            this.fCurrentWindow = aByte - 24;
                                            this.fOffsets[this.fCurrentWindow] = sOffsetTable[byteBuffer[bytePos2] & 255];
                                            bytePos = bytePos2 + 1;
                                        } else {
                                            int bytePos9 = bytePos2 - 1;
                                            System.arraycopy(byteBuffer, bytePos9, this.fBuffer, i, byteBufferLimit - bytePos9);
                                            this.fBufferLength = byteBufferLimit - bytePos9;
                                            bytePos = bytePos9 + this.fBufferLength;
                                            break;
                                        }
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                    case 140:
                                    case 141:
                                    case 142:
                                    case 143:
                                    case 144:
                                    case 145:
                                    case 146:
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    case 151:
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                    case 167:
                                    case 168:
                                    case 169:
                                    case 170:
                                    case 171:
                                    case 172:
                                    case 173:
                                    case 174:
                                    case 175:
                                    case 176:
                                    case 177:
                                    case 178:
                                    case 179:
                                    case 180:
                                    case 181:
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                    case 186:
                                    case 187:
                                    case 188:
                                    case 189:
                                    case 190:
                                    case 191:
                                    case 192:
                                    case 193:
                                    case 194:
                                    case 195:
                                    case 196:
                                    case 197:
                                    case 198:
                                    case 199:
                                    case 200:
                                    case 201:
                                    case UCharacter.UnicodeBlock.BAMUM_SUPPLEMENT_ID /* 202 */:
                                    case UCharacter.UnicodeBlock.KANA_SUPPLEMENT_ID /* 203 */:
                                    case UCharacter.UnicodeBlock.PLAYING_CARDS_ID /* 204 */:
                                    case UCharacter.UnicodeBlock.MISCELLANEOUS_SYMBOLS_AND_PICTOGRAPHS_ID /* 205 */:
                                    case UCharacter.UnicodeBlock.EMOTICONS_ID /* 206 */:
                                    case UCharacter.UnicodeBlock.TRANSPORT_AND_MAP_SYMBOLS_ID /* 207 */:
                                    case UCharacter.UnicodeBlock.ALCHEMICAL_SYMBOLS_ID /* 208 */:
                                    case UCharacter.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_D_ID /* 209 */:
                                    case UCharacter.UnicodeBlock.ARABIC_EXTENDED_A_ID /* 210 */:
                                    case UCharacter.UnicodeBlock.ARABIC_MATHEMATICAL_ALPHABETIC_SYMBOLS_ID /* 211 */:
                                    case UCharacter.UnicodeBlock.CHAKMA_ID /* 212 */:
                                    case UCharacter.UnicodeBlock.MEETEI_MAYEK_EXTENSIONS_ID /* 213 */:
                                    case UCharacter.UnicodeBlock.MEROITIC_CURSIVE_ID /* 214 */:
                                    case UCharacter.UnicodeBlock.MEROITIC_HIEROGLYPHS_ID /* 215 */:
                                    case UCharacter.UnicodeBlock.MIAO_ID /* 216 */:
                                    case UCharacter.UnicodeBlock.SHARADA_ID /* 217 */:
                                    case UCharacter.UnicodeBlock.SORA_SOMPENG_ID /* 218 */:
                                    case UCharacter.UnicodeBlock.SUNDANESE_SUPPLEMENT_ID /* 219 */:
                                    case UCharacter.UnicodeBlock.TAKRI_ID /* 220 */:
                                    case UCharacter.UnicodeBlock.BASSA_VAH_ID /* 221 */:
                                    case UCharacter.UnicodeBlock.CAUCASIAN_ALBANIAN_ID /* 222 */:
                                    case UCharacter.UnicodeBlock.COPTIC_EPACT_NUMBERS_ID /* 223 */:
                                    case 224:
                                    case 225:
                                    case 226:
                                    case 227:
                                    case 228:
                                    case 229:
                                    case 230:
                                    case 231:
                                    case 232:
                                    case 233:
                                    case 234:
                                    case 235:
                                    case 236:
                                    case 237:
                                    case 238:
                                    case 239:
                                    case 240:
                                    case 241:
                                    case 242:
                                    case UCharacter.UnicodeBlock.PAHAWH_HMONG_ID /* 243 */:
                                    case UCharacter.UnicodeBlock.PALMYRENE_ID /* 244 */:
                                    case UCharacter.UnicodeBlock.PAU_CIN_HAU_ID /* 245 */:
                                    case UCharacter.UnicodeBlock.PSALTER_PAHLAVI_ID /* 246 */:
                                    case UCharacter.UnicodeBlock.SHORTHAND_FORMAT_CONTROLS_ID /* 247 */:
                                    case UCharacter.UnicodeBlock.SIDDHAM_ID /* 248 */:
                                    case 249:
                                    case 250:
                                    case 251:
                                    case 252:
                                    case 253:
                                    case 254:
                                    case 255:
                                        if (this.fOffsets[this.fCurrentWindow] <= 65535) {
                                            charBuffer[ucPos] = (char) ((this.fOffsets[this.fCurrentWindow] + aByte) - 128);
                                            bytePos = bytePos2;
                                            ucPos++;
                                        } else if (ucPos + 1 < charBufferLimit) {
                                            int normalizedBase = this.fOffsets[this.fCurrentWindow] - 65536;
                                            int ucPos3 = ucPos + 1;
                                            charBuffer[ucPos] = (char) ((normalizedBase >> 10) + 55296);
                                            charBuffer[ucPos3] = (char) ((normalizedBase & UCharacterProperty.MAX_SCRIPT) + UTF16.TRAIL_SURROGATE_MIN_VALUE + (aByte & 127));
                                            bytePos = bytePos2;
                                            ucPos = ucPos3 + 1;
                                        } else {
                                            int bytePos10 = bytePos2 - 1;
                                            System.arraycopy(byteBuffer, bytePos10, this.fBuffer, i, byteBufferLimit - bytePos10);
                                            this.fBufferLength = byteBufferLimit - bytePos10;
                                            bytePos = bytePos10 + this.fBufferLength;
                                            break;
                                        }
                                }
                            }
                        }
                        break;
                    case 1:
                        while (true) {
                            if (bytePos < byteBufferLimit && ucPos < charBufferLimit) {
                                int bytePos11 = bytePos + 1;
                                int aByte3 = byteBuffer[bytePos] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
                                switch (aByte3) {
                                    case 224:
                                    case 225:
                                    case 226:
                                    case 227:
                                    case 228:
                                    case 229:
                                    case 230:
                                    case 231:
                                        this.fCurrentWindow = aByte3 - 224;
                                        this.fMode = i;
                                        bytePos = bytePos11;
                                        break;
                                    case 232:
                                    case 233:
                                    case 234:
                                    case 235:
                                    case 236:
                                    case 237:
                                    case 238:
                                    case 239:
                                        if (bytePos11 < byteBufferLimit) {
                                            this.fCurrentWindow = aByte3 - 232;
                                            this.fOffsets[this.fCurrentWindow] = sOffsetTable[byteBuffer[bytePos11] & 255];
                                            this.fMode = i;
                                            bytePos = bytePos11 + 1;
                                            break;
                                        } else {
                                            int bytePos12 = bytePos11 - 1;
                                            System.arraycopy(byteBuffer, bytePos12, this.fBuffer, i, byteBufferLimit - bytePos12);
                                            this.fBufferLength = byteBufferLimit - bytePos12;
                                            bytePos = bytePos12 + this.fBufferLength;
                                            break;
                                        }
                                    case 240:
                                        if (bytePos11 >= byteBufferLimit - 1) {
                                            int bytePos13 = bytePos11 - 1;
                                            System.arraycopy(byteBuffer, bytePos13, this.fBuffer, i, byteBufferLimit - bytePos13);
                                            this.fBufferLength = byteBufferLimit - bytePos13;
                                            bytePos = bytePos13 + this.fBufferLength;
                                            break;
                                        } else {
                                            int bytePos14 = bytePos11 + 1;
                                            bytePos = bytePos14 + 1;
                                            charBuffer[ucPos] = (char) ((byteBuffer[bytePos11] << 8) | (byteBuffer[bytePos14] & 255));
                                            ucPos++;
                                        }
                                    case 241:
                                        if (bytePos11 + 1 >= byteBufferLimit) {
                                            int bytePos15 = bytePos11 - 1;
                                            System.arraycopy(byteBuffer, bytePos15, this.fBuffer, i, byteBufferLimit - bytePos15);
                                            this.fBufferLength = byteBufferLimit - bytePos15;
                                            bytePos = bytePos15 + this.fBufferLength;
                                            break;
                                        } else {
                                            int bytePos16 = bytePos11 + 1;
                                            int aByte4 = byteBuffer[bytePos11] & 255;
                                            this.fCurrentWindow = (aByte4 & 224) >> 5;
                                            this.fOffsets[this.fCurrentWindow] = (((byteBuffer[bytePos16] & 255) | ((aByte4 & 31) << 8)) * 128) + 65536;
                                            this.fMode = i;
                                            bytePos = bytePos16 + 1;
                                            break;
                                        }
                                    default:
                                        if (bytePos11 >= byteBufferLimit) {
                                            int bytePos17 = bytePos11 - 1;
                                            System.arraycopy(byteBuffer, bytePos17, this.fBuffer, i, byteBufferLimit - bytePos17);
                                            this.fBufferLength = byteBufferLimit - bytePos17;
                                            bytePos = bytePos17 + this.fBufferLength;
                                            break;
                                        } else {
                                            bytePos = bytePos11 + 1;
                                            charBuffer[ucPos] = (char) ((byteBuffer[bytePos11] & 255) | (aByte3 << 8));
                                            ucPos++;
                                        }
                                }
                            }
                        }
                        break;
                }
            }
        }
        if (bytesRead != null) {
            bytesRead[i] = bytePos - byteBufferStart;
        }
        return ucPos - charBufferStart;
    }

    public void reset() {
        this.fOffsets[0] = 128;
        this.fOffsets[1] = 192;
        this.fOffsets[2] = 1024;
        this.fOffsets[3] = 1536;
        this.fOffsets[4] = 2304;
        this.fOffsets[5] = 12352;
        this.fOffsets[6] = 12448;
        this.fOffsets[7] = 65280;
        this.fCurrentWindow = 0;
        this.fMode = 0;
        this.fBufferLength = 0;
    }
}
