package com.oplus.preloadsplash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Slog;
import com.android.internal.os.BackgroundThread;
import com.qualcomm.listen.ListenTypes;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusPreloadSpalshRUSHelper {
    private static final String ACTION_ROM_UPDATE_CONFIG_SUCCES = "oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS";
    private static final String COLUMN_NAME_1 = "version";
    private static final String COLUMN_NAME_2 = "xml";
    private static final String FILTER_NAME = "sys_opti_preload_splash_config";
    private static final int MSG_CONFIG = 7340033;
    private static final String PARAM_MAX_FAIL_NUM = "max-fail-num";
    private static final String PARAM_MAX_SAVE_NUM = "max-save-num";
    private static final String PARAM_MIN_HEIGHT = "min-height";
    private static final String PARAM_MIN_WIDTH = "min-width";
    private static final String TAG = "OplusPreloadSpalshRUSHelper";
    private static OplusPreloadSpalshRUSHelper sInstance;
    private Handler mHandler;
    private static final Uri CONTENT_URI_WHITE_LIST = Uri.parse("content://com.nearme.romupdate.provider.db/update_list");
    private static final Object mLock = new Object();
    private static final Object mListLock = new Object();
    private int mEnable = 0;
    private int mDebug = 0;
    private int mSupportForAllApps = 0;
    private int mMinWidth = 900;
    private int mMinHeight = 900;
    private int mMaxSaveCount = 3;
    private int mMaxFailNum = 5;
    private int mListparamSize = 7;
    private boolean mIsSystemReady = false;
    private Context mContext = null;
    private int mConfigVersion = 0;
    private UpdateReceiver mReceiver = new UpdateReceiver();
    private List<String> mList = new ArrayList();
    private ArrayList<String> mPreloadList = new ArrayList<>();
    private ArrayList<String> mCurrentPreloadList = new ArrayList<>();

    private OplusPreloadSpalshRUSHelper() {
    }

    public void init(Context context) {
        if (!this.mIsSystemReady && context != null) {
            Slog.d(TAG, "init -- begin");
            this.mIsSystemReady = true;
            this.mContext = context;
            this.mHandler = new MyHandler(BackgroundThread.getHandler().getLooper());
            this.mHandler.sendMessage(this.mHandler.obtainMessage(7340033));
            initRomUpdateBroadcast();
        }
    }

    private void initRomUpdateBroadcast() {
        IntentFilter filter = new IntentFilter();
        filter.addAction("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
        this.mContext.registerReceiver(this.mReceiver, filter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class UpdateReceiver extends BroadcastReceiver {
        private UpdateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ArrayList<String> changeList;
            String action = intent.getAction();
            if (action.equals("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS") && (changeList = intent.getStringArrayListExtra("ROM_UPDATE_CONFIG_LIST")) != null && changeList.contains(OplusPreloadSpalshRUSHelper.FILTER_NAME)) {
                OplusPreloadSpalshRUSHelper.this.mHandler.sendMessage(OplusPreloadSpalshRUSHelper.this.mHandler.obtainMessage(7340033));
                Slog.d(OplusPreloadSpalshRUSHelper.TAG, "ACTION_ROM_UPDATE_CONFIG_SUCCES");
            }
        }
    }

    public static OplusPreloadSpalshRUSHelper getInstance() {
        OplusPreloadSpalshRUSHelper oplusPreloadSpalshRUSHelper;
        synchronized (OplusPreloadSpalshRUSHelper.class) {
            if (sInstance == null) {
                sInstance = new OplusPreloadSpalshRUSHelper();
            }
            oplusPreloadSpalshRUSHelper = sInstance;
        }
        return oplusPreloadSpalshRUSHelper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class MyHandler extends Handler {
        public MyHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 7340033:
                    OplusPreloadSpalshRUSHelper.this.updateRUSInfo();
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRUSInfo() {
        Slog.d(TAG, "updateRUSInfo");
        synchronized (mLock) {
            if (this.mIsSystemReady) {
                if (getConfigFromProvider()) {
                    checkParamVaild();
                } else {
                    reset();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (r1 == null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean getConfigFromProvider() {
        /*
            r15 = this;
            java.lang.String r0 = "getDataFromProvider: Got execption. "
            java.lang.String r1 = "xml"
            java.lang.String r2 = "version"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 1
            java.lang.String r7 = "getConfigFromProvider FILTER_NAME =sys_opti_preload_splash_config"
            java.lang.String r8 = "OplusPreloadSpalshRUSHelper"
            android.util.Slog.d(r8, r7)
            r7 = 0
            java.lang.String[] r11 = new java.lang.String[]{r2, r1}     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            android.content.Context r9 = r15.mContext     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            android.net.Uri r10 = com.oplus.preloadsplash.OplusPreloadSpalshRUSHelper.CONTENT_URI_WHITE_LIST     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            java.lang.String r12 = "filtername=\"sys_opti_preload_splash_config\""
            r13 = 0
            r14 = 0
            android.database.Cursor r9 = r9.query(r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            r3 = r9
            if (r3 == 0) goto L46
            int r9 = r3.getCount()     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            if (r9 <= 0) goto L46
            int r2 = r3.getColumnIndex(r2)     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            int r1 = r3.getColumnIndex(r1)     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            r3.moveToNext()     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            int r9 = r3.getInt(r2)     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            r5 = r9
            java.lang.String r9 = r3.getString(r1)     // Catch: java.lang.Exception -> Lb5 java.lang.Throwable -> Ld1
            r4 = r9
        L46:
            if (r3 == 0) goto L4b
            r3.close()
        L4b:
            if (r4 != 0) goto L53
            java.lang.String r0 = "getDataFromProvider: failed; strConfigList == null"
            android.util.Slog.d(r8, r0)
            return r7
        L53:
            int r1 = r15.mConfigVersion
            if (r1 == 0) goto L7e
            int r1 = r15.mConfigVersion
            if (r5 >= r1) goto L7e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "getDataFromProvider: failed; newVer = "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " oldVer = "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r15.mConfigVersion
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Slog.d(r8, r0)
            return r7
        L7e:
            r15.mConfigVersion = r5
            r1 = 0
            org.xmlpull.v1.XmlPullParser r2 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.io.StringReader r9 = new java.io.StringReader     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r9.<init>(r4)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r1 = r9
            r2.setInput(r1)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            boolean r0 = r15.parseXml(r2)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            if (r0 != 0) goto L9a
        L96:
            r1.close()
            return r7
        L9a:
        L9b:
            r1.close()
            goto La9
        L9f:
            r0 = move-exception
            goto Laf
        La1:
            r2 = move-exception
            android.util.Slog.d(r8, r0, r2)     // Catch: java.lang.Throwable -> L9f
            if (r1 == 0) goto La9
            goto L9b
        La9:
            java.lang.String r0 = "getConfigFromProvider success"
            android.util.Slog.d(r8, r0)
            return r6
        Laf:
            if (r1 == 0) goto Lb4
            r1.close()
        Lb4:
            throw r0
        Lb5:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld1
            r2.<init>()     // Catch: java.lang.Throwable -> Ld1
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> Ld1
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> Ld1
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Ld1
            android.util.Slog.d(r8, r0)     // Catch: java.lang.Throwable -> Ld1
            if (r3 == 0) goto Ld0
            r3.close()
        Ld0:
            return r7
        Ld1:
            r0 = move-exception
            if (r3 == 0) goto Ld7
            r3.close()
        Ld7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.preloadsplash.OplusPreloadSpalshRUSHelper.getConfigFromProvider():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        r1 = r6.next();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean parseXml(org.xmlpull.v1.XmlPullParser r6) {
        /*
            r5 = this;
            r0 = 1
            java.util.ArrayList<java.lang.String> r1 = r5.mPreloadList
            r1.clear()
            int r1 = r6.getEventType()     // Catch: java.lang.Exception -> L2f
            r2 = 0
            r3 = 0
        Lc:
            r4 = 1
            if (r1 == r4) goto L2d
            switch(r1) {
                case 0: goto L26;
                case 1: goto L12;
                case 2: goto L13;
                default: goto L12;
            }     // Catch: java.lang.Exception -> L2f
        L12:
            goto L27
        L13:
            java.lang.String r4 = r6.getName()     // Catch: java.lang.Exception -> L2f
            r3 = r4
            int r4 = r6.next()     // Catch: java.lang.Exception -> L2f
            r1 = r4
            java.lang.String r4 = r6.getText()     // Catch: java.lang.Exception -> L2f
            r2 = r4
            r5.parserConfigTag(r3, r2)     // Catch: java.lang.Exception -> L2f
            goto L27
        L26:
        L27:
            int r4 = r6.next()     // Catch: java.lang.Exception -> L2f
            r1 = r4
            goto Lc
        L2d:
            return r0
        L2f:
            r1 = move-exception
            java.lang.String r2 = "OplusPreloadSpalshRUSHelper"
            java.lang.String r3 = "parseXml: Got execption. "
            android.util.Slog.d(r2, r3, r1)
            r0 = 0
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.preloadsplash.OplusPreloadSpalshRUSHelper.parseXml(org.xmlpull.v1.XmlPullParser):boolean");
    }

    private void parserConfigTag(String tag, String value) {
        try {
            if (ListenTypes.ENABLE.equals(tag)) {
                this.mEnable = Integer.valueOf(value).intValue();
            } else if ("debug".equals(tag)) {
                this.mDebug = Integer.valueOf(value).intValue();
            } else if ("support-for-all-app".equals(tag)) {
                this.mSupportForAllApps = Integer.valueOf(value).intValue();
            } else if (PARAM_MIN_WIDTH.equals(tag)) {
                this.mMinWidth = Integer.valueOf(value).intValue();
            } else if (PARAM_MIN_HEIGHT.equals(tag)) {
                this.mMinHeight = Integer.valueOf(value).intValue();
            } else if (PARAM_MAX_SAVE_NUM.equals(tag)) {
                this.mMaxSaveCount = Integer.valueOf(value).intValue();
            } else if (PARAM_MAX_FAIL_NUM.equals(tag)) {
                this.mMaxFailNum = Integer.valueOf(value).intValue();
            } else if ("list-app".equals(tag) && this.mPreloadList != null) {
                this.mPreloadList.add(value);
            }
        } catch (Exception e) {
            Slog.d(TAG, "parserConfigTag ", e);
        }
    }

    private void checkParamVaild() {
        if (this.mMinWidth < 0 || this.mMinHeight < 0 || this.mMaxSaveCount < 0 || this.mMaxFailNum < 0) {
            reset();
        } else {
            updateParamList();
        }
    }

    private void updateParamList() {
        synchronized (mListLock) {
            this.mList.clear();
            this.mList.add(Integer.toString(this.mEnable));
            this.mList.add(Integer.toString(this.mDebug));
            this.mList.add(Integer.toString(this.mSupportForAllApps));
            this.mList.add(Integer.toString(this.mMinWidth));
            this.mList.add(Integer.toString(this.mMinHeight));
            this.mList.add(Integer.toString(this.mMaxSaveCount));
            this.mList.add(Integer.toString(this.mMaxFailNum));
            this.mCurrentPreloadList = this.mPreloadList;
            StringBuilder sb = new StringBuilder();
            sb.append("[OplusPreloadSpalshRUSHelper] updateParamList, status: ");
            sb.append("; mEnable: " + this.mEnable);
            sb.append("; mDebug: " + this.mDebug);
            sb.append("; mSupportForAllApps: " + this.mSupportForAllApps);
            sb.append("; mMinWidth: " + this.mMinWidth);
            sb.append("; mMinHeight: " + this.mMinHeight);
            sb.append("; mMaxSaveCount: " + this.mMaxSaveCount);
            sb.append("; mMaxFailNum: " + this.mMaxFailNum);
            sb.append("; mCurrentPreloadList: " + this.mCurrentPreloadList);
            Slog.d(TAG, sb.toString());
        }
    }

    private void reset() {
        Slog.d(TAG, "reset");
        this.mEnable = 0;
        this.mDebug = 0;
        this.mSupportForAllApps = 0;
        this.mMinWidth = 900;
        this.mMinHeight = 900;
        this.mMaxSaveCount = 3;
        this.mMaxFailNum = 5;
        this.mPreloadList = getDefaultListForPreloadCache();
        updateParamList();
    }

    private ArrayList<String> getDefaultListForPreloadCache() {
        ArrayList<String> list = new ArrayList<>();
        list.add("com.tencent.mm");
        list.add("com.snda.wifilocating");
        list.add("tv.danmaku.bili");
        list.add("com.xunlei.downloadprovider");
        list.add("com.mt.mtxx.mtxx");
        list.add("com.wuba");
        list.add("com.tmall.wireless");
        list.add("com.ximalaya.ting.android");
        list.add("com.taobao.trip");
        list.add("com.immomo.momo");
        list.add("com.hunantv.imgo.activity");
        list.add("com.kingpoint.gmcchh");
        return list;
    }

    public List<String> getPreLoadSplashRUSParamInner(String name) {
        synchronized (mListLock) {
            if (!this.mIsSystemReady) {
                Slog.d(TAG, "getPreLoadSplashRUSParam error; mIsSystemReady = " + this.mIsSystemReady);
                return null;
            }
            if (this.mList.size() != this.mListparamSize) {
                Slog.d(TAG, "getPreLoadSplashRUSParam error; mList.size() = " + this.mList.size());
                return null;
            }
            boolean inWhiteList = this.mCurrentPreloadList.contains(name);
            if (0 == 0 && !inWhiteList) {
                return null;
            }
            Slog.d(TAG, "getPreLoadSplashRUSParam supportForAllApps = false; package is inWhiteList= " + inWhiteList);
            return this.mList;
        }
    }

    public static List<String> getPreLoadSplashRUSParam(String name) {
        return getInstance().getPreLoadSplashRUSParamInner(name);
    }
}
