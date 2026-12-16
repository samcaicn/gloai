package android.widget;

import android.view.animation.BaseInterpolator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class COUISpringInterpolator extends BaseInterpolator {
    private static final double DEFAULT_DAMPINGRATIO = 1.15d;
    private static final double DEFAULT_STIFFNESS = 40.0d;
    private static final float DEFAULT_VELOCITY_UNIT = 15000.0f;
    private double mAngularFreq;
    private final float mCutRatio;
    private final double mDampingRatio;
    private float mFinalValue = -1.0f;
    private final double mImpulse;
    private final double mInitialVel;
    private final double mUnDampedAngularFreq;

    public COUISpringInterpolator(double stiffness, double dampingRatio, double velocity, float cutRatio, float velocityUnit) {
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
                double value3 = (envelope / dampedAngularFreq2) * ((((-this.mInitialVel) + (this.mDampingRatio * this.mUnDampedAngularFreq)) * Math.sinh(this.mDampingRatio * fraction)) + (Math.cosh(this.mDampingRatio * fraction) * dampedAngularFreq2));
                dampedAngularFreq = value3;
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
            double cosFactor = this.mCutRatio * ((this.mImpulse * this.mAngularFreq) - (this.mDampingRatio * this.mUnDampedAngularFreq));
            speed = Math.abs(((Math.sin(this.mCutRatio * this.mAngularFreq * fraction) * sinFactor) + (Math.cos(this.mCutRatio * this.mAngularFreq * fraction) * cosFactor)) * envelope);
        } else if (Double.compare(1.0d, this.mDampingRatio) != 0) {
            double dampedAngularFreq = this.mUnDampedAngularFreq * Math.sqrt((this.mDampingRatio * this.mDampingRatio) - 1.0d);
            double sinhFactor = this.mCutRatio * (((dampedAngularFreq * dampedAngularFreq) + ((this.mInitialVel * this.mDampingRatio) * this.mUnDampedAngularFreq)) - (((this.mDampingRatio * this.mDampingRatio) * this.mUnDampedAngularFreq) * this.mUnDampedAngularFreq));
            double coshFactor = this.mCutRatio * this.mDampingRatio * (((this.mDampingRatio * this.mUnDampedAngularFreq) - this.mInitialVel) - (this.mUnDampedAngularFreq * dampedAngularFreq));
            double d = envelope / dampedAngularFreq;
            double sinh = Math.sinh(this.mCutRatio * this.mDampingRatio * fraction) * sinhFactor;
            double d2 = this.mCutRatio;
            double speed2 = this.mDampingRatio;
            speed = Math.abs(d * (sinh + (Math.cosh(d2 * speed2 * fraction) * coshFactor)));
        } else {
            speed = Math.abs(this.mCutRatio * ((this.mImpulse - this.mUnDampedAngularFreq) - (((this.mImpulse * this.mCutRatio) * this.mUnDampedAngularFreq) * fraction)) * Math.exp((-this.mCutRatio) * this.mUnDampedAngularFreq * fraction));
        }
        return (float) speed;
    }

    public float getCutRatio() {
        return this.mCutRatio;
    }
}
