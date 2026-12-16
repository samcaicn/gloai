package com.motion.core.utils;

import android.media.ExifInterface;
import android.os.customize.OplusCustomizeConnectivityManager;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ExifUtil {
    private static final String TAG = "ExifUtil";

    public static ExifEntry readExif(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            Log.e(TAG, "readExif filePath is empty or null");
            return null;
        }
        try {
            return readExif(new ExifInterface(filePath));
        } catch (IOException e) {
            Log.e(TAG, "readExif filePath error:" + e.getMessage());
            return null;
        }
    }

    public static ExifEntry readExif(ExifInterface exifInterface) {
        ExifEntry exifData = new ExifEntry();
        exifData.mOrientation = exifInterface.getAttribute("Orientation");
        exifData.mDateTime = exifInterface.getAttribute("DateTime");
        exifData.mOriginDateTime = exifInterface.getAttribute("DateTimeOriginal");
        exifData.mMake = exifInterface.getAttribute("Make");
        exifData.mModel = exifInterface.getAttribute("Model");
        exifData.mFlash = exifInterface.getAttribute("Flash");
        exifData.mImageLength = exifInterface.getAttribute("ImageLength");
        exifData.mImageWidth = exifInterface.getAttribute("ImageWidth");
        exifData.mLatitude = exifInterface.getAttribute("GPSLatitude");
        exifData.mLongitude = exifInterface.getAttribute("GPSLongitude");
        exifData.mLatitudeRef = exifInterface.getAttribute("GPSLatitudeRef");
        exifData.mLongitudeRef = exifInterface.getAttribute("GPSLongitudeRef");
        exifData.mExposureTime = exifInterface.getAttribute("ExposureTime");
        exifData.mFNumber = exifInterface.getAttribute("FNumber");
        exifData.mIsoSpeedRatings = exifInterface.getAttribute("ISOSpeedRatings");
        exifData.mDateTimeDigitized = exifInterface.getAttribute("DateTimeDigitized");
        exifData.mSubSecTime = exifInterface.getAttribute("SubSecTime");
        exifData.mSubSecTimeOriginal = exifInterface.getAttribute("SubSecTimeOriginal");
        exifData.mSubSecTimeDig = exifInterface.getAttribute("SubSecTimeDigitized");
        exifData.mAltitude = exifInterface.getAttribute("GPSAltitude");
        exifData.mAltitudeRef = exifInterface.getAttribute("GPSAltitudeRef");
        exifData.mGpsTimeStamp = exifInterface.getAttribute("GPSTimeStamp");
        exifData.mGpsDateStamp = exifInterface.getAttribute("GPSDateStamp");
        exifData.mWhiteBalance = exifInterface.getAttribute("WhiteBalance");
        exifData.mFocalLength = exifInterface.getAttribute("FocalLength");
        exifData.mFocalLengthIn35MM = exifInterface.getAttribute("FocalLengthIn35mmFilm");
        exifData.mProcessingMethod = exifInterface.getAttribute("GPSProcessingMethod");
        exifData.mUserComment = exifInterface.getAttribute("UserComment");
        exifData.mOffsetTimeOriginal = exifInterface.getAttribute("OffsetTimeOriginal");
        exifData.mOffsetTime = exifInterface.getAttribute("OffsetTime");
        return exifData;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static float getOrientation(ExifEntry exifEntry) {
        char c;
        String orientationStr = exifEntry.getOrientation();
        switch (orientationStr.hashCode()) {
            case 48:
                if (orientationStr.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (orientationStr.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
            case 52:
            default:
                c = 65535;
                break;
            case 51:
                if (orientationStr.equals(OplusCustomizeConnectivityManager.WLAN_POLICY_STRING_OFF)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 53:
                if (orientationStr.equals(OplusCustomizeConnectivityManager.WLAN_POLICY_STRING_FORCE_ON)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 54:
                if (orientationStr.equals("6")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 55:
                if (orientationStr.equals("7")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 56:
                if (orientationStr.equals("8")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 0.0f;
            case 1:
                return 0.0f;
            case 2:
                return -180.0f;
            case 3:
            case 4:
                return 90.0f;
            case 5:
            case 6:
                return -90.0f;
            default:
                Log.w(TAG, "[getRotateDegree] unsupported orientation[" + orientationStr + "]");
                return 0.0f;
        }
    }

    public static void writeExif(String filePath, ExifEntry exifData) {
        try {
            writeExif(new ExifInterface(filePath), exifData);
        } catch (IOException e) {
            Log.e(TAG, "writeExif fd error: " + e.getMessage());
        }
    }

    private static void writeExif(ExifInterface exifInterface, ExifEntry exifData) throws IOException {
        exifInterface.setAttribute("Orientation", exifData.mOrientation);
        exifInterface.setAttribute("DateTime", exifData.mDateTime);
        exifInterface.setAttribute("DateTimeOriginal", exifData.mOriginDateTime);
        exifInterface.setAttribute("Make", exifData.mMake);
        exifInterface.setAttribute("Model", exifData.mModel);
        exifInterface.setAttribute("Flash", exifData.mFlash);
        exifInterface.setAttribute("ImageLength", exifData.mImageLength);
        exifInterface.setAttribute("ImageWidth", exifData.mImageWidth);
        exifInterface.setAttribute("GPSLatitude", exifData.mLatitude);
        exifInterface.setAttribute("GPSLongitude", exifData.mLongitude);
        exifInterface.setAttribute("GPSLatitudeRef", exifData.mLatitudeRef);
        exifInterface.setAttribute("GPSLongitudeRef", exifData.mLongitudeRef);
        exifInterface.setAttribute("ExposureTime", exifData.mExposureTime);
        exifInterface.setAttribute("FNumber", exifData.mFNumber);
        exifInterface.setAttribute("ISOSpeedRatings", exifData.mIsoSpeedRatings);
        exifInterface.setAttribute("DateTimeDigitized", exifData.mDateTimeDigitized);
        exifInterface.setAttribute("SubSecTime", exifData.mSubSecTime);
        exifInterface.setAttribute("SubSecTimeOriginal", exifData.mSubSecTimeOriginal);
        exifInterface.setAttribute("SubSecTimeDigitized", exifData.mSubSecTimeDig);
        exifInterface.setAttribute("GPSAltitude", exifData.mAltitude);
        exifInterface.setAttribute("GPSAltitudeRef", exifData.mAltitudeRef);
        exifInterface.setAttribute("GPSTimeStamp", exifData.mGpsTimeStamp);
        exifInterface.setAttribute("GPSDateStamp", exifData.mGpsDateStamp);
        exifInterface.setAttribute("WhiteBalance", exifData.mWhiteBalance);
        exifInterface.setAttribute("FocalLength", exifData.mFocalLength);
        exifInterface.setAttribute("FocalLengthIn35mmFilm", exifData.mFocalLengthIn35MM);
        exifInterface.setAttribute("GPSProcessingMethod", exifData.mProcessingMethod);
        exifInterface.setAttribute("UserComment", exifData.mUserComment);
        exifInterface.setAttribute("OffsetTimeOriginal", exifData.mOffsetTimeOriginal);
        exifInterface.setAttribute("OffsetTime", exifData.mOffsetTime);
        exifInterface.saveAttributes();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class ExifEntry {
        private String mAltitude;
        private String mAltitudeRef;
        private String mDateTime;
        private String mDateTimeDigitized;
        private String mExposureTime;
        private String mFNumber;
        private String mFlash;
        private String mFocalLength;
        private String mFocalLengthIn35MM;
        private String mGpsDateStamp;
        private String mGpsTimeStamp;
        private String mImageLength;
        private String mImageWidth;
        private String mIsoSpeedRatings;
        private String mLatitude;
        private String mLatitudeRef;
        private String mLongitude;
        private String mLongitudeRef;
        private String mMake;
        private String mModel;
        private String mOffsetTime;
        private String mOffsetTimeOriginal;
        private String mOrientation;
        private String mOriginDateTime;
        private String mProcessingMethod;
        private String mSubSecTime;
        private String mSubSecTimeDig;
        private String mSubSecTimeOriginal;
        private String mUserComment;
        private String mWhiteBalance;

        public String getOrientation() {
            return this.mOrientation;
        }

        public void setOrientation(String orientation) {
            this.mOrientation = orientation;
        }

        public String getUserComment() {
            return this.mUserComment;
        }

        public void setUserComment(String userComment) {
            this.mUserComment = userComment;
        }

        public String toString() {
            return "ExifEntry{mOrientation='" + this.mOrientation + "', mDateTime='" + this.mDateTime + "', mOriginDateTime='" + this.mOriginDateTime + "', mMake='" + this.mMake + "', mModel='" + this.mModel + "', mFlash='" + this.mFlash + "', mImageLength='" + this.mImageLength + "', mImageWidth='" + this.mImageWidth + "', mLatitude='" + this.mLatitude + "', mLongitude='" + this.mLongitude + "', mLatitudeRef='" + this.mLatitudeRef + "', mLongitudeRef='" + this.mLongitudeRef + "', mExposureTime='" + this.mExposureTime + "', mFNumber='" + this.mFNumber + "', mIsoSpeedRatings='" + this.mIsoSpeedRatings + "', mDateTimeDigitized='" + this.mDateTimeDigitized + "', mSubSecTime='" + this.mSubSecTime + "', mSubSecTimeOriginal='" + this.mSubSecTimeOriginal + "', mSubSecTimeDig='" + this.mSubSecTimeDig + "', mAltitude='" + this.mAltitude + "', mAltitudeRef='" + this.mAltitudeRef + "', mGpsTimeStamp='" + this.mGpsTimeStamp + "', mGpsDateStamp='" + this.mGpsDateStamp + "', mWhiteBalance='" + this.mWhiteBalance + "', mFocalLength='" + this.mFocalLength + "', mFocalLengthIn35MM='" + this.mFocalLengthIn35MM + "', mProcessingMethod='" + this.mProcessingMethod + "', mUserComment='" + this.mUserComment + "', mOffsetTimeOriginal='" + this.mOffsetTimeOriginal + "', mOffsetTime='" + this.mOffsetTime + "'}";
        }
    }
}
