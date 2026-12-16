package com.motion.core;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.MediaStore;
import android.provider.oplus.Telephony;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.motion.core.bean.ExportInputData;
import com.motion.core.bean.VideoMetadata;
import com.motion.core.olive.decoder.OLiveDecode;
import com.motion.core.olive.decoder.OLivePhoto;
import com.motion.core.olive.decoder.fileextender.FileExtender;
import com.motion.core.olive.decoder.heif.OliveHeifDecode;
import com.motion.core.olive.decoder.watermark.WatermarkFileOperator;
import com.motion.core.olive.decoder.watermark.masterextend.AiWatermarkFileExtendInfo;
import com.motion.core.olive.editor.OLiveCreator;
import com.motion.core.rus.LivePhotoSupportCheck;
import com.motion.core.utils.BitmapUtil;
import com.motion.core.utils.ExifUtil;
import com.motion.core.utils.FileUtils;
import com.motion.core.utils.FormatUtils;
import com.motion.core.video.hdrinfo.HdrTransformData;
import com.motion.core.video.hdrinfo.HdrTransformUtils;
import com.motion.core.video.mediainfo.Mp4Util;
import com.motion.core.video.transcoder.export.SimpleTranscoder;
import com.motion.core.video.transcoder.export.TrackConfig;
import com.motion.core.video.transcoder.internal.io.MediaExtractorMediaSource;
import com.motion.core.video.transcoder.internal.utils.MediaFormatUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LivePhotoCore {
    private static final int CORE_VERSION = 1;
    private static final int DATABASE_IMAGE_ORDER_DATA = 6;
    private static final int DATABASE_IMAGE_ORDER_HEIGHT = 3;
    private static final int DATABASE_IMAGE_ORDER_ID = 0;
    private static final int DATABASE_IMAGE_ORDER_IS_LIVEPHOTO = 1;
    private static final int DATABASE_IMAGE_ORDER_VIDEO_HEIGHT = 5;
    private static final int DATABASE_IMAGE_ORDER_VIDEO_WIDTH = 4;
    private static final int DATABASE_IMAGE_ORDER_WIDTH = 2;
    private static final int DATABASE_ORDER_COVER_TIMESTAMP = 2;
    private static final int DATABASE_ORDER_DATA = 6;
    private static final int DATABASE_ORDER_IS_LIVEPHOTO = 0;
    private static final int DATABASE_ORDER_VIDEO_DURATION = 5;
    private static final int DATABASE_ORDER_VIDEO_HEIGHT = 4;
    private static final int DATABASE_ORDER_VIDEO_SIZE = 1;
    private static final int DATABASE_ORDER_VIDEO_WIDTH = 3;
    private static final String DATABASE_TAG_COVER_TIMESTAMP = "o_cover_time_stamps";
    private static final String DATABASE_TAG_IS_LIVEPHOTO = "o_is_live_photo";
    private static final String DATABASE_TAG_VIDEO_DURATION = "o_video_duration";
    private static final String DATABASE_TAG_VIDEO_HEIGHT = "o_video_height";
    private static final String DATABASE_TAG_VIDEO_SIZE = "o_video_size";
    private static final String DATABASE_TAG_VIDEO_WIDTH = "o_video_width";
    private static final String EXIF_USER_COMMENT = "oplus_10485792";
    public static final int EXPORT_CODE_COVER_FILE_ERR = 4;
    public static final int EXPORT_CODE_COVER_INVALID = 2;
    public static final int EXPORT_CODE_COVER_VIDEO_RATIO_INVALID = 6;
    public static final int EXPORT_CODE_EXPORT_FILE_FAIL = 7;
    public static final int EXPORT_CODE_INPUT_JSON_ERR = 5;
    public static final int EXPORT_CODE_OK = 0;
    public static final int EXPORT_CODE_VIDEO_FILE_ERR = 3;
    public static final int EXPORT_CODE_VIDEO_INVALID = 1;
    private static final String EXT_KEY_EIS_CROP_FACTOR = "eisCropFactor";
    public static final int GET_VIDEO_CODE_EXTRACT_VIDEO_ERROR = 3;
    public static final int GET_VIDEO_CODE_MEDIA_ID_INVALID = 1;
    public static final int GET_VIDEO_CODE_OBTAIN_METADATA_ERROR = 4;
    public static final int GET_VIDEO_CODE_OK = 0;
    public static final int GET_VIDEO_CODE_VIDEO_PATH_INVALID = 2;
    public static final int INIT_CODE_OK = 0;
    public static final String KEY_CORE_DATA_CORE_VERSION = "coreVersion";
    public static final String KEY_CORE_DATA_SYS_VERSION = "sysVersion";
    public static final String KEY_COVER_PATH = "coverPath";
    public static final String KEY_COVER_TIME_STAMP_MS = "coverTimeStampMs";
    public static final String KEY_ERROR_CODE = "errorCode";
    public static final String KEY_EXPORT_PATH = "exportPath";
    public static final String KEY_VIDEO_DURATION = "videoDuration";
    public static final String KEY_VIDEO_HEIGHT = "videoHeight";
    public static final String KEY_VIDEO_PATH = "videoPath";
    public static final String KEY_VIDEO_SIZE = "videoSize";
    public static final String KEY_VIDEO_WIDTH = "videoWidth";
    private static final float MAX_RATIO_DIFF = 0.01f;
    private static final String MIME_VIDEO_MP4 = "video/mp4";
    private static final String OWNER = "oplus";
    private static final String SYS_VERSION = "1.0.8";
    private static final String TAG = "LivePhotoCore";
    private static final long TIME_MS_TO_US = 1000;
    private static final String WX_KEY = "wechatKey";
    private static final String WX_VALUE = "303e1e50a7e5a84dc261223a0dd6a083";
    private Context mContext;
    private boolean mDeviceSupport;

    public LivePhotoCore() {
        this.mDeviceSupport = false;
        LivePhotoSupportCheck deviceSupport = new LivePhotoSupportCheck();
        this.mDeviceSupport = deviceSupport.isDeviceSupport();
    }

    public String getCoreMetaData() {
        if (!this.mDeviceSupport) {
            Log.e(TAG, "[getCoreMetaData] device not support this feature.");
            return "";
        }
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put(KEY_CORE_DATA_CORE_VERSION, 1);
            jsonObject.put(KEY_CORE_DATA_SYS_VERSION, SYS_VERSION);
            jsonObject.put(WX_KEY, WX_VALUE);
            return jsonObject.toString();
        } catch (Exception e) {
            Log.e(TAG, "[getCoreMetaData] error: " + e.getMessage());
            return null;
        }
    }

    public boolean isSupport() {
        Log.d(TAG, "isSupport: " + this.mDeviceSupport);
        return this.mDeviceSupport;
    }

    public int initCore(Context context) {
        if (!this.mDeviceSupport) {
            Log.e(TAG, "[initCore] device not support this feature.");
            return -1;
        }
        if (context == null) {
            Log.e(TAG, "[initCore] context is null.");
            return -1;
        }
        this.mContext = context;
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HashMap<Long, Boolean> isLivePhoto(List<Long> mediaIdList) {
        int i;
        if (!this.mDeviceSupport) {
            Log.e(TAG, "[isLivePhoto] device not support this feature.");
            return new HashMap<>();
        }
        if (mediaIdList == null || this.mContext == null) {
            Log.e(TAG, "[isLivePhoto] mediaIdList is " + (mediaIdList == null ? "null" : "not null") + ", context is " + (this.mContext == null ? "null." : "not null."));
            return new HashMap<>();
        }
        Uri uri = MediaStore.Files.getContentUri("external");
        String[] projection = {"_id", DATABASE_TAG_IS_LIVEPHOTO, "width", "height", DATABASE_TAG_VIDEO_WIDTH, DATABASE_TAG_VIDEO_HEIGHT, Telephony.Mms.Part._DATA};
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        int i2 = 0;
        while (true) {
            i = 1;
            if (i2 >= mediaIdList.size()) {
                break;
            }
            if (i2 < mediaIdList.size() - 1) {
                sb.append(mediaIdList.get(i2)).append(",");
            } else {
                sb.append(mediaIdList.get(i2));
            }
            i2++;
        }
        sb.append(")");
        String selection = "_id in " + ((Object) sb);
        HashMap<Long, Boolean> resultMap = new HashMap<>();
        final ArrayList<String> broadcastPath = new ArrayList<>();
        try {
            Cursor c = this.mContext.getContentResolver().query(uri, projection, selection, null, null);
            if (c != null) {
                while (c.moveToNext()) {
                    try {
                        long id = c.getLong(0);
                        int isLiveTag = c.getInt(i);
                        boolean z = isLiveTag == i ? i : 0;
                        if (isLiveTag == -1) {
                            broadcastPath.add(c.getString(6));
                        }
                        resultMap.put(Long.valueOf(id), Boolean.valueOf(z));
                        i = 1;
                    } finally {
                    }
                }
            }
            if (c != null) {
                c.close();
            }
        } catch (Exception e) {
            Log.e(TAG, "[isLivePhoto] fail to query, e = ", e);
        }
        if (!broadcastPath.isEmpty()) {
            new Thread(new Runnable() { // from class: com.motion.core.LivePhotoCore.1
                @Override // java.lang.Runnable
                public void run() {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent.setData(Uri.fromFile(new File((String) broadcastPath.get(0))));
                    intent.putExtra("scan_live_photo", 1);
                    intent.putStringArrayListExtra("live_photo_paths", broadcastPath);
                    intent.setPackage("com.android.providers.media.module");
                    LivePhotoCore.this.mContext.sendBroadcast(intent);
                }
            }).start();
        }
        return resultMap;
    }

    private String getFilePathFromMediaId(long mediaId) {
        ContentResolver resolver = this.mContext.getContentResolver();
        String filePath = null;
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] projection = {Telephony.Mms.Part._DATA};
        String[] selectionArgs = {String.valueOf(mediaId)};
        try {
            Cursor cursor = resolver.query(contentUri, projection, "_id = ?", selectionArgs, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        int dataIndex = cursor.getColumnIndexOrThrow(Telephony.Mms.Part._DATA);
                        filePath = cursor.getString(dataIndex);
                    }
                } finally {
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e) {
            Log.e(TAG, "[getFilePathFromMediaId] exception: " + e.getMessage());
        }
        return filePath;
    }

    private int extractVideoFromJpeg(String olivePath, String videoPath) {
        OLiveDecode oLiveDecode = OLiveDecode.create(olivePath);
        if (!oLiveDecode.isLivePhoto()) {
            Log.e(TAG, "[extractVideo] " + olivePath + " is not oppo live photo.");
            return 3;
        }
        OLivePhoto oLivePhoto = oLiveDecode.decode();
        if (oLivePhoto == null) {
            Log.e(TAG, "[extractVideo] decode live photo failed.");
            return 3;
        }
        try {
            FileOutputStream outputStream = new FileOutputStream(videoPath);
            try {
                boolean success = oLiveDecode.exportVideo(outputStream);
                if (!success) {
                    Log.e(TAG, "[extractVideo] OLiveDecode exportVideo failed.");
                    outputStream.close();
                    return 3;
                }
                outputStream.close();
                return 0;
            } finally {
            }
        } catch (IOException e) {
            Log.e(TAG, "[extractVideo] exception: " + e.getMessage());
            return 3;
        }
    }

    private int extractVideo(String olivePath, String videoPath) {
        int mimeType = FormatUtils.getMimeType(olivePath);
        if (mimeType == 1) {
            int errorCode = extractVideoFromJpeg(olivePath, videoPath);
            return errorCode;
        }
        if (mimeType == 2) {
            if (new OliveHeifDecode(olivePath).extractVideo(videoPath)) {
                return 0;
            }
            Log.e(TAG, "[extractVideo] heif extract video failed.");
            return 3;
        }
        Log.e(TAG, "[extractVideo] unsupported mimeType: " + mimeType);
        return 3;
    }

    private Pair<String, VideoMetadata> getVideoMetadata(long mediaId) {
        int errorCode = 0;
        String inputOLivePath = "";
        VideoMetadata videoMetadata = new VideoMetadata();
        Uri uri = MediaStore.Files.getContentUri("external", mediaId);
        String[] projection = {DATABASE_TAG_IS_LIVEPHOTO, DATABASE_TAG_VIDEO_SIZE, DATABASE_TAG_COVER_TIMESTAMP, DATABASE_TAG_VIDEO_WIDTH, DATABASE_TAG_VIDEO_HEIGHT, DATABASE_TAG_VIDEO_DURATION, Telephony.Mms.Part._DATA};
        try {
            Cursor c = this.mContext.getContentResolver().query(uri, projection, null, null);
            if (c != null) {
                try {
                    if (c.moveToFirst()) {
                        c.getInt(0);
                        videoMetadata.setVideoSize(c.getLong(1));
                        videoMetadata.setCoverTimeStampMs(c.getLong(2) / 1000);
                        videoMetadata.setVideoWidth(c.getInt(3));
                        videoMetadata.setVideoHeight(c.getInt(4));
                        videoMetadata.setVideoDuration(c.getLong(5));
                        inputOLivePath = c.getString(6);
                    }
                } finally {
                }
            }
            if (c != null) {
                c.close();
            }
        } catch (Exception e) {
            Log.e(TAG, "[getVideoMetaData] fail to query, e = ", e);
            errorCode = 4;
        }
        videoMetadata.setErrorCode(errorCode);
        return new Pair<>(inputOLivePath, videoMetadata);
    }

    public String getVideoMetaData(long mediaId, String videoPath) {
        if (!this.mDeviceSupport) {
            Log.e(TAG, "[getVideoMetaData] device not support this feature.");
            return "";
        }
        if (TextUtils.isEmpty(videoPath)) {
            Log.e(TAG, "[getVideoMetaData] video file path invalid.");
            VideoMetadata videoMetadata = new VideoMetadata();
            videoMetadata.setErrorCode(2);
            videoMetadata.setVideoPath("");
            return videoMetadata.toJson().toString();
        }
        if (this.mContext == null) {
            Log.e(TAG, "[getVideoMetaData] context is null.");
            VideoMetadata videoMetadata2 = new VideoMetadata();
            videoMetadata2.setErrorCode(3);
            return videoMetadata2.toJson().toString();
        }
        Pair<String, VideoMetadata> result = getVideoMetadata(mediaId);
        String inputOLivePath = (String) result.first;
        VideoMetadata videoMetadata3 = (VideoMetadata) result.second;
        if (videoMetadata3.getErrorCode() == 0) {
            if (TextUtils.isEmpty(inputOLivePath)) {
                inputOLivePath = getFilePathFromMediaId(mediaId);
            }
            if (inputOLivePath == null) {
                Log.e(TAG, "[getVideoMetaData] input media file invalid.");
                videoMetadata3.setErrorCode(1);
                return videoMetadata3.toJson().toString();
            }
            int errorCode = extractVideo(inputOLivePath, videoPath);
            if (errorCode == 0) {
                if (videoMetadata3.getVideoWidth() == 0 || videoMetadata3.getVideoHeight() == 0) {
                    try {
                        MediaMetadataRetriever mmr = new MediaMetadataRetriever();
                        try {
                            mmr.setDataSource(videoPath);
                            String widthStr = mmr.extractMetadata(18);
                            String heightStr = mmr.extractMetadata(19);
                            videoMetadata3.setVideoWidth(Integer.parseInt(widthStr));
                            videoMetadata3.setVideoHeight(Integer.parseInt(heightStr));
                            mmr.close();
                        } finally {
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "[getVideoMetaData] get video info error: " + e.getMessage());
                        errorCode = 4;
                    }
                }
                if (errorCode == 0) {
                    transcodeVideo(inputOLivePath, videoPath);
                    videoMetadata3.setVideoPath(videoPath);
                }
            }
            videoMetadata3.setErrorCode(errorCode);
        }
        return videoMetadata3.toJson().toString();
    }

    private void transcodeVideo(String inputOLivePath, String videoPath) {
        FileExtender fileExtender = new FileExtender();
        if (fileExtender.setDataSource(inputOLivePath)) {
            HdrTransformData hdrTransformData = HdrTransformUtils.parseHDRTransformData(fileExtender.getHdrTransformData());
            short[] transLut = null;
            if (hdrTransformData != null) {
                transLut = HdrTransformUtils.genTransLut(hdrTransformData.hlgDstGammaTable, hdrTransformData.srgbDstGammaTable);
            }
            float fovScale = getVideoFovScale(videoPath);
            if (needTranscode(videoPath, transLut, fovScale)) {
                String tmpVideoPath = videoPath + ".tmp.mp4";
                FileUtils.copyFile(new File(videoPath), new File(tmpVideoPath));
                AiWatermarkFileExtendInfo aiWatermarkInfo = WatermarkFileOperator.getAiMasterWatermarkExtInfo(fileExtender.getMasterWatermarkData());
                startTranscode(tmpVideoPath, aiWatermarkInfo, transLut, fovScale, videoPath);
                FileUtils.deleteFile(tmpVideoPath);
            }
        }
    }

    private boolean needTranscode(String inputVideo, short[] transLut, float fovScale) {
        MediaExtractorMediaSource mediaSource = new MediaExtractorMediaSource(this.mContext, Uri.fromFile(new File(inputVideo)));
        boolean isHLG = false;
        for (int i = 0; i < mediaSource.getTrackCount(); i++) {
            MediaFormat trackFormat = mediaSource.getTrackFormat(i);
            if (MediaFormatUtils.isVideo(trackFormat)) {
                isHLG = MediaFormatUtils.isHLG(trackFormat);
            }
        }
        return (isHLG && transLut != null) || fovScale > 0.0f;
    }

    private void startTranscode(String inputVideo, AiWatermarkFileExtendInfo aiWatermarkInfo, short[] transLut, float fovScale, String outputVideo) {
        MediaExtractorMediaSource mediaSource = new MediaExtractorMediaSource(this.mContext, Uri.fromFile(new File(inputVideo)));
        List<TrackConfig> configs = getTrackConfigs(mediaSource, aiWatermarkInfo, fovScale, transLut);
        SimpleTranscoder simpleTranscoder = new SimpleTranscoder(mediaSource, outputVideo, configs);
        long startTime = System.currentTimeMillis();
        simpleTranscoder.startSync();
        long endTime = System.currentTimeMillis();
        Log.d(TAG, "transcode " + (endTime - startTime) + "ms");
        simpleTranscoder.stop();
    }

    private List<TrackConfig> getTrackConfigs(MediaExtractorMediaSource mediaSource, AiWatermarkFileExtendInfo aiWatermarkInfo, float fovScale, short[] transLut) {
        int orientationHint = mediaSource.getOrientationHint();
        List<TrackConfig> configs = new ArrayList<>();
        for (int i = 0; i < mediaSource.getTrackCount(); i++) {
            MediaFormat trackFormat = mediaSource.getTrackFormat(i);
            TrackConfig config = new TrackConfig();
            if (trackFormat != null) {
                if (MediaFormatUtils.isAudio(trackFormat)) {
                    config.mIsEnable = true;
                    configs.add(config);
                } else if (MediaFormatUtils.isVideo(trackFormat)) {
                    int width = MediaFormatUtils.getWidth(trackFormat);
                    int height = MediaFormatUtils.getHeight(trackFormat);
                    boolean isHLG = MediaFormatUtils.isHLG(trackFormat);
                    if (fovScale > 0.0f) {
                        config.mHasFov = true;
                        config.mIsRemoveFov = true;
                        config.mFovScale = fovScale;
                    }
                    config.mIsEnable = true;
                    config.mIsHDR = isHLG;
                    if (isHLG && transLut != null) {
                        config.mIsConvertToSDR = true;
                        config.mLut = transLut;
                    }
                    if (aiWatermarkInfo != null && !aiWatermarkInfo.isOnlyOverlay() && width > 0 && height > 0) {
                        config.mHasFrameWaterMark = true;
                        config.mContentRect = getOriginalVideoRect(orientationHint, width, height, aiWatermarkInfo);
                    }
                    configs.add(config);
                }
            } else {
                config.mIsEnable = false;
                configs.add(config);
            }
        }
        return configs;
    }

    private float getVideoFovScale(String inputVideoPath) {
        try {
            File videoFile = new File(inputVideoPath);
            String content = Mp4Util.getLivePhotoExtension(videoFile);
            if (content != null && content.contains(EXT_KEY_EIS_CROP_FACTOR)) {
                JSONObject extensionContent = new JSONObject(content);
                JSONArray cropInfo = extensionContent.getJSONArray(EXT_KEY_EIS_CROP_FACTOR);
                return (float) cropInfo.getDouble(0);
            }
            return -1.0f;
        } catch (Exception e) {
            Log.e(TAG, "getVideoFovScale: " + e.getMessage());
            return -1.0f;
        }
    }

    private RectF getOriginalVideoRect(int orientation, int width, int height, AiWatermarkFileExtendInfo aiWatermarkInfo) {
        RectF rectF = new RectF();
        if (orientation == 90 || orientation == 270) {
            rectF.left = aiWatermarkInfo.getVideoDisplayRect().left / height;
            rectF.top = aiWatermarkInfo.getVideoDisplayRect().top / width;
            rectF.right = aiWatermarkInfo.getVideoDisplayRect().right / height;
            rectF.bottom = aiWatermarkInfo.getVideoDisplayRect().bottom / width;
        } else {
            rectF.left = aiWatermarkInfo.getVideoDisplayRect().left / width;
            rectF.top = aiWatermarkInfo.getVideoDisplayRect().top / height;
            rectF.right = aiWatermarkInfo.getVideoDisplayRect().right / width;
            rectF.bottom = aiWatermarkInfo.getVideoDisplayRect().bottom / height;
        }
        return rectF;
    }

    public int exportLivePhoto(String json) {
        if (!this.mDeviceSupport) {
            Log.e(TAG, "[exportLivePhoto] device not support this feature.");
            return 5;
        }
        if (this.mContext == null) {
            Log.e(TAG, "[exportLivePhoto] context is null.");
            return 7;
        }
        try {
            JSONObject jsonObject = new JSONObject(json);
            ExportInputData inputData = ExportInputData.fromJson(jsonObject);
            if (inputData == null) {
                Log.e(TAG, "[exportLivePhoto] inputData null. " + json);
                return 5;
            }
            String videoPath = inputData.getVideoPath();
            String coverPath = inputData.getCoverPath();
            String exportPath = inputData.getExportPath();
            long coverTimeStampMs = inputData.getCoverTimeStampMs();
            return createOLive(this.mContext, coverPath, videoPath, coverTimeStampMs, exportPath);
        } catch (Exception e) {
            Log.e(TAG, "[exportLivePhoto] exception: " + e.getMessage());
            return 5;
        }
    }

    private int createOLive(Context context, String imagePath, String videoPath, long coverTimeStampMs, String olivePath) {
        ExifUtil.ExifEntry exifEntry = ExifUtil.readExif(imagePath);
        if (exifEntry == null) {
            Log.e(TAG, "[createOLive] read cover exif failed.");
            return 4;
        }
        float orientation = ExifUtil.getOrientation(exifEntry);
        rotateAndSaveImage(imagePath, orientation, olivePath);
        OLiveCreator creator = OLiveCreator.create(context, olivePath);
        if (creator == null) {
            Log.e(TAG, "[createOLive] create OLiveCreator failed.");
            return 2;
        }
        long coverTimeUs = coverTimeStampMs * 1000;
        try {
            int ret = creator.setVideoData(Files.newInputStream(Paths.get(videoPath, new String[0]), new OpenOption[0]), "video/mp4", coverTimeUs, "oplus");
            if (ret != 0) {
                Log.e(TAG, "[createOLive] set video data failed, status code: " + ret);
                return 1;
            }
            exifEntry.setOrientation("0");
            exifEntry.setUserComment(EXIF_USER_COMMENT);
            ExifUtil.writeExif(olivePath, exifEntry);
            return 0;
        } catch (IOException e) {
            Log.e(TAG, "[createOLive] exception: " + e.getMessage());
            return 3;
        }
    }

    private void rotateAndSaveImage(String inputImagePath, float orientation, String outputOLivePath) {
        Bitmap inputBitmap = BitmapFactory.decodeFile(inputImagePath);
        Bitmap rotatedBitmap = BitmapUtil.rotateBitmap(inputBitmap, orientation);
        rotatedBitmap.setGainmap(null);
        BitmapUtil.saveBitmapToPic(rotatedBitmap, outputOLivePath, Bitmap.CompressFormat.JPEG, 100);
    }
}
