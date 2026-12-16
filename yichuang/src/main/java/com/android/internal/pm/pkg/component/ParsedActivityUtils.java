package com.android.internal.pm.pkg.component;

import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.parsing.result.ParseInput;
import android.content.pm.parsing.result.ParseResult;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.ArraySet;
import android.util.AttributeSet;
import com.android.internal.R;
import com.android.internal.pm.pkg.parsing.ParsingPackage;
import com.android.internal.pm.pkg.parsing.ParsingPackageUtils;
import com.android.internal.pm.pkg.parsing.ParsingUtils;
import com.android.internal.util.ArrayUtils;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ParsedActivityUtils {
    public static final boolean LOG_UNSAFE_BROADCASTS = false;
    private static final int RECREATE_ON_CONFIG_CHANGES_MASK = 3;
    public static final Set<String> SAFE_BROADCASTS = new ArraySet();
    private static final String TAG = "PackageParsing";

    static {
        SAFE_BROADCASTS.add("android.intent.action.BOOT_COMPLETED");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02d5 A[Catch: all -> 0x02dd, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02dd, blocks: (B:59:0x0249, B:61:0x025d, B:63:0x0264, B:64:0x026b, B:66:0x0273, B:68:0x027a, B:69:0x0281, B:71:0x0289, B:74:0x0296, B:30:0x02d5, B:36:0x02f2, B:41:0x0308, B:43:0x030e), top: B:58:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02df A[Catch: all -> 0x0358, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0358, blocks: (B:24:0x00c4, B:28:0x02be, B:33:0x02df, B:38:0x0301, B:46:0x0318, B:27:0x02a6), top: B:23:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.pm.parsing.result.ParseResult<com.android.internal.pm.pkg.component.ParsedActivity> parseActivityOrReceiver(java.lang.String[] r27, com.android.internal.pm.pkg.parsing.ParsingPackage r28, android.content.res.Resources r29, android.content.res.XmlResourceParser r30, int r31, boolean r32, java.lang.String r33, android.content.pm.parsing.result.ParseInput r34) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 881
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.pm.pkg.component.ParsedActivityUtils.parseActivityOrReceiver(java.lang.String[], com.android.internal.pm.pkg.parsing.ParsingPackage, android.content.res.Resources, android.content.res.XmlResourceParser, int, boolean, java.lang.String, android.content.pm.parsing.result.ParseInput):android.content.pm.parsing.result.ParseResult");
    }

    public static ParseResult<ParsedActivity> parseActivityAlias(ParsingPackage pkg, Resources res, XmlResourceParser parser, boolean useRoundIcon, String defaultSplitName, ParseInput input) throws XmlPullParserException, IOException {
        TypedArray sa;
        ParsedActivity target;
        TypedArray sa2 = res.obtainAttributes(parser, R.styleable.AndroidManifestActivityAlias);
        try {
            String targetActivity = sa2.getNonConfigurationString(7, 1024);
            try {
                if (targetActivity == null) {
                    ParseResult<ParsedActivity> error = input.error("<activity-alias> does not specify android:targetActivity");
                    sa2.recycle();
                    return error;
                }
                String packageName = pkg.getPackageName();
                String targetActivity2 = ParsingUtils.buildClassName(packageName, targetActivity);
                if (targetActivity2 == null) {
                    ParseResult<ParsedActivity> error2 = input.error("Empty class name in package " + packageName);
                    sa2.recycle();
                    return error2;
                }
                List<ParsedActivity> activities = pkg.getActivities();
                int activitiesSize = ArrayUtils.size(activities);
                int i = 0;
                while (true) {
                    if (i >= activitiesSize) {
                        target = null;
                        break;
                    }
                    ParsedActivity t = activities.get(i);
                    if (targetActivity2.equals(t.getName())) {
                        target = t;
                        break;
                    }
                    i++;
                }
                if (target == null) {
                    ParseResult<ParsedActivity> error3 = input.error("<activity-alias> target activity " + targetActivity2 + " not found in manifest with activities = " + pkg.getActivities() + ", parsedActivities = " + activities);
                    sa2.recycle();
                    return error3;
                }
                ParsedActivityImpl activity = ParsedActivityImpl.makeAlias(targetActivity2, target);
                String tag = "<" + parser.getName() + ">";
                sa = sa2;
                try {
                    ParseResult<ParsedActivityImpl> result = ParsedMainComponentUtils.parseMainComponent(activity, tag, null, pkg, sa2, 0, useRoundIcon, defaultSplitName, input, 10, 6, -1, 4, 1, 0, 8, 2, -1, 11, -1, 12);
                    if (result.isError()) {
                        ParseResult<ParsedActivity> error4 = input.error(result);
                        sa.recycle();
                        return error4;
                    }
                    boolean visibleToEphemeral = (activity.getFlags() & 1048576) != 0;
                    ParseResult<ParsedActivity> parseActivityOrAlias = parseActivityOrAlias(activity, pkg, tag, parser, res, sa, false, true, visibleToEphemeral, input, 9, 3, 5);
                    sa.recycle();
                    return parseActivityOrAlias;
                } catch (Throwable th) {
                    th = th;
                    sa.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                sa = sa2;
            }
        } catch (Throwable th3) {
            th = th3;
            sa = sa2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0211, code lost:
    
        if (r30 != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0218, code lost:
    
        if (r23.getLaunchMode() == 4) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0224, code lost:
    
        if (r23.getMetaData().containsKey(com.android.internal.pm.pkg.parsing.ParsingPackageUtils.METADATA_ACTIVITY_LAUNCH_MODE) == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0226, code lost:
    
        r1 = r23.getMetaData().getString(com.android.internal.pm.pkg.parsing.ParsingPackageUtils.METADATA_ACTIVITY_LAUNCH_MODE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x022e, code lost:
    
        if (r1 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0237, code lost:
    
        if (r1.equals("singleInstancePerTask") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0239, code lost:
    
        r23.setLaunchMode(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x023c, code lost:
    
        if (r30 != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x023e, code lost:
    
        r1 = r28.getBoolean(59, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x024e, code lost:
    
        if (r23.getMetaData().getBoolean(com.android.internal.pm.pkg.parsing.ParsingPackageUtils.METADATA_CAN_DISPLAY_ON_REMOTE_DEVICES, true) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0250, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0251, code lost:
    
        if (r1 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0253, code lost:
    
        r23.setFlags(r23.getFlags() | 65536);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x025d, code lost:
    
        r1 = resolveActivityWindowLayout(r23, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0266, code lost:
    
        if (r1.isError() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x026c, code lost:
    
        return r32.error(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x026d, code lost:
    
        r23.setWindowLayout((android.content.pm.ActivityInfo.WindowLayout) r1.getResult());
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0276, code lost:
    
        if (r16 != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0280, code lost:
    
        if (r23.getIntents().size() <= 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0283, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0285, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0286, code lost:
    
        if (r2 == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0288, code lost:
    
        r3 = r32.deferError(r23.getName() + ": Targeting S+ (version 31 and above) requires that an explicit value for android:exported be defined when intent filters are present", 150232615);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x02b6, code lost:
    
        if (r3.isError() == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x02bc, code lost:
    
        return r32.error(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02bd, code lost:
    
        r23.setExported(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02c4, code lost:
    
        return r32.success(r23);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.pm.parsing.result.ParseResult<com.android.internal.pm.pkg.component.ParsedActivity> parseActivityOrAlias(com.android.internal.pm.pkg.component.ParsedActivityImpl r23, com.android.internal.pm.pkg.parsing.ParsingPackage r24, java.lang.String r25, android.content.res.XmlResourceParser r26, android.content.res.Resources r27, android.content.res.TypedArray r28, boolean r29, boolean r30, boolean r31, android.content.pm.parsing.result.ParseInput r32, int r33, int r34, int r35) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.pm.pkg.component.ParsedActivityUtils.parseActivityOrAlias(com.android.internal.pm.pkg.component.ParsedActivityImpl, com.android.internal.pm.pkg.parsing.ParsingPackage, java.lang.String, android.content.res.XmlResourceParser, android.content.res.Resources, android.content.res.TypedArray, boolean, boolean, boolean, android.content.pm.parsing.result.ParseInput, int, int, int):android.content.pm.parsing.result.ParseResult");
    }

    private static ParseResult<ParsedIntentInfoImpl> parseIntentFilter(ParsingPackage pkg, ParsedActivityImpl activity, boolean allowImplicitEphemeralVisibility, boolean visibleToEphemeral, Resources resources, XmlResourceParser parser, ParseInput input) throws IOException, XmlPullParserException {
        ParseResult<ParsedIntentInfoImpl> result = ParsedMainComponentUtils.parseIntentFilter(activity, pkg, resources, parser, visibleToEphemeral, true, true, allowImplicitEphemeralVisibility, true, input);
        if (result.isError()) {
            return input.error(result);
        }
        ParsedIntentInfoImpl intent = (ParsedIntentInfoImpl) result.getResult();
        if (intent != null) {
            IntentFilter intentFilter = intent.getIntentFilter();
            if (intentFilter.isVisibleToInstantApp()) {
                activity.setFlags(activity.getFlags() | 1048576);
            }
            if (intentFilter.isImplicitlyVisibleToInstantApp()) {
                activity.setFlags(activity.getFlags() | 2097152);
            }
        }
        return input.success(intent);
    }

    private static int getActivityResizeMode(ParsingPackage pkg, TypedArray sa, int screenOrientation) {
        Boolean resizeableActivity = pkg.getResizeableActivity();
        if (sa.hasValue(40) || resizeableActivity != null) {
            if (!sa.getBoolean(40, resizeableActivity != null && resizeableActivity.booleanValue())) {
                return 0;
            }
            return 2;
        }
        if (pkg.isResizeableActivityViaSdkVersion()) {
            return 1;
        }
        if (ActivityInfo.isFixedOrientationPortrait(screenOrientation)) {
            return 6;
        }
        if (ActivityInfo.isFixedOrientationLandscape(screenOrientation)) {
            return 5;
        }
        if (screenOrientation == 14) {
            return 7;
        }
        return 4;
    }

    private static ParseResult<ActivityInfo.WindowLayout> parseActivityWindowLayout(Resources res, AttributeSet attrs, ParseInput input) {
        TypedArray sw = res.obtainAttributes(attrs, R.styleable.AndroidManifestLayout);
        int width = -1;
        float widthFraction = -1.0f;
        int height = -1;
        float heightFraction = -1.0f;
        try {
            int widthType = sw.getType(3);
            if (widthType == 6) {
                widthFraction = sw.getFraction(3, 1, 1, -1.0f);
            } else if (widthType == 5) {
                width = sw.getDimensionPixelSize(3, -1);
            }
            int heightType = sw.getType(4);
            if (heightType == 6) {
                heightFraction = sw.getFraction(4, 1, 1, -1.0f);
            } else if (heightType == 5) {
                height = sw.getDimensionPixelSize(4, -1);
            }
            int gravity = sw.getInt(0, 17);
            int minWidth = sw.getDimensionPixelSize(1, -1);
            int minHeight = sw.getDimensionPixelSize(2, -1);
            String windowLayoutAffinity = sw.getNonConfigurationString(5, 0);
            ActivityInfo.WindowLayout windowLayout = new ActivityInfo.WindowLayout(width, widthFraction, height, heightFraction, gravity, minWidth, minHeight, windowLayoutAffinity);
            try {
                ParseResult<ActivityInfo.WindowLayout> success = input.success(windowLayout);
                sw.recycle();
                return success;
            } catch (Throwable th) {
                th = th;
                sw.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static ParseResult<ActivityInfo.WindowLayout> resolveActivityWindowLayout(ParsedActivity activity, ParseInput input) {
        if (!activity.getMetaData().containsKey(ParsingPackageUtils.METADATA_ACTIVITY_WINDOW_LAYOUT_AFFINITY)) {
            return input.success(activity.getWindowLayout());
        }
        if (activity.getWindowLayout() != null && activity.getWindowLayout().windowLayoutAffinity != null) {
            return input.success(activity.getWindowLayout());
        }
        String windowLayoutAffinity = activity.getMetaData().getString(ParsingPackageUtils.METADATA_ACTIVITY_WINDOW_LAYOUT_AFFINITY);
        ActivityInfo.WindowLayout layout = activity.getWindowLayout();
        if (layout == null) {
            layout = new ActivityInfo.WindowLayout(-1, -1.0f, -1, -1.0f, 0, -1, -1, windowLayoutAffinity);
        } else {
            layout.windowLayoutAffinity = windowLayoutAffinity;
        }
        return input.success(layout);
    }

    public static int getActivityConfigChanges(int configChanges, int recreateOnConfigChanges) {
        return ((~recreateOnConfigChanges) & 3) | configChanges;
    }
}
