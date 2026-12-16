package android.icu.impl.breakiter;

import android.icu.impl.CharacterIteration;
import android.icu.impl.ICUData;
import android.icu.impl.breakiter.DictionaryBreakEngine;
import android.icu.text.UnicodeSet;
import android.icu.util.UResourceBundle;
import android.icu.util.UResourceBundleIterator;
import java.text.CharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MlBreakEngine {
    private static final int MAX_FEATURE = 13;
    private UnicodeSet fClosePunctuationSet;
    private UnicodeSet fDigitOrOpenPunctuationOrAlphabetSet;
    private List<HashMap<String, Integer>> fModel = new ArrayList(13);
    private int fNegativeSum;

    public MlBreakEngine(UnicodeSet digitOrOpenPunctuationOrAlphabetSet, UnicodeSet closePunctuationSet) {
        this.fDigitOrOpenPunctuationOrAlphabetSet = digitOrOpenPunctuationOrAlphabetSet;
        this.fClosePunctuationSet = closePunctuationSet;
        for (int i = 0; i < 13; i++) {
            this.fModel.add(new HashMap<>());
        }
        this.fNegativeSum = 0;
        loadMLModel();
    }

    public int divideUpRange(CharacterIterator inText, int startPos, int endPos, CharacterIterator inString, int codePointLength, int[] charPositions, DictionaryBreakEngine.DequeI foundBreaks) {
        if (startPos >= endPos) {
            return 0;
        }
        ArrayList<Integer> boundary = new ArrayList<>(codePointLength);
        String inputStr = transform(inString);
        int indexSize = codePointLength + 4;
        int[] indexList = new int[indexSize];
        int numCodeUnits = initIndexList(inString, indexList, codePointLength);
        boundary.add(0, 0);
        int numCodeUnits2 = numCodeUnits;
        for (int idx = 0; idx + 1 < codePointLength; idx++) {
            evaluateBreakpoint(inputStr, indexList, idx, numCodeUnits2, boundary);
            if (idx + 4 < codePointLength) {
                indexList[idx + 6] = numCodeUnits2;
                numCodeUnits2 += Character.charCount(CharacterIteration.next32(inString));
            }
        }
        if (boundary.get(boundary.size() - 1).intValue() != codePointLength) {
            boundary.add(Integer.valueOf(codePointLength));
        }
        int correctedNumBreaks = 0;
        int previous = -1;
        int numBreaks = boundary.size();
        int i = 0;
        while (i < numBreaks) {
            int pos = charPositions[boundary.get(i).intValue()] + startPos;
            inText.setIndex(pos);
            if (pos > previous) {
                if (pos == startPos) {
                    if (pos > 0) {
                        UnicodeSet unicodeSet = this.fClosePunctuationSet;
                        int previous2 = CharacterIteration.previous32(inText);
                        if (!unicodeSet.contains(previous2)) {
                        }
                    }
                }
                foundBreaks.push(pos);
                correctedNumBreaks++;
            }
            i++;
            previous = pos;
        }
        if (!foundBreaks.isEmpty() && foundBreaks.peek() == endPos) {
            inText.setIndex(endPos);
            int current = CharacterIteration.current32(inText);
            if (current != Integer.MAX_VALUE && !this.fDigitOrOpenPunctuationOrAlphabetSet.contains(current)) {
                foundBreaks.pop();
                correctedNumBreaks--;
            }
        }
        if (!foundBreaks.isEmpty()) {
            inText.setIndex(foundBreaks.peek());
        }
        return correctedNumBreaks;
    }

    private String transform(CharacterIterator inString) {
        StringBuilder sb = new StringBuilder();
        inString.setIndex(0);
        char c = inString.first();
        while (c != 65535) {
            sb.append(c);
            c = inString.next();
        }
        return sb.toString();
    }

    private void evaluateBreakpoint(String inputStr, int[] indexList, int startIdx, int numCodeUnits, ArrayList<Integer> boundary) {
        int score = this.fNegativeSum;
        for (int i = 0; i < 6; i++) {
            int start = startIdx + i;
            if (indexList[start] != -1) {
                int end = indexList[start + 1] != -1 ? indexList[start + 1] : numCodeUnits;
                score += this.fModel.get(ModelIndex.kUWStart.getValue() + i).getOrDefault(inputStr.substring(indexList[start], end), 0).intValue();
            }
        }
        for (int i2 = 0; i2 < 3; i2++) {
            int start2 = startIdx + i2 + 1;
            if (indexList[start2] != -1 && indexList[start2 + 1] != -1) {
                int end2 = indexList[start2 + 2] != -1 ? indexList[start2 + 2] : numCodeUnits;
                score += this.fModel.get(ModelIndex.kBWStart.getValue() + i2).getOrDefault(inputStr.substring(indexList[start2], end2), 0).intValue();
            }
        }
        for (int i3 = 0; i3 < 4; i3++) {
            int start3 = startIdx + i3;
            if (indexList[start3] != -1 && indexList[start3 + 1] != -1 && indexList[start3 + 2] != -1) {
                int end3 = indexList[start3 + 3] != -1 ? indexList[start3 + 3] : numCodeUnits;
                score += this.fModel.get(ModelIndex.kTWStart.getValue() + i3).getOrDefault(inputStr.substring(indexList[start3], end3), 0).intValue();
            }
        }
        if (score > 0) {
            boundary.add(Integer.valueOf(startIdx + 1));
        }
    }

    private int initIndexList(CharacterIterator inString, int[] indexList, int codePointLength) {
        inString.setIndex(0);
        Arrays.fill(indexList, -1);
        if (codePointLength <= 0) {
            return 0;
        }
        indexList[2] = 0;
        int index = 0 + Character.charCount(CharacterIteration.current32(inString));
        if (codePointLength > 1) {
            indexList[3] = index;
            int index2 = index + Character.charCount(CharacterIteration.next32(inString));
            if (codePointLength > 2) {
                indexList[4] = index2;
                int index3 = index2 + Character.charCount(CharacterIteration.next32(inString));
                if (codePointLength > 3) {
                    indexList[5] = index3;
                    return index3 + Character.charCount(CharacterIteration.next32(inString));
                }
                return index3;
            }
            return index2;
        }
        return index;
    }

    private void loadMLModel() {
        UResourceBundle rb = UResourceBundle.getBundleInstance(ICUData.ICU_BRKITR_BASE_NAME, "jaml");
        int index = 0 + 1;
        initKeyValue(rb, "UW1Keys", "UW1Values", this.fModel.get(0));
        int index2 = index + 1;
        initKeyValue(rb, "UW2Keys", "UW2Values", this.fModel.get(index));
        int index3 = index2 + 1;
        initKeyValue(rb, "UW3Keys", "UW3Values", this.fModel.get(index2));
        int index4 = index3 + 1;
        initKeyValue(rb, "UW4Keys", "UW4Values", this.fModel.get(index3));
        int index5 = index4 + 1;
        initKeyValue(rb, "UW5Keys", "UW5Values", this.fModel.get(index4));
        int index6 = index5 + 1;
        initKeyValue(rb, "UW6Keys", "UW6Values", this.fModel.get(index5));
        int index7 = index6 + 1;
        initKeyValue(rb, "BW1Keys", "BW1Values", this.fModel.get(index6));
        int index8 = index7 + 1;
        initKeyValue(rb, "BW2Keys", "BW2Values", this.fModel.get(index7));
        int index9 = index8 + 1;
        initKeyValue(rb, "BW3Keys", "BW3Values", this.fModel.get(index8));
        int index10 = index9 + 1;
        initKeyValue(rb, "TW1Keys", "TW1Values", this.fModel.get(index9));
        int index11 = index10 + 1;
        initKeyValue(rb, "TW2Keys", "TW2Values", this.fModel.get(index10));
        int index12 = index11 + 1;
        initKeyValue(rb, "TW3Keys", "TW3Values", this.fModel.get(index11));
        int i = index12 + 1;
        initKeyValue(rb, "TW4Keys", "TW4Values", this.fModel.get(index12));
        this.fNegativeSum /= 2;
    }

    private void initKeyValue(UResourceBundle rb, String keyName, String valueName, HashMap<String, Integer> map) {
        int idx = 0;
        UResourceBundle keyBundle = rb.get(keyName);
        UResourceBundle valueBundle = rb.get(valueName);
        int[] value = valueBundle.getIntVector();
        UResourceBundleIterator iterator = keyBundle.getIterator();
        while (iterator.hasNext()) {
            this.fNegativeSum -= value[idx];
            map.put(iterator.nextString(), Integer.valueOf(value[idx]));
            idx++;
        }
    }
}
