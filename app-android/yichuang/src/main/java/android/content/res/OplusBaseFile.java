package android.content.res;

import android.app.ActivityThread;
import android.app.OplusUxIconConstants;
import android.content.pm.ApplicationInfo;
import android.content.res.OplusThemeZipFile;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Slog;
import android.util.SparseArray;
import com.android.internal.util.XmlUtils;
import com.oplus.theme.OplusThirdPartUtil;
import com.oplus.view.OplusWindowUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipFile;
import oplus.content.res.OplusExtraConfiguration;
import oplus.util.OplusDisplayUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBaseFile {
    protected static final String ACCESSIBLE = "accessible";
    protected static final String ATTR_NAME = "name";
    protected static final String ATTR_PACKAGE = "package";
    protected static final long FFFFFF8000000000 = -549755813888L;
    protected static final long FFFFFFFF80000000 = -2147483648L;
    protected static final int INPUT_STREAM_CACHE_BYTE_COUNT = 8192;
    protected static final String NINE_SUFFIX = ".9.png";
    protected static final String OPLUS_MATERIAL_ENABLE = "color_material_enable";
    protected static final String OPLUS_NXTHEME_IDENTIFIER = "nxColorThemeIdentifier";
    protected static final String OPLUS_THEME_IDENTIFIER = "couiThemeIdentifier";
    protected static final String OPLUS_XML = "colors.xml";
    protected static final String PATH_DIVIDER = "/";
    protected static final String PATH_SUFFIX = "#*.png";
    protected static final String PNG_SUFFIX = ".png";
    protected static final String TAG = "OplusBaseFile";
    protected static final String TAG_ATTR = "attr";
    protected static final String TAG_BOOLEAN = "bool";
    protected static final String TAG_CHILD = "child";
    protected static final String TAG_COLOR = "color";
    protected static final String TAG_DIMEN = "dimen";
    protected static final String TAG_DRAWABLE = "drawable";
    protected static final String TAG_GROUP = "group";
    protected static final String TAG_ID = "id";
    protected static final String TAG_INDEX = "index";
    protected static final String TAG_INTEGER = "integer";
    protected static final String TAG_RESOURCES = "resources";
    protected static final String TAG_STRING = "string";
    protected static final String TRUE = "true";
    protected static final String WEBP_SUFFIX = ".webp";
    protected static final String XML_SUFFIX = ".xml";
    protected static int[] sDensities;
    protected IResourcesImplExt mBaseResources;
    protected SparseArray mCharSequences;
    private boolean mHasParsed;
    protected SparseArray mIntegers;
    protected String mPackageName;
    protected ResourcesImpl mResources;
    private boolean mSupportChar;
    private boolean mSupportFile;
    private boolean mSupportInt;
    private HashMap<String, Integer> mThemeIndexMap = new HashMap<>();
    public static final String S = String.valueOf(new char[]{OplusThirdPartUtil.CHARS[2], OplusThirdPartUtil.CHARS[14], OplusThirdPartUtil.CHARS[11], OplusThirdPartUtil.CHARS[14], OplusThirdPartUtil.CHARS[17], OplusThirdPartUtil.CHARS[14], OplusThirdPartUtil.CHARS[18]});
    public static final String DISABLE = String.valueOf(new char[]{OplusThirdPartUtil.CHARS[2], OplusThirdPartUtil.CHARS[19], OplusThirdPartUtil.CHARS[18]});
    public static final String[] PACKAGE_DISABLE_LIST = {"com.android." + DISABLE, "com.android.networkstack"};
    public static final String[] OPLUS_CUSTOM_CHECK_LIST = {"com.android.systemui", "com.android.settings", "com.android.mms", OplusWindowUtils.PACKAGE_INCALL, OplusUxIconConstants.IconLoader.COM_ANDROID_CONTACTS, "com." + S + ".incallui", "com." + S + ".alarmclock", "com.android.settings.intelligence"};
    protected static final boolean DEBUG_THEME = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    protected static ArrayList<String> sNightWhites = new ArrayList<>();
    protected static int sDensity = DisplayMetrics.DENSITY_DEVICE_STABLE;
    protected static Map<String, WeakReference<OplusBaseFile>> sCacheFiles = new ConcurrentHashMap();

    static {
        sNightWhites.add("icons");
        sNightWhites.add(OplusThemeResources.LOCKSCREEN_PACKAGE);
        sNightWhites.add("com.android.launcher");
        sDensities = OplusDisplayUtils.getBestDensityOrder(sDensity);
    }

    public OplusBaseFile(String packageName, IResourcesImplExt baseResources, boolean supportInt, boolean supportChar, boolean supportFile) {
        this.mIntegers = null;
        this.mCharSequences = null;
        this.mResources = null;
        this.mBaseResources = null;
        this.mPackageName = null;
        this.mSupportChar = false;
        this.mSupportFile = false;
        this.mSupportInt = false;
        this.mHasParsed = false;
        this.mIntegers = new SparseArray();
        this.mCharSequences = new SparseArray();
        this.mPackageName = packageName;
        this.mSupportInt = supportInt;
        this.mSupportChar = supportChar;
        this.mSupportFile = supportFile;
        this.mBaseResources = baseResources;
        this.mResources = this.mBaseResources.getResourcesImpl();
        this.mHasParsed = false;
    }

    public void setResource(IResourcesImplExt baseResources) {
        this.mBaseResources = baseResources;
        this.mResources = this.mBaseResources.getResourcesImpl();
    }

    public static boolean rejectTheme(IResourcesImplExt resourcesExt, String packageName) {
        return isNightMode(resourcesExt) && !sNightWhites.contains(packageName);
    }

    public static boolean isNightMode(IResourcesImplExt resourcesExt) {
        Configuration configuration;
        String pkg = resourcesExt.getPackageName();
        if (TextUtils.isEmpty(pkg) || OplusThemeResources.FRAMEWORK_PACKAGE.equals(pkg) || OplusThemeResources.OPLUS_PACKAGE.equals(pkg)) {
            configuration = resourcesExt.getConfiguration();
        } else {
            configuration = resourcesExt.getSystemConfiguration();
        }
        if (configuration == null) {
            return false;
        }
        if (!configuration.isNightModeActive() && (configuration.uiMode & 48) != 48) {
            return false;
        }
        return true;
    }

    public void setParsed(boolean hasParsed) {
        this.mHasParsed = hasParsed;
    }

    public boolean isParsed() {
        return this.mHasParsed;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isMaterialMetaEnable(String packageName) {
        int userId = 0;
        try {
            OplusExtraConfiguration extraConfig = this.mBaseResources.getSystemConfiguration().getOplusExtraConfiguration();
            if (extraConfig != null) {
                userId = Math.max(0, extraConfig.mUserId);
            }
            ApplicationInfo info = ActivityThread.getPackageManager().getApplicationInfo(packageName, 128L, userId);
            if (info == null || info.metaData == null) {
                return false;
            }
            boolean enable = info.metaData.getBoolean(OPLUS_MATERIAL_ENABLE);
            return enable;
        } catch (Exception e) {
            Slog.e(TAG, "isColorMetaEnable exception: " + e.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String getPackageName(String packageName) {
        if (!OplusThemeResources.FRAMEWORK_NAME.equals(packageName) && !"icons".equals(packageName)) {
            if (OplusThemeResources.OPLUS_NAME.equals(packageName) || OplusThemeResources.LOCKSCREEN_PACKAGE.equals(packageName)) {
                return OplusThemeResources.OPLUS_PACKAGE;
            }
            return packageName;
        }
        return OplusThemeResources.FRAMEWORK_PACKAGE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CharSequence getCharSequence(int i) {
        return (CharSequence) this.mCharSequences.get(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Integer getInt(int id) {
        return (Integer) this.mIntegers.get(id);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean hasValues() {
        if (this.mIntegers.size() <= 0 && this.mCharSequences.size() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void clean(ZipFile file) {
        closeZipFile(file);
        this.mIntegers.clear();
        this.mCharSequences.clear();
        sCacheFiles.clear();
    }

    protected synchronized void closeZipFile(ZipFile file) {
        if (file != null) {
            try {
                file.close();
            } catch (Exception exception) {
                if (DEBUG_THEME) {
                    Log.w(TAG, "OplusThemeZipFile Exception exception: " + exception);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void parseXmlStream(int index, OplusThemeZipFile.ThemeFileInfo themeFileInfo) {
        StringBuilder sb;
        if (themeFileInfo == null) {
            return;
        }
        InputStream in = null;
        BufferedInputStream bufferedinputstream = null;
        try {
            try {
                in = themeFileInfo.mInput;
                XmlPullParser xmlpullparser = XmlPullParserFactory.newInstance().newPullParser();
                bufferedinputstream = new BufferedInputStream(in, 8192);
                if (bufferedinputstream.available() <= 0) {
                    try {
                        bufferedinputstream.close();
                        if (in != null) {
                            in.close();
                            return;
                        }
                        return;
                    } catch (IOException e) {
                        if (DEBUG_THEME) {
                            Log.e(TAG, "IOException happened when parseXmlStream finally, msg = " + e.toString());
                            return;
                        }
                        return;
                    }
                }
                xmlpullparser.setInput(bufferedinputstream, null);
                mergeThemeValues(index, xmlpullparser);
                try {
                    bufferedinputstream.close();
                    if (in != null) {
                        in.close();
                    }
                } catch (IOException e2) {
                    e = e2;
                    if (DEBUG_THEME) {
                        sb = new StringBuilder();
                        Log.e(TAG, sb.append("IOException happened when parseXmlStream finally, msg = ").append(e.toString()).toString());
                    }
                }
            } catch (IOException | XmlPullParserException e3) {
                if (DEBUG_THEME) {
                    Log.e(TAG, "Exception happened when parseXmlStream, msg = " + e3.toString());
                }
                if (bufferedinputstream != null) {
                    try {
                        bufferedinputstream.close();
                    } catch (IOException e4) {
                        e = e4;
                        if (DEBUG_THEME) {
                            sb = new StringBuilder();
                            Log.e(TAG, sb.append("IOException happened when parseXmlStream finally, msg = ").append(e.toString()).toString());
                        }
                        return;
                    }
                }
                if (in != null) {
                    in.close();
                }
            }
        } catch (Throwable th) {
            if (bufferedinputstream != null) {
                try {
                    bufferedinputstream.close();
                } catch (IOException e5) {
                    if (DEBUG_THEME) {
                        Log.e(TAG, "IOException happened when parseXmlStream finally, msg = " + e5.toString());
                    }
                    throw th;
                }
            }
            if (in != null) {
                in.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x000d. Please report as an issue. */
    private void mergeThemeValues(int index, XmlPullParser xmlpullparser) {
        int count;
        String packageName = null;
        String resourceName = null;
        try {
            int eventType = xmlpullparser.getEventType();
            while (eventType != 1) {
                switch (eventType) {
                    case 0:
                        eventType = xmlpullparser.next();
                    case 1:
                    default:
                        eventType = xmlpullparser.next();
                    case 2:
                        String resourceType = xmlpullparser.getName().trim();
                        if (!TextUtils.isEmpty(resourceType) && (count = xmlpullparser.getAttributeCount()) > 0) {
                            for (int i = 0; i < count; i++) {
                                String attributeName = xmlpullparser.getAttributeName(i).trim();
                                if (attributeName.equals("name")) {
                                    resourceName = xmlpullparser.getAttributeValue(i);
                                } else if (attributeName.equals("package")) {
                                    packageName = xmlpullparser.getAttributeValue(i);
                                }
                            }
                            String resourceValue = xmlpullparser.nextText();
                            if (!TextUtils.isEmpty(resourceName) && !TextUtils.isEmpty(resourceValue)) {
                                if (TextUtils.isEmpty(packageName)) {
                                    if (index != 0 && index <= 2) {
                                        if (index == 1) {
                                            packageName = OplusThemeResources.FRAMEWORK_PACKAGE;
                                        } else if (index == 2) {
                                            packageName = OplusThemeResources.OPLUS_PACKAGE;
                                        }
                                    }
                                    packageName = this.mPackageName;
                                }
                                int resourceId = this.mResources.getIdentifier(resourceName, resourceType, packageName);
                                if (resourceId > 0) {
                                    if (!resourceType.equals(TAG_BOOLEAN)) {
                                        if (!resourceType.equals(TAG_COLOR) && !resourceType.equals(TAG_INTEGER) && !resourceType.equals(TAG_DRAWABLE)) {
                                            if (resourceType.equals(TAG_STRING)) {
                                                if (this.mSupportChar && this.mCharSequences.indexOfKey(resourceId) < 0) {
                                                    this.mCharSequences.put(resourceId, resourceValue);
                                                }
                                            } else if (resourceType.equals(TAG_DIMEN) && this.mSupportInt && this.mIntegers.indexOfKey(resourceId) < 0) {
                                                Integer integer = parseDimension(this.mResources, resourceValue.toString());
                                                if (integer != null) {
                                                    this.mIntegers.put(resourceId, integer);
                                                }
                                            }
                                        }
                                        if (this.mSupportInt && this.mIntegers.indexOfKey(resourceId) < 0) {
                                            try {
                                                this.mIntegers.put(resourceId, Integer.valueOf(XmlUtils.convertValueToUnsignedInt(resourceValue.trim(), 0)));
                                            } catch (NumberFormatException e) {
                                                if (DEBUG_THEME) {
                                                    Log.e(TAG, "mergeThemeValues NumberFormatException happened when loadThemeValues, msg = " + e.getMessage());
                                                }
                                            }
                                        }
                                    } else if (this.mSupportInt && this.mIntegers.indexOfKey(resourceId) < 0) {
                                        if (TRUE.equals(resourceValue.trim())) {
                                            this.mIntegers.put(resourceId, 1);
                                        } else {
                                            this.mIntegers.put(resourceId, 0);
                                        }
                                    }
                                }
                            }
                        }
                        eventType = xmlpullparser.next();
                        break;
                    case 3:
                        eventType = xmlpullparser.next();
                }
            }
        } catch (IOException e2) {
            if (DEBUG_THEME) {
                Log.e(TAG, "mergeThemeValues IOException happened when loadThemeValues, msg = " + e2.getMessage());
            }
        } catch (IndexOutOfBoundsException e3) {
            Log.e(TAG, "mergeThemeValues IndexOutOfBoundsException happened when loadThemeValues, msg = " + e3.getMessage());
        } catch (NullPointerException e4) {
            Log.e(TAG, "mergeThemeValues NullPointerException happened when loadThemeValues, msg = " + e4.getMessage());
        } catch (XmlPullParserException e5) {
            if (DEBUG_THEME) {
                Log.e(TAG, "mergeThemeValues XmlPullParserException happened when loadThemeValues, msg = " + e5.getMessage());
            }
        }
    }

    public InputStream getFileInputStream(String path) {
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        try {
            File xmlFile = new File(path);
            if (!xmlFile.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(xmlFile);
            return fileInputStream;
        } catch (FileNotFoundException e) {
            Slog.e(TAG, "getMaterilaStream e: " + e.toString());
            return null;
        }
    }

    public void readValue(XmlPullParser parser, String child, String filterTag, String attr) throws IOException, XmlPullParserException {
        int resourceId;
        parser.require(2, null, child);
        while (parser.next() != 3) {
            if (parser.getEventType() == 2 && parser.getName().equals(filterTag)) {
                String resourceName = parser.getAttributeValue(null, attr).trim();
                String resourceValue = parser.nextText();
                if (!TextUtils.isEmpty(resourceName) && (resourceId = this.mResources.getIdentifier(resourceName, filterTag, this.mPackageName)) > 0) {
                    try {
                        this.mIntegers.put(resourceId, Integer.valueOf(XmlUtils.convertValueToUnsignedInt(resourceValue.trim(), 0)));
                    } catch (NumberFormatException e) {
                        Slog.e(TAG, "readValue exception, msg = " + e.toString());
                    }
                }
            }
        }
    }

    public void skip(XmlPullParser parser) throws XmlPullParserException, IOException {
        if (parser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int depth = 1;
        while (depth != 0) {
            switch (parser.next()) {
                case 2:
                    depth++;
                    break;
                case 3:
                    depth--;
                    break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        if (r2 == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009b, code lost:
    
        r11.mThemeIndexMap.put(r11.mPackageName, java.lang.Integer.valueOf(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a6, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        if (r3 == null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getThemeIndexValue(int r12) {
        /*
            r11 = this;
            java.lang.String r0 = "attr"
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r11.mThemeIndexMap
            java.lang.String r2 = r11.mPackageName
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L13
            int r0 = r1.intValue()
            return r0
        L13:
            r2 = 0
            r3 = 0
            android.content.res.ResourcesImpl r4 = r11.mResources     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            java.lang.String r5 = "couiThemeIdentifier"
            java.lang.String r6 = r11.mPackageName     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            int r4 = r4.getIdentifier(r5, r0, r6)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            if (r4 > 0) goto L2d
            android.content.res.ResourcesImpl r5 = r11.mResources     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            java.lang.String r6 = "nxColorThemeIdentifier"
            java.lang.String r7 = r11.mPackageName     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            int r0 = r5.getIdentifier(r6, r0, r7)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r4 = r0
        L2d:
            android.content.pm.IPackageManager r0 = android.app.ActivityThread.getPackageManager()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            java.lang.String r5 = r11.mPackageName     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r6 = 0
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r5, r6, r12)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            if (r0 == 0) goto L70
            if (r4 <= 0) goto L70
            int[] r5 = new int[]{r4}     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.app.Application r6 = android.app.ActivityThread.currentApplication()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.view.ContextThemeWrapper r7 = new android.view.ContextThemeWrapper     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            int r8 = r0.theme     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r7.<init>(r6, r8)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.content.res.Resources r8 = r6.getResources()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.content.res.Resources$Theme r8 = r8.newTheme()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            int r9 = r0.theme     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r10 = 1
            r8.applyStyle(r9, r10)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r7.setTheme(r8)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.content.res.Resources$Theme r9 = r7.getTheme()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            android.content.res.TypedArray r9 = r9.obtainStyledAttributes(r5)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r3 = r9
            r9 = 0
            int r9 = r3.getInteger(r9, r9)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r2 = r9
        L70:
            if (r3 == 0) goto L99
        L72:
            r3.recycle()
            goto L99
        L76:
            r0 = move-exception
            goto La7
        L78:
            r0 = move-exception
            java.lang.String r4 = "OplusBaseFile"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
            r5.<init>()     // Catch: java.lang.Throwable -> L76
            java.lang.String r6 = "getThemeIndexValue exception, msg = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L76
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L76
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L76
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L76
            android.util.Slog.e(r4, r5)     // Catch: java.lang.Throwable -> L76
            if (r3 == 0) goto L99
            goto L72
        L99:
            if (r2 == 0) goto La6
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r11.mThemeIndexMap
            java.lang.String r4 = r11.mPackageName
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r0.put(r4, r5)
        La6:
            return r2
        La7:
            if (r3 == 0) goto Lac
            r3.recycle()
        Lac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.OplusBaseFile.getThemeIndexValue(int):int");
    }

    private Integer parseDimension(ResourcesImpl res, String value) {
        int unitPos;
        int fractionPos;
        int radix;
        int shift;
        int unitType;
        int intPos = -4;
        int dotPos = -3;
        int fractionPos2 = -2;
        int i = 0;
        while (true) {
            if (i >= value.length()) {
                i = -1;
                unitPos = fractionPos2;
                fractionPos = dotPos;
                break;
            }
            char c = value.charAt(i);
            if (intPos == -4 && c >= '0' && c <= '9') {
                intPos = i;
            }
            if (dotPos == -3 && c == '.') {
                dotPos = i;
            }
            if (dotPos != -3 && c >= '0' && c <= '9') {
                fractionPos2 = i;
            }
            if (c < 'a' || c > 'z') {
                i++;
            } else {
                unitPos = fractionPos2;
                fractionPos = dotPos;
                break;
            }
        }
        if (i == -1 || ((fractionPos >= unitPos && unitPos != -2) || unitPos >= i)) {
            return null;
        }
        try {
            float f = Float.parseFloat(value.substring(0, i));
            boolean neg = f < 0.0f;
            if (neg) {
                f = -f;
            }
            long bits = (8388608.0f * f) + 0.5f;
            if ((8388607 & bits) == 0) {
                radix = 0;
                shift = 23;
            } else if (((-8388608) & bits) == 0) {
                radix = 3;
                shift = 0;
            } else if ((FFFFFFFF80000000 & bits) == 0) {
                radix = 2;
                shift = 8;
            } else if ((FFFFFF8000000000 & bits) == 0) {
                radix = 1;
                shift = 16;
            } else {
                radix = 0;
                shift = 23;
            }
            String unit = value.substring(i);
            if (unit.equals("px")) {
                unitType = 0;
            } else {
                if (!unit.equals("dp") && !unit.equals("dip")) {
                    if (unit.equals("sp")) {
                        unitType = 2;
                    } else if (unit.equals("pt")) {
                        unitType = 3;
                    } else if (unit.equals("in")) {
                        unitType = 4;
                    } else {
                        if (!unit.equals("mm")) {
                            return null;
                        }
                        unitType = 5;
                    }
                }
                unitType = 1;
            }
            int mantissa = (int) ((bits >> shift) & 16777215);
            if (neg) {
                mantissa = (-mantissa) & 16777215;
            }
            return Integer.valueOf((mantissa << 8) | (radix << 4) | (unitType << 0));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
