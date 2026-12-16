package com.oplus.util;

import android.content.Context;
import android.net.Uri;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.romupdate.RomUpdateObserver;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RomUpdateHelper {
    public static final String BROADCAST_ACTION_ROM_UPDATE_CONFIG_SUCCES = "oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS";
    private static final String COLUMN_NAME_1 = "version";
    private static final String COLUMN_NAME_2 = "xml";
    private static final String OPLUS_COMPONENT_SAFE_PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final String ROM_UPDATE_CONFIG_LIST = "ROM_UPDATE_CONFIG_LIST";
    public static final String TAG = "RomUpdateHelper";
    public Context mContext;
    private String mDataFilePath;
    private String mFilterName;
    private String mSystemFilePath;
    private UpdateInfo mUpdateInfo1;
    private UpdateInfo mUpdateInfo2;
    private boolean which2use = true;
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final Uri CONTENT_URI_WHITE_LIST = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class UpdateInfo {
        protected long mVersion = -1;

        /* JADX INFO: Access modifiers changed from: protected */
        public UpdateInfo() {
        }

        public void parseContentFromXML(String content) {
        }

        public boolean clone(UpdateInfo other) {
            return false;
        }

        public boolean insert(int type, String verifyStr) {
            return false;
        }

        public void clear() {
        }

        public void dump() {
        }

        public long getVersion() {
            return this.mVersion;
        }

        public boolean updateToLowerVersion(String newContent) {
            return false;
        }
    }

    public RomUpdateHelper(Context context, String filterName, String systemFile, String dataFile) {
        this.mFilterName = "";
        this.mSystemFilePath = "";
        this.mDataFilePath = "";
        this.mContext = null;
        this.mContext = context;
        this.mFilterName = filterName;
        this.mSystemFilePath = systemFile;
        this.mDataFilePath = dataFile;
    }

    public void init() {
        if (this.mDataFilePath == null || this.mSystemFilePath == null) {
            return;
        }
        File file = new File(this.mDataFilePath);
        if (!file.exists()) {
            file = new File(this.mSystemFilePath);
            if (!file.exists()) {
                return;
            }
        }
        parseContentFromXML(readFromFile(file));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setUpdateInfo(UpdateInfo updateInfo1, UpdateInfo updateInfo2) {
        this.mUpdateInfo1 = updateInfo1;
        this.mUpdateInfo2 = updateInfo2;
    }

    public void initUpdateBroadcastReceiver() {
        if (TextUtils.isEmpty(this.mFilterName)) {
            return;
        }
        RomUpdateObserver.getInstance().register(this.mFilterName, new RomUpdateObserver.OnReceiveListener() { // from class: com.oplus.util.RomUpdateHelper.1
            public void onReceive(Context context) {
                try {
                    if (RomUpdateHelper.DEBUG) {
                        Log.d(RomUpdateHelper.TAG, " onReceive " + RomUpdateHelper.this.getFilterName());
                    }
                    RomUpdateHelper.this.getUpdateFromProvider();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public UpdateInfo getUpdateInfo(boolean b) {
        return b ? this.which2use ? this.mUpdateInfo1 : this.mUpdateInfo2 : this.which2use ? this.mUpdateInfo2 : this.mUpdateInfo1;
    }

    private void setFlip() {
        this.which2use = !this.which2use;
    }

    private boolean saveToFile(String content, String filePath) {
        try {
            File file = new File(filePath);
            File parent = new File(file.getParent());
            if (!parent.isDirectory()) {
                parent.mkdirs();
            }
            FileOutputStream outStream = new FileOutputStream(file);
            outStream.write(content.getBytes());
            outStream.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getFilterName() {
        return this.mFilterName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0077, code lost:
    
        if (r1 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009a, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0096, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0094, code lost:
    
        if (r1 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getDataFromProvider() {
        /*
            r12 = this;
            java.lang.String r0 = "RomUpdateHelper"
            r1 = 0
            r2 = 0
            r3 = 0
            java.lang.String r4 = "version"
            java.lang.String r5 = "xml"
            java.lang.String[] r8 = new java.lang.String[]{r4, r5}
            android.content.Context r6 = r12.mContext     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            if (r6 != 0) goto L1a
            if (r1 == 0) goto L19
            r1.close()
            r1 = 0
        L19:
            return r3
        L1a:
            android.content.Context r6 = r12.mContext     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            android.net.Uri r7 = com.oplus.util.RomUpdateHelper.CONTENT_URI_WHITE_LIST     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r9.<init>()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.String r10 = "filtername=\""
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.String r10 = r12.mFilterName     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.String r10 = "\""
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r10 = 0
            r11 = 0
            android.database.Cursor r6 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r1 = r6
            if (r1 == 0) goto L77
            int r6 = r1.getCount()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            if (r6 <= 0) goto L77
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r1.moveToNext()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            int r6 = r1.getInt(r4)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r2 = r6
            java.lang.String r6 = r1.getString(r5)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r3 = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            r6.<init>()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.String r7 = "White List updated, version = "
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.StringBuilder r6 = r6.append(r2)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            android.util.Log.d(r0, r6)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
        L77:
            if (r1 == 0) goto L9a
            goto L96
        L7a:
            r0 = move-exception
            goto L9b
        L7c:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a
            r5.<init>()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r6 = "We can not get white list data from provider, because of "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L7a
            java.lang.StringBuilder r5 = r5.append(r4)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L7a
            android.util.Log.w(r0, r5)     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L9a
        L96:
            r1.close()
            r1 = 0
        L9a:
            return r3
        L9b:
            if (r1 == 0) goto La1
            r1.close()
            r1 = 0
        La1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.util.RomUpdateHelper.getDataFromProvider():java.lang.String");
    }

    public String readFromFile(File path) {
        if (path == null) {
            return "";
        }
        InputStream is = null;
        try {
            try {
                try {
                    try {
                        is = new FileInputStream(path);
                        BufferedReader in = new BufferedReader(new InputStreamReader(is));
                        StringBuffer buffer = new StringBuffer();
                        while (true) {
                            String line = in.readLine();
                            if (line == null) {
                                break;
                            }
                            buffer.append(line);
                        }
                        String stringBuffer = buffer.toString();
                        try {
                            is.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        return stringBuffer;
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        if (is == null) {
                            return null;
                        }
                        is.close();
                        return null;
                    }
                } catch (FileNotFoundException e3) {
                    e3.printStackTrace();
                    if (is == null) {
                        return null;
                    }
                    is.close();
                    return null;
                }
            } catch (Throwable th) {
                if (is != null) {
                    try {
                        is.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public void parseContentFromXML(String content) {
        if (getUpdateInfo(true) != null) {
            getUpdateInfo(true).parseContentFromXML(content);
        }
    }

    public void getUpdateFromProvider() {
        try {
            String tmp = getDataFromProvider();
            if (tmp == null) {
                if (DEBUG) {
                    Log.d(TAG, " getUpdateFromProvider data is null " + getFilterName());
                }
            } else {
                if (updateToLowerVersion(tmp)) {
                    return;
                }
                saveToFile(tmp, this.mDataFilePath);
                if (getUpdateInfo(false) == null) {
                    return;
                }
                getUpdateInfo(false).parseContentFromXML(tmp);
                setFlip();
                getUpdateInfo(false).clear();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean updateToLowerVersion(String newContent) {
        UpdateInfo updateInfo = getUpdateInfo(true);
        if (updateInfo != null && updateInfo.updateToLowerVersion(newContent)) {
            Log.d(TAG, "updateToLowerVersion true, " + updateInfo.hashCode());
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean insertValueInList(int type, String verifyStr) {
        if (getUpdateInfo(false).clone(getUpdateInfo(true)) && getUpdateInfo(false).insert(type, verifyStr)) {
            setFlip();
            getUpdateInfo(false).clear();
            return true;
        }
        log("Failed to insert!");
        return false;
    }

    public void dump() {
        log("which2use = " + this.which2use);
        this.mUpdateInfo1.dump();
        this.mUpdateInfo2.dump();
    }

    public void log(String log) {
        if (DEBUG) {
            Log.d(TAG, log);
        }
    }

    public void log(String log, Exception e) {
        if (DEBUG) {
            Log.d(TAG, log);
        }
    }
}
