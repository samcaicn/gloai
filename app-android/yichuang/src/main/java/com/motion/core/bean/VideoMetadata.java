package com.motion.core.bean;

import android.util.Log;
import com.motion.core.LivePhotoCore;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VideoMetadata {
    private static final String TAG = "VideoMetadata";
    private int errorCode = 0;
    private String videoPath = "";
    private long videoSize = 0;
    private int videoHeight = 0;
    private int videoWidth = 0;
    private long videoDuration = 0;
    private long coverTimeStampMs = 0;

    public String getVideoPath() {
        return this.videoPath;
    }

    public void setVideoPath(String videoPath) {
        this.videoPath = videoPath;
    }

    public long getVideoSize() {
        return this.videoSize;
    }

    public void setVideoSize(long videoSize) {
        this.videoSize = videoSize;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public void setVideoHeight(int videoHeight) {
        this.videoHeight = videoHeight;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }

    public void setVideoWidth(int videoWidth) {
        this.videoWidth = videoWidth;
    }

    public long getVideoDuration() {
        return this.videoDuration;
    }

    public void setVideoDuration(long videoDuration) {
        this.videoDuration = videoDuration;
    }

    public long getCoverTimeStampMs() {
        return this.coverTimeStampMs;
    }

    public void setCoverTimeStampMs(long coverTimeStampMs) {
        this.coverTimeStampMs = coverTimeStampMs;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put(LivePhotoCore.KEY_ERROR_CODE, this.errorCode);
            jsonObject.put(LivePhotoCore.KEY_VIDEO_PATH, this.videoPath);
            jsonObject.put(LivePhotoCore.KEY_VIDEO_SIZE, this.videoSize);
            jsonObject.put(LivePhotoCore.KEY_VIDEO_HEIGHT, this.videoHeight);
            jsonObject.put(LivePhotoCore.KEY_VIDEO_WIDTH, this.videoWidth);
            jsonObject.put(LivePhotoCore.KEY_VIDEO_DURATION, this.videoDuration);
            jsonObject.put(LivePhotoCore.KEY_COVER_TIME_STAMP_MS, this.coverTimeStampMs);
            return jsonObject;
        } catch (Exception e) {
            Log.e(TAG, "toJson error: " + e.getMessage());
            return null;
        }
    }

    public static VideoMetadata fromJson(JSONObject jsonObject) {
        try {
            VideoMetadata videoMetadata = new VideoMetadata();
            videoMetadata.setErrorCode(jsonObject.getInt(LivePhotoCore.KEY_ERROR_CODE));
            videoMetadata.setVideoPath(jsonObject.getString(LivePhotoCore.KEY_VIDEO_PATH));
            videoMetadata.setVideoSize(jsonObject.getLong(LivePhotoCore.KEY_VIDEO_SIZE));
            videoMetadata.setVideoHeight(jsonObject.getInt(LivePhotoCore.KEY_VIDEO_HEIGHT));
            videoMetadata.setVideoWidth(jsonObject.getInt(LivePhotoCore.KEY_VIDEO_WIDTH));
            videoMetadata.setVideoDuration(jsonObject.getLong(LivePhotoCore.KEY_VIDEO_DURATION));
            videoMetadata.setCoverTimeStampMs(jsonObject.getLong(LivePhotoCore.KEY_COVER_TIME_STAMP_MS));
            return videoMetadata;
        } catch (Exception e) {
            Log.e(TAG, "fromJson error: " + e.getMessage());
            return null;
        }
    }
}
