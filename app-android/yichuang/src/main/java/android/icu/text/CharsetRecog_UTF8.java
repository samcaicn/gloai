package android.icu.text;

import android.icu.lang.UCharacter;
import android.icu.lang.UCharacterEnums;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class CharsetRecog_UTF8 extends CharsetRecognizer {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.icu.text.CharsetRecognizer
    public String getName() {
        return "UTF-8";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.icu.text.CharsetRecognizer
    public CharsetMatch match(CharsetDetector det) {
        int trailBytes;
        boolean hasBOM = false;
        int numValid = 0;
        int numInvalid = 0;
        byte[] input = det.fRawInput;
        if (det.fRawLength >= 3 && (input[0] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED) == 239 && (input[1] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED) == 187 && (input[2] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED) == 191) {
            hasBOM = true;
        }
        int i = 0;
        while (i < det.fRawLength) {
            int b = input[i];
            if ((b & 128) != 0) {
                if ((b & 224) == 192) {
                    trailBytes = 1;
                } else if ((b & 240) == 224) {
                    trailBytes = 2;
                } else if ((b & UCharacter.UnicodeBlock.SIDDHAM_ID) == 240) {
                    trailBytes = 3;
                } else {
                    numInvalid++;
                }
                while (true) {
                    i++;
                    if (i < det.fRawLength) {
                        if ((input[i] & 192) != 128) {
                            numInvalid++;
                            break;
                        }
                        trailBytes--;
                        if (trailBytes == 0) {
                            numValid++;
                            break;
                        }
                    }
                }
            }
            i++;
        }
        int confidence = 0;
        if (hasBOM && numInvalid == 0) {
            confidence = 100;
        } else if (hasBOM && numValid > numInvalid * 10) {
            confidence = 80;
        } else if (numValid > 3 && numInvalid == 0) {
            confidence = 100;
        } else if (numValid > 0 && numInvalid == 0) {
            confidence = 80;
        } else if (numValid == 0 && numInvalid == 0) {
            confidence = 15;
        } else if (numValid > numInvalid * 10) {
            confidence = 25;
        }
        if (confidence == 0) {
            return null;
        }
        return new CharsetMatch(det, this, confidence);
    }
}
