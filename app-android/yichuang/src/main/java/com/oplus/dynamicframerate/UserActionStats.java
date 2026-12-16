package com.oplus.dynamicframerate;

import android.app.ActivityThread;
import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Array;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class UserActionStats {
    public static final int PRINT_COL_WIDTH = 18;
    public static final int PRINT_TIME_INTERVAL_MS = 20000;
    public static final String TAG = "UserActionStats";
    public long mCurTime;
    public long mLastTime;
    public static final String STRING_PRINT_FRAMES_INTERVAL = "debug.dynamicframerate.printframesinterval";
    public static final int PRINT_FRAMES_INTERVAL = SystemProperties.getInt(STRING_PRINT_FRAMES_INTERVAL, 10000);
    public static boolean DEBUG_USERACTIONSTATS_PRINT_BY_TIME = SystemProperties.getBoolean("debug.os.perf.adfr.mydebugforUserActionStatsPrintByTime", false);
    public static final String[] TOP_PKG_LIST = {"com.qiyi.video", "com.tencent.qqlive", "com.youku.phone", "tv.danmaku.bili", "com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.lite", "com.smile.gifmaker", "com.kuaishou.nebula", "com.tencent.mobileqq", "com.tencent.mm", "com.taobao.taobao", "com.xunmeng.pinduoduo", "com.jingdong.app.mall", "com.UCMobile", "com.ss.android.article.news", "com.ss.android.article.lite", "com.sina.weibo", "com.sankuai.meituan", "com.eg.android.AlipayGphone", "com.xingin.xhs"};
    public static final String[] PRINT_ROW_NAMES = {"vel[0,100):       ", "vel[100,200):     ", "vel[200,300):     ", "vel[300,400):     ", "vel[400,500):     ", "vel[500,600):     ", "vel[600,700):     ", "vel[700,800):     ", "vel[800,900):     ", "vel[900,1000):    ", "vel[1000,∞):      ", "sum(frames)       ", "durtime(ms):      "};
    public static final String[] PRINT_COL_NAMES = {"", "IDLE", "INPUT_IDLE", "SCROLL", "FLING", "SCROLL_BAR_FADE", "WINDOW", "SUM_ALL"};
    public static final int ROW = PRINT_ROW_NAMES.length;
    public static final int COL = PRINT_COL_NAMES.length - 1;
    public long[] mAllStateDurTimeStatsMs = {0, 0, 0, 0, 0, 0, 0};
    public int mFramesCount = 0;
    public String mCurrentProcessName = getPackageName();
    public int mPkgIndex = checkPkgIsInList(this.mCurrentProcessName);
    public int[][] mVecStats = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, ROW, COL);
    public long mPrevFrameTimeMs = AnimationUtils.currentAnimationTimeMillis();
    public long mCurFrameTimeMs = AnimationUtils.currentAnimationTimeMillis();
    public long mLaunchTime = AnimationUtils.currentAnimationTimeMillis();

    public UserActionStats() {
        if (this.mPkgIndex >= 0) {
            Log.i(TAG, "Start collecting user action stats data in " + this.mCurrentProcessName + " BY TIME every 20000 ms and cur time = " + this.mLaunchTime);
            if (DEBUG_USERACTIONSTATS_PRINT_BY_TIME) {
                Log.i(TAG, "Start collecting user action stats data in " + this.mCurrentProcessName + " BY FRAME every " + PRINT_FRAMES_INTERVAL + " frames and cur time = " + this.mLaunchTime);
            }
        }
    }

    private String getPackageName() {
        Context context = ActivityThread.currentApplication().getApplicationContext();
        if (context != null) {
            return context.getPackageName();
        }
        return "";
    }

    private int checkPkgIsInList(String currentProcessName) {
        for (int i = 0; i < TOP_PKG_LIST.length; i++) {
            if (TOP_PKG_LIST[i].equals(currentProcessName)) {
                return i;
            }
        }
        return -1;
    }

    public String vecStatsToString(int pkgIndex) {
        String temp;
        StringBuilder strStats = new StringBuilder();
        strStats.append(TOP_PKG_LIST[pkgIndex]);
        strStats.append("\r\n");
        for (int i = 0; i < PRINT_COL_NAMES.length; i++) {
            strStats.append(PRINT_COL_NAMES[i]);
            for (int j = 0; j < 18 - PRINT_COL_NAMES[i].length(); j++) {
                strStats.append(" ");
            }
        }
        strStats.append("\r\n");
        long sumofallstatetime = 0;
        for (int j2 = 0; j2 < COL - 1; j2++) {
            sumofallstatetime += this.mAllStateDurTimeStatsMs[j2];
        }
        this.mAllStateDurTimeStatsMs[COL - 1] = sumofallstatetime;
        for (int i2 = 0; i2 < ROW; i2++) {
            strStats.append(PRINT_ROW_NAMES[i2]);
            for (int j3 = 0; j3 < COL; j3++) {
                if (i2 == ROW - 1) {
                    temp = Long.toString(this.mAllStateDurTimeStatsMs[j3]);
                } else {
                    temp = Integer.toString(this.mVecStats[i2][j3]);
                }
                int templength = temp.length();
                for (int k = 0; k < 18 - templength; k++) {
                    temp = temp + " ";
                }
                strStats.append(temp);
            }
            strStats.append("\r\n");
        }
        return strStats.toString();
    }

    public void changeVecStats(int velocityStats, int state, int pkgIndex) {
        int velrow = velocityStats >= 1000 ? 10 : velocityStats / 100;
        int[] iArr = this.mVecStats[velrow];
        iArr[state] = iArr[state] + 1;
        int[] iArr2 = this.mVecStats[ROW - 2];
        iArr2[state] = iArr2[state] + 1;
        int[] iArr3 = this.mVecStats[ROW - 2];
        int i = COL - 1;
        iArr3[i] = iArr3[i] + 1;
        int[] iArr4 = this.mVecStats[velrow];
        int i2 = COL - 1;
        iArr4[i2] = iArr4[i2] + 1;
        if (!DEBUG_USERACTIONSTATS_PRINT_BY_TIME) {
            if (this.mFramesCount % PRINT_FRAMES_INTERVAL == 0) {
                String ans = vecStatsToString(pkgIndex);
                Log.i(TAG, ans);
                return;
            }
            return;
        }
        this.mCurTime = AnimationUtils.currentAnimationTimeMillis();
        long durtimesincelaunch = this.mCurTime - this.mLaunchTime;
        long temp = durtimesincelaunch % 20000;
        if (temp <= 20 && this.mCurTime - this.mLastTime > 20) {
            String ans2 = vecStatsToString(pkgIndex);
            Log.i(TAG, ans2);
            this.mLastTime = this.mCurTime;
        }
    }
}
