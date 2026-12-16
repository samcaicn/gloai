package android.view;

import android.graphics.animation.HasNativeInterpolator;
import android.graphics.animation.NativeInterpolator;
import android.view.animation.BaseInterpolator;

@HasNativeInterpolator
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OSpringInterpolator extends BaseInterpolator implements NativeInterpolator {
    private static final double DEFAULT_DAMPINGRATIO = 1.15d;
    private static final double DEFAULT_STIFFNESS = 40.0d;
    private static final float DEFAULT_VELOCITY_UNIT = 15000.0f;
    private double mAngularFreq;
    private final float mCutRatio;
    private final double mDampingRatio;
    private float mFinalValue = -1.0f;
    private final double mImpulse;
    private final double mInitialVel;
    private final double mStiffness;
    private final double mUnDampedAngularFreq;
    private final double mVelocity;
    private final float mVelocityUnit;

    public static native long nCreateOSpringInterpolator(double d, double d2, double d3, float f, float f2);

    public OSpringInterpolator(double stiffness, double dampingRatio, double velocity, float cutRatio, float velocityUnit) {
        this.mStiffness = stiffness;
        this.mUnDampedAngularFreq = Math.sqrt(stiffness <= 0.0d ? DEFAULT_STIFFNESS : stiffness);
        this.mDampingRatio = dampingRatio <= 0.0d ? DEFAULT_DAMPINGRATIO : dampingRatio;
        this.mInitialVel = Math.abs(velocity) / (velocityUnit <= 0.0f ? DEFAULT_VELOCITY_UNIT : velocityUnit);
        this.mCutRatio = cutRatio <= 0.0f ? 1.0f : cutRatio;
        if (this.mDampingRatio < 1.0d) {
            this.mAngularFreq = this.mUnDampedAngularFreq * Math.sqrt(1.0d - (this.mDampingRatio * this.mDampingRatio));
            this.mImpulse = ((this.mDampingRatio * this.mUnDampedAngularFreq) - this.mInitialVel) / this.mAngularFreq;
        } else if (Double.compare(1.0d, this.mDampingRatio) == 0) {
            this.mImpulse = (-this.mInitialVel) + this.mUnDampedAngularFreq;
        } else {
            this.mImpulse = (-this.mInitialVel) + (this.mDampingRatio * this.mUnDampedAngularFreq);
        }
        this.mVelocity = velocity;
        this.mVelocityUnit = velocityUnit;
    }

    private float getOriginInterpolation(float input) {
        double dampedAngularFreq;
        float fraction = (input >= 0.0f ? input : 0.0f) * this.mCutRatio;
        double envelope = Math.exp((-this.mDampingRatio) * this.mUnDampedAngularFreq * fraction);
        if (this.mDampingRatio < 1.0d) {
            dampedAngularFreq = (Math.cos(this.mAngularFreq * fraction) + (this.mImpulse * Math.sin(this.mAngularFreq * fraction))) * envelope;
        } else {
            double value = this.mDampingRatio;
            if (Double.compare(1.0d, value) == 0) {
                dampedAngularFreq = ((this.mImpulse * fraction) + 1.0d) * Math.exp((-fraction) * this.mUnDampedAngularFreq);
            } else {
                double value2 = this.mUnDampedAngularFreq;
                double dampedAngularFreq2 = value2 * Math.sqrt((this.mDampingRatio * this.mDampingRatio) - 1.0d);
                dampedAngularFreq = (envelope / dampedAngularFreq2) * ((((-this.mInitialVel) + (this.mDampingRatio * this.mUnDampedAngularFreq)) * Math.sinh(input * dampedAngularFreq2)) + (Math.cosh(input * dampedAngularFreq2) * dampedAngularFreq2));
            }
        }
        return (float) (1.0d - dampedAngularFreq);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float input) {
        if (this.mFinalValue == -1.0f) {
            float finalValue = getOriginInterpolation(1.0f);
            this.mFinalValue = finalValue != 0.0f ? finalValue : 1.0f;
        }
        return getOriginInterpolation(input) / this.mFinalValue;
    }

    public float getSpeed(float input) {
        double speed;
        float fraction = input >= 0.0f ? input : 0.0f;
        double envelope = Math.exp((-this.mCutRatio) * this.mDampingRatio * this.mUnDampedAngularFreq * fraction);
        if (this.mDampingRatio < 1.0d) {
            double sinFactor = (-this.mCutRatio) * ((this.mImpulse * this.mDampingRatio * this.mUnDampedAngularFreq) + this.mAngularFreq);
            double d = this.mCutRatio;
            double d2 = this.mImpulse * this.mAngularFreq;
            double d3 = this.mDampingRatio;
            double speed2 = this.mUnDampedAngularFreq;
            double cosFactor = d * (d2 - (d3 * speed2));
            speed = Math.abs(((Math.sin(this.mCutRatio * this.mAngularFreq * fraction) * sinFactor) + (Math.cos(this.mCutRatio * this.mAngularFreq * fraction) * cosFactor)) * envelope);
        } else {
            double speed3 = this.mDampingRatio;
            if (Double.compare(1.0d, speed3) == 0) {
                speed = Math.abs(this.mCutRatio * ((this.mImpulse - this.mUnDampedAngularFreq) - (((this.mImpulse * this.mCutRatio) * this.mUnDampedAngularFreq) * fraction)) * Math.exp((-this.mCutRatio) * this.mUnDampedAngularFreq * fraction));
            } else {
                double speed4 = this.mUnDampedAngularFreq;
                double dampedAngularFreq = speed4 * Math.sqrt((this.mDampingRatio * this.mDampingRatio) - 1.0d);
                double sinhFactor = this.mCutRatio * (((dampedAngularFreq * dampedAngularFreq) + ((this.mInitialVel * this.mDampingRatio) * this.mUnDampedAngularFreq)) - (((this.mDampingRatio * this.mDampingRatio) * this.mUnDampedAngularFreq) * this.mUnDampedAngularFreq));
                double coshFactor = (-this.mCutRatio) * this.mInitialVel * dampedAngularFreq;
                speed = Math.abs((envelope / dampedAngularFreq) * ((Math.sinh(this.mCutRatio * dampedAngularFreq * input) * sinhFactor) + (Math.cosh(this.mCutRatio * dampedAngularFreq * input) * coshFactor)));
            }
        }
        return (float) speed;
    }

    public float getCutRatio() {
        return this.mCutRatio;
    }

    public long createNativeInterpolator() {
        return nCreateOSpringInterpolator(this.mStiffness, this.mDampingRatio, this.mVelocity, this.mCutRatio, this.mVelocityUnit);
    }
}
