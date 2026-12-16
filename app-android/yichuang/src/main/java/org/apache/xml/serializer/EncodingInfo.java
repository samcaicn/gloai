package org.apache.xml.serializer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class EncodingInfo {
    final String javaName;
    private InEncoding m_encoding;
    private final char m_highCharInContiguousGroup;
    final String name;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    private interface InEncoding {
        boolean isInEncoding(char c);

        boolean isInEncoding(char c, char c2);
    }

    public boolean isInEncoding(char ch) {
        if (this.m_encoding == null) {
            this.m_encoding = new EncodingImpl();
        }
        return this.m_encoding.isInEncoding(ch);
    }

    public boolean isInEncoding(char high, char low) {
        if (this.m_encoding == null) {
            this.m_encoding = new EncodingImpl();
        }
        return this.m_encoding.isInEncoding(high, low);
    }

    public EncodingInfo(String name, String javaName, char highChar) {
        this.name = name;
        this.javaName = javaName;
        this.m_highCharInContiguousGroup = highChar;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    private class EncodingImpl implements InEncoding {
        private static final int RANGE = 128;
        private InEncoding m_after;
        private final boolean[] m_alreadyKnown;
        private InEncoding m_before;
        private final String m_encoding;
        private final int m_explFirst;
        private final int m_explLast;
        private final int m_first;
        private final boolean[] m_isInEncoding;
        private final int m_last;

        @Override // org.apache.xml.serializer.EncodingInfo.InEncoding
        public boolean isInEncoding(char ch1) {
            int codePoint = Encodings.toCodePoint(ch1);
            if (codePoint < this.m_explFirst) {
                if (this.m_before == null) {
                    this.m_before = new EncodingImpl(this.m_encoding, this.m_first, this.m_explFirst - 1, codePoint);
                }
                return this.m_before.isInEncoding(ch1);
            }
            if (this.m_explLast < codePoint) {
                if (this.m_after == null) {
                    this.m_after = new EncodingImpl(this.m_encoding, this.m_explLast + 1, this.m_last, codePoint);
                }
                return this.m_after.isInEncoding(ch1);
            }
            int idx = codePoint - this.m_explFirst;
            if (this.m_alreadyKnown[idx]) {
                return this.m_isInEncoding[idx];
            }
            boolean ret = EncodingInfo.inEncoding(ch1, this.m_encoding);
            this.m_alreadyKnown[idx] = true;
            this.m_isInEncoding[idx] = ret;
            return ret;
        }

        @Override // org.apache.xml.serializer.EncodingInfo.InEncoding
        public boolean isInEncoding(char high, char low) {
            int codePoint = Encodings.toCodePoint(high, low);
            if (codePoint < this.m_explFirst) {
                if (this.m_before == null) {
                    this.m_before = new EncodingImpl(this.m_encoding, this.m_first, this.m_explFirst - 1, codePoint);
                }
                return this.m_before.isInEncoding(high, low);
            }
            if (this.m_explLast < codePoint) {
                if (this.m_after == null) {
                    this.m_after = new EncodingImpl(this.m_encoding, this.m_explLast + 1, this.m_last, codePoint);
                }
                return this.m_after.isInEncoding(high, low);
            }
            int idx = codePoint - this.m_explFirst;
            if (this.m_alreadyKnown[idx]) {
                return this.m_isInEncoding[idx];
            }
            boolean ret = EncodingInfo.inEncoding(high, low, this.m_encoding);
            this.m_alreadyKnown[idx] = true;
            this.m_isInEncoding[idx] = ret;
            return ret;
        }

        private EncodingImpl(EncodingInfo encodingInfo) {
            this(encodingInfo.javaName, 0, Integer.MAX_VALUE, 0);
        }

        private EncodingImpl(String encoding, int first, int last, int codePoint) {
            this.m_alreadyKnown = new boolean[128];
            this.m_isInEncoding = new boolean[128];
            this.m_first = first;
            this.m_last = last;
            this.m_explFirst = codePoint;
            this.m_explLast = codePoint + 127;
            this.m_encoding = encoding;
            if (EncodingInfo.this.javaName != null) {
                if (this.m_explFirst >= 0 && this.m_explFirst <= 127 && ("UTF8".equals(EncodingInfo.this.javaName) || "UTF-16".equals(EncodingInfo.this.javaName) || "ASCII".equals(EncodingInfo.this.javaName) || "US-ASCII".equals(EncodingInfo.this.javaName) || "Unicode".equals(EncodingInfo.this.javaName) || "UNICODE".equals(EncodingInfo.this.javaName) || EncodingInfo.this.javaName.startsWith("ISO8859"))) {
                    for (int unicode = 1; unicode < 127; unicode++) {
                        int idx = unicode - this.m_explFirst;
                        if (idx >= 0 && idx < 128) {
                            this.m_alreadyKnown[idx] = true;
                            this.m_isInEncoding[idx] = true;
                        }
                    }
                }
                if (EncodingInfo.this.javaName == null) {
                    for (int idx2 = 0; idx2 < this.m_alreadyKnown.length; idx2++) {
                        this.m_alreadyKnown[idx2] = true;
                        this.m_isInEncoding[idx2] = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean inEncoding(char ch, String encoding) {
        try {
            char[] cArray = {ch};
            String s = new String(cArray);
            byte[] bArray = s.getBytes(encoding);
            boolean isInEncoding = inEncoding(ch, bArray);
            return isInEncoding;
        } catch (Exception e) {
            if (encoding != null) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean inEncoding(char high, char low, String encoding) {
        try {
            char[] cArray = {high, low};
            String s = new String(cArray);
            byte[] bArray = s.getBytes(encoding);
            boolean isInEncoding = inEncoding(high, bArray);
            return isInEncoding;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean inEncoding(char ch, byte[] data) {
        if (data == null || data.length == 0 || data[0] == 0) {
            return false;
        }
        if (data[0] == 63 && ch != '?') {
            return false;
        }
        return true;
    }

    public final char getHighChar() {
        return this.m_highCharInContiguousGroup;
    }
}
