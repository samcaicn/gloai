package com.motion.core.bean;

import android.util.Log;
import com.motion.core.LivePhotoCore;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ExportInputData {
    private static final String TAG = "ExportInputData";
    private String coverPath;
    private long coverTimeStampMs;
    private String exportPath;
    private String videoPath;

    public ExportInputData(String videoPath, String coverPath, String exportPath, long coverTimeStampMs) {
        this.videoPath = videoPath;
        this.coverPath = coverPath;
        this.exportPath = exportPath;
        this.coverTimeStampMs = coverTimeStampMs;
    }

    public String getVideoPath() {
        return this.videoPath;
    }

    public void setVideoPath(String videoPath) {
        this.videoPath = videoPath;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
    }

    public String getExportPath() {
        return this.exportPath;
    }

    public void setExportPath(String exportPath) {
        this.exportPath = exportPath;
    }

    public long getCoverTimeStampMs() {
        return this.coverTimeStampMs;
    }

    public void setCoverTimeStampMs(long coverTimeStampMs) {
        this.coverTimeStampMs = coverTimeStampMs;
    }

    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put(LivePhotoCore.KEY_VIDEO_PATH, this.videoPath);
            jsonObject.put(LivePhotoCore.KEY_COVER_PATH, this.coverPath);
            jsonObject.put(LivePhotoCore.KEY_EXPORT_PATH, this.exportPath);
            jsonObject.put(LivePhotoCore.KEY_COVER_TIME_STAMP_MS, this.coverTimeStampMs);
            return jsonObject;
        } catch (Exception e) {
            Log.e(TAG, "toJson error: " + e.getMessage());
            return null;
        }
    }

    public static ExportInputData fromJson(JSONObject jsonObject) {
        try {
            String videoPath = jsonObject.getString(LivePhotoCore.KEY_VIDEO_PATH);
            String coverPath = jsonObject.getString(LivePhotoCore.KEY_COVER_PATH);
            String exportPath = jsonObject.getString(LivePhotoCore.KEY_EXPORT_PATH);
            long coverTimeStampMs = jsonObject.getLong(LivePhotoCore.KEY_COVER_TIME_STAMP_MS);
            return new ExportInputData(videoPath, coverPath, exportPath, coverTimeStampMs);
        } catch (Exception e) {
            Log.e(TAG, "fromJson error: " + e.getMessage());
            return null;
        }
    }
}
