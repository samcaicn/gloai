package android.view.springscroll.policy;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.springscroll.policy.RusConfig;
import android.view.springscroll.policy.SimplePolicy;
import android.webkit.WebView;
import android.widget.OplusSpringOverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SimplePolicy extends AbsPolicy {
    private static final String TAG = "SimplePolicy";
    private static final int VELOCITY_UNITS = 1000;
    private static final String WECHAT_PACKAGE_NAME = "com.tencent.mm";
    private static final CharSequence WECHAT_TMPL_NAME = "com.tencent.mm/com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI";
    private boolean mCacheResult;
    private CharSequence mCacheTitle;
    private RusConfig.Info mConfigInfo;
    private int mDownScrollY;
    private int mDownX;
    private int mDownY;
    private Fling mFling;
    private WeakReference<View> mFocusedView;
    private boolean mHasInitContext;
    private boolean mHasOutDown;
    private boolean mHasScrolled;
    private boolean mIsRunning;
    private boolean mIsWeChat;
    private boolean mIsWeChatTmpl;
    private int mMaxFlingVelocity;
    private int mMinFlingVelocity;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private final WeakHashMap<View, Integer> mWebViewWeakMap = new WeakHashMap<>();
    private boolean mIsBlackHost = false;

    public SimplePolicy(RusConfig.Info info) {
        this.mConfigInfo = info;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public RusConfig.Info getInfo() {
        return this.mConfigInfo;
    }

    @Override // android.view.springscroll.policy.AbsPolicy
    public void initContext(Context context) {
        if (!this.mHasInitContext) {
            ViewConfiguration vc = ViewConfiguration.get(context);
            this.mMinFlingVelocity = vc.getScaledMinimumFlingVelocity();
            this.mMaxFlingVelocity = vc.getScaledMaximumFlingVelocity();
            this.mTouchSlop = vc.getScaledTouchSlop();
            this.mVelocityTracker = VelocityTracker.obtain();
            this.mHasInitContext = true;
            this.mIsWeChat = WECHAT_PACKAGE_NAME.equals(context.getPackageName());
        }
    }

    private boolean isWebView(View view) {
        if (getInfo().webNameList.isEmpty()) {
            return view instanceof WebView;
        }
        return getInfo().webNameList.contains(view.getClass().getName());
    }

    @Override // android.view.springscroll.policy.AbsPolicy
    public void support(View view) {
        if (isWebView(view)) {
            Log.d(TAG, "add WebView " + view);
            this.mWebViewWeakMap.put(view, Integer.valueOf(System.identityHashCode(view)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getParent(View view, int level) {
        if (level < 1) {
            return view;
        }
        if (view.getParent() instanceof View) {
            return getParent((View) view.getParent(), level - 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isWebParent(ViewGroup group) {
        View focusedView = getFocusedView();
        if (focusedView != null && getParent(focusedView, getInfo().level) == group) {
            return true;
        }
        for (Map.Entry<View, Integer> entry : this.mWebViewWeakMap.entrySet()) {
            if (group == getParent(entry.getKey(), getInfo().level)) {
                setFocusedView(entry.getKey());
                return true;
            }
        }
        setFocusedView(null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getFocusedView() {
        if (this.mFocusedView != null) {
            return this.mFocusedView.get();
        }
        return null;
    }

    private void setFocusedView(View view) {
        this.mFocusedView = view != null ? new WeakReference<>(view) : null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addMovement(MotionEvent ev) {
        this.mVelocityTracker.addMovement(ev);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float getFlingVelocity() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
        float yVelocity = Math.max(-this.mMaxFlingVelocity, Math.min(this.mVelocityTracker.getYVelocity(), this.mMaxFlingVelocity));
        Log.d(TAG, "  yVelocity = " + yVelocity + "; mMinFlingVelocity = " + this.mMinFlingVelocity);
        if (Math.abs(yVelocity) > Math.abs(this.mMinFlingVelocity)) {
            return yVelocity;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInvalid(View view) {
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        boolean z = true;
        if (viewRootImpl == null) {
            return true;
        }
        CharSequence title = viewRootImpl.getTitle();
        this.mIsWeChatTmpl = TextUtils.equals(WECHAT_TMPL_NAME, title);
        if (TextUtils.isEmpty(title)) {
            return false;
        }
        if (TextUtils.equals(title, this.mCacheTitle)) {
            return this.mCacheResult;
        }
        this.mCacheTitle = title;
        ComponentName componentName = ComponentName.unflattenFromString(title.toString());
        if (componentName == null) {
            this.mCacheResult = false;
            return false;
        }
        List<String> blackList = getInfo().blackList;
        List<String> whiteList = getInfo().whiteList;
        boolean inBlack = !blackList.isEmpty() && blackList.contains(componentName.getClassName());
        boolean inWhite = whiteList.isEmpty() || whiteList.contains(componentName.getClassName());
        if (!inBlack && inWhite) {
            z = false;
        }
        this.mCacheResult = z;
        return this.mCacheResult;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.springscroll.policy.AbsPolicy
    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        View focusedView;
        if (isInvalid(viewGroup) || !isWebParent(viewGroup) || (focusedView = getFocusedView()) == null) {
            return false;
        }
        if (ev.getAction() == 0) {
            try {
                List<String> blackHost = getInfo().blackHost;
                if (blackHost.isEmpty()) {
                    this.mIsBlackHost = false;
                } else {
                    Method getUrlMethod = focusedView.getClass().getMethod("getUrl", new Class[0]);
                    String urlString = (String) getUrlMethod.invoke(focusedView, new Object[0]);
                    URL url = new URL(urlString);
                    String host = url.getHost();
                    if (blackHost.contains(host)) {
                        this.mIsBlackHost = true;
                    } else {
                        this.mIsBlackHost = false;
                    }
                }
            } catch (Exception e) {
                this.mIsBlackHost = false;
            }
        }
        if (this.mIsBlackHost) {
            return false;
        }
        addMovement(ev);
        switch (ev.getAction()) {
            case 0:
                Log.d(TAG, "  focusedView = " + focusedView);
                if (this.mFling != null) {
                    this.mIsRunning = this.mFling.isRunning();
                    this.mFling.stop();
                } else {
                    this.mIsRunning = false;
                    this.mFling = new Fling(viewGroup.getContext());
                    if (getInfo().overScrollerEnableSpringScroll && !TextUtils.isEmpty(getInfo().highLevelScrollConfig)) {
                        this.mFling.setSpringConfigFromRus(getInfo().highLevelScrollConfig);
                    }
                }
                this.mDownScrollY = getBranchScrollY(focusedView);
                this.mHasScrolled = false;
                this.mDownX = (int) ev.getX();
                this.mDownY = (int) ev.getY();
                this.mHasOutDown = false;
                Log.d(TAG, "mFling = " + this.mFling);
                return false;
            case 1:
                if (!this.mHasOutDown) {
                    this.mHasOutDown = eventOutOfTargetArea(ev, this.mDownX, this.mDownY, this.mTouchSlop);
                }
                if (this.mIsWeChat && !this.mIsWeChatTmpl && !this.mHasOutDown && this.mIsRunning) {
                    return true;
                }
                if (canScroll(focusedView)) {
                    if (!this.mHasScrolled && this.mDownScrollY != getBranchScrollY(focusedView)) {
                        this.mHasScrolled = true;
                    }
                    if (this.mHasScrolled) {
                        float flingVel = getFlingVelocity();
                        if (flingVel != 0.0f) {
                            Log.d(TAG, "  [start scroll]");
                            resetWebState(focusedView);
                            this.mFling.start(focusedView, 0, (int) flingVel);
                            return true;
                        }
                    }
                }
                return false;
            case 2:
                if (!this.mHasScrolled && this.mDownScrollY != getBranchScrollY(focusedView)) {
                    this.mHasScrolled = true;
                }
                if (!this.mHasOutDown) {
                    this.mHasOutDown = eventOutOfTargetArea(ev, this.mDownX, this.mDownY, this.mTouchSlop);
                }
                return false;
            default:
                return false;
        }
    }

    private boolean eventOutOfTargetArea(MotionEvent e, int downX, int downY, int touchSlop) {
        int currentX = (int) e.getX();
        int currentY = (int) e.getY();
        int distanceX = Math.abs(currentX - downX);
        int distanceY = Math.abs(currentY - downY);
        int distance = (int) Math.sqrt((distanceX * distanceX) + (distanceY * distanceY));
        if (distance > touchSlop) {
            return true;
        }
        return false;
    }

    private void resetWebState(final View view) {
        if (!this.mIsWeChat) {
            return;
        }
        view.postOnAnimation(new Runnable() { // from class: android.view.springscroll.policy.SimplePolicy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SimplePolicy.lambda$resetWebState$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$resetWebState$0(View view) {
        long downTime = System.currentTimeMillis();
        MotionEvent downEvent = MotionEvent.obtain(downTime, downTime, 0, -10000.0f, -10000.0f, 0);
        view.dispatchTouchEvent(downEvent);
        MotionEvent upEvent = MotionEvent.obtain(downTime, downTime + 200, 1, -100.0f, -10000.0f, 0);
        view.dispatchTouchEvent(upEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Fling implements Runnable {
        private int mDirection;
        private Runnable mExeRunnable = new AnonymousClass1();
        private int mInit;
        private int mLastDiff;
        private OplusSpringOverScroller mScroller;
        private View mView;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: android.view.springscroll.policy.SimplePolicy$Fling$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Fling.this.mView == null || !Fling.this.mView.isAttachedToWindow() || !Fling.this.mView.isVisibleToUser()) {
                    Fling.this.stop();
                    return;
                }
                if (!Fling.this.mView.canScrollVertically(Fling.this.mDirection)) {
                    Fling.this.stop();
                    return;
                }
                if (!Fling.this.mScroller.computeScrollOffset()) {
                    return;
                }
                int curr = Fling.this.mScroller.getOplusCurrY();
                int diff = Fling.this.mInit - curr;
                if (Fling.this.mLastDiff != 0 && diff == 0) {
                    diff = Fling.this.mLastDiff;
                }
                if (diff != 0) {
                    final int finalDiff = diff;
                    Fling.this.mView.post(new Runnable() { // from class: android.view.springscroll.policy.SimplePolicy$Fling$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            SimplePolicy.Fling.AnonymousClass1.this.lambda$run$0(finalDiff);
                        }
                    });
                    Fling.this.mInit = curr;
                }
                Fling.this.mLastDiff = diff;
                Fling.this.mView.postOnAnimation(Fling.this);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$0(int finalDiff) {
                Fling.this.mView.scrollBy(0, finalDiff);
            }
        }

        public Fling(Context context) {
            this.mScroller = new OplusSpringOverScroller(context);
            this.mScroller.setFrameInsertEnable(false);
        }

        public void setSpringConfigFromRus(String springConfig) {
            this.mScroller.setSpringConfigFromRus(springConfig);
        }

        public void start(View view, int init, int velocity) {
            this.mView = view;
            this.mInit = init;
            this.mLastDiff = 0;
            this.mDirection = velocity > 0 ? -1 : 1;
            this.mScroller.fling(0, init, 0, velocity, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            this.mView.postOnAnimation(this);
        }

        public void stop() {
            if (!this.mScroller.isOplusFinished()) {
                this.mScroller.abortAnimation();
            }
        }

        public boolean isRunning() {
            return !this.mScroller.isOplusFinished();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.mExeRunnable.run();
        }
    }
}
