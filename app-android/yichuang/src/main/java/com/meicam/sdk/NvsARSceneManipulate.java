package com.meicam.sdk;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsARSceneManipulate {
    public static final int CheckedFunctionType_Count = 1;
    public static final int CheckedFunctionType_Matte = 0;
    public static final int NvsHandAction666 = 11;
    public static final int NvsHandActionBless = 12;
    public static final int NvsHandActionCongratulate = 7;
    public static final int NvsHandActionFingerHeart = 8;
    public static final int NvsHandActionFingerIndex = 9;
    public static final int NvsHandActionFist = 10;
    public static final int NvsHandActionFour = 16;
    public static final int NvsHandActionGood = 2;
    public static final int NvsHandActionHoldup = 6;
    public static final int NvsHandActionILoveYou = 13;
    public static final int NvsHandActionInvalid = -1;
    public static final int NvsHandActionLove = 5;
    public static final int NvsHandActionOK = 0;
    public static final int NvsHandActionPalm = 3;
    public static final int NvsHandActionPistol = 4;
    public static final int NvsHandActionSSH = 14;
    public static final int NvsHandActionScissor = 1;
    public static final int NvsHandActionThree = 15;
    public NvsARSceneManipulateCallback m_callback = null;
    private long m_contextInterface;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface NvsARSceneManipulateCallback {
        void notifyCustomAvatarRealtimeResourcesPreloaded(boolean z);

        void notifyDetectionTimeCost(float f2);

        void notifyFaceBoundingRect(List<NvsFaceBoundingRectInfo> list);

        void notifyFaceFeatureInfos(List<NvsFaceFeatureInfo> list);

        void notifyHandFeatureInfos(List<NvsHandFeatureInfo> list);

        void notifyTotalTimeCost(float f2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsFaceBoundingRectInfo {
        public RectF faceBoundingRect;
        public int faceId;

        public NvsFaceBoundingRectInfo(int i2, float f2, float f3, float f4, float f5) {
            this.faceId = i2;
            this.faceBoundingRect = new RectF(f2, f3, f4, f5);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsFaceFeatureInfo {
        private List<Float> actions;
        private List<Float> avatarExpressions;
        public RectF boundingBox;
        public List<Float> extraPoints;
        public List<NvsPosition3D> extraVertices;
        public List<Float> extraVisibilities;
        public int faceId;
        public List<NvsPosition2D> landmarks;
        public float pitch;
        public float roll;
        public NvsPosition3D rotation;
        public NvsPosition3D translation;
        public List<NvsPosition3D> vertices;
        public List<Float> visibilities;
        public float yaw;
        private int gender = -1;
        private int faceShape = -1;

        public List<Float> getActions() {
            return this.actions;
        }

        public List<Float> getAvatarExpressions() {
            return this.avatarExpressions;
        }

        public List<Float> getExtraPoints() {
            return this.extraPoints;
        }

        public List<NvsPosition3D> getExtraVertices() {
            return this.extraVertices;
        }

        public List<Float> getExtraVisibilities() {
            return this.extraVisibilities;
        }

        public int getFaceShape() {
            return this.faceShape;
        }

        public int getGender() {
            return this.gender;
        }

        public void setActions(ArrayList<Float> arrayList) {
            this.actions = new ArrayList();
            this.actions = arrayList;
        }

        public void setAvatarExpressions(ArrayList<Float> arrayList) {
            this.avatarExpressions = new ArrayList();
            this.avatarExpressions = arrayList;
        }

        public void setBoundingBox(float f2, float f3, float f4, float f5) {
            this.boundingBox = new RectF(f2, f3, f4, f5);
        }

        public void setExtraPoints(ArrayList<Float> arrayList) {
            this.extraPoints = new ArrayList();
            this.extraPoints = arrayList;
        }

        public void setExtraVertices(ArrayList<NvsPosition3D> arrayList) {
            this.extraVertices = new ArrayList();
            this.extraVertices = arrayList;
        }

        public void setExtraVisibilities(ArrayList<Float> arrayList) {
            this.extraVisibilities = new ArrayList();
            this.extraVisibilities = arrayList;
        }

        public void setFaceId(int i2) {
            this.faceId = i2;
        }

        public void setFaceShape(int i2) {
            this.faceShape = i2;
        }

        public void setGender(int i2) {
            this.gender = i2;
        }

        public void setLandmarks(ArrayList<NvsPosition2D> arrayList) {
            this.landmarks = new ArrayList();
            this.landmarks = arrayList;
        }

        public void setPitch(float f2) {
            this.pitch = f2;
        }

        public void setRoll(float f2) {
            this.roll = f2;
        }

        public void setRotation(NvsPosition3D nvsPosition3D) {
            this.rotation = nvsPosition3D;
        }

        public void setTranslation(NvsPosition3D nvsPosition3D) {
            this.translation = nvsPosition3D;
        }

        public void setVertices(ArrayList<NvsPosition3D> arrayList) {
            this.vertices = new ArrayList();
            this.vertices = arrayList;
        }

        public void setVisibilities(ArrayList<Float> arrayList) {
            this.visibilities = new ArrayList();
            this.visibilities = arrayList;
        }

        public void setYaw(float f2) {
            this.yaw = f2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsHandFeatureInfo {
        public int actionType;
        public RectF boundingBox;
        public int handId;

        public int getActionType() {
            return this.actionType;
        }

        public RectF getBoundingBox() {
            return this.boundingBox;
        }

        public int getHandId() {
            return this.handId;
        }

        public void setActionType(int i2) {
            this.actionType = i2;
        }

        public void setBoundingBox(float f2, float f3, float f4, float f5) {
            this.boundingBox = new RectF(f2, f3, f4, f5);
        }

        public void setHandId(int i2) {
            this.handId = i2;
        }
    }

    private native void nativeCleanup(long j2);

    private native float nativeGetMusicVolumeGain(long j2);

    private native float nativeGetSoundVolumeGain(long j2);

    private native boolean nativeIsFunctionAvailable(long j2, int i2);

    private native void nativeResetSkinColor(long j2);

    private native void nativeResetTracking(long j2);

    private native void nativeSetARSceneManipulateCallback(long j2, NvsARSceneManipulateCallback nvsARSceneManipulateCallback);

    private native void nativeSetDetectionAutoProbe(long j2, boolean z);

    private native void nativeSetDetectionForceInterval(long j2, int i2);

    private native void nativeSetDetectionInterval(long j2, int i2);

    private native void nativeSetDetectionMode(long j2, int i2);

    private native void nativeSetDisableDetectionSmooth(long j2, boolean z);

    private native void nativeSetFaceConfidenceThresh(long j2, float f2);

    private native void nativeSetFaceLandmarkConfidenceThresh(long j2, float f2);

    private native void nativeSetMusicVolumeGain(long j2, float f2);

    private native void nativeSetSoundVolumeGain(long j2, float f2);

    public void SetDisableDetectionSmooth(boolean z) {
        nativeSetDisableDetectionSmooth(this.m_contextInterface, z);
    }

    public void finalize() {
        release();
        super.finalize();
    }

    public float getMusicVolumeGain() {
        return nativeGetMusicVolumeGain(this.m_contextInterface);
    }

    public float getSoundVolumeGain() {
        return nativeGetSoundVolumeGain(this.m_contextInterface);
    }

    public boolean isFunctionAvailable(int i2) {
        return nativeIsFunctionAvailable(this.m_contextInterface, i2);
    }

    public void release() {
        this.m_callback = null;
        long j2 = this.m_contextInterface;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_contextInterface = 0L;
        }
    }

    public void resetSkinColor() {
        nativeResetSkinColor(this.m_contextInterface);
    }

    public void resetTracking() {
        nativeResetTracking(this.m_contextInterface);
    }

    public void setARSceneCallback(NvsARSceneManipulateCallback nvsARSceneManipulateCallback) {
        this.m_callback = nvsARSceneManipulateCallback;
        nativeSetARSceneManipulateCallback(this.m_contextInterface, nvsARSceneManipulateCallback);
    }

    public void setContextInterface(long j2) {
        this.m_contextInterface = j2;
    }

    public void setDetectionAutoProbe(boolean z) {
        nativeSetDetectionAutoProbe(this.m_contextInterface, z);
    }

    public void setDetectionForceInterval(int i2) {
        nativeSetDetectionForceInterval(this.m_contextInterface, i2);
    }

    public void setDetectionInterval(int i2) {
        nativeSetDetectionInterval(this.m_contextInterface, i2);
    }

    public void setDetectionMode(int i2) {
        nativeSetDetectionMode(this.m_contextInterface, i2);
    }

    public void setFaceConfidenceThresh(float f2) {
        nativeSetFaceConfidenceThresh(this.m_contextInterface, f2);
    }

    public void setFaceLandmarkConfidenceThresh(float f2) {
        nativeSetFaceLandmarkConfidenceThresh(this.m_contextInterface, f2);
    }

    public void setMusicVolumeGain(float f2) {
        nativeSetMusicVolumeGain(this.m_contextInterface, f2);
    }

    public void setSoundVolumeGain(float f2) {
        nativeSetSoundVolumeGain(this.m_contextInterface, f2);
    }
}
