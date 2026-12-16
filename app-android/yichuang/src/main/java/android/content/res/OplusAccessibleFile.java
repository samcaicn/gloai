package android.content.res;

import android.content.res.OplusThemeZipFile;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.collect.Sets;
import com.oplus.deepthinker.OplusDeepThinkerManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.zip.ZipFile;
import oplus.content.res.OplusExtraConfiguration;
import oplus.util.OplusDisplayUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAccessibleFile extends OplusBaseFile {
    private static final int COUI_SELECT_FALG = 65535;
    private static final int COUI_THEME_GREEN = 5;
    private static final int COUI_THEME_SELECT_CHILD_ID = 1;
    private static final int COUI_TYPE_FALG = 16711680;
    private static final int INDEX_COLORS = 0;
    private static final int INDEX_XHDPI = 1;
    private static final int INDEX_XXHDPI = 2;
    private static final String ACCESSIBLE_FILE_PATH = Environment.getSystemExtDirectory() + "/etc/coui_theme_color_accessible.xml";
    private static final HashSet<String> PKG_FOR_WHITE = Sets.newHashSet(new String[]{"com.android.systemui", "com.android.settings", "com.android.launcher"});

    public OplusAccessibleFile(String packageName, IResourcesImplExt baseResources) {
        super(packageName, baseResources, true, true, true);
    }

    public boolean initValue() {
        clearCache(null);
        loadAssetValues();
        return true;
    }

    public void clearCache(ZipFile zipFile) {
        clean(zipFile);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static OplusAccessibleFile getAssetFile(String packageName, IResourcesImplExt baseResources) {
        if (TextUtils.isEmpty(packageName) || baseResources == null || PKG_FOR_WHITE.contains(packageName)) {
            return null;
        }
        String name = getPackageName(packageName);
        String key = name + ":/accessible";
        WeakReference<OplusBaseFile> weakReference = sCacheFiles.get(key);
        OplusAccessibleFile assetsFile = null;
        if (weakReference != null) {
            assetsFile = (OplusAccessibleFile) weakReference.get();
        }
        if (assetsFile != null) {
            assetsFile.setResource(baseResources);
            return assetsFile;
        }
        OplusAccessibleFile assetsFile2 = new OplusAccessibleFile(name, baseResources);
        if (!assetsFile2.isMaterialMetaEnable(packageName)) {
            return null;
        }
        sCacheFiles.put(key, new WeakReference<>(assetsFile2));
        return assetsFile2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OplusThemeZipFile.ThemeFileInfo getAssetInputStream(int index, String path) {
        InputStream is;
        if (TextUtils.isEmpty(path) || path.endsWith(".xml")) {
            return null;
        }
        String path2 = "accessible/" + OplusDisplayUtils.getDrawbleDensityFolder(sDensity) + path.substring(path.lastIndexOf("/"));
        InputStream is2 = getAssetPathStream(this.mResources.getAssets(), path2);
        if (is2 != null) {
            return new OplusThemeZipFile.ThemeFileInfo(is2, 0L);
        }
        for (int i = 0; i < sDensities.length; i++) {
            String temp = "accessible/" + OplusDisplayUtils.getDrawbleDensityFolder(sDensities[i]) + path2.substring(path2.lastIndexOf("/"));
            if (!path2.equalsIgnoreCase(temp) && (is = getAssetPathStream(this.mResources.getAssets(), temp)) != null) {
                OplusThemeZipFile.ThemeFileInfo themeFileInfo = new OplusThemeZipFile.ThemeFileInfo(is, 0L);
                if (sDensities[i] <= 1) {
                    return themeFileInfo;
                }
                themeFileInfo.mDensity = sDensities[i];
                return themeFileInfo;
            }
        }
        return null;
    }

    protected boolean hasDrawables() {
        AssetManager assets = this.mResources.getAssets();
        if (assets == null) {
            return false;
        }
        for (int i = 0; i < sDensities.length; i++) {
            try {
                String path = "accessible/" + OplusDisplayUtils.getDrawbleDensityFolder(sDensities[i]);
                String[] drawables = assets.list(path);
                if (drawables.length > 0) {
                    return true;
                }
            } catch (IOException e) {
                if (!DEBUG_THEME) {
                    return false;
                }
                Log.e("OplusBaseFile", "hasAssetDrawables: asset list exception " + e.toString());
                return false;
            }
        }
        return false;
    }

    public boolean hasAssetValues() {
        return new File(ACCESSIBLE_FILE_PATH).exists();
    }

    private void loadAssetValues() {
        OplusExtraConfiguration extraConfig;
        InputStream inputStream;
        if (!hasAssetValues() || (extraConfig = this.mBaseResources.getSystemConfiguration().getOplusExtraConfiguration()) == null) {
            return;
        }
        int i = extraConfig.mUserId;
        int select = (int) (extraConfig.mMaterialColor & 65535);
        int type = (int) (extraConfig.mMaterialColor & 16711680);
        int themeIndex = -1;
        if (select == 5 && type == 0) {
            themeIndex = 1;
        }
        if (themeIndex <= 0 || (inputStream = super.getFileInputStream(ACCESSIBLE_FILE_PATH)) == null) {
            return;
        }
        parserAccessibleStream(themeIndex, inputStream);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0 A[Catch: all -> 0x009a, IOException -> 0x009c, TRY_LEAVE, TryCatch #6 {IOException -> 0x009c, blocks: (B:43:0x0096, B:36:0x00a0), top: B:42:0x0096, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void parserAccessibleStream(int r8, java.io.InputStream r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            r0 = 0
            r1 = 0
            org.xmlpull.v1.XmlPullParserFactory r2 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            org.xmlpull.v1.XmlPullParser r2 = r2.newPullParser()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            r0 = r2
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            r3 = 8192(0x2000, float:1.14794E-41)
            r2.<init>(r9, r3)     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            r1 = r2
            r2 = 0
            r0.setInput(r1, r2)     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            r0.nextTag()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            java.lang.String r2 = "resources"
            r7.readRoot(r0, r2, r8)     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L4c
            r1.close()     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L9a
            if (r9 == 0) goto L2a
            r9.close()     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L9a
        L2a:
            goto L91
        L2b:
            r2 = move-exception
            java.lang.String r3 = "OplusBaseFile"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r4.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = "IOException happened when parserAccessibleStream close, msg = "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L9a
        L45:
            android.util.Slog.w(r3, r4)     // Catch: java.lang.Throwable -> L9a
            goto L91
        L4a:
            r2 = move-exception
            goto L94
        L4c:
            r2 = move-exception
            java.lang.String r3 = "OplusBaseFile"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L93
            r4.<init>()     // Catch: java.lang.Throwable -> L93
            java.lang.String r5 = "Exception happened when parserAccessibleStream, msg = "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L93
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L93
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L93
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L93
            android.util.Slog.w(r3, r4)     // Catch: java.lang.Throwable -> L93
            if (r1 == 0) goto L71
            r1.close()     // Catch: java.io.IOException -> L6f java.lang.Throwable -> L9a
            goto L71
        L6f:
            r2 = move-exception
            goto L77
        L71:
            if (r9 == 0) goto L2a
            r9.close()     // Catch: java.io.IOException -> L6f java.lang.Throwable -> L9a
            goto L2a
        L77:
            java.lang.String r3 = "OplusBaseFile"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r4.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = "IOException happened when parserAccessibleStream close, msg = "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L9a
            goto L45
        L91:
            monitor-exit(r7)
            return
        L93:
            r2 = move-exception
        L94:
            if (r1 == 0) goto L9e
            r1.close()     // Catch: java.lang.Throwable -> L9a java.io.IOException -> L9c
            goto L9e
        L9a:
            r8 = move-exception
            goto Lc3
        L9c:
            r3 = move-exception
            goto La4
        L9e:
            if (r9 == 0) goto Lc1
            r9.close()     // Catch: java.lang.Throwable -> L9a java.io.IOException -> L9c
            goto Lc1
        La4:
            java.lang.String r4 = "OplusBaseFile"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r5.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r6 = "IOException happened when parserAccessibleStream close, msg = "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L9a
            android.util.Slog.w(r4, r5)     // Catch: java.lang.Throwable -> L9a
            goto Lc2
        Lc1:
        Lc2:
            throw r2     // Catch: java.lang.Throwable -> L9a
        Lc3:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.OplusAccessibleFile.parserAccessibleStream(int, java.io.InputStream):void");
    }

    private void readRoot(XmlPullParser parser, String root, int themeIndex) throws XmlPullParserException, IOException {
        parser.require(2, null, root);
        while (parser.next() != 3) {
            if (parser.getEventType() == 2) {
                String name = parser.getName();
                if (name.equals("group")) {
                    readChild(parser, "group", themeIndex);
                } else {
                    skip(parser);
                }
            }
        }
    }

    private void readChild(XmlPullParser parser, String child, int themeIndex) throws XmlPullParserException, IOException, NumberFormatException {
        parser.require(2, null, child);
        int id = 0;
        while (parser.next() != 3) {
            if (parser.getEventType() == 2) {
                String name = parser.getName();
                if (name.equals("child")) {
                    String ids = parser.getAttributeValue(null, OplusDeepThinkerManager.ARG_ID);
                    if (!TextUtils.isEmpty(ids)) {
                        id = Integer.parseInt(ids);
                    }
                    if (themeIndex == id) {
                        super.readValue(parser, "child", "color", "name");
                    } else {
                        super.skip(parser);
                    }
                } else {
                    super.skip(parser);
                }
            }
        }
    }

    private InputStream getAssetPathStream(AssetManager assets, String path) {
        if (assets == null) {
            return null;
        }
        try {
            InputStream is = assets.open(path);
            return is;
        } catch (IOException e) {
            return null;
        }
    }
}
