package android.widget;

import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.oplus.dynamicframerate.DynamicFrameRateController;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;
import com.oplus.scrolloptim.ScrOptController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSpringOverScroller {
    private static final boolean DEBUG_LOCAL = false;
    private static final int FLING_MODE = 1;
    public static final float OPLUS_FLING_FRICTION_FAST = 0.76f;
    public static final float OPLUS_FLING_FRICTION_LIST_OPTIMIZE = 0.008f;
    public static final int OPLUS_FLING_MODE_FAST = 0;
    public static final int OPLUS_FLING_MODE_NORMAL = 1;
    private static final int PARAM_INDEX_FRICTION_FOR_HIGH_VELOCITY = 3;
    private static final int PARAM_INDEX_FRICTION_FOR_LOW_VELOCITY = 5;
    private static final int PARAM_INDEX_FRICTION_FOR_MID_VELOCITY = 4;
    private static final int PARAM_INDEX_HIGH_VELOCITY = 2;
    private static final int PARAM_INDEX_LOW_VELOCITY = 0;
    private static final int PARAM_INDEX_MID_VELOCITY = 1;
    private static final int SCROLL_DEFAULT_DURATION = 250;
    private static final int SCROLL_MODE = 0;
    private Interpolator mInterpolator;
    private int mMode;
    private ReboundOverScroller mScrollerX;
    private ReboundOverScroller mScrollerY;
    public static float OPLUS_FLING_FRICTION_NORMAL = 0.12f;
    private static final String TAG = OplusSpringOverScroller.class.getSimpleName();
    private static final boolean DEBUG_COMMON = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public void setScrollXIsScrollView(boolean isScrollView) {
    }

    public void setScrollYIsScrollView(boolean isScrollView) {
    }

    public OplusSpringOverScroller(Context context, Interpolator interpolator) {
        this.mScrollerX = new ReboundOverScroller();
        this.mScrollerY = new ReboundOverScroller();
        this.mScrollerX.setScrollerName("ScrollerX - ");
        this.mScrollerY.setScrollerName("ScrollerY - ");
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    public OplusSpringOverScroller(Context context) {
        this(context, null);
    }

    public void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    public boolean computeScrollOffset() {
        if (isFinished()) {
            return false;
        }
        switch (this.mMode) {
            case 0:
                long time = AnimationUtils.currentAnimationTimeMillis();
                long elapsedTime = time - this.mScrollerX.mStartTime;
                int duration = this.mScrollerX.mDuration;
                if (elapsedTime < duration) {
                    float q = this.mInterpolator.getInterpolation(((float) elapsedTime) / duration);
                    this.mScrollerX.updateScroll(q);
                    this.mScrollerY.updateScroll(q);
                    if (((int) Math.max(Math.abs(this.mScrollerY.mFinal - this.mScrollerY.mCurrentState.mPosition), Math.abs(this.mScrollerX.mFinal - this.mScrollerX.mCurrentState.mPosition))) > 0) {
                        onUpdateScroll((int) this.mScrollerX.mCurrentState.mPosition, (int) this.mScrollerY.mCurrentState.mPosition);
                        return true;
                    }
                    onFinishScrollGapToEnd();
                    return true;
                }
                this.mScrollerX.updateScroll(1.0f);
                this.mScrollerY.updateScroll(1.0f);
                abortAnimation();
                onFinishScroll();
                return true;
            case 1:
                if (!this.mScrollerX.isFinished() && !this.mScrollerX.update() && !this.mScrollerX.continueWhenFinished()) {
                    this.mScrollerX.finish();
                }
                if (!this.mScrollerY.isFinished() && !this.mScrollerY.update() && !this.mScrollerY.continueWhenFinished()) {
                    this.mScrollerY.finish();
                    return true;
                }
                return true;
            default:
                return true;
        }
    }

    public boolean isFinished() {
        return this.mScrollerX.isFinished() && this.mScrollerY.isFinished();
    }

    public final boolean isOplusFinished() {
        return this.mScrollerX.isFinished() && this.mScrollerY.isFinished();
    }

    public int getCurrX() {
        return (int) this.mScrollerX.getCurrentValue();
    }

    public final int getOplusCurrX() {
        return (int) Math.round(this.mScrollerX.getCurrentValue());
    }

    public int getCurrY() {
        return (int) this.mScrollerY.getCurrentValue();
    }

    public final int getOplusCurrY() {
        return (int) Math.round(this.mScrollerY.getCurrentValue());
    }

    public int getFinalX() {
        return (int) this.mScrollerX.getEndValue();
    }

    public final int getOplusFinalX() {
        return (int) Math.round(this.mScrollerX.getEndValue());
    }

    public int getFinalY() {
        return (int) this.mScrollerY.getEndValue();
    }

    public final int getOplusFinalY() {
        return (int) Math.round(this.mScrollerY.getEndValue());
    }

    public final int getOplusStartX() {
        return (int) this.mScrollerX.mStart;
    }

    public final int getOplusStartY() {
        return (int) this.mScrollerY.mStart;
    }

    public void setFinalX(int newX) {
        this.mScrollerX.setEndValue(newX);
    }

    public void setFinalY(int newY) {
        this.mScrollerY.setEndValue(newY);
    }

    public final void forceFinished(boolean finished) {
        ReboundOverScroller reboundOverScroller = this.mScrollerX;
        this.mScrollerY.mFinished = finished;
        reboundOverScroller.mFinished = finished;
    }

    public void extendDuration(int extend) {
        this.mScrollerX.extendDuration(extend);
        this.mScrollerY.extendDuration(extend);
    }

    public boolean isOverScrolled() {
        boolean scrollerXOverScrolled = (this.mScrollerX.mFinished || this.mScrollerX.mState == 0) ? false : true;
        boolean scrollerYOverScrolled = (this.mScrollerY.mFinished || this.mScrollerY.mState == 0) ? false : true;
        return scrollerXOverScrolled || scrollerYOverScrolled;
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        this.mMode = 1;
        log(this + " OverScroller fling startX " + startX + " startY " + startY + " velocityX " + velocityX + " velocityY " + velocityY + " minX " + minX + " maxX " + maxX + " minY " + minY + " maxY " + maxY + " overX " + overX + " overY=" + overY);
        this.mScrollerX.fling(startX, minX, maxX, velocityX, overX);
        this.mScrollerY.fling(startY, minY, maxY, velocityY, overY);
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, 0, 0);
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        boolean springBackX = this.mScrollerX.springBack(startX, minX, maxX);
        boolean springBackY = this.mScrollerY.springBack(startY, minY, maxY);
        this.mMode = 1;
        return springBackX || springBackY;
    }

    public void startScroll(int startX, int startY, int dx, int dy) {
        startScroll(startX, startY, dx, dy, 250);
    }

    public void startScroll(int startX, int startY, int dx, int dy, int duration) {
        this.mMode = 0;
        onStartScroll(startX, startY);
        this.mScrollerX.startScroll(startX, dx, duration);
        this.mScrollerY.startScroll(startY, dy, duration);
    }

    public void abortAnimation() {
        log(this + " abortAnimation");
        this.mScrollerX.finish();
        this.mScrollerY.finish();
    }

    public int timePassed() {
        return -1;
    }

    public boolean isScrollingInDirection(float xvel, float yvel) {
        int dx = (int) (this.mScrollerX.mFinal - this.mScrollerX.mStart);
        int dy = (int) (this.mScrollerY.mFinal - this.mScrollerY.mStart);
        return !isFinished() && Math.signum(xvel) == Math.signum((float) dx) && Math.signum(yvel) == Math.signum((float) dy);
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        this.mScrollerY.notifyEdgeReached(startY, finalY, overY);
        springBack(0, startY, 0, 0, 0, 0);
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        this.mScrollerX.notifyEdgeReached(startX, finalX, overX);
        springBack(startX, 0, 0, 0, 0, 0);
    }

    public float getCurrVelocity() {
        double velX = this.mScrollerX.getVelocity();
        double velY = this.mScrollerY.getVelocity();
        return (int) Math.sqrt((velX * velX) + (velY * velY));
    }

    public void setOplusFriction(float friction) {
    }

    public void setFriction(float friction) {
        this.mScrollerX.setFriction(friction);
        this.mScrollerY.setFriction(friction);
    }

    public void setFlingFriction(float friction) {
        this.mScrollerX.mFlingFriction = friction;
        this.mScrollerY.mFlingFriction = friction;
    }

    public final int getDuration() {
        return Math.max(this.mScrollerX.mDuration, this.mScrollerY.mDuration);
    }

    public void setSpringConfigFromRus(String springConfig) {
        String springConfig2 = springConfig.replaceAll(" ", "");
        int strLength = springConfig2.length();
        int indexOfLeftParenthesis = springConfig2.indexOf("(");
        if (indexOfLeftParenthesis >= strLength - 1) {
            log(this + " index out of range : spring_config " + springConfig2);
            return;
        }
        String paramStr = springConfig2.substring(indexOfLeftParenthesis + 1, strLength - 1);
        try {
            String[] params = paramStr.split(",");
            int paramsLength = params.length;
            for (int i = 0; i < paramsLength; i++) {
                switch (i) {
                    case 0:
                        this.mScrollerX.setLowVelocityThreshold(Integer.valueOf(params[i]).intValue());
                        this.mScrollerY.setLowVelocityThreshold(Integer.valueOf(params[i]).intValue());
                        break;
                    case 1:
                        this.mScrollerX.setMidVelocityThreshold(Integer.valueOf(params[i]).intValue());
                        this.mScrollerY.setMidVelocityThreshold(Integer.valueOf(params[i]).intValue());
                        break;
                    case 2:
                        this.mScrollerX.setHighVelocityThreshold(Integer.valueOf(params[i]).intValue());
                        this.mScrollerY.setHighVelocityThreshold(Integer.valueOf(params[i]).intValue());
                        break;
                    case 3:
                        OPLUS_FLING_FRICTION_NORMAL = Float.valueOf(params[i]).floatValue();
                        break;
                    case 4:
                        this.mScrollerX.setMidVelocityFriction(Float.valueOf(params[i]).floatValue());
                        this.mScrollerY.setMidVelocityFriction(Float.valueOf(params[i]).floatValue());
                        break;
                    case 5:
                        this.mScrollerX.setLowVelocityFriction(Float.valueOf(params[i]).floatValue());
                        this.mScrollerY.setLowVelocityFriction(Float.valueOf(params[i]).floatValue());
                        break;
                }
                this.mScrollerX.dumpSpringConfig();
                this.mScrollerY.dumpSpringConfig();
            }
        } catch (Exception e) {
            log(this + " Failed to parse spring_config " + springConfig2 + " " + e.getMessage());
        }
    }

    public void setFrameInsertEnable(boolean enable) {
        this.mScrollerX.setFrameInsertEnable(enable);
        this.mScrollerY.setFrameInsertEnable(enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ReboundOverScroller {
        private static final int BALLISTIC = 2;
        private static final int CUBIC = 1;
        private static final float DEFAULT_CUTRATIO = 1.0f;
        private static final double DEFAULT_DAMPINGRATIO = 1.15d;
        private static final double DEFAULT_STIFFNESS = 40.0d;
        private static final float DEFAULT_VELOCITY_UNIT = 15000.0f;
        private static final double DELTA_POSITION_HIGH = 0.35d;
        private static final double DELTA_POSITION_LOW = 0.2d;
        private static final double DELTA_POSITION_MID = 0.3d;
        private static final double DELTA_POSITION_VELOCITY_HIGH = 8000.0d;
        private static final double DELTA_POSITION_VELOCITY_LOW = 5000.0d;
        private static final float DURATION_SCALE_MAX = 1.3f;
        private static final float DURATION_SCALE_MID = 0.8f;
        private static final float DURATION_SCALE_MIN = 0.5f;
        private static final float FLING_DXDT_RATIO = 0.167f;
        private static final float FLING_VELOCITY_HIGH = 10000.0f;
        private static final float FLING_VELOCITY_HIGHEST = 20000.0f;
        private static final float FLING_VELOCITY_LOW = 6000.0f;
        private static final float FLING_VELOCITY_LOWEST = 2000.0f;
        private static final float FLOAT_2 = 2.0f;
        private static final float GRAVITY = 2000.0f;
        private static final float REST_SPEED_THRESHOLD = 5.0f;
        private static final int SPLINE = 0;
        private static final float SPRING_BACK_FRICTION = 12.19f;
        private static final float SPRING_BACK_TENSION = 16.0f;
        private ReboundConfig mConfig;
        private PhysicsState mCurrentState;
        private float mDeceleration;
        private int mDuration;
        private boolean mEnableFrameInsert;
        private double mFinal;
        private boolean mFinished;
        private ReboundConfig mFlingConfig;
        private float mFlingFriction;
        private boolean mIsSpringBack;
        private long mLastFlingUpdateTime;
        private int mOplusCount;
        private int mOver;
        private PhysicsState mPreviousState;
        private float mRefreshTime;
        private String mScrollerName;
        private int mSimulateDuration;
        private int mSimulateSplineDistance;
        private int mSimulateSplineDuration;
        private int mSplineDistance;
        private int mSplineDuration;
        private double mSplineMinDelta;
        private ReboundConfig mSpringBackConfig;
        private COUISpringInterpolator mSpringInterpolator;
        private double mStart;
        private long mStartTime;
        private int mState;
        private PhysicsState mTempState;
        private boolean mWithSpring;
        private static double MIN_VELOCITY_ADJUST_FRICTION = 1000.0d;
        private static double MID_VELOCITY_ADJUST_FRICTION = 4000.0d;
        private static double MAX_VELOCITY_ADJUST_FRICTION = 10000.0d;
        private static double MID_FLING_BASE_FRICTION = 3.4d;
        private static double SLOW_FLING_BASE_FRICTION = 3.8d;
        private static boolean mHasDumpConfig = false;

        private ReboundOverScroller() {
            this.mState = 0;
            this.mFlingFriction = OplusSpringOverScroller.OPLUS_FLING_FRICTION_NORMAL;
            this.mOplusCount = 1;
            this.mFlingConfig = new ReboundConfig(this.mFlingFriction, 0.0d);
            this.mSpringBackConfig = new ReboundConfig(12.1899995803833d, 16.0d);
            this.mCurrentState = new PhysicsState();
            this.mPreviousState = new PhysicsState();
            this.mTempState = new PhysicsState();
            this.mEnableFrameInsert = true;
            setConfig(this.mFlingConfig);
            this.mFinished = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fling(int start, int min, int max, int velocity, int over) {
            OplusSpringOverScroller.log(this + " fling start " + start + " min " + min + " max " + max + " velocity " + velocity + " over " + over);
            this.mSplineMinDelta = getSplineMinDelta(Math.abs(velocity));
            this.mOver = over;
            this.mFinished = false;
            initFling(start, velocity);
            this.mSplineDuration = 0;
            this.mDuration = 0;
            this.mSimulateSplineDuration = 0;
            this.mSimulateDuration = 0;
            if (start >= min && start <= max) {
                this.mState = 0;
                this.mSpringInterpolator = new COUISpringInterpolator(DEFAULT_STIFFNESS, DEFAULT_DAMPINGRATIO, velocity, 1.0f, DEFAULT_VELOCITY_UNIT);
                initFling(start, velocity);
                float durationScale = getDurationScale(Math.abs(velocity));
                float distanceScale = ((float) Math.abs(velocity)) > 10000.0f ? durationScale : 1.0f;
                double edge = velocity >= 0 ? max : min;
                int[] simulateResult = calculateFinalPosition(edge, false);
                int simulateFinalPosition = simulateResult[0];
                int simulateSplineDistance = simulateFinalPosition - start;
                int simulateSplineDuration = simulateResult[1];
                this.mSimulateDuration = this.mSimulateDuration == 0 ? simulateSplineDuration : this.mSimulateDuration;
                this.mSimulateSplineDistance = (int) (simulateSplineDistance * distanceScale);
                this.mSimulateSplineDuration = (int) (simulateSplineDuration * durationScale);
                int[] simulateResult2 = calculateFinalPosition(edge, true);
                int finalPosition = simulateResult2[0];
                this.mSplineDistance = finalPosition - start;
                this.mSplineDuration = simulateResult2[1];
                this.mDuration = this.mDuration == 0 ? this.mSplineDuration : this.mDuration;
                this.mWithSpring = this.mSplineDuration == this.mDuration;
                OplusSpringOverScroller.log(this + " fling mStartTime " + this.mStartTime + " mStart " + this.mStart + " edge " + edge + " distanceScale " + distanceScale + " durationScale " + durationScale + " mWithSpring " + this.mWithSpring + " [ Distance_old " + simulateSplineDistance + " Distance_new " + this.mSplineDistance + " ] [ SplineDuration_old " + simulateSplineDuration + " Duration_old " + this.mSimulateDuration + " SplineDuration_new " + this.mSplineDuration + " Duration_new " + this.mDuration + " ]");
                if (this.mWithSpring) {
                    this.mFinal = Math.max(Math.min(finalPosition, max), min);
                } else {
                    this.mSplineDistance = simulateSplineDistance;
                    this.mSplineDuration = simulateSplineDuration;
                    this.mDuration = this.mSimulateDuration;
                    this.mFinal = Math.max(Math.min(simulateFinalPosition, max), min);
                }
                onFlingStart(this.mDuration, velocity, start);
                return;
            }
            startAfterEdge(start, min, max, velocity);
        }

        private void initFling(int start, int velocity) {
            this.mOplusCount = 1;
            this.mFinished = false;
            this.mFlingConfig.setFriction(this.mFlingFriction);
            this.mFlingConfig.setTension(0.0d);
            setConfig(this.mFlingConfig);
            setCurrentValue(start);
            setVelocity(velocity);
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastFlingUpdateTime = AnimationUtils.currentAnimationTimeMillis();
        }

        private double getSplineMinDelta(float absVelocity) {
            if (absVelocity <= DELTA_POSITION_VELOCITY_LOW) {
                return DELTA_POSITION_LOW;
            }
            if (absVelocity > DELTA_POSITION_VELOCITY_HIGH) {
                return DELTA_POSITION_HIGH;
            }
            return DELTA_POSITION_MID;
        }

        private float getDurationScale(float absVelocity) {
            if (absVelocity <= 2000.0f) {
                return DURATION_SCALE_MAX;
            }
            if (absVelocity <= FLING_VELOCITY_LOW) {
                float durationScale = DURATION_SCALE_MAX - (((absVelocity - 2000.0f) / 4000.0f) * 0.49999994f);
                return durationScale;
            }
            if (absVelocity <= 10000.0f) {
                return DURATION_SCALE_MID;
            }
            if (absVelocity <= FLING_VELOCITY_HIGHEST) {
                float durationScale2 = DURATION_SCALE_MID - (((absVelocity - 10000.0f) / 10000.0f) * 0.3f);
                return durationScale2;
            }
            return 0.5f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScrollerName(String name) {
            this.mScrollerName = name;
        }

        private void startAfterEdge(int start, int min, int max, int velocity) {
            boolean z;
            OplusSpringOverScroller.log(this + " startAfterEdge start " + start + " min " + min + " max " + max + " velocity" + velocity);
            boolean z2 = true;
            if (start > min && start < max) {
                this.mFinished = true;
                return;
            }
            if (start > max) {
                z = true;
            } else {
                z = false;
            }
            boolean positive = z;
            int edge = positive ? max : min;
            int overDistance = start - edge;
            if (overDistance * velocity < 0) {
                z2 = false;
            }
            boolean keepIncreasing = z2;
            if (!keepIncreasing) {
                int[] simulateResult = calculateFinalPosition(-1.0d, false);
                double totalDistance = Math.abs(start - simulateResult[0]);
                if (totalDistance > Math.abs(overDistance)) {
                    fling(start, positive ? min : start, positive ? start : max, velocity, this.mOver);
                    return;
                } else {
                    springBack(start, min, max);
                    return;
                }
            }
            startBounceAfterEdge(start, edge, velocity);
        }

        private static float getDeceleration(int velocity) {
            return velocity > 0 ? -2000.0f : 2000.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void extendDuration(int extend) {
            long time = AnimationUtils.currentAnimationTimeMillis();
            int elapsedTime = (int) (time - this.mStartTime);
            int i = elapsedTime + extend;
            this.mSplineDuration = i;
            this.mDuration = i;
            this.mFinished = false;
        }

        private void fitOnBounceCurve(int start, int end, int velocity) {
            float durationToApex = (-velocity) / this.mDeceleration;
            float velocitySquared = velocity * velocity;
            float distanceToApex = (velocitySquared / 2.0f) / Math.abs(this.mDeceleration);
            float distanceToEdge = Math.abs(end - start);
            float totalDuration = (float) Math.sqrt(((distanceToApex + distanceToEdge) * 2.0d) / Math.abs(this.mDeceleration));
            this.mStartTime -= (int) ((totalDuration - durationToApex) * 1000.0f);
            PhysicsState physicsState = this.mCurrentState;
            double d = end;
            this.mStart = d;
            physicsState.mPosition = d;
            this.mCurrentState.mVelocity = (int) ((-this.mDeceleration) * totalDuration);
        }

        private void onEdgeReached() {
            setConfig(this.mSpringBackConfig);
            float distance = Math.abs((float) (this.mSplineDistance - this.mFinal));
            if (distance > this.mOver) {
                distance = this.mOver;
            }
            this.mOver = (int) distance;
            this.mState = 2;
            this.mFinal = this.mStart + ((int) (this.mCurrentState.mVelocity > 0.0d ? distance : -distance));
            int[] simulateResult = calculateFinalPosition(-1.0d, false);
            this.mDuration = simulateResult[1];
        }

        private void startBounceAfterEdge(int start, int end, int velocity) {
            this.mDeceleration = getDeceleration(velocity == 0 ? start - end : velocity);
            OplusSpringOverScroller.log(this + " startBounceAfterEdge");
            fitOnBounceCurve(start, end, velocity);
            onEdgeReached();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean continueWhenFinished() {
            OplusSpringOverScroller.log(this + " continueWhenFinished");
            switch (this.mState) {
                case 0:
                    if (this.mDuration < this.mSplineDuration) {
                        this.mStartTime += this.mDuration;
                        this.mCurrentState.mPosition = this.mFinal;
                        this.mStart = this.mFinal;
                        this.mDeceleration = getDeceleration((int) this.mCurrentState.mVelocity);
                        onEdgeReached();
                        OplusSpringOverScroller.log(this + " SPLINE continue : p:" + this.mCurrentState.mPosition + ",v:" + this.mCurrentState.mVelocity + ",mStart:" + this.mStart + ",mFinal:" + this.mFinal);
                        break;
                    } else {
                        OplusSpringOverScroller.log(this + "SPLINE stop");
                        return false;
                    }
                case 1:
                    OplusSpringOverScroller.log(this + " CUBIC stop : p:" + this.mCurrentState.mPosition + ",v:" + this.mCurrentState.mVelocity + ",mStart:" + this.mStart + ",mFinal:" + this.mFinal);
                    return false;
                case 2:
                    this.mStartTime += this.mDuration;
                    startSpringBack((int) this.mFinal, (int) this.mStart);
                    OplusSpringOverScroller.log(this + " BALLISTIC continue : p:" + this.mCurrentState.mPosition + ",v:" + this.mCurrentState.mVelocity + ",mStart:" + this.mStart + ",mFinal:" + this.mFinal);
                    break;
            }
            update();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean springBack(int start, int min, int max) {
            this.mFinished = true;
            PhysicsState physicsState = this.mCurrentState;
            double d = start;
            this.mStart = d;
            physicsState.mPosition = d;
            this.mFinal = start;
            this.mDuration = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            OplusSpringOverScroller.log(this + " spring start " + start + " min " + min + " max " + max);
            if (start < min) {
                startSpringBack(start, min);
            }
            if (start > max) {
                startSpringBack(start, max);
            }
            return true ^ this.mFinished;
        }

        private void startSpringBack(int start, int end) {
            setConfig(this.mSpringBackConfig);
            this.mState = 1;
            this.mFinished = false;
            PhysicsState physicsState = this.mCurrentState;
            double d = start;
            this.mStart = d;
            physicsState.mPosition = d;
            this.mCurrentState.mVelocity = -this.mCurrentState.mVelocity;
            this.mFinal = end;
            int delta = end - start;
            this.mOver = Math.abs(delta);
            this.mTempState.mPosition = 0.0d;
            this.mTempState.mVelocity = 0.0d;
            int[] simulateResult = calculateFinalPosition(-1.0d, false);
            this.mDuration = simulateResult[1];
            OplusSpringOverScroller.log(this + " startSpringBack end mDuration " + this.mDuration + " mCurrentState.mPosition = " + this.mCurrentState.mPosition + " mCurrentState.mVelocity = " + this.mCurrentState.mVelocity);
            this.mFinished = false;
            this.mTempState.mPosition = this.mCurrentState.mPosition;
            this.mTempState.mVelocity = this.mCurrentState.mVelocity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startScroll(int start, int distance, int duration) {
            this.mStart = start;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mFinal = start + distance;
            this.mDuration = duration;
            this.mFinished = false;
            setConfig(this.mFlingConfig);
        }

        private void setConfig(ReboundConfig config) {
            this.mConfig = config;
        }

        private void setCurrentValue(int currentValue) {
            PhysicsState physicsState = this.mCurrentState;
            double d = currentValue;
            this.mStart = d;
            physicsState.mPosition = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFriction(float friction) {
            this.mFlingFriction = friction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public double getCurrentValue() {
            return this.mCurrentState.mPosition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public double getVelocity() {
            return this.mCurrentState.mVelocity;
        }

        private void setVelocity(double velocity) {
            this.mCurrentState.mVelocity = velocity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public double getEndValue() {
            return this.mFinal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndValue(double endValue) {
            this.mFinal = endValue;
            this.mSplineDistance = (int) (this.mFinal - this.mStart);
            this.mFinished = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finish() {
            this.mCurrentState.mPosition = this.mFinal;
            this.mTempState.mPosition = this.mCurrentState.mPosition;
            this.mCurrentState.mVelocity = 0.0d;
            this.mIsSpringBack = false;
            this.mFinished = true;
            onFlingFinish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isFinished() {
            return this.mFinished;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateScroll(float q) {
            this.mCurrentState.mPosition = this.mStart + Math.round(q * (this.mFinal - this.mStart));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void notifyEdgeReached(int start, int end, int over) {
            this.mCurrentState.mPosition = start;
            this.mPreviousState.mPosition = 0.0d;
            this.mPreviousState.mVelocity = 0.0d;
            this.mTempState.mPosition = 0.0d;
            this.mTempState.mVelocity = 0.0d;
        }

        private int[] calculateFinalPosition(double finalValue, boolean withSpring) {
            int savedPosition = (int) this.mCurrentState.mPosition;
            int savedVelocity = (int) this.mCurrentState.mVelocity;
            int savedFrameCount = this.mOplusCount;
            boolean savedFinished = isFinished();
            this.mTempState.mPosition = 0.0d;
            this.mTempState.mVelocity = 0.0d;
            OplusSpringOverScroller.log(this + " calculateFinalPosition finalValue " + finalValue + " savedPosition " + savedPosition + " savedVelocity " + savedVelocity);
            float f = 1000.0f;
            this.mRefreshTime = ((float) (Choreographer.getInstance().getFrameIntervalNanos() / 1000000)) / 1000.0f;
            this.mOplusCount = 1;
            boolean hasReachEdge = false;
            while (!isFinished()) {
                double originPosition = this.mCurrentState.mPosition;
                if (withSpring) {
                    float fraction = ((this.mOplusCount * this.mRefreshTime) * f) / this.mSimulateSplineDuration;
                    calculateCurStateWithInterpolator(fraction);
                } else {
                    calculateOnceWithRebound();
                }
                double newPosition = this.mCurrentState.mPosition;
                double deltaPosition = Math.abs(newPosition - originPosition);
                if (lostVelocity()) {
                    OplusSpringOverScroller.log(this + " calculateFinalPosition lostVelocity");
                    this.mFinished = true;
                }
                if (deltaPosition < this.mSplineMinDelta) {
                    OplusSpringOverScroller.log(this + " calculateFinalPosition deltaPosition < " + this.mSplineMinDelta);
                    this.mFinished = true;
                }
                if (finalValue != -1.0d && !hasReachEdge && (originPosition - finalValue) * (newPosition - finalValue) <= 0.0d) {
                    this.mCurrentState.mPosition = finalValue;
                    if (withSpring) {
                        this.mDuration = (int) (this.mOplusCount * this.mRefreshTime * 1000.0f);
                    } else {
                        this.mSimulateDuration = (int) (this.mOplusCount * this.mRefreshTime * 1000.0f);
                    }
                    OplusSpringOverScroller.log(this + " calculateFinalPosition reaching edge" + finalValue);
                    hasReachEdge = true;
                }
                f = 1000.0f;
            }
            int resultPosition = (int) this.mCurrentState.mPosition;
            int resultDuration = (int) (this.mOplusCount * this.mRefreshTime * 1000.0f);
            this.mCurrentState.mPosition = savedPosition;
            this.mCurrentState.mVelocity = savedVelocity;
            this.mOplusCount = savedFrameCount;
            this.mTempState.mPosition = 0.0d;
            this.mTempState.mVelocity = 0.0d;
            this.mFinished = savedFinished;
            return new int[]{resultPosition, resultDuration};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean update() {
            if (isFinished()) {
                return false;
            }
            float frameInternalTime = ((float) (Choreographer.getInstance().getFrameIntervalNanos() / 1000000)) / 1000.0f;
            float realInternalTime = ((float) (AnimationUtils.currentAnimationTimeMillis() - this.mLastFlingUpdateTime)) / 1000.0f;
            this.mRefreshTime = Math.min(frameInternalTime, realInternalTime);
            this.mLastFlingUpdateTime = AnimationUtils.currentAnimationTimeMillis();
            double positionBeforeUpdate = this.mCurrentState.mPosition;
            boolean onlySpline = this.mWithSpring && this.mState == 0;
            if (onlySpline) {
                if (this.mSimulateSplineDuration <= 0) {
                    OplusSpringOverScroller.log(this + " update end : SPLINE OSpring error duration");
                    return false;
                }
                float elapsedInternalTime = (float) (this.mLastFlingUpdateTime - this.mStartTime);
                float fraction = elapsedInternalTime / this.mSimulateSplineDuration;
                calculateCurStateWithInterpolator(fraction);
            } else {
                calculateOnceWithRebound();
            }
            double positionAfterUpdate = this.mCurrentState.mPosition;
            double deltaPosition = Math.abs(positionAfterUpdate - positionBeforeUpdate);
            if (!onlySpline && deltaPosition < this.mSplineMinDelta && this.mRefreshTime != 0.0f) {
                OplusSpringOverScroller.log(this + " update end : deltaPosition < " + DELTA_POSITION_LOW);
                return false;
            }
            if ((onlySpline || this.mState == 2) && lostVelocity()) {
                OplusSpringOverScroller.log(this + " update end : lostVelocity when BALLISTIC (or only SPLINE)");
                return false;
            }
            if ((positionBeforeUpdate - this.mFinal) * (positionAfterUpdate - this.mFinal) <= 0.0d) {
                this.mCurrentState.mPosition = this.mFinal;
                OplusSpringOverScroller.log(this + " update end : reaching final " + this.mFinal);
                return false;
            }
            onFlingPositionUpdate((int) this.mCurrentState.mVelocity, (int) this.mCurrentState.mPosition);
            return true;
        }

        private boolean lostVelocity() {
            if (Math.abs(this.mCurrentState.mVelocity) < 5.0d) {
                OplusSpringOverScroller.log(this + " lostVelocity");
                return true;
            }
            return false;
        }

        private void calculateCurStateWithInterpolator(float fraction) {
            float ratio = this.mSpringInterpolator.getInterpolation(fraction);
            this.mCurrentState.mPosition = (this.mSimulateSplineDistance * ratio) + this.mStart;
            this.mCurrentState.mVelocity = ((this.mSpringInterpolator.getSpeed(fraction) * this.mSimulateSplineDistance) / this.mSimulateSplineDuration) * 1000.0f;
            this.mOplusCount++;
        }

        private void calculateOnceWithRebound() {
            double position = this.mCurrentState.mPosition;
            double velocity = this.mCurrentState.mVelocity;
            double tempPosition = this.mTempState.mPosition;
            double d = this.mTempState.mVelocity;
            adjustFrictionByStartVelocity();
            double aAcceleration = this.mConfig.mTension * (this.mFinal - tempPosition);
            double tempPosition2 = ((this.mRefreshTime * velocity) / 2.0d) + position;
            double tempVelocity = ((this.mRefreshTime * aAcceleration) / 2.0d) + velocity;
            double aAcceleration2 = this.mConfig.mTension;
            double aVelocity = this.mFinal;
            double bAcceleration = (aAcceleration2 * (aVelocity - tempPosition2)) - (this.mConfig.mFriction * tempVelocity);
            double tempPosition3 = ((this.mRefreshTime * tempVelocity) / 2.0d) + position;
            double tempVelocity2 = ((this.mRefreshTime * bAcceleration) / 2.0d) + velocity;
            double d2 = this.mConfig.mTension;
            double bVelocity = this.mFinal;
            double cAcceleration = (d2 * (bVelocity - tempPosition3)) - (this.mConfig.mFriction * tempVelocity2);
            double tempPosition4 = (this.mRefreshTime * tempVelocity2) + position;
            double tempVelocity3 = (this.mRefreshTime * cAcceleration) + velocity;
            double dAcceleration = (this.mConfig.mTension * (this.mFinal - tempPosition4)) - (this.mConfig.mFriction * tempVelocity3);
            double dxdt = (((tempVelocity + tempVelocity2) * 2.0d) + velocity + tempVelocity3) * 0.16699999570846558d;
            double dxdt2 = bAcceleration + cAcceleration;
            double dvdt = (aAcceleration + (dxdt2 * 2.0d) + dAcceleration) * 0.16699999570846558d;
            double position2 = position + (this.mRefreshTime * dxdt);
            this.mTempState.mVelocity = tempVelocity3;
            this.mTempState.mPosition = tempPosition4;
            this.mCurrentState.mVelocity = velocity + (this.mRefreshTime * dvdt);
            this.mCurrentState.mPosition = position2;
            this.mOplusCount++;
        }

        private void adjustFrictionByStartVelocity() {
            if (this.mIsSpringBack || this.mOplusCount != 1) {
                return;
            }
            if (Math.abs(this.mCurrentState.mVelocity) > MID_VELOCITY_ADJUST_FRICTION && Math.abs(this.mCurrentState.mVelocity) < MAX_VELOCITY_ADJUST_FRICTION) {
                this.mConfig.mFriction = MID_FLING_BASE_FRICTION;
            } else if (Math.abs(this.mCurrentState.mVelocity) <= MID_VELOCITY_ADJUST_FRICTION) {
                this.mConfig.mFriction = SLOW_FLING_BASE_FRICTION;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLowVelocityThreshold(int lowVelocityThreshold) {
            MIN_VELOCITY_ADJUST_FRICTION = lowVelocityThreshold;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMidVelocityThreshold(int midVelocityThreshold) {
            MID_VELOCITY_ADJUST_FRICTION = midVelocityThreshold;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHighVelocityThreshold(int highVelocityThreshold) {
            MAX_VELOCITY_ADJUST_FRICTION = highVelocityThreshold;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLowVelocityFriction(float lowVelocityFriction) {
            SLOW_FLING_BASE_FRICTION = lowVelocityFriction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMidVelocityFriction(float midVelocityFriction) {
            MID_FLING_BASE_FRICTION = midVelocityFriction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void dumpSpringConfig() {
            if (!mHasDumpConfig) {
                OplusSpringOverScroller.log(" SpringConfig MIN_VELOCITY_ADJUST_FRICTION " + MIN_VELOCITY_ADJUST_FRICTION + ", MID_VELOCITY_ADJUST_FRICTION " + MID_VELOCITY_ADJUST_FRICTION + ", MAX_VELOCITY_ADJUST_FRICTION " + MAX_VELOCITY_ADJUST_FRICTION + ", SLOW_FLING_BASE_FRICTION " + SLOW_FLING_BASE_FRICTION + ", MID_FLING_BASE_FRICTION " + MID_FLING_BASE_FRICTION + ", OPLUS_FLING_FRICTION_NORMAL " + OplusSpringOverScroller.OPLUS_FLING_FRICTION_NORMAL);
                mHasDumpConfig = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class ReboundConfig {
            double mFriction;
            double mTension;

            private ReboundConfig(double friction, double tension) {
                this.mFriction = frictionFromOrigamiValue((float) friction);
                this.mTension = tensionFromOrigamiValue((float) tension);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setFriction(double friction) {
                this.mFriction = frictionFromOrigamiValue((float) friction);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTension(double tension) {
                this.mTension = tensionFromOrigamiValue((float) tension);
            }

            private float frictionFromOrigamiValue(float value) {
                if (value == 0.0f) {
                    return 0.0f;
                }
                return ((value - 8.0f) * 3.0f) + 25.0f;
            }

            private double tensionFromOrigamiValue(float oValue) {
                if (oValue == 0.0f) {
                    return 0.0d;
                }
                return ((oValue - 30.0f) * 3.62f) + 194.0f;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class PhysicsState {
            double mPosition;
            double mVelocity;

            private PhysicsState() {
            }
        }

        public String toString() {
            return this.mScrollerName;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFrameInsertEnable(boolean enable) {
            this.mEnableFrameInsert = enable;
        }

        public void onFlingStart(int duration, int velocity, int position) {
            DynamicFrameRateController.getInstance().getAnimationSpeedAware().onFlingStart(duration, velocity, position);
            if (this.mEnableFrameInsert) {
                ScrOptController.getInstance().getSceneManager().onFlingStart();
            }
        }

        public void onFlingFinish() {
            DynamicFrameRateController.getInstance().getAnimationSpeedAware().onFlingFinish();
            if (this.mEnableFrameInsert) {
                ScrOptController.getInstance().getSceneManager().onFlingFinish();
            }
        }

        public void onFlingPositionUpdate(int velocity, int position) {
            DynamicFrameRateController.getInstance().getAnimationSpeedAware().onFlingPositionUpdate(velocity, position);
            if (this.mEnableFrameInsert) {
                ScrOptController.getInstance().getSceneManager().onFlingPositionUpdate();
            }
        }
    }

    public void onStartScroll(int x, int y) {
        DynamicFrameRateController.getInstance().getAnimationSpeedAware().onStartScroll(x, y);
        DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this, 10002, -1, null);
    }

    public void onUpdateScroll(int x, int y) {
        DynamicFrameRateController.getInstance().getAnimationSpeedAware().onUpdateScroll(x, y);
    }

    public void onFinishScroll() {
        DynamicFrameRateController.getInstance().getAnimationSpeedAware().onFinishScroll();
        DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this, 10002, -2, null);
    }

    public void onFinishScrollGapToEnd() {
        abortAnimation();
        DynamicFrameRateController.getInstance().getAnimationSpeedAware().onFinishScroll();
        DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this, 10002, -2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void log(String content) {
        if (DEBUG_COMMON) {
            Log.d(TAG, content);
        }
    }
}
