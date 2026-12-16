package com.umeng.socialize;

import android.text.TextUtils;
import com.umeng.socialize.media.UMEmoji;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMMin;
import com.umeng.socialize.media.UMQQMini;
import com.umeng.socialize.media.UMVideo;
import com.umeng.socialize.media.UMWeb;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.media.UMusic;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class ShareContent {
    public static final int EMOJI_STYLE = 64;
    public static final int ERROR_STYLE = 0;
    public static final int FILE_STYLE = 32;
    public static final int IMAGE_STYLE = 2;
    public static final int MINAPP_STYLE = 128;
    public static final int MUSIC_STYLE = 4;
    public static final int QQMINI_STYLE = 256;
    public static final int TEXT_IMAGE_STYLE = 3;
    public static final int TEXT_STYLE = 1;
    public static final int VIDEO_STYLE = 8;
    public static final int WEB_STYLE = 16;
    public File app;
    public File file;
    public UMediaObject mExtra;
    public String mFollow;
    public UMediaObject mMedia;
    public UMImage[] mMedias;
    public String subject = "";
    public String mText = "";

    public int getShareType() {
        UMediaObject uMediaObject = this.mMedia;
        if (uMediaObject == null && this.mExtra == null && this.file == null) {
            return TextUtils.isEmpty(this.mText) ? 0 : 1;
        }
        if (this.file != null) {
            return 32;
        }
        if (uMediaObject != null) {
            if (uMediaObject instanceof UMEmoji) {
                return 64;
            }
            if (uMediaObject instanceof UMImage) {
                return TextUtils.isEmpty(this.mText) ? 2 : 3;
            }
            if (uMediaObject instanceof UMusic) {
                return 4;
            }
            if (uMediaObject instanceof UMVideo) {
                return 8;
            }
            if (uMediaObject instanceof UMWeb) {
                return 16;
            }
            if (uMediaObject instanceof UMMin) {
                return MINAPP_STYLE;
            }
            if (uMediaObject instanceof UMQQMini) {
                return QQMINI_STYLE;
            }
        }
        return 0;
    }
}
