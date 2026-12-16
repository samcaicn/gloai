package com.bytedance.android.sodecompress.parser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MetadataParser {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private interface ParserState {
        public static final String READ_BLOCK_POINT = "read_block_point";
        public static final String READ_ORIGIN_INFO = "read_origin_info";
        public static final String START_CONFIG = "config";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        switch(r15) {
            case 0: goto L55;
            case 1: goto L40;
            case 2: goto L27;
            default: goto L65;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r2.binaryPoint != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        r2.binaryPoint = new java.util.LinkedHashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        r6 = r11.split(" ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r6.length != 3) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        r11 = java.lang.Long.parseLong(r6[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r11 <= r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        r2.binaryPoint.put(libraryAdapter(r6[0]), new com.bytedance.android.sodecompress.model.Pair<>(java.lang.Long.valueOf(r11), r6[2]));
        r10 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        if (r10 > 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
    
        r2.originLength = r8;
        r0.add(r2);
        r2 = new com.bytedance.android.sodecompress.model.Metadata();
        r13 = com.bytedance.android.sodecompress.parser.MetadataParser.ParserState.START_CONFIG;
        r8 = 0;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0142, code lost:
    
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0108, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
    
        throw new com.bytedance.android.sodecompress.exception.InvalidMetadataFileFormatException("Invalid file format while read so info: " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c4, code lost:
    
        r6 = r11.split(" ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        if (r6.length != 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cd, code lost:
    
        if (r2.blockPoint != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cf, code lost:
    
        r2.blockPoint = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
    
        if (r2.decompressEndPoint != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
    
        r2.decompressEndPoint = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e1, code lost:
    
        r2.blockPoint.add(java.lang.Long.valueOf(java.lang.Long.parseLong(r6[0])));
        r2.decompressEndPoint.add(java.lang.Long.valueOf(java.lang.Long.parseLong(r6[1])));
        r10 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0102, code lost:
    
        if (r10 > 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0104, code lost:
    
        r10 = r2.soNum;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0121, code lost:
    
        throw new com.bytedance.android.sodecompress.exception.InvalidMetadataFileFormatException("Invalid file format while read block point: " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0122, code lost:
    
        r6 = r11.split(" ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0127, code lost:
    
        if (r6.length != 3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0129, code lost:
    
        r2.name = r6[0];
        r2.blockNum = java.lang.Integer.parseInt(r6[1]);
        r2.soNum = java.lang.Integer.parseInt(r6[2]);
        r10 = r2.blockNum;
        r13 = com.bytedance.android.sodecompress.parser.MetadataParser.ParserState.READ_BLOCK_POINT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015b, code lost:
    
        throw new com.bytedance.android.sodecompress.exception.InvalidMetadataFileFormatException("Invalid file format while read config: " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0063, code lost:
    
        throw new com.bytedance.android.sodecompress.exception.InvalidMetadataFileFormatException("Unknown file format while read metadata!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<com.bytedance.android.sodecompress.model.Metadata> parse(java.io.InputStream r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sodecompress.parser.MetadataParser.parse(java.io.InputStream):java.util.List");
    }

    private static String libraryAdapter(String str) {
        if (str.split("/").length != 2 || str.startsWith("lib/")) {
            return str;
        }
        return "lib/" + str;
    }

    private static boolean isEmpty(String str) {
        return str == null || "".equals(str.trim());
    }
}
