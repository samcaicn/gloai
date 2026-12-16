package sun.util;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class PropertyResourceBundleCharset extends Charset {
    private boolean strictUTF8;

    public PropertyResourceBundleCharset(boolean strictUTF8) {
        this(PropertyResourceBundleCharset.class.getCanonicalName(), null);
        this.strictUTF8 = strictUTF8;
    }

    public PropertyResourceBundleCharset(String canonicalName, String[] aliases) {
        super(canonicalName, aliases);
        this.strictUTF8 = false;
    }

    @Override // java.nio.charset.Charset
    public boolean contains(Charset cs) {
        return false;
    }

    @Override // java.nio.charset.Charset
    public CharsetDecoder newDecoder() {
        return new PropertiesFileDecoder(this, 1.0f, 1.0f);
    }

    @Override // java.nio.charset.Charset
    public CharsetEncoder newEncoder() {
        throw new UnsupportedOperationException("Encoding is not supported");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private final class PropertiesFileDecoder extends CharsetDecoder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private CharsetDecoder cdISO_8859_1;
        private CharsetDecoder cdUTF_8;

        protected PropertiesFileDecoder(Charset cs, float averageCharsPerByte, float maxCharsPerByte) {
            super(cs, averageCharsPerByte, maxCharsPerByte);
            this.cdUTF_8 = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
            this.cdISO_8859_1 = null;
        }

        @Override // java.nio.charset.CharsetDecoder
        protected CoderResult decodeLoop(ByteBuffer in, CharBuffer out) {
            if (Objects.nonNull(this.cdISO_8859_1)) {
                return this.cdISO_8859_1.decode(in, out, false);
            }
            in.mark();
            out.mark();
            CoderResult cr = this.cdUTF_8.decode(in, out, false);
            if (cr.isUnderflow() || cr.isOverflow() || PropertyResourceBundleCharset.this.strictUTF8) {
                return cr;
            }
            in.reset();
            out.reset();
            this.cdISO_8859_1 = StandardCharsets.ISO_8859_1.newDecoder();
            return this.cdISO_8859_1.decode(in, out, false);
        }
    }
}
