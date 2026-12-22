package com.android.internal.telephony.phonenumbers.metadata.init;

import com.android.internal.telephony.phonenumbers.Phonemetadata;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final class MetadataParser {
    private static final Logger logger = Logger.getLogger(MetadataParser.class.getName());
    private final boolean strictMode;

    public static MetadataParser newLenientParser() {
        return new MetadataParser(false);
    }

    public static MetadataParser newStrictParser() {
        return new MetadataParser(true);
    }

    private MetadataParser(boolean z) {
        this.strictMode = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Collection<com.android.internal.telephony.phonenumbers.Phonemetadata.PhoneMetadata> parse(java.io.InputStream r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L7
            java.util.List r5 = r5.handleNullSource()
            return r5
        L7:
            r0 = 0
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L38
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L38
            com.android.internal.telephony.phonenumbers.Phonemetadata$PhoneMetadataCollection r0 = new com.android.internal.telephony.phonenumbers.Phonemetadata$PhoneMetadataCollection     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            r0.<init>()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            r0.readExternal(r1)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            java.util.List r2 = r0.getMetadataList()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            if (r2 != 0) goto L2b
            java.util.List r6 = r0.getMetadataList()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            r5.close(r1)
            return r6
        L27:
            r0 = move-exception
            goto L44
        L29:
            r0 = move-exception
            goto L3c
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            java.lang.String r2 = "Empty metadata"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            throw r0     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
        L33:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L44
        L38:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L3c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "Unable to parse metadata file"
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L27
            throw r2     // Catch: java.lang.Throwable -> L27
        L44:
            if (r1 == 0) goto L4a
            r5.close(r1)
            goto L4d
        L4a:
            r5.close(r6)
        L4d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.phonenumbers.metadata.init.MetadataParser.parse(java.io.InputStream):java.util.Collection");
    }

    private List<Phonemetadata.PhoneMetadata> handleNullSource() {
        if (this.strictMode) {
            throw new IllegalArgumentException("Source cannot be null");
        }
        return Collections.emptyList();
    }

    private void close(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException e) {
            logger.log(Level.WARNING, "Error closing input stream (ignored)", (Throwable) e);
        }
    }
}
