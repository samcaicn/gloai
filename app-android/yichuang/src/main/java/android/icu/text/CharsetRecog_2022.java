package android.icu.text;

import android.icu.lang.UCharacterEnums;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
abstract class CharsetRecog_2022 extends CharsetRecognizer {
    CharsetRecog_2022() {
    }

    int match(byte[] text, int textLen, byte[][] escapeSequences) {
        int hits = 0;
        int misses = 0;
        int shifts = 0;
        int i = 0;
        while (i < textLen) {
            if (text[i] == 27) {
                for (byte[] seq : escapeSequences) {
                    if (textLen - i >= seq.length) {
                        for (int j = 1; j < seq.length; j++) {
                            if (seq[j] != text[i + j]) {
                                break;
                            }
                        }
                        hits++;
                        i += seq.length - 1;
                        break;
                    }
                }
                misses++;
            }
            int escN = text[i];
            if (escN == 14 || text[i] == 15) {
                shifts++;
            }
            i++;
        }
        if (hits == 0) {
            return 0;
        }
        int quality = ((hits * 100) - (misses * 100)) / (hits + misses);
        if (hits + shifts < 5) {
            quality -= (5 - (hits + shifts)) * 10;
        }
        if (quality < 0) {
            return 0;
        }
        return quality;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class CharsetRecog_2022JP extends CharsetRecog_2022 {
        private byte[][] escapeSequences = {new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 40, 67}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 40, 68}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 64}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 65}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 66}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 38, 64}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 40, 66}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 40, 72}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 40, 73}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 40, 74}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 46, 65}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 46, 70}};

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.icu.text.CharsetRecognizer
        public String getName() {
            return "ISO-2022-JP";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.icu.text.CharsetRecognizer
        public CharsetMatch match(CharsetDetector det) {
            int confidence = match(det.fInputBytes, det.fInputLen, this.escapeSequences);
            if (confidence == 0) {
                return null;
            }
            return new CharsetMatch(det, this, confidence);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class CharsetRecog_2022KR extends CharsetRecog_2022 {
        private byte[][] escapeSequences = {new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 41, 67}};

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.icu.text.CharsetRecognizer
        public String getName() {
            return "ISO-2022-KR";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.icu.text.CharsetRecognizer
        public CharsetMatch match(CharsetDetector det) {
            int confidence = match(det.fInputBytes, det.fInputLen, this.escapeSequences);
            if (confidence == 0) {
                return null;
            }
            return new CharsetMatch(det, this, confidence);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    static class CharsetRecog_2022CN extends CharsetRecog_2022 {
        private byte[][] escapeSequences = {new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 41, 65}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 41, 71}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 42, 72}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 41, 69}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 43, 73}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 43, 74}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 43, 75}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 43, 76}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 36, 43, 77}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 78}, new byte[]{UCharacterEnums.ECharacterCategory.OTHER_SYMBOL, 79}};

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.icu.text.CharsetRecognizer
        public String getName() {
            return "ISO-2022-CN";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.icu.text.CharsetRecognizer
        public CharsetMatch match(CharsetDetector det) {
            int confidence = match(det.fInputBytes, det.fInputLen, this.escapeSequences);
            if (confidence == 0) {
                return null;
            }
            return new CharsetMatch(det, this, confidence);
        }
    }
}
