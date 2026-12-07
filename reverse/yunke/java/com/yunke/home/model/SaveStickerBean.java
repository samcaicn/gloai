package com.yunke.home.model;
public class SaveStickerBean {
    private boolean isFocus;
    private float lastScale;
    private android.graphics.RectF mDelBound;
    private android.graphics.PointF mDistanceVector;
    private float[] mDstPoints;
    private android.graphics.PointF mFirstPoint;
    private float mLastDistance;
    private android.graphics.PointF mLastDistanceVector;
    private android.graphics.PointF mLastSinglePoint;
    private android.graphics.Matrix mMatrix;
    private android.graphics.PointF mMidPointF;
    protected int mMode;
    private android.graphics.PointF mSecondPoint;
    private float[] mSrcPoints;
    private android.graphics.RectF mStickerBound;
    private float oldX;
    private float oldY;
    private String url;

    public SaveStickerBean()
    {
        this.mLastSinglePoint = new android.graphics.PointF();
        this.mLastDistanceVector = new android.graphics.PointF();
        this.mDistanceVector = new android.graphics.PointF();
        this.mFirstPoint = new android.graphics.PointF();
        this.mSecondPoint = new android.graphics.PointF();
        return;
    }

    public float getLastScale()
    {
        return this.lastScale;
    }

    public float getOldX()
    {
        return this.oldX;
    }

    public float getOldY()
    {
        return this.oldY;
    }

    public String getUrl()
    {
        return this.url;
    }

    public android.graphics.RectF getmDelBound()
    {
        return this.mDelBound;
    }

    public android.graphics.PointF getmDistanceVector()
    {
        return this.mDistanceVector;
    }

    public float[] getmDstPoints()
    {
        return this.mDstPoints;
    }

    public android.graphics.PointF getmFirstPoint()
    {
        return this.mFirstPoint;
    }

    public float getmLastDistance()
    {
        return this.mLastDistance;
    }

    public android.graphics.PointF getmLastDistanceVector()
    {
        return this.mLastDistanceVector;
    }

    public android.graphics.PointF getmLastSinglePoint()
    {
        return this.mLastSinglePoint;
    }

    public android.graphics.Matrix getmMatrix()
    {
        return this.mMatrix;
    }

    public android.graphics.PointF getmMidPointF()
    {
        return this.mMidPointF;
    }

    public int getmMode()
    {
        return this.mMode;
    }

    public android.graphics.PointF getmSecondPoint()
    {
        return this.mSecondPoint;
    }

    public float[] getmSrcPoints()
    {
        return this.mSrcPoints;
    }

    public android.graphics.RectF getmStickerBound()
    {
        return this.mStickerBound;
    }

    public boolean isFocus()
    {
        return this.isFocus;
    }

    public void setFocus(boolean p1)
    {
        this.isFocus = p1;
        return;
    }

    public void setLastScale(float p1)
    {
        this.lastScale = p1;
        return;
    }

    public void setOldX(float p1)
    {
        this.oldX = p1;
        return;
    }

    public void setOldY(float p1)
    {
        this.oldY = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setmDelBound(android.graphics.RectF p1)
    {
        this.mDelBound = p1;
        return;
    }

    public void setmDistanceVector(android.graphics.PointF p1)
    {
        this.mDistanceVector = p1;
        return;
    }

    public void setmDstPoints(float[] p1)
    {
        this.mDstPoints = p1;
        return;
    }

    public void setmFirstPoint(android.graphics.PointF p1)
    {
        this.mFirstPoint = p1;
        return;
    }

    public void setmLastDistance(float p1)
    {
        this.mLastDistance = p1;
        return;
    }

    public void setmLastDistanceVector(android.graphics.PointF p1)
    {
        this.mLastDistanceVector = p1;
        return;
    }

    public void setmLastSinglePoint(android.graphics.PointF p1)
    {
        this.mLastSinglePoint = p1;
        return;
    }

    public void setmMatrix(android.graphics.Matrix p1)
    {
        this.mMatrix = p1;
        return;
    }

    public void setmMidPointF(android.graphics.PointF p1)
    {
        this.mMidPointF = p1;
        return;
    }

    public void setmMode(int p1)
    {
        this.mMode = p1;
        return;
    }

    public void setmSecondPoint(android.graphics.PointF p1)
    {
        this.mSecondPoint = p1;
        return;
    }

    public void setmSrcPoints(float[] p1)
    {
        this.mSrcPoints = p1;
        return;
    }

    public void setmStickerBound(android.graphics.RectF p1)
    {
        this.mStickerBound = p1;
        return;
    }
}
