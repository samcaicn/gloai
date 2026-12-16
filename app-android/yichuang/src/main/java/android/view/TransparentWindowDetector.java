package android.view;

import android.content.res.OplusThemeResources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Slog;
import android.view.TransparentWindowDetector;
import android.view.WindowManager;
import android.webkit.WebView;
import com.google.android.collect.Sets;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import oplus.util.OplusEncryptionUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class TransparentWindowDetector {
    private static final int NO_VISIBLE_CONTENT_TIMEOUT = 3000;
    private static final boolean REPORT_ENABLE = true;
    private static final int REPORT_GAP_TIME = 300000;
    private static final String TAG = "TransparentWindowDetector";
    private final Handler mCheckHandler;
    private boolean mTimeoutScheduled;
    private final ViewRootImpl mViewRootImpl;
    private static final boolean FEATURE_ENABLE = SystemProperties.getBoolean("debug.sys.wmblackdetect.enable", false);
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.wmblackdetectlog.enable", false);
    private static final boolean DEBUG_EGINGTEST = !"0".equals(SystemProperties.get("persist.sys.agingtest", "0"));
    private static final ArraySet<String> REPORT_EXCEPT_LIST = Sets.newArraySet(new String[]{"com.oplus.ocar", OplusThemeResources.FRAMEWORK_PACKAGE});
    private final Rect mVisibleRegion = new Rect();
    private final CheckState mTmpCheckState = new CheckState();
    private boolean mDetectDone = false;
    private final Runnable mOnNoVisibleContentTimeout = new Runnable() { // from class: android.view.TransparentWindowDetector$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            TransparentWindowDetector.this.doNoVisibleContentTimeout();
        }
    };
    private boolean mInTraversals = false;
    private List<ReportInfo> mReportInfoList = new ArrayList();
    private final int APP_ID = 20232;
    private final String LOG_TAG = "20232002";
    private final String EVENT_ID_TRANSPARENT_WINDOW = "003";
    private final boolean mEnable = FEATURE_ENABLE;

    public TransparentWindowDetector(ViewRootImpl vri) {
        this.mViewRootImpl = vri;
        this.mCheckHandler = new Handler(this.mViewRootImpl.mHandler.getLooper());
    }

    void restartTransparentCheck() {
        this.mDetectDone = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onWindowBeginDraw() {
        if (!needCheck()) {
            return;
        }
        this.mInTraversals = true;
        this.mTmpCheckState.reset();
        this.mVisibleRegion.setEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onViewPreDrawn(View view) {
        if (!this.mInTraversals || this.mDetectDone || !isVisibleView(view) || isNavBarBgOrStatusBarBgView(view)) {
            return;
        }
        if (this.mTmpCheckState.mFirstVisibleView == null) {
            this.mTmpCheckState.mFirstVisibleView = view;
            if (DEBUG) {
                String windowName = this.mViewRootImpl.getTitle().toString();
                Slog.d(TAG, "Detect first visible view:" + view + " for " + windowName);
            }
        }
        this.mVisibleRegion.union(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        if (!this.mVisibleRegion.isEmpty()) {
            this.mDetectDone = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onViewPostDrawn(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onWindowEndDraw() {
        if (!this.mInTraversals) {
            return;
        }
        boolean zeroSize = false;
        this.mInTraversals = false;
        this.mTmpCheckState.reset();
        boolean noVisibleContent = this.mVisibleRegion.isEmpty();
        View decorView = this.mViewRootImpl.mView;
        if (decorView != null) {
            WindowManager.LayoutParams params = this.mViewRootImpl.mWindowAttributes;
            if ((params.height != -1 && decorView.getMeasuredHeight() < 2) || (params.width != -1 && decorView.getMeasuredWidth() < 2)) {
                zeroSize = true;
            }
            noVisibleContent |= zeroSize;
        }
        if (noVisibleContent) {
            scheduleNoVisibleContentTimeout();
        } else {
            unscheduleNoVisibleContentTimeout();
            this.mDetectDone = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onWindowFocusChanged(boolean hasFocus) {
        if (!hasFocus) {
            unscheduleNoVisibleContentTimeout();
            this.mDetectDone = true;
        }
    }

    private boolean needCheck() {
        return this.mEnable && !this.mDetectDone && this.mViewRootImpl.mWindowAttributes.isFullscreen() && this.mViewRootImpl.mWindowAttributes.type == 1 && this.mViewRootImpl.mAttachInfo.mHardwareAccelerated;
    }

    private boolean isVisibleView(View view) {
        if (view instanceof ViewGroup) {
            return (view instanceof WebView) || "AndroidComposeView".equals(view.getClass().getSimpleName());
        }
        return !(view instanceof ViewStub);
    }

    private boolean isNavBarBgOrStatusBarBgView(View view) {
        return view != null && (view.getId() == 16908336 || view.getId() == 16908335);
    }

    private void scheduleNoVisibleContentTimeout() {
        if (this.mTimeoutScheduled) {
            return;
        }
        this.mTimeoutScheduled = true;
        this.mCheckHandler.postDelayed(this.mOnNoVisibleContentTimeout, 3000L);
    }

    private void unscheduleNoVisibleContentTimeout() {
        if (this.mTimeoutScheduled) {
            this.mTimeoutScheduled = false;
            this.mCheckHandler.removeCallbacks(this.mOnNoVisibleContentTimeout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doNoVisibleContentTimeout() {
        if (this.mTimeoutScheduled) {
            boolean needReport = false;
            this.mTimeoutScheduled = false;
            this.mDetectDone = true;
            View decorView = this.mViewRootImpl.mView;
            if (decorView != null) {
                needReport = true;
            }
            if (needReport) {
                needReport = decorView.hasWindowFocus();
            }
            if (!needReport) {
                return;
            }
            final String windowName = this.mViewRootImpl.getTitle().toString();
            OplusViewBackgroundThread.getHandler().post(new Runnable() { // from class: android.view.TransparentWindowDetector$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    TransparentWindowDetector.this.lambda$doNoVisibleContentTimeout$1(windowName);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doNoVisibleContentTimeout$1(String windowName) {
        Slog.d(TAG, "Detect Empty window:" + windowName);
        if (!DEBUG_EGINGTEST) {
            try {
                final long currentTimeMillis = System.currentTimeMillis();
                if (willReport(this.mViewRootImpl.mBasePackageName, windowName, currentTimeMillis)) {
                    OplusFrameworkStatsLog.write(101053, 20232, "20232002", "003", currentTimeMillis, OplusEncryptionUtils.getPackageNameHash(this.mViewRootImpl.mBasePackageName), windowName.substring(windowName.lastIndexOf(".") + 1));
                    this.mReportInfoList.add(new ReportInfo(windowName, currentTimeMillis));
                }
                this.mReportInfoList.removeIf(new Predicate() { // from class: android.view.TransparentWindowDetector$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return TransparentWindowDetector.lambda$doNoVisibleContentTimeout$0(currentTimeMillis, (TransparentWindowDetector.ReportInfo) obj);
                    }
                });
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$doNoVisibleContentTimeout$0(long currentTimeMillis, ReportInfo reportInfo) {
        return currentTimeMillis - reportInfo.reportTime > 300000;
    }

    private boolean inReportExceptList(String pkg) {
        return TextUtils.isEmpty(pkg) || pkg.contains("test") || REPORT_EXCEPT_LIST.contains(pkg);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r4.getColor() != 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean willReport(java.lang.String r16, java.lang.String r17, long r18) {
        /*
            r15 = this;
            r0 = r15
            android.view.ViewRootImpl r1 = r0.mViewRootImpl
            android.view.View r1 = r1.mView
            r2 = 0
            if (r1 == 0) goto Lbd
            android.view.ViewRootImpl r1 = r0.mViewRootImpl
            android.view.View r1 = r1.mView
            boolean r3 = r1 instanceof com.android.internal.policy.DecorView
            if (r3 == 0) goto Lbd
            com.android.internal.policy.DecorView r1 = (com.android.internal.policy.DecorView) r1
            com.android.internal.policy.IDecorViewWrapper r3 = r1.getWrapper()
            com.android.internal.policy.PhoneWindow r3 = r3.getWindow()
            if (r3 == 0) goto Lba
            com.android.internal.policy.IDecorViewWrapper r3 = r1.getWrapper()
            com.android.internal.policy.PhoneWindow r3 = r3.getWindow()
            boolean r3 = r3.isTranslucent()
            if (r3 != 0) goto L2e
            r10 = r17
            goto Lbc
        L2e:
            android.graphics.drawable.Drawable r3 = r1.getBackground()
            if (r3 == 0) goto L42
            boolean r4 = r3 instanceof android.graphics.drawable.ColorDrawable
            if (r4 == 0) goto L41
            r4 = r3
            android.graphics.drawable.ColorDrawable r4 = (android.graphics.drawable.ColorDrawable) r4
            int r5 = r4.getColor()
            if (r5 == 0) goto L42
        L41:
            return r2
        L42:
            r4 = 0
            android.view.WindowManagerGlobal r5 = android.view.WindowManagerGlobal.getInstance()
            android.view.ViewRootImpl r6 = r0.mViewRootImpl
            android.view.WindowManager$LayoutParams r6 = r6.mWindowAttributes
            android.os.IBinder r6 = r6.token
            java.util.ArrayList r5 = r5.getRootViews(r6)
            int r6 = r5.size()
            r7 = 1
            if (r6 <= r7) goto L73
            java.util.Iterator r6 = r5.iterator()
        L5c:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L73
            java.lang.Object r8 = r6.next()
            android.view.ViewRootImpl r8 = (android.view.ViewRootImpl) r8
            int r9 = r8.mViewVisibility
            if (r9 != 0) goto L72
            android.view.ViewRootImpl r9 = r0.mViewRootImpl
            if (r8 == r9) goto L72
            r4 = 1
            goto L73
        L72:
            goto L5c
        L73:
            if (r4 == 0) goto L76
            return r2
        L76:
            boolean r6 = r15.inReportExceptList(r16)
            if (r6 == 0) goto L7d
            return r2
        L7d:
            java.util.List<android.view.TransparentWindowDetector$ReportInfo> r6 = r0.mReportInfoList
            java.util.Iterator r6 = r6.iterator()
        L83:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto Lb7
            java.lang.Object r8 = r6.next()
            android.view.TransparentWindowDetector$ReportInfo r8 = (android.view.TransparentWindowDetector.ReportInfo) r8
            java.lang.String r9 = android.view.TransparentWindowDetector.ReportInfo.m329$$Nest$fgetwindowName(r8)
            r10 = r17
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto Lb6
            long r11 = android.view.TransparentWindowDetector.ReportInfo.m328$$Nest$fgetreportTime(r8)
            long r11 = r18 - r11
            r13 = 300000(0x493e0, double:1.482197E-318)
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r6 <= 0) goto La9
            return r7
        La9:
            boolean r6 = android.view.TransparentWindowDetector.DEBUG
            if (r6 == 0) goto Lb5
            java.lang.String r6 = "TransparentWindowDetector"
            java.lang.String r7 = "skip duplicate report, time gap < 5 minutes"
            android.util.Slog.d(r6, r7)
        Lb5:
            return r2
        Lb6:
            goto L83
        Lb7:
            r10 = r17
            return r7
        Lba:
            r10 = r17
        Lbc:
            return r2
        Lbd:
            r10 = r17
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.TransparentWindowDetector.willReport(java.lang.String, java.lang.String, long):boolean");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class CheckState {
        private View mFirstVisibleView;

        private CheckState() {
            this.mFirstVisibleView = null;
        }

        void reset() {
            this.mFirstVisibleView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class ReportInfo {
        private long reportTime;
        private String windowName;

        public ReportInfo(String windowName, long reportTime) {
            this.windowName = windowName;
            this.reportTime = reportTime;
        }
    }
}
