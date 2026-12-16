package com.android.i18n.timezone;

import com.android.i18n.timezone.CountryTimeZones;
import com.android.i18n.timezone.XmlUtils;
import com.android.i18n.util.Log;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class TimeZoneFinder {
    private static final String COUNTRY_CODE_ATTRIBUTE = "code";
    private static final String COUNTRY_ELEMENT = "country";
    private static final String COUNTRY_ZONES_ELEMENT = "countryzones";
    private static final String DEFAULT_TIME_ZONE_BOOST_ATTRIBUTE = "defaultBoost";
    private static final String DEFAULT_TIME_ZONE_ID_ATTRIBUTE = "default";
    private static final String EVER_USES_UTC_ATTRIBUTE = "everutc";
    private static final String IANA_VERSION_ATTRIBUTE = "ianaversion";
    private static final String TIMEZONES_ELEMENT = "timezones";
    public static final String TZLOOKUP_FILE_NAME = "tzlookup.xml";
    private static final String ZONE_ALTERNATIVE_IDS_ATTRIBUTE = "alts";
    private static final String ZONE_ID_ELEMENT = "id";
    private static final String ZONE_NOT_USED_AFTER_ATTRIBUTE = "notafter";
    private static final String ZONE_SHOW_IN_PICKER_ATTRIBUTE = "picker";
    private static TimeZoneFinder instance;
    private CountryTimeZones lastCountryTimeZones;
    private final XmlUtils.ReaderSupplier xmlSource;

    private TimeZoneFinder(XmlUtils.ReaderSupplier xmlSource) {
        this.xmlSource = xmlSource;
    }

    public static TimeZoneFinder getInstance() {
        synchronized (TimeZoneFinder.class) {
            if (instance == null) {
                String[] tzLookupFilePaths = TimeZoneDataFiles.getTimeZoneFilePaths(TZLOOKUP_FILE_NAME);
                instance = createInstanceWithFallback(tzLookupFilePaths);
            }
        }
        return instance;
    }

    public static TimeZoneFinder createInstanceWithFallback(String... tzLookupFilePaths) {
        IOException lastException = null;
        int length = tzLookupFilePaths.length;
        for (int i = 0; i < length; i++) {
            String tzLookupFilePath = tzLookupFilePaths[i];
            try {
                return createInstance(tzLookupFilePath);
            } catch (IOException e) {
                if (lastException != null) {
                    e.addSuppressed(lastException);
                }
                lastException = e;
            }
        }
        Log.e("No valid file found in set: " + Arrays.toString(tzLookupFilePaths) + " Printing exceptions and falling back to empty map.", lastException);
        return createInstanceForTests("<timezones><countryzones /></timezones>");
    }

    public static TimeZoneFinder createInstance(String path) throws IOException {
        XmlUtils.ReaderSupplier xmlSupplier = XmlUtils.ReaderSupplier.forFile(path, StandardCharsets.UTF_8);
        return new TimeZoneFinder(xmlSupplier);
    }

    public static TimeZoneFinder createInstanceForTests(String xml) {
        return new TimeZoneFinder(XmlUtils.ReaderSupplier.forString(xml));
    }

    public void validate() throws IOException {
        try {
            processXml(new TimeZonesValidator());
        } catch (XmlPullParserException e) {
            throw new IOException("Parsing error", e);
        }
    }

    public String getIanaVersion() {
        IanaVersionExtractor ianaVersionExtractor = new IanaVersionExtractor();
        try {
            processXml(ianaVersionExtractor);
            return ianaVersionExtractor.getIanaVersion();
        } catch (IOException | XmlPullParserException e) {
            return null;
        }
    }

    public CountryZonesFinder getCountryZonesFinder() {
        CountryZonesLookupExtractor extractor = new CountryZonesLookupExtractor();
        try {
            processXml(extractor);
            return extractor.getCountryZonesLookup();
        } catch (IOException | XmlPullParserException e) {
            Log.w("Error reading country zones ", e);
            return null;
        }
    }

    public CountryTimeZones lookupCountryTimeZones(String countryIso) {
        synchronized (this) {
            if (this.lastCountryTimeZones != null && this.lastCountryTimeZones.matchesCountryCode(countryIso)) {
                return this.lastCountryTimeZones;
            }
            SelectiveCountryTimeZonesExtractor extractor = new SelectiveCountryTimeZonesExtractor(countryIso);
            try {
                processXml(extractor);
                CountryTimeZones countryTimeZones = extractor.getValidatedCountryTimeZones();
                if (countryTimeZones == null) {
                    return null;
                }
                synchronized (this) {
                    this.lastCountryTimeZones = countryTimeZones;
                }
                return countryTimeZones;
            } catch (IOException | XmlPullParserException e) {
                Log.w("Error reading country zones ", e);
                return null;
            }
        }
    }

    private void processXml(TimeZonesProcessor processor) throws XmlPullParserException, IOException {
        Reader reader = this.xmlSource.get();
        try {
            XmlPullParserFactory xmlPullParserFactory = XmlPullParserFactory.newInstance();
            xmlPullParserFactory.setNamespaceAware(false);
            XmlPullParser parser = xmlPullParserFactory.newPullParser();
            parser.setInput(reader);
            XmlUtils.findNextStartTagOrThrowNoRecurse(parser, TIMEZONES_ELEMENT);
            String ianaVersion = parser.getAttributeValue(null, IANA_VERSION_ATTRIBUTE);
            if (processor.processHeader(ianaVersion)) {
                XmlUtils.findNextStartTagOrThrowNoRecurse(parser, COUNTRY_ZONES_ELEMENT);
                if (processCountryZones(parser, processor)) {
                    XmlUtils.checkOnEndTag(parser, COUNTRY_ZONES_ELEMENT);
                    parser.next();
                    XmlUtils.consumeUntilEndTag(parser, TIMEZONES_ELEMENT);
                    XmlUtils.checkOnEndTag(parser, TIMEZONES_ELEMENT);
                    if (reader != null) {
                        reader.close();
                        return;
                    }
                    return;
                }
                if (reader != null) {
                    reader.close();
                    return;
                }
                return;
            }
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

    private static boolean processCountryZones(XmlPullParser parser, TimeZonesProcessor processor) throws IOException, XmlPullParserException {
        while (XmlUtils.findNextStartTagOrEndTagNoRecurse(parser, COUNTRY_ELEMENT)) {
            String code = parser.getAttributeValue(null, COUNTRY_CODE_ATTRIBUTE);
            if (code != null && !code.isEmpty()) {
                String defaultTimeZoneId = parser.getAttributeValue(null, "default");
                if (defaultTimeZoneId != null && !defaultTimeZoneId.isEmpty()) {
                    boolean defaultTimeZoneBoost = XmlUtils.parseBooleanAttribute(parser, DEFAULT_TIME_ZONE_BOOST_ATTRIBUTE, false).booleanValue();
                    Boolean everUsesUtc = XmlUtils.parseBooleanAttribute(parser, EVER_USES_UTC_ATTRIBUTE, null);
                    if (everUsesUtc == null) {
                        throw new XmlPullParserException("Unable to find UTC hint attribute (everutc): " + parser.getPositionDescription());
                    }
                    String debugInfo = parser.getPositionDescription();
                    List<CountryTimeZones.TimeZoneMapping> timeZoneMappings = parseTimeZoneMappings(parser);
                    boolean result = processor.processCountryZones(code, defaultTimeZoneId, defaultTimeZoneBoost, everUsesUtc.booleanValue(), timeZoneMappings, debugInfo);
                    if (!result) {
                        return false;
                    }
                    XmlUtils.checkOnEndTag(parser, COUNTRY_ELEMENT);
                } else {
                    throw new XmlPullParserException("Unable to find default time zone ID: " + parser.getPositionDescription());
                }
            } else {
                throw new XmlPullParserException("Unable to find country code: " + parser.getPositionDescription());
            }
        }
        return true;
    }

    private static List<CountryTimeZones.TimeZoneMapping> parseTimeZoneMappings(XmlPullParser parser) throws IOException, XmlPullParserException {
        List<CountryTimeZones.TimeZoneMapping> timeZoneMappings = new ArrayList<>();
        while (XmlUtils.findNextStartTagOrEndTagNoRecurse(parser, ZONE_ID_ELEMENT)) {
            boolean showInPicker = XmlUtils.parseBooleanAttribute(parser, ZONE_SHOW_IN_PICKER_ATTRIBUTE, true).booleanValue();
            Long notUsedAfter = XmlUtils.parseLongAttribute(parser, ZONE_NOT_USED_AFTER_ATTRIBUTE, null);
            List<String> alternativeIds = XmlUtils.parseStringListAttribute(parser, ZONE_ALTERNATIVE_IDS_ATTRIBUTE, Collections.emptyList());
            String zoneIdString = XmlUtils.consumeText(parser);
            XmlUtils.checkOnEndTag(parser, ZONE_ID_ELEMENT);
            if (zoneIdString == null || zoneIdString.length() == 0) {
                throw new XmlPullParserException("Missing text for id): " + parser.getPositionDescription());
            }
            String internedZoneIdString = zoneIdString.intern();
            List<String> internedAlternativeIds = internStrings(alternativeIds);
            CountryTimeZones.TimeZoneMapping timeZoneMapping = new CountryTimeZones.TimeZoneMapping(internedZoneIdString, showInPicker, notUsedAfter, internedAlternativeIds);
            timeZoneMappings.add(timeZoneMapping);
        }
        return Collections.unmodifiableList(timeZoneMappings);
    }

    private static List<String> internStrings(List<String> stringsToIntern) {
        if (stringsToIntern.isEmpty()) {
            return stringsToIntern;
        }
        List<String> internedStrings = new ArrayList<>(stringsToIntern.size());
        for (String stringToIntern : stringsToIntern) {
            internedStrings.add(stringToIntern.intern());
        }
        return internedStrings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface TimeZonesProcessor {
        public static final boolean CONTINUE = true;
        public static final boolean HALT = false;

        default boolean processHeader(String ianaVersion) throws XmlPullParserException {
            return true;
        }

        default boolean processCountryZones(String countryIso, String defaultTimeZoneId, boolean defaultTimeZoneBoost, boolean everUsesUtc, List<CountryTimeZones.TimeZoneMapping> timeZoneMappings, String debugInfo) throws XmlPullParserException {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class TimeZonesValidator implements TimeZonesProcessor {
        private final Set<String> knownCountryCodes;

        private TimeZonesValidator() {
            this.knownCountryCodes = new HashSet();
        }

        @Override // com.android.i18n.timezone.TimeZoneFinder.TimeZonesProcessor
        public boolean processCountryZones(String countryIso, String defaultTimeZoneId, boolean defaultTimeZoneBoost, boolean everUsesUtc, List<CountryTimeZones.TimeZoneMapping> timeZoneMappings, String debugInfo) throws XmlPullParserException {
            if (!XmlUtils.normalizeCountryIso(countryIso).equals(countryIso)) {
                throw new XmlPullParserException("Country code: " + countryIso + " is not normalized at " + debugInfo);
            }
            if (this.knownCountryCodes.contains(countryIso)) {
                throw new XmlPullParserException("Second entry for country code: " + countryIso + " at " + debugInfo);
            }
            if (timeZoneMappings.isEmpty()) {
                throw new XmlPullParserException("No time zone IDs for country code: " + countryIso + " at " + debugInfo);
            }
            if (!CountryTimeZones.TimeZoneMapping.containsTimeZoneId(timeZoneMappings, defaultTimeZoneId)) {
                throw new XmlPullParserException("defaultTimeZoneId for country code: " + countryIso + " is not one of the zones " + timeZoneMappings + " at " + debugInfo);
            }
            this.knownCountryCodes.add(countryIso);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class IanaVersionExtractor implements TimeZonesProcessor {
        private String ianaVersion;

        private IanaVersionExtractor() {
        }

        @Override // com.android.i18n.timezone.TimeZoneFinder.TimeZonesProcessor
        public boolean processHeader(String ianaVersion) throws XmlPullParserException {
            this.ianaVersion = ianaVersion;
            return false;
        }

        public String getIanaVersion() {
            return this.ianaVersion;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class CountryZonesLookupExtractor implements TimeZonesProcessor {
        private List<CountryTimeZones> countryTimeZonesList;

        private CountryZonesLookupExtractor() {
            this.countryTimeZonesList = new ArrayList(250);
        }

        @Override // com.android.i18n.timezone.TimeZoneFinder.TimeZonesProcessor
        public boolean processCountryZones(String countryIso, String defaultTimeZoneId, boolean defaultTimeZoneBoost, boolean everUsesUtc, List<CountryTimeZones.TimeZoneMapping> timeZoneMappings, String debugInfo) throws XmlPullParserException {
            CountryTimeZones countryTimeZones = CountryTimeZones.createValidated(countryIso, defaultTimeZoneId, defaultTimeZoneBoost, everUsesUtc, timeZoneMappings, debugInfo);
            this.countryTimeZonesList.add(countryTimeZones);
            return true;
        }

        CountryZonesFinder getCountryZonesLookup() {
            return new CountryZonesFinder(this.countryTimeZonesList);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class SelectiveCountryTimeZonesExtractor implements TimeZonesProcessor {
        private final String countryCodeToMatch;
        private CountryTimeZones validatedCountryTimeZones;

        private SelectiveCountryTimeZonesExtractor(String countryCodeToMatch) {
            this.countryCodeToMatch = XmlUtils.normalizeCountryIso(countryCodeToMatch);
        }

        @Override // com.android.i18n.timezone.TimeZoneFinder.TimeZonesProcessor
        public boolean processCountryZones(String countryIso, String defaultTimeZoneId, boolean defaultTimeZoneBoost, boolean everUsesUtc, List<CountryTimeZones.TimeZoneMapping> timeZoneMappings, String debugInfo) {
            String countryIso2 = XmlUtils.normalizeCountryIso(countryIso);
            if (!this.countryCodeToMatch.equals(countryIso2)) {
                return true;
            }
            this.validatedCountryTimeZones = CountryTimeZones.createValidated(countryIso2, defaultTimeZoneId, defaultTimeZoneBoost, everUsesUtc, timeZoneMappings, debugInfo);
            return false;
        }

        CountryTimeZones getValidatedCountryTimeZones() {
            return this.validatedCountryTimeZones;
        }
    }
}
