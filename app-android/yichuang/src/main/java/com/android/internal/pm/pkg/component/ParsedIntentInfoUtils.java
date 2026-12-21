package com.android.internal.pm.pkg.component;

import android.content.IntentFilter;
import android.content.UriRelativeFilter;
import android.content.UriRelativeFilterGroup;
import android.content.pm.parsing.result.ParseInput;
import android.content.pm.parsing.result.ParseResult;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import com.android.internal.R;
import com.android.internal.hidden_from_bootclasspath.android.content.pm.Flags;
import com.android.internal.pm.pkg.parsing.ParsingPackage;
import com.android.internal.pm.pkg.parsing.ParsingPackageUtils;
import com.android.internal.pm.pkg.parsing.ParsingUtils;
import com.android.internal.vibrator.persistence.XmlConstants;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ParsedIntentInfoUtils {
    public static final boolean DEBUG = false;
    private static final String TAG = "PackageParsing";

    public static ParseResult<ParsedIntentInfoImpl> parseIntentInfo(String className, ParsingPackage pkg, Resources res, XmlResourceParser parser, boolean allowGlobs, boolean allowAutoVerify, ParseInput input) throws XmlPullParserException, IOException {
        int i;
        int depth;
        ParseResult result;
        ParsedIntentInfoImpl intentInfo = new ParsedIntentInfoImpl();
        IntentFilter intentFilter = intentInfo.getIntentFilter();
        TypedArray sa = res.obtainAttributes(parser, R.styleable.AndroidManifestIntentFilter);
        int i2 = 2;
        int i3 = 0;
        try {
            intentFilter.setPriority(sa.getInt(2, 0));
            int i4 = 3;
            intentFilter.setOrder(sa.getInt(3, 0));
            TypedValue v = sa.peekValue(0);
            if (v != null) {
                intentInfo.setLabelRes(v.resourceId);
                if (v.resourceId == 0) {
                    intentInfo.setNonLocalizedLabel(v.coerceToString());
                }
            }
            if (ParsingPackageUtils.sUseRoundIcon) {
                intentInfo.setIcon(sa.getResourceId(7, 0));
            }
            int i5 = 1;
            if (intentInfo.getIcon() == 0) {
                intentInfo.setIcon(sa.getResourceId(1, 0));
            }
            if (allowAutoVerify) {
                intentFilter.setAutoVerify(sa.getBoolean(6, false));
            }
            sa.recycle();
            int depth2 = parser.getDepth();
            while (true) {
                int type = parser.next();
                if (type != i5 && (type != i4 || parser.getDepth() > depth2)) {
                    if (type == i2 && !ParsingPackageUtils.getAconfigFlags().skipCurrentElement(parser)) {
                        String nodeName = parser.getName();
                        switch (nodeName.hashCode()) {
                            case -1422950858:
                                if (nodeName.equals("action")) {
                                    i = i3;
                                    break;
                                }
                                break;
                            case -1194267734:
                                if (nodeName.equals("uri-relative-filter-group")) {
                                    i = i4;
                                    break;
                                }
                                break;
                            case 3076010:
                                if (nodeName.equals("data")) {
                                    i = i2;
                                    break;
                                }
                                break;
                            case 50511102:
                                if (nodeName.equals("category")) {
                                    i = i5;
                                    break;
                                }
                                break;
                        }
                        i = -1;
                        switch (i) {
                            case 0:
                                depth = depth2;
                                String value = parser.getAttributeValue(ParsingUtils.ANDROID_RES_NAMESPACE, XmlConstants.ATTRIBUTE_NAME);
                                if (value == null) {
                                    result = input.error("No value supplied for <android:name>");
                                    break;
                                } else if (value.isEmpty()) {
                                    intentFilter.addAction(value);
                                    result = input.deferError("No value supplied for <android:name>", 151163173L);
                                    break;
                                } else {
                                    intentFilter.addAction(value);
                                    result = input.success((Object) null);
                                    break;
                                }
                            case 1:
                                depth = depth2;
                                String value2 = parser.getAttributeValue(ParsingUtils.ANDROID_RES_NAMESPACE, XmlConstants.ATTRIBUTE_NAME);
                                if (value2 == null) {
                                    result = input.error("No value supplied for <android:name>");
                                    break;
                                } else if (value2.isEmpty()) {
                                    intentFilter.addCategory(value2);
                                    result = input.deferError("No value supplied for <android:name>", 151163173L);
                                    break;
                                } else {
                                    intentFilter.addCategory(value2);
                                    result = input.success((Object) null);
                                    break;
                                }
                            case 2:
                                depth = depth2;
                                result = parseData(intentInfo, res, parser, allowGlobs, input);
                                break;
                            case 3:
                                if (!Flags.relativeReferenceIntentFilters()) {
                                    depth = depth2;
                                    break;
                                } else {
                                    depth = depth2;
                                    result = parseRelRefGroup(intentInfo, pkg, res, parser, allowGlobs, input);
                                    break;
                                }
                            default:
                                depth = depth2;
                                break;
                        }
                        result = ParsingUtils.unknownTag("<intent-filter>", pkg, parser, input);
                        if (result.isError()) {
                            return input.error(result);
                        }
                        depth2 = depth;
                        i2 = 2;
                        i3 = 0;
                        i4 = 3;
                        i5 = 1;
                    }
                }
            }
            intentInfo.setHasDefault(intentFilter.hasCategory("android.intent.category.DEFAULT"));
            return input.success(intentInfo);
        } catch (Throwable th) {
            sa.recycle();
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0049. Please report as an issue. */
    private static ParseResult<ParsedIntentInfo> parseRelRefGroup(ParsedIntentInfo intentInfo, ParsingPackage pkg, Resources res, XmlResourceParser parser, boolean allowGlobs, ParseInput input) throws XmlPullParserException, IOException {
        char c;
        ParseResult result;
        IntentFilter intentFilter = intentInfo.getIntentFilter();
        TypedArray sa = res.obtainAttributes(parser, R.styleable.AndroidManifestUriRelativeFilterGroup);
        int action = 0;
        try {
            if (!sa.getBoolean(0, true)) {
                action = 1;
            }
            UriRelativeFilterGroup group = new UriRelativeFilterGroup(action);
            sa.recycle();
            int depth = parser.getDepth();
            while (true) {
                int type = parser.next();
                if (type != 1 && (type != 3 || parser.getDepth() > depth)) {
                    if (type == 2 && !ParsingPackageUtils.getAconfigFlags().skipCurrentElement(parser)) {
                        String nodeName = parser.getName();
                        switch (nodeName.hashCode()) {
                            case 3076010:
                                if (nodeName.equals("data")) {
                                    c = 0;
                                    break;
                                }
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                                result = parseRelRefGroupData(group, res, parser, allowGlobs, input);
                                break;
                            default:
                                result = ParsingUtils.unknownTag("<uri-relative-filter-group>", pkg, parser, input);
                                break;
                        }
                        if (result.isError()) {
                            return input.error(result);
                        }
                    }
                }
            }
            if (group.getUriRelativeFilters().size() > 0) {
                intentFilter.addUriRelativeFilterGroup(group);
            }
            return input.success((Object) null);
        } catch (Throwable th) {
            sa.recycle();
            throw th;
        }
    }

    private static ParseResult<ParsedIntentInfo> parseRelRefGroupData(UriRelativeFilterGroup group, Resources res, XmlResourceParser parser, boolean allowGlobs, ParseInput input) {
        TypedArray sa = res.obtainAttributes(parser, R.styleable.AndroidManifestData);
        try {
            String str = sa.getNonConfigurationString(4, 0);
            if (str != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(0, 0, str));
            }
            String str2 = sa.getNonConfigurationString(5, 0);
            if (str2 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(0, 1, str2));
            }
            String str3 = sa.getNonConfigurationString(6, 0);
            if (str3 != null) {
                if (!allowGlobs) {
                    return input.error("pathPattern not allowed here; path must be literal");
                }
                group.addUriRelativeFilter(new UriRelativeFilter(0, 2, str3));
            }
            String str4 = sa.getNonConfigurationString(14, 0);
            if (str4 != null) {
                if (!allowGlobs) {
                    return input.error("pathAdvancedPattern not allowed here; path must be literal");
                }
                group.addUriRelativeFilter(new UriRelativeFilter(0, 3, str4));
            }
            String str5 = sa.getNonConfigurationString(12, 0);
            if (str5 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(0, 4, str5));
            }
            String str6 = sa.getNonConfigurationString(7, 0);
            if (str6 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(2, 0, str6));
            }
            String str7 = sa.getNonConfigurationString(21, 0);
            if (str7 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(2, 1, str7));
            }
            String str8 = sa.getNonConfigurationString(22, 0);
            if (str8 != null) {
                if (!allowGlobs) {
                    return input.error("fragmentPattern not allowed here; fragment must be literal");
                }
                group.addUriRelativeFilter(new UriRelativeFilter(2, 2, str8));
            }
            String str9 = sa.getNonConfigurationString(23, 0);
            if (str9 != null) {
                if (!allowGlobs) {
                    return input.error("fragmentAdvancedPattern not allowed here; fragment must be literal");
                }
                group.addUriRelativeFilter(new UriRelativeFilter(2, 3, str9));
            }
            String str10 = sa.getNonConfigurationString(24, 0);
            if (str10 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(2, 4, str10));
            }
            String str11 = sa.getNonConfigurationString(16, 0);
            if (str11 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(1, 0, str11));
            }
            String str12 = sa.getNonConfigurationString(17, 0);
            if (str12 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(1, 1, str12));
            }
            String str13 = sa.getNonConfigurationString(18, 0);
            if (str13 != null) {
                if (!allowGlobs) {
                    return input.error("queryPattern not allowed here; query must be literal");
                }
                group.addUriRelativeFilter(new UriRelativeFilter(1, 2, str13));
            }
            String str14 = sa.getNonConfigurationString(19, 0);
            if (str14 != null) {
                if (!allowGlobs) {
                    return input.error("queryAdvancedPattern not allowed here; query must be literal");
                }
                group.addUriRelativeFilter(new UriRelativeFilter(1, 3, str14));
            }
            String str15 = sa.getNonConfigurationString(20, 0);
            if (str15 != null) {
                group.addUriRelativeFilter(new UriRelativeFilter(1, 4, str15));
            }
            return input.success((Object) null);
        } finally {
            sa.recycle();
        }
    }

    private static ParseResult<ParsedIntentInfo> parseData(ParsedIntentInfo intentInfo, Resources resources, XmlResourceParser parser, boolean allowGlobs, ParseInput input) {
        IntentFilter intentFilter = intentInfo.getIntentFilter();
        TypedArray sa = resources.obtainAttributes(parser, R.styleable.AndroidManifestData);
        try {
            String str = sa.getNonConfigurationString(0, 0);
            if (str != null) {
                intentFilter.addDataType(str);
            }
            String str2 = sa.getNonConfigurationString(11, 0);
            if (str2 != null) {
                intentFilter.addMimeGroup(str2);
            }
            String str3 = sa.getNonConfigurationString(1, 0);
            if (str3 != null) {
                intentFilter.addDataScheme(str3);
            }
            String str4 = sa.getNonConfigurationString(8, 0);
            if (str4 != null) {
                intentFilter.addDataSchemeSpecificPart(str4, 0);
            }
            String str5 = sa.getNonConfigurationString(9, 0);
            if (str5 != null) {
                intentFilter.addDataSchemeSpecificPart(str5, 1);
            }
            String str6 = sa.getNonConfigurationString(10, 0);
            if (str6 != null) {
                if (!allowGlobs) {
                    return input.error("sspPattern not allowed here; ssp must be literal");
                }
                intentFilter.addDataSchemeSpecificPart(str6, 2);
            }
            String str7 = sa.getNonConfigurationString(15, 0);
            if (str7 != null) {
                if (!allowGlobs) {
                    return input.error("sspAdvancedPattern not allowed here; ssp must be literal");
                }
                intentFilter.addDataSchemeSpecificPart(str7, 3);
            }
            String str8 = sa.getNonConfigurationString(13, 0);
            if (str8 != null) {
                intentFilter.addDataSchemeSpecificPart(str8, 4);
            }
            String host = sa.getNonConfigurationString(2, 0);
            String port = sa.getNonConfigurationString(3, 0);
            if (host != null) {
                intentFilter.addDataAuthority(host, port);
            }
            String str9 = sa.getNonConfigurationString(4, 0);
            if (str9 != null) {
                intentFilter.addDataPath(str9, 0);
            }
            String str10 = sa.getNonConfigurationString(5, 0);
            if (str10 != null) {
                intentFilter.addDataPath(str10, 1);
            }
            String str11 = sa.getNonConfigurationString(6, 0);
            if (str11 != null) {
                if (!allowGlobs) {
                    return input.error("pathPattern not allowed here; path must be literal");
                }
                intentFilter.addDataPath(str11, 2);
            }
            String str12 = sa.getNonConfigurationString(14, 0);
            if (str12 != null) {
                if (!allowGlobs) {
                    return input.error("pathAdvancedPattern not allowed here; path must be literal");
                }
                intentFilter.addDataPath(str12, 3);
            }
            String str13 = sa.getNonConfigurationString(12, 0);
            if (str13 != null) {
                intentFilter.addDataPath(str13, 4);
            }
            return input.success((Object) null);
        } catch (IntentFilter.MalformedMimeTypeException e) {
            return input.error(e.toString());
        } finally {
            sa.recycle();
        }
    }
}
