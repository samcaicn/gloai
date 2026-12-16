package com.android.i18n.timezone;

import com.android.i18n.timezone.TelephonyNetwork;
import com.android.i18n.timezone.XmlUtils;
import com.android.i18n.util.Log;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class TelephonyLookup {
    private static final String COUNTRY_ISO_CODE_ATTRIBUTE = "country";
    private static final String MOBILE_COUNTRY_CODE_ATTRIBUTE = "mcc";
    private static final String MOBILE_NETWORK_CODE_ATTRIBUTE = "mnc";
    private static final String NETWORKS_ELEMENT = "networks";
    private static final String NETWORK_ELEMENT = "network";
    public static final String TELEPHONYLOOKUP_FILE_NAME = "telephonylookup.xml";
    private static final String TELEPHONY_LOOKUP_ELEMENT = "telephony_lookup";
    private static TelephonyLookup instance;
    private final XmlUtils.ReaderSupplier xmlSource;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface TelephonyNetworkProcessor {
        public static final boolean CONTINUE = true;
        public static final boolean HALT = false;

        void processNetwork(String str, String str2, String str3, String str4) throws XmlPullParserException;
    }

    private TelephonyLookup(XmlUtils.ReaderSupplier xmlSource) {
        this.xmlSource = xmlSource;
    }

    public static TelephonyLookup getInstance() {
        synchronized (TelephonyLookup.class) {
            if (instance == null) {
                String[] telephonyLookupFilePaths = TimeZoneDataFiles.getTimeZoneFilePaths(TELEPHONYLOOKUP_FILE_NAME);
                instance = createInstanceWithFallback(telephonyLookupFilePaths);
            }
        }
        return instance;
    }

    public static TelephonyLookup createInstanceWithFallback(String... telephonyLookupFilePaths) {
        IOException lastException = null;
        int length = telephonyLookupFilePaths.length;
        for (int i = 0; i < length; i++) {
            String tzLookupFilePath = telephonyLookupFilePaths[i];
            try {
                return createInstance(tzLookupFilePath);
            } catch (IOException e) {
                if (lastException != null) {
                    e.addSuppressed(lastException);
                }
                lastException = e;
            }
        }
        Log.e("No valid file found in set: " + Arrays.toString(telephonyLookupFilePaths) + " Printing exceptions and falling back to empty map.", lastException);
        return createInstanceForTests("<telephony_lookup><networks /></telephony_lookup>");
    }

    public static TelephonyLookup createInstance(String path) throws IOException {
        XmlUtils.ReaderSupplier xmlSupplier = XmlUtils.ReaderSupplier.forFile(path, StandardCharsets.UTF_8);
        return new TelephonyLookup(xmlSupplier);
    }

    public static TelephonyLookup createInstanceForTests(String xml) {
        return new TelephonyLookup(XmlUtils.ReaderSupplier.forString(xml));
    }

    public void validate() throws IOException {
        try {
            processXml(new TelephonyNetworkValidator());
        } catch (XmlPullParserException e) {
            throw new IOException("Parsing error", e);
        }
    }

    public TelephonyNetworkFinder getTelephonyNetworkFinder() {
        TelephonyNetworksExtractor extractor = new TelephonyNetworksExtractor();
        try {
            processXml(extractor);
            return extractor.getTelephonyNetworkFinder();
        } catch (IOException | XmlPullParserException e) {
            Log.w("Error reading telephony networks", e);
            return null;
        }
    }

    private void processXml(TelephonyNetworkProcessor processor) throws XmlPullParserException, IOException {
        Reader reader = this.xmlSource.get();
        try {
            XmlPullParserFactory xmlPullParserFactory = XmlPullParserFactory.newInstance();
            xmlPullParserFactory.setNamespaceAware(false);
            XmlPullParser parser = xmlPullParserFactory.newPullParser();
            parser.setInput(reader);
            XmlUtils.findNextStartTagOrThrowNoRecurse(parser, TELEPHONY_LOOKUP_ELEMENT);
            XmlUtils.findNextStartTagOrThrowNoRecurse(parser, NETWORKS_ELEMENT);
            processNetworks(parser, processor);
            XmlUtils.checkOnEndTag(parser, NETWORKS_ELEMENT);
            parser.next();
            XmlUtils.consumeUntilEndTag(parser, TELEPHONY_LOOKUP_ELEMENT);
            XmlUtils.checkOnEndTag(parser, TELEPHONY_LOOKUP_ELEMENT);
            if (reader != null) {
                reader.close();
            }
        } catch (Throwable th) {
            if (reader != null) {
                try {
                    reader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static void processNetworks(XmlPullParser parser, TelephonyNetworkProcessor processor) throws IOException, XmlPullParserException {
        while (XmlUtils.findNextStartTagOrEndTagNoRecurse(parser, NETWORK_ELEMENT)) {
            String mcc = parser.getAttributeValue(null, MOBILE_COUNTRY_CODE_ATTRIBUTE);
            if (mcc == null) {
                throw new XmlPullParserException("Unable to find mcc: " + parser.getPositionDescription());
            }
            String mnc = parser.getAttributeValue(null, MOBILE_NETWORK_CODE_ATTRIBUTE);
            if (mnc == null) {
                throw new XmlPullParserException("Unable to find mnc: " + parser.getPositionDescription());
            }
            String countryCode = parser.getAttributeValue(null, COUNTRY_ISO_CODE_ATTRIBUTE);
            if (countryCode == null) {
                throw new XmlPullParserException("Unable to find country: " + parser.getPositionDescription());
            }
            String debugInfo = parser.getPositionDescription();
            processor.processNetwork(mcc, mnc, countryCode, debugInfo);
            parser.next();
            XmlUtils.consumeUntilEndTag(parser, NETWORK_ELEMENT);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class TelephonyNetworkValidator implements TelephonyNetworkProcessor {
        private final Set<TelephonyNetwork.MccMnc> knownMccMncs;

        private TelephonyNetworkValidator() {
            this.knownMccMncs = new HashSet();
        }

        @Override // com.android.i18n.timezone.TelephonyLookup.TelephonyNetworkProcessor
        public void processNetwork(String mcc, String mnc, String countryIso, String debugInfo) throws XmlPullParserException {
            if (mcc == null || mcc.length() != 3 || !isAsciiNumeric(mcc)) {
                throw new XmlPullParserException("MCC is not valid: mcc=" + mcc + " at " + debugInfo);
            }
            if (mnc == null || ((mnc.length() != 2 && mnc.length() != 3) || !isAsciiNumeric(mnc))) {
                throw new XmlPullParserException("MNC is not valid: mnc=" + mnc + " at " + debugInfo);
            }
            if (!XmlUtils.normalizeCountryIso(countryIso).equals(countryIso)) {
                throw new XmlPullParserException("Country code: " + countryIso + " is not normalized at " + debugInfo);
            }
            TelephonyNetwork.MccMnc mccMnc = new TelephonyNetwork.MccMnc(mcc, mnc);
            if (this.knownMccMncs.contains(mccMnc)) {
                throw new XmlPullParserException("Second entry for MCC + MNC: " + mccMnc + " at " + debugInfo);
            }
            this.knownMccMncs.add(mccMnc);
        }

        private static boolean isAsciiNumeric(String string) {
            for (int i = 0; i < string.length(); i++) {
                char character = string.charAt(i);
                if (character < '0' || character > '9') {
                    return false;
                }
            }
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class TelephonyNetworksExtractor implements TelephonyNetworkProcessor {
        private List<TelephonyNetwork> networksList;

        private TelephonyNetworksExtractor() {
            this.networksList = new ArrayList(10);
        }

        @Override // com.android.i18n.timezone.TelephonyLookup.TelephonyNetworkProcessor
        public void processNetwork(String mcc, String mnc, String countryIso, String debugInfo) throws XmlPullParserException {
            TelephonyNetwork network = TelephonyNetwork.create(mcc, mnc, countryIso);
            this.networksList.add(network);
        }

        TelephonyNetworkFinder getTelephonyNetworkFinder() {
            return TelephonyNetworkFinder.create(this.networksList);
        }
    }
}
