package android.icu.impl.breakiter;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.breakiter.DictionaryBreakEngine;
import android.icu.lang.UCharacter;
import android.icu.lang.UProperty;
import android.icu.lang.UScript;
import android.icu.text.BreakIterator;
import android.icu.text.UnicodeSet;
import android.icu.util.UResourceBundle;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.CharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class LSTMBreakEngine extends DictionaryBreakEngine {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte MIN_WORD = 2;
    private static final byte MIN_WORD_SPAN = 4;
    private final LSTMData fData;
    private int fScript;
    private final Vectorizer fVectorizer;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum EmbeddingType {
        UNKNOWN,
        CODE_POINTS,
        GRAPHEME_CLUSTER
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum LSTMClass {
        BEGIN,
        INSIDE,
        END,
        SINGLE
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[][] make2DArray(int[] data, int start, int d1, int d2) {
        byte[] bytes = new byte[4];
        float[][] result = (float[][]) Array.newInstance((Class<?>) Float.TYPE, d1, d2);
        for (int i = 0; i < d1; i++) {
            int j = 0;
            while (j < d2) {
                int start2 = start + 1;
                int d = data[start];
                bytes[0] = (byte) (d >> 24);
                bytes[1] = (byte) (d >> 16);
                bytes[2] = (byte) (d >> 8);
                bytes[3] = (byte) d;
                result[i][j] = ByteBuffer.wrap(bytes).order(ByteOrder.BIG_ENDIAN).getFloat();
                j++;
                start = start2;
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] make1DArray(int[] data, int start, int d1) {
        byte[] bytes = new byte[4];
        float[] result = new float[d1];
        int i = 0;
        while (i < d1) {
            int start2 = start + 1;
            int d = data[start];
            bytes[0] = (byte) (d >> 24);
            bytes[1] = (byte) (d >> 16);
            bytes[2] = (byte) (d >> 8);
            bytes[3] = (byte) d;
            result[i] = ByteBuffer.wrap(bytes).order(ByteOrder.BIG_ENDIAN).getFloat();
            i++;
            start = start2;
        }
        return result;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class LSTMData {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        public float[] fBackwardB;
        public float[][] fBackwardU;
        public float[][] fBackwardW;
        public Map<String, Integer> fDict;
        public float[][] fEmbedding;
        public float[] fForwardB;
        public float[][] fForwardU;
        public float[][] fForwardW;
        public String fName;
        public float[] fOutputB;
        public float[][] fOutputW;
        public EmbeddingType fType;

        private LSTMData() {
        }

        public LSTMData(UResourceBundle rb) {
            int embeddings = rb.get("embeddings").getInt();
            int hunits = rb.get("hunits").getInt();
            this.fType = EmbeddingType.UNKNOWN;
            this.fName = rb.get("model").getString();
            String typeString = rb.get("type").getString();
            if (typeString.equals("codepoints")) {
                this.fType = EmbeddingType.CODE_POINTS;
            } else if (typeString.equals("graphclust")) {
                this.fType = EmbeddingType.GRAPHEME_CLUSTER;
            }
            String[] dict = rb.get("dict").getStringArray();
            int[] data = rb.get("data").getIntVector();
            int length = data.length;
            int numIndex = dict.length;
            this.fDict = new HashMap(numIndex + 1);
            int idx = 0;
            int length2 = dict.length;
            int i = 0;
            while (i < length2) {
                String embedding = dict[i];
                this.fDict.put(embedding, Integer.valueOf(idx));
                i++;
                idx++;
            }
            int mat1Size = (numIndex + 1) * embeddings;
            int mat2Size = embeddings * 4 * hunits;
            int mat3Size = hunits * 4 * hunits;
            int mat4Size = hunits * 4;
            int mat8Size = hunits * 2 * 4;
            this.fEmbedding = LSTMBreakEngine.make2DArray(data, 0, numIndex + 1, embeddings);
            int start = 0 + mat1Size;
            this.fForwardW = LSTMBreakEngine.make2DArray(data, start, embeddings, hunits * 4);
            int start2 = start + mat2Size;
            this.fForwardU = LSTMBreakEngine.make2DArray(data, start2, hunits, hunits * 4);
            int start3 = start2 + mat3Size;
            this.fForwardB = LSTMBreakEngine.make1DArray(data, start3, hunits * 4);
            int start4 = start3 + mat4Size;
            this.fBackwardW = LSTMBreakEngine.make2DArray(data, start4, embeddings, hunits * 4);
            int start5 = start4 + mat2Size;
            this.fBackwardU = LSTMBreakEngine.make2DArray(data, start5, hunits, hunits * 4);
            int start6 = start5 + mat3Size;
            this.fBackwardB = LSTMBreakEngine.make1DArray(data, start6, hunits * 4);
            int start7 = start6 + mat4Size;
            this.fOutputW = LSTMBreakEngine.make2DArray(data, start7, hunits * 2, 4);
            this.fOutputB = LSTMBreakEngine.make1DArray(data, start7 + mat8Size, 4);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    abstract class Vectorizer {
        private Map<String, Integer> fDict;

        public abstract void vectorize(CharacterIterator characterIterator, int i, int i2, List<Integer> list, List<Integer> list2);

        public Vectorizer(Map<String, Integer> dict) {
            this.fDict = dict;
        }

        protected int getIndex(String token) {
            Integer res = this.fDict.get(token);
            return res == null ? this.fDict.size() : res.intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class CodePointsVectorizer extends Vectorizer {
        public CodePointsVectorizer(Map<String, Integer> dict) {
            super(dict);
        }

        @Override // android.icu.impl.breakiter.LSTMBreakEngine.Vectorizer
        public void vectorize(CharacterIterator fIter, int rangeStart, int rangeEnd, List<Integer> offsets, List<Integer> indicies) {
            fIter.setIndex(rangeStart);
            char c = fIter.current();
            while (c != 65535 && fIter.getIndex() < rangeEnd) {
                offsets.add(Integer.valueOf(fIter.getIndex()));
                indicies.add(Integer.valueOf(getIndex(String.valueOf(c))));
                c = fIter.next();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class GraphemeClusterVectorizer extends Vectorizer {
        public GraphemeClusterVectorizer(Map<String, Integer> dict) {
            super(dict);
        }

        private String substring(CharacterIterator text, int startPos, int endPos) {
            int saved = text.getIndex();
            text.setIndex(startPos);
            StringBuilder sb = new StringBuilder();
            char c = text.current();
            while (c != 65535 && text.getIndex() < endPos) {
                sb.append(c);
                c = text.next();
            }
            text.setIndex(saved);
            return sb.toString();
        }

        @Override // android.icu.impl.breakiter.LSTMBreakEngine.Vectorizer
        public void vectorize(CharacterIterator text, int startPos, int endPos, List<Integer> offsets, List<Integer> indicies) {
            BreakIterator iter = BreakIterator.getCharacterInstance();
            iter.setText(text);
            int last = iter.next(startPos);
            for (int curr = iter.next(); curr != -1 && curr <= endPos; curr = iter.next()) {
                offsets.add(Integer.valueOf(last));
                String segment = substring(text, last, curr);
                int index = getIndex(segment);
                indicies.add(Integer.valueOf(index));
                last = curr;
            }
        }
    }

    private Vectorizer makeVectorizer(LSTMData data) {
        switch (data.fType.ordinal()) {
            case 1:
                return new CodePointsVectorizer(data.fDict);
            case 2:
                return new GraphemeClusterVectorizer(data.fDict);
            default:
                return null;
        }
    }

    public LSTMBreakEngine(int script, UnicodeSet set, LSTMData data) {
        setCharacters(set);
        this.fScript = script;
        this.fData = data;
        this.fVectorizer = makeVectorizer(this.fData);
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // android.icu.impl.breakiter.DictionaryBreakEngine, android.icu.impl.breakiter.LanguageBreakEngine
    public boolean handles(int c) {
        return this.fScript == UCharacter.getIntPropertyValue(c, UProperty.SCRIPT);
    }

    private static void addDotProductTo(float[] a, float[][] b, float[] result) {
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < a.length; j++) {
                result[i] = result[i] + (a[j] * b[j][i]);
            }
        }
    }

    private static void addTo(float[] a, float[] result) {
        for (int i = 0; i < result.length; i++) {
            result[i] = result[i] + a[i];
        }
    }

    private static void hadamardProductTo(float[] a, float[] result) {
        for (int i = 0; i < result.length; i++) {
            result[i] = result[i] * a[i];
        }
    }

    private static void addHadamardProductTo(float[] a, float[] b, float[] result) {
        for (int i = 0; i < result.length; i++) {
            result[i] = result[i] + (a[i] * b[i]);
        }
    }

    private static void sigmoid(float[] result, int start, int length) {
        for (int i = start; i < start + length; i++) {
            result[i] = (float) (1.0d / (Math.exp(-result[i]) + 1.0d));
        }
    }

    private static void tanh(float[] result, int start, int length) {
        for (int i = start; i < start + length; i++) {
            result[i] = (float) Math.tanh(result[i]);
        }
    }

    private static int maxIndex(float[] data) {
        int index = 0;
        float max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
                index = i;
            }
        }
        return index;
    }

    private float[] compute(float[][] W, float[][] U, float[] B, float[] x, float[] h, float[] c) {
        float[] ifco = Arrays.copyOf(B, B.length);
        addDotProductTo(x, W, ifco);
        float[] fArr = new float[B.length];
        addDotProductTo(h, U, ifco);
        int hunits = B.length / 4;
        sigmoid(ifco, hunits * 0, hunits);
        sigmoid(ifco, hunits * 1, hunits);
        tanh(ifco, hunits * 2, hunits);
        sigmoid(ifco, hunits * 3, hunits);
        hadamardProductTo(Arrays.copyOfRange(ifco, hunits, hunits * 2), c);
        addHadamardProductTo(Arrays.copyOf(ifco, hunits), Arrays.copyOfRange(ifco, hunits * 2, hunits * 3), c);
        float[] h2 = Arrays.copyOf(c, c.length);
        tanh(h2, 0, h2.length);
        hadamardProductTo(Arrays.copyOfRange(ifco, hunits * 3, hunits * 4), h2);
        return h2;
    }

    @Override // android.icu.impl.breakiter.DictionaryBreakEngine
    public int divideUpDictionaryRange(CharacterIterator fIter, int rangeStart, int rangeEnd, DictionaryBreakEngine.DequeI foundBreaks, boolean isPhraseBreaking) {
        int beginSize = foundBreaks.size();
        if (rangeEnd - rangeStart < 4) {
            return 0;
        }
        List<Integer> offsets = new ArrayList<>(rangeEnd - rangeStart);
        List<Integer> indicies = new ArrayList<>(rangeEnd - rangeStart);
        this.fVectorizer.vectorize(fIter, rangeStart, rangeEnd, offsets, indicies);
        int inputSeqLength = indicies.size();
        int hunits = this.fData.fForwardU.length;
        float[] c = new float[hunits];
        float[][] hBackward = (float[][]) Array.newInstance((Class<?>) Float.TYPE, inputSeqLength, hunits);
        int i = inputSeqLength - 1;
        while (i >= 0) {
            if (i != inputSeqLength - 1) {
                hBackward[i] = Arrays.copyOf(hBackward[i + 1], hunits);
            }
            int i2 = i;
            hBackward[i2] = compute(this.fData.fBackwardW, this.fData.fBackwardU, this.fData.fBackwardB, this.fData.fEmbedding[indicies.get(i).intValue()], hBackward[i], c);
            i = i2 - 1;
        }
        float[] c2 = new float[hunits];
        float[] forwardH = new float[hunits];
        float[] both = new float[hunits * 2];
        float[] forwardH2 = forwardH;
        int i3 = 0;
        while (i3 < inputSeqLength) {
            int i4 = i3;
            List<Integer> indicies2 = indicies;
            float[] both2 = both;
            float[] forwardH3 = compute(this.fData.fForwardW, this.fData.fForwardU, this.fData.fForwardB, this.fData.fEmbedding[indicies.get(i3).intValue()], forwardH2, c2);
            System.arraycopy(forwardH3, 0, both2, 0, hunits);
            System.arraycopy(hBackward[i4], 0, both2, hunits, hunits);
            float[] logp = Arrays.copyOf(this.fData.fOutputB, this.fData.fOutputB.length);
            addDotProductTo(both2, this.fData.fOutputW, logp);
            int current = maxIndex(logp);
            if ((current == LSTMClass.BEGIN.ordinal() || current == LSTMClass.SINGLE.ordinal()) && i4 != 0) {
                foundBreaks.push(offsets.get(i4).intValue());
            }
            forwardH2 = forwardH3;
            i3 = i4 + 1;
            both = both2;
            indicies = indicies2;
        }
        return foundBreaks.size() - beginSize;
    }

    public static LSTMData createData(UResourceBundle bundle) {
        return new LSTMData(bundle);
    }

    private static String defaultLSTM(int script) {
        ICUResourceBundle rb = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BRKITR_BASE_NAME);
        return rb.getStringWithFallback("lstm/" + UScript.getShortName(script));
    }

    public static LSTMData createData(int script) {
        if (script != 23 && script != 24 && script != 28 && script != 38) {
            return null;
        }
        String name = defaultLSTM(script);
        UResourceBundle rb = UResourceBundle.getBundleInstance(ICUData.ICU_BRKITR_BASE_NAME, name.substring(0, name.indexOf(".")), ICUResourceBundle.ICU_DATA_CLASS_LOADER);
        return createData(rb);
    }

    public static LSTMBreakEngine create(int script, LSTMData data) {
        String setExpr = "[[:" + UScript.getShortName(script) + ":]&[:LineBreak=SA:]]";
        UnicodeSet set = new UnicodeSet();
        set.applyPattern(setExpr);
        set.compact();
        return new LSTMBreakEngine(script, set, data);
    }
}
