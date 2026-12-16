package com.motion.core.olive.decoder.jpeg;

import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegSectionParser {
    private static final int BIT_OFFSET = 8;
    private static final String TAG = "JpegSectionParser";
    private static final Logger logger = Logger.getLogger(TAG);

    public static List<JpegSection> parseStream(InputStream inputStream) {
        return parseStream(inputStream, false, false);
    }

    public static List<JpegSection> parseStream(InputStream inputStream, boolean onlyXmp) {
        return parseStream(inputStream, onlyXmp, false);
    }

    public static List<JpegSection> parseStream(InputStream inputStream, boolean onlyXmp, boolean onlyMpf) {
        return parse(inputStream, onlyXmp, onlyMpf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f3, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<com.motion.core.olive.decoder.jpeg.JpegSection> parse(java.io.InputStream r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motion.core.olive.decoder.jpeg.JpegSectionParser.parse(java.io.InputStream, boolean, boolean):java.util.List");
    }
}
