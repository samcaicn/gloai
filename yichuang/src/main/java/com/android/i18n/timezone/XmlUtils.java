package com.android.i18n.timezone;

import com.android.i18n.timezone.XmlUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class XmlUtils {
    private static final String FALSE_ATTRIBUTE_VALUE = "n";
    private static final String TRUE_ATTRIBUTE_VALUE = "y";

    private XmlUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long parseLongAttribute(XmlPullParser parser, String attributeName, Long defaultValue) throws XmlPullParserException {
        String attributeValueString = parser.getAttributeValue(null, attributeName);
        if (attributeValueString == null) {
            return defaultValue;
        }
        try {
            return Long.valueOf(Long.parseLong(attributeValueString));
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Attribute \"" + attributeName + "\" is not a long value: " + parser.getPositionDescription());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean parseBooleanAttribute(XmlPullParser parser, String attributeName, Boolean defaultValue) throws XmlPullParserException {
        String attributeValueString = parser.getAttributeValue(null, attributeName);
        if (attributeValueString == null) {
            return defaultValue;
        }
        boolean isTrue = "y".equals(attributeValueString);
        if (!isTrue && !FALSE_ATTRIBUTE_VALUE.equals(attributeValueString)) {
            throw new XmlPullParserException("Attribute \"" + attributeName + "\" is not \"y\" or \"n\": " + parser.getPositionDescription());
        }
        return Boolean.valueOf(isTrue);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<String> parseStringListAttribute(XmlPullParser parser, String attributeName, List<String> defaultValue) throws XmlPullParserException {
        String attributeValueString = parser.getAttributeValue(null, attributeName);
        if (attributeValueString == null) {
            return defaultValue;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(attributeValueString, ",", false);
        ArrayList<String> strings = new ArrayList<>();
        while (stringTokenizer.hasMoreTokens()) {
            strings.add(stringTokenizer.nextToken());
        }
        strings.trimToSize();
        return strings;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void findNextStartTagOrThrowNoRecurse(XmlPullParser parser, String elementName) throws IOException, XmlPullParserException {
        if (!findNextStartTagOrEndTagNoRecurse(parser, elementName)) {
            throw new XmlPullParserException("No next element found with name " + elementName);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean findNextStartTagOrEndTagNoRecurse(XmlPullParser parser, String elementName) throws IOException, XmlPullParserException {
        while (true) {
            int type = parser.next();
            if (type != 1) {
                switch (type) {
                    case 2:
                        String currentElementName = parser.getName();
                        if (!elementName.equals(currentElementName)) {
                            parser.next();
                            consumeUntilEndTag(parser, currentElementName);
                            break;
                        } else {
                            return true;
                        }
                    case 3:
                        return false;
                }
            } else {
                throw new XmlPullParserException("Unexpected end of document while looking for " + elementName);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void consumeUntilEndTag(XmlPullParser parser, String elementName) throws IOException, XmlPullParserException {
        if (isEndTag(parser, elementName)) {
            return;
        }
        int requiredDepth = parser.getDepth();
        if (parser.getEventType() == 2) {
            requiredDepth--;
        }
        while (parser.getEventType() != 1) {
            int type = parser.next();
            int currentDepth = parser.getDepth();
            if (currentDepth < requiredDepth) {
                throw new XmlPullParserException("Unexpected depth while looking for end tag: " + parser.getPositionDescription());
            }
            if (currentDepth == requiredDepth && type == 3) {
                if (elementName.equals(parser.getName())) {
                    return;
                } else {
                    throw new XmlPullParserException("Unexpected eng tag: " + parser.getPositionDescription());
                }
            }
        }
        throw new XmlPullParserException("Unexpected end of document");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkOnEndTag(XmlPullParser parser, String elementName) throws XmlPullParserException {
        if (!isEndTag(parser, elementName)) {
            throw new XmlPullParserException("Unexpected tag encountered: " + parser.getPositionDescription());
        }
    }

    private static boolean isEndTag(XmlPullParser parser, String elementName) throws XmlPullParserException {
        return parser.getEventType() == 3 && parser.getName().equals(elementName);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String normalizeCountryIso(String countryIso) {
        return countryIso.toLowerCase(Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String consumeText(XmlPullParser parser) throws IOException, XmlPullParserException {
        int type = parser.next();
        if (type == 4) {
            String text = parser.getText();
            int type2 = parser.next();
            if (type2 != 3) {
                throw new XmlPullParserException("Unexpected nested tag or end of document when expecting text: type=" + type2 + " at " + parser.getPositionDescription());
            }
            return text;
        }
        throw new XmlPullParserException("Text not found. Found type=" + type + " at " + parser.getPositionDescription());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    interface ReaderSupplier {
        Reader get() throws IOException;

        static ReaderSupplier forFile(String fileName, final Charset charSet) throws IOException {
            final Path file = Paths.get(fileName, new String[0]);
            if (!Files.exists(file, new LinkOption[0])) {
                throw new FileNotFoundException(fileName + " does not exist");
            }
            if (!Files.isRegularFile(file, new LinkOption[0]) && Files.isReadable(file)) {
                throw new IOException(fileName + " must be a regular readable file.");
            }
            return new ReaderSupplier() { // from class: com.android.i18n.timezone.XmlUtils$ReaderSupplier$$ExternalSyntheticLambda0
                @Override // com.android.i18n.timezone.XmlUtils.ReaderSupplier
                public final Reader get() {
                    Reader newBufferedReader;
                    newBufferedReader = Files.newBufferedReader(file, charSet);
                    return newBufferedReader;
                }
            };
        }

        static ReaderSupplier forString(final String xml) {
            return new ReaderSupplier() { // from class: com.android.i18n.timezone.XmlUtils$ReaderSupplier$$ExternalSyntheticLambda1
                @Override // com.android.i18n.timezone.XmlUtils.ReaderSupplier
                public final Reader get() {
                    return XmlUtils.ReaderSupplier.lambda$forString$1(xml);
                }
            };
        }

        static /* synthetic */ Reader lambda$forString$1(String xml) throws IOException {
            return new StringReader(xml);
        }
    }
}
