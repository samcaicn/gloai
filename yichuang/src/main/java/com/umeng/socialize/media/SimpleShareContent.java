package com.umeng.socialize.media;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.b.a.a;
import com.umeng.socialize.interfaces.CompressListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.DefaultClass;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.File;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class SimpleShareContent {
    private UMImage a;
    private UMImage[] b;
    private String c;
    private UMVideo d;
    private UMEmoji e;
    private UMusic f;
    private UMMin g;
    private UMQQMini h;
    private UMWeb i;
    private File j;
    private BaseMediaObject k;
    private int l;
    private String m;
    private String n;
    private CompressListener o;
    public int THUMB_LIMIT = 24576;
    public int WX_THUMB_LIMIT = 18432;
    public int WX_MIN_LIMIT = 131072;
    public final int IMAGE_LIMIT = 491520;
    public final String DEFAULT_TITLE = "这里是标题";
    public final String DEFAULT_DESCRIPTION = "这里是描述";

    public SimpleShareContent(ShareContent shareContent) {
        this.c = shareContent.mText;
        UMediaObject uMediaObject = shareContent.mMedia;
        if (uMediaObject != null && (uMediaObject instanceof UMImage)) {
            UMImage uMImage = (UMImage) uMediaObject;
            this.a = uMImage;
            this.k = uMImage;
            UMImage[] uMImageArr = shareContent.mMedias;
            if (uMImageArr != null && uMImageArr.length > 0) {
                this.b = uMImageArr;
            }
        }
        if (uMediaObject != null && (uMediaObject instanceof UMusic)) {
            UMusic uMusic = (UMusic) uMediaObject;
            this.f = uMusic;
            this.k = uMusic;
        }
        if (uMediaObject != null && (uMediaObject instanceof UMVideo)) {
            UMVideo uMVideo = (UMVideo) uMediaObject;
            this.d = uMVideo;
            this.k = uMVideo;
        }
        if (uMediaObject != null && (uMediaObject instanceof UMEmoji)) {
            UMEmoji uMEmoji = (UMEmoji) uMediaObject;
            this.e = uMEmoji;
            this.k = uMEmoji;
        }
        if (uMediaObject != null && (uMediaObject instanceof UMWeb)) {
            UMWeb uMWeb = (UMWeb) uMediaObject;
            this.i = uMWeb;
            this.k = uMWeb;
        }
        if (uMediaObject != null && (uMediaObject instanceof UMMin)) {
            this.g = (UMMin) uMediaObject;
            this.k = this.i;
        }
        if (uMediaObject != null && (uMediaObject instanceof UMQQMini)) {
            this.h = (UMQQMini) uMediaObject;
            this.k = this.i;
        }
        File file = shareContent.file;
        if (file != null) {
            this.j = file;
        }
        this.n = shareContent.subject;
        this.l = shareContent.getShareType();
        this.m = a();
    }

    private String a() {
        int i = this.l;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 8 ? i != 16 ? i != 32 ? i != 64 ? i != 128 ? i != 256 ? IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR : "qqMini" : "minapp" : "emoji" : "file" : "web" : "video" : "music" : "textandimage" : SocializeProtocolConstants.IMAGE : "text";
    }

    private byte[] b() {
        byte[] bytes = DefaultClass.getBytes();
        if (ContextUtil.getIcon() != 0 && ((bytes = a.a(new UMImage(ContextUtil.getContext(), ContextUtil.getIcon()), this.WX_THUMB_LIMIT)) == null || bytes.length <= 0)) {
            SLog.E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
        }
        return bytes;
    }

    public boolean canFileValid(UMImage uMImage) {
        return uMImage.asFileImage() != null;
    }

    public String getAssertSubject() {
        return TextUtils.isEmpty(this.n) ? "umengshare" : this.n;
    }

    public BaseMediaObject getBaseMediaObject() {
        return this.k;
    }

    public File getFile() {
        return this.j;
    }

    public UMImage getImage() {
        return this.a;
    }

    public byte[] getImageData(UMImage uMImage) {
        return uMImage.asBinImage();
    }

    public byte[] getImageThumb(UMImage uMImage) {
        if (uMImage.getThumbImage() != null) {
            byte[] a = a.a(uMImage.getThumbImage(), this.WX_THUMB_LIMIT);
            if (a != null && a.length > 0) {
                return a;
            }
            SLog.E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return b();
        }
        return b();
    }

    public UMusic getMusic() {
        return this.f;
    }

    public String getMusicTargetUrl(UMusic uMusic) {
        if (TextUtils.isEmpty(uMusic.getmTargetUrl())) {
            return uMusic.toUrl();
        }
        return uMusic.getmTargetUrl();
    }

    public UMQQMini getQQMini() {
        return this.h;
    }

    public String getStrStyle() {
        return this.m;
    }

    public byte[] getStrictImageData(UMImage uMImage) {
        if (getUMImageScale(uMImage) > 491520) {
            byte[] a = a.a(getImage(), 491520);
            if (a != null && a.length > 0) {
                return a;
            }
            SLog.E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return null;
        }
        return getImageData(uMImage);
    }

    public String getSubject() {
        return this.n;
    }

    public String getText() {
        return this.c;
    }

    public int getUMImageScale(UMImage uMImage) {
        return a.a(uMImage);
    }

    public UMEmoji getUmEmoji() {
        return this.e;
    }

    public UMMin getUmMin() {
        return this.g;
    }

    public UMWeb getUmWeb() {
        return this.i;
    }

    public UMVideo getVideo() {
        return this.d;
    }

    public UMImage[] getmImages() {
        return this.b;
    }

    public int getmStyle() {
        return this.l;
    }

    public String objectSetDescription(BaseMediaObject baseMediaObject) {
        if (TextUtils.isEmpty(baseMediaObject.getDescription())) {
            return "这里是描述";
        }
        String description = baseMediaObject.getDescription();
        return description.length() > 1024 ? description.substring(0, 1024) : description;
    }

    public byte[] objectSetMInAppThumb(BaseMediaObject baseMediaObject) {
        if (baseMediaObject.getThumbImage() != null) {
            if (this.o != null) {
                UMImage thumbImage = baseMediaObject.getThumbImage();
                if (thumbImage == null) {
                    return DefaultClass.getBytes();
                }
                byte[] asBinImage = thumbImage.asBinImage();
                return (asBinImage == null || a.a(thumbImage) > this.WX_MIN_LIMIT) ? this.o.compressThumb(asBinImage) : asBinImage;
            }
            byte[] a = a.a(baseMediaObject.getThumbImage().asBinImage(), this.WX_MIN_LIMIT, Bitmap.CompressFormat.JPEG);
            if (a != null && a.length > 0) {
                return a;
            }
            SLog.E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return a;
        }
        return DefaultClass.getBytes();
    }

    public String objectSetText(String str, int i) {
        return TextUtils.isEmpty(str) ? "这里是描述" : str.length() > i ? str.substring(0, i) : str;
    }

    public byte[] objectSetThumb(BaseMediaObject baseMediaObject) {
        if (baseMediaObject.getThumbImage() != null) {
            if (this.o != null) {
                UMImage thumbImage = baseMediaObject.getThumbImage();
                if (thumbImage == null) {
                    return DefaultClass.getBytes();
                }
                byte[] asBinImage = thumbImage.asBinImage();
                return (asBinImage == null || a.a(thumbImage) > this.THUMB_LIMIT) ? this.o.compressThumb(asBinImage) : asBinImage;
            }
            byte[] a = a.a(baseMediaObject.getThumbImage(), this.THUMB_LIMIT);
            if (a != null && a.length > 0) {
                return a;
            }
            SLog.E(UmengText.IMAGE.SHARECONTENT_THUMB_ERROR);
            return b();
        }
        return b();
    }

    public String objectSetTitle(BaseMediaObject baseMediaObject) {
        if (TextUtils.isEmpty(baseMediaObject.getTitle())) {
            return "这里是标题";
        }
        String title = baseMediaObject.getTitle();
        return title.length() > 512 ? title.substring(0, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) : title;
    }

    public void setCompressListener(CompressListener compressListener) {
        this.o = compressListener;
    }

    public void setImage(UMImage uMImage) {
        this.a = uMImage;
    }

    public void setMusic(UMusic uMusic) {
        this.f = uMusic;
    }

    public void setText(String str) {
        this.c = str;
    }

    public void setVideo(UMVideo uMVideo) {
        this.d = uMVideo;
    }

    public String subString(String str, int i) {
        return (!TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    public String objectSetText(String str) {
        return objectSetText(str, 10240);
    }
}
