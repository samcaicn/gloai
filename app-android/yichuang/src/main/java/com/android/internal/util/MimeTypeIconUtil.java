package com.android.internal.util;

import android.R;
import android.content.ContentResolver;
import android.provider.oplus.Telephony;
import android.telephony.PhoneNumberUtilsExtImpl;
import com.motion.core.utils.MimeType;
import com.oplus.app.OplusHansFreezeManager;
import com.oplus.oms.split.common.SplitConstants;
import com.oplus.util.OplusResolverIntentUtil;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MimeTypeIconUtil {
    private static final String APK_MIME_TYPE = "application/vnd.android.package-archive";
    private static final Map<String, String> EXTENSION_TO_MIMETYPE_MAP = new HashMap();
    private static final String FOLDER_MIME_TYPE = "inode/directory";
    private static final String IC_DOC_UNKNOWN = "application/ic.doc.unknown";
    private static final String NUMBER_MATCHES = ".*\\.apk\\.[0-9]+$";

    static {
        add("text/plain", OplusResolverIntentUtil.DEFAULT_APP_TEXT);
        add("chemical/x-chemdraw", "chm");
        add("text/x-expandedbook", "ebk2");
        add("text/x-expandedbook", "ebk3");
        add("application/x-mobipocket-ebook", "mobi");
        add("application/epub+zip", "epub");
        add("application/lrc", "lrc");
        add("text/html", "html");
        add("text/html", "htm");
        add("audio/mpeg", "mp3");
        add("audio/mpeg", "mpga");
        add("audio/mp4", "m4a");
        add("audio/x-wav", "wav");
        add("audio/amr", "amr");
        add("audio/amr-wb", "awb");
        add("audio/x-ms-wma", "wma");
        add("audio/ogg", "ogg");
        add("audio/ogg", "oga");
        add("audio/aac", "aac");
        add("audio/x-matroska", "mka");
        add("audio/flac", "flac");
        add("audio/sp-midi", Telephony.Mms.Part.MSG_ID);
        add("audio/midi", "midi");
        add("audio/midi", "xmf");
        add("audio/midi", "rtttl");
        add("audio/sp-midi", "smf");
        add("audio/imelody", "imy");
        add("audio/midi", "rtx");
        add("audio/midi", "ota");
        add("audio/mobile-xmf", "mxmf");
        add("audio/x-ape", "ape");
        add("audio/mpeg", "mp2");
        add("audio/cue", "cue");
        add("audio/x-pn-realaudio", "ra");
        add("audio/vnd.dts", "dts");
        add("audio/midi", "omc3");
        add("audio/midi", "alm3");
        add("audio/midi", "alm4");
        add("audio/x-dsf", "dsf");
        add("audio/x-dff", "dff");
        add("audio/eac3", "ec3");
        add("audio/midi", "o-alm4");
        add("audio/midi", "o-alm5");
        add("audio/midi", "o-alm6");
        add("audio/midi", "o-alm7");
        add("video/mp4", "mp4");
        add(MimeType.MIME_TYPE_VIDEO_MPG, "mpg");
        add(MimeType.MIME_TYPE_VIDEO_MPG, "mpe");
        add(MimeType.MIME_TYPE_VIDEO_MPG, "mpeg");
        add(MimeType.MIME_TYPE_VIDEO_MOV, Telephony.BaseMmsColumns.QUOTAS);
        add(MimeType.MIME_TYPE_VIDEO_MOV, "mov");
        add(MimeType.MIME_TYPE_VIDEO_AVI, "avi");
        add("video/mp4", "m4v");
        add("video/x-ms-wmv", "wmv");
        add(MimeType.MIME_TYPE_VIDEO_WEBM, "webm");
        add(MimeType.MIME_TYPE_VIDEO_FLV, "flv");
        add(MimeType.MIME_TYPE_VIDEO_3GP, "3gp");
        add("video/dv", "dl");
        add("video/dv", "dif");
        add("video/dv", "dv");
        add("video/fli", "fli");
        add("video/mp2ts", "ts");
        add("video/x-ms-vob", "vob");
        add("video/vnd.mpegurl", "mxu");
        add("video/x-la-asf", "lsf");
        add("video/x-la-asf", "lsx");
        add(MimeType.MIME_TYPE_VIDEO_MKV, "mkv");
        add("video/x-mng", "mng");
        add("video/x-ms-asf", "asf");
        add("video/x-ms-asf", "asx");
        add("video/x-ms-wm", "wm");
        add("video/x-ms-wmv", "wmv");
        add("video/x-ms-wmx", "wmx");
        add("video/x-ms-wvx", "wvx");
        add("video/x-sgi-movie", "movie");
        add("video/x-webex", "wrf");
        add("video/x-webex", "navi");
        add("video/x-webex", "ram");
        add("video/mp4", "f4v");
        add("video/x-pn-realvideo", "rmvb");
        add("video/x-pn-realvideo", OplusHansFreezeManager.FREEZE_TYPE_RM);
        add("video/x-pn-realvideo", "qsv");
        add(MimeType.MIME_TYPE_VIDEO_MPG, "mpeg1");
        add(MimeType.MIME_TYPE_VIDEO_MPG, "mpeg2");
        add("video/divx", "divx");
        add("video/divx", "xvid");
        add("video/divx", "mod");
        add("video/3gpp2", "3g2");
        add("image/jpeg", "jpg");
        add("image/jpeg", "jpeg");
        add(MimeType.MIME_TYPE_IMAGE_GIF, "gif");
        add(MimeType.MIME_TYPE_IMAGE_PNG, "png");
        add(MimeType.MIME_TYPE_IMAGE_MICROSOFT_BMP, "bmp");
        add(MimeType.MIME_TYPE_IMAGE_WEBP, "webp");
        add("image/vnd.wap.wbmp", "wbmp");
        add(MimeType.MIME_TYPE_IMAGE_HEIF, "heic");
        add(MimeType.MIME_TYPE_IMAGE_TIFF, "tif");
        add(MimeType.MIME_TYPE_IMAGE_TIFF, "tiff");
        add(MimeType.MIME_TYPE_IMAGE_ICON, "ico");
        add("image/svg+xml", "svg");
        add("image/svg+xml", "svgz");
        add(MimeType.MIME_TYPE_IMAGE_RAW, "dng");
        add("image/x-canon-cr2", "cr2");
        add("image/x-nikon-nef", "nef");
        add("image/x-nikon-nrw", "nrw");
        add("image/x-sony-arw", "arw");
        add("image/x-panasonic-rw2", "rw2");
        add("image/x-olympus-orf", "orf");
        add("image/x-pentax-pef", "pef");
        add("image/x-samsung-srw", "srw");
        add("image/x-samsung-srw", "gltf");
        add("image/x-samsung-srw", "glb");
        add("image/x-fuji-raf", "raf");
        add("application/pdf", OplusResolverIntentUtil.DEFAULT_APP_PDF);
        add("application/msword", "doc");
        add("application/vnd.openxmlformats-officedocument.wordprocessingml.document", "docx");
        add("application/vnd.openxmlformats-officedocument.wordprocessingml.template", "dotx");
        add("application/vnd.ms-word.document.macroEnabled.12", "docm");
        add("application/vnd.ms-word.template.macroEnabled.12", "dotm");
        add("application/vnd.ms-works", "wps");
        add("application/vnd.ms-works", "wpss");
        add("application/vnd.ms-works", "wpt");
        add("application/x-ofd", "ofd");
        add("application/vnd.ms-excel", "xls");
        add("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx");
        add("application/vnd.ms-excel", "et");
        add("application/vnd.ms-excel", "ett");
        add("application/vnd.ms-excel", "ets");
        add("application/vnd.openxmlformats-officedocument.spreadsheetml.template", "xltx");
        add("application/vnd.ms-excel.sheet.macroEnabled.12", "xlsm");
        add("application/vnd.ms-excel.template.macroEnabled.12", "xltm");
        add("application/vnd.ms-excel", "csv");
        add("application/vnd.ms-powerpoint", OplusResolverIntentUtil.DEFAULT_APP_PPT);
        add("application/vnd.ms-powerpoint", "pot");
        add("application/vnd.ms-powerpoint", "ppa");
        add("application/vnd.ms-powerpoint", "pps");
        add("application/vnd.ms-powerpoint", "pwz");
        add("application/vnd.ms-powerpoint", "dpt");
        add("application/vnd.ms-powerpoint.presentation.macroenabled.12", "pptm");
        add("application/vnd.ms-powerpoint.slideshow.macroenabled.12", "ppsm");
        add("application/vnd.ms-powerpoint.template.macroenabled.12", "potm");
        add("application/vnd.ms-powerpoint", "dps");
        add("application/vnd.ms-powerpoint", "dpss");
        add("application/vnd.openxmlformats-officedocument.presentationml.presentation", "pptx");
        add("application/x-xmind", "xmind");
        add("application/x-7z-compressed", "7z");
        add("application/rar", "rar");
        add("application/java-archive", "jar");
        add("application/zip", "zip");
        add("application/gzip", "gz");
        add("application/x-gtar-compressed", "tgz");
        add("image/vnd.dwg", "dwg");
        add("image/vnd.dwg", "dwt");
        add("image/vnd.dxf", "dxf");
        add("application/pgp-keys", "key");
        add("application/vnd.apple.pages", "pages");
        add("application/vnd.apple.numbers", "numbers");
        add(APK_MIME_TYPE, SplitConstants.KEY_APK);
        add("text/x-vcard", "vcf");
        add("application/x-theme", "theme");
        add("application/x-bittorrent", "torrent");
        add("text/calendar", "ics");
        add("text/x-vcalendar", "vcs");
        add("application/x-vmsc", "vmsc");
        add("image/x-photoshop", "psd");
        add("application/postscript", "ai");
        add("application/x-msdos-program", "exe");
        add("application/x-apple-diskimage", "dmg");
        add("application/vnd.visio", "vsd");
        add("application/vnd.visio", "vsdm");
        add("application/vnd.visio", "vsdx");
        add("application/vnd.visio", "vss");
        add("application/vnd.visio", "vst");
        add("application/vnd.visio", "vstm");
        add("application/vnd.visio", "vstx");
        add("text/markdown", "md");
        add("text/javascript", "js");
    }

    private static void add(String mimeType, String extension) {
        EXTENSION_TO_MIMETYPE_MAP.put(extension, mimeType);
    }

    public static String getContentTypeFor(String filePath) {
        String ext;
        if (filePath == null || filePath.isEmpty()) {
            return null;
        }
        if (filePath.endsWith("/")) {
            return FOLDER_MIME_TYPE;
        }
        int slashIndex = filePath.lastIndexOf(47);
        String filename = filePath;
        if (slashIndex >= 0) {
            filename = filePath.substring(slashIndex);
        }
        int dotIndex = filename.lastIndexOf(46);
        if (dotIndex >= 0 && (ext = filename.substring(dotIndex + 1)) != null) {
            boolean isApkExtension = filename.matches(NUMBER_MATCHES);
            if (isApkExtension) {
                return APK_MIME_TYPE;
            }
            return guessMimeTypeFromExtension(ext);
        }
        return IC_DOC_UNKNOWN;
    }

    private static final String guessMimeTypeFromExtension(String extension) {
        if (extension == null || extension.isEmpty()) {
            return null;
        }
        String mimeType = EXTENSION_TO_MIMETYPE_MAP.get(toLowerCase(extension));
        return mimeType != null ? mimeType : IC_DOC_UNKNOWN;
    }

    private static String toLowerCase(String s) {
        return s.toLowerCase(Locale.ROOT);
    }

    public static ContentResolver.MimeTypeInfo getTypeInfo(String mimeType) {
        ContentResolver.MimeTypeInfo res;
        String mimeTypeTmp = mimeType.toLowerCase(Locale.US);
        synchronized (MimeIconUtils.getWrapper().getCache()) {
            res = (ContentResolver.MimeTypeInfo) MimeIconUtils.getWrapper().getCache().get(mimeTypeTmp);
            if (res == null) {
                res = getTypeInfoInternal(mimeTypeTmp);
                MimeIconUtils.getWrapper().getCache().put(mimeTypeTmp, res);
            }
        }
        return res;
    }

    private static ContentResolver.MimeTypeInfo getTypeInfoInternal(String mimeType) {
        ContentResolver.MimeTypeInfo res = buildTypeInfo(mimeType);
        if (res == null) {
            return MimeIconUtils.getTypeInfo(mimeType);
        }
        return res;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static ContentResolver.MimeTypeInfo buildTypeInfo(String mimeType) {
        char c;
        switch (mimeType.hashCode()) {
            case -2091360962:
                if (mimeType.equals("image/vnd.dwg")) {
                    c = 'd';
                    break;
                }
                c = 65535;
                break;
            case -2091360932:
                if (mimeType.equals("image/vnd.dxf")) {
                    c = 'e';
                    break;
                }
                c = 65535;
                break;
            case -2071056260:
                if (mimeType.equals("application/x-gtar-compressed")) {
                    c = 'c';
                    break;
                }
                c = 65535;
                break;
            case -2008589971:
                if (mimeType.equals("application/epub+zip")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1930021710:
                if (mimeType.equals("audio/x-ms-wma")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1883384795:
                if (mimeType.equals("video/x-la-asf")) {
                    c = '+';
                    break;
                }
                c = 65535;
                break;
            case -1875291391:
                if (mimeType.equals("image/x-fuji-raf")) {
                    c = 'J';
                    break;
                }
                c = 65535;
                break;
            case -1838132266:
                if (mimeType.equals("video/x-ms-asf")) {
                    c = '.';
                    break;
                }
                c = 65535;
                break;
            case -1838112213:
                if (mimeType.equals("video/x-ms-vob")) {
                    c = ')';
                    break;
                }
                c = 65535;
                break;
            case -1838111294:
                if (mimeType.equals("video/x-ms-wmv")) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case -1838111292:
                if (mimeType.equals("video/x-ms-wmx")) {
                    c = '0';
                    break;
                }
                c = 65535;
                break;
            case -1838111013:
                if (mimeType.equals("video/x-ms-wvx")) {
                    c = '1';
                    break;
                }
                c = 65535;
                break;
            case -1664118616:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_3GP)) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case -1662656741:
                if (mimeType.equals("video/divx")) {
                    c = '5';
                    break;
                }
                c = 65535;
                break;
            case -1662382439:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_MPG)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -1662095187:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_WEBM)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case -1653115602:
                if (mimeType.equals("application/vnd.ms-excel.sheet.macroenabled.12")) {
                    c = 'V';
                    break;
                }
                c = 65535;
                break;
            case -1635437028:
                if (mimeType.equals("image/x-samsung-srw")) {
                    c = 'I';
                    break;
                }
                c = 65535;
                break;
            case -1606874997:
                if (mimeType.equals("audio/amr-wb")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1594371159:
                if (mimeType.equals("image/x-sony-arw")) {
                    c = 'E';
                    break;
                }
                c = 65535;
                break;
            case -1506009513:
                if (mimeType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.template")) {
                    c = 'U';
                    break;
                }
                c = 65535;
                break;
            case -1487464690:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_HEIF)) {
                    c = '=';
                    break;
                }
                c = 65535;
                break;
            case -1487394660:
                if (mimeType.equals("image/jpeg")) {
                    c = '7';
                    break;
                }
                c = 65535;
                break;
            case -1487103447:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_TIFF)) {
                    c = '>';
                    break;
                }
                c = 65535;
                break;
            case -1487018032:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_WEBP)) {
                    c = PhoneNumberUtilsExtImpl.WAIT;
                    break;
                }
                c = 65535;
                break;
            case -1423313290:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_RAW)) {
                    c = 'A';
                    break;
                }
                c = 65535;
                break;
            case -1348225767:
                if (mimeType.equals("application/x-ofd")) {
                    c = 'R';
                    break;
                }
                c = 65535;
                break;
            case -1316997243:
                if (mimeType.equals("application/vnd.visio")) {
                    c = 't';
                    break;
                }
                c = 65535;
                break;
            case -1294595255:
                if (mimeType.equals(FOLDER_MIME_TYPE)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1293459259:
                if (mimeType.equals("application/vnd.ms-word.document.macroenabled.12")) {
                    c = 'O';
                    break;
                }
                c = 65535;
                break;
            case -1248338338:
                if (mimeType.equals("application/lrc")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1248334925:
                if (mimeType.equals("application/pdf")) {
                    c = 'K';
                    break;
                }
                c = 65535;
                break;
            case -1248333084:
                if (mimeType.equals("application/rar")) {
                    c = '_';
                    break;
                }
                c = 65535;
                break;
            case -1248325150:
                if (mimeType.equals("application/zip")) {
                    c = 'a';
                    break;
                }
                c = 65535;
                break;
            case -1178209489:
                if (mimeType.equals("application/vnd.apple.pages")) {
                    c = 'g';
                    break;
                }
                c = 65535;
                break;
            case -1095881539:
                if (mimeType.equals("application/vnd.ms-powerpoint.slideshow.macroenabled.12")) {
                    c = 'Z';
                    break;
                }
                c = 65535;
                break;
            case -1095064472:
                if (mimeType.equals("audio/vnd.dts")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -1082243251:
                if (mimeType.equals("text/html")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1073633483:
                if (mimeType.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation")) {
                    c = '\\';
                    break;
                }
                c = 65535;
                break;
            case -1071817359:
                if (mimeType.equals("application/vnd.ms-powerpoint")) {
                    c = 'X';
                    break;
                }
                c = 65535;
                break;
            case -1050893613:
                if (mimeType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                    c = 'M';
                    break;
                }
                c = 65535;
                break;
            case -985160897:
                if (mimeType.equals("image/x-panasonic-rw2")) {
                    c = 'F';
                    break;
                }
                c = 65535;
                break;
            case -982235073:
                if (mimeType.equals("audio/mobile-xmf")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case -958424608:
                if (mimeType.equals("text/calendar")) {
                    c = 'm';
                    break;
                }
                c = 65535;
                break;
            case -879267568:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_GIF)) {
                    c = '8';
                    break;
                }
                c = 65535;
                break;
            case -879258763:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_PNG)) {
                    c = '9';
                    break;
                }
                c = 65535;
                break;
            case -878977693:
                if (mimeType.equals("application/vnd.ms-excel.template.macroenabled.12")) {
                    c = 'W';
                    break;
                }
                c = 65535;
                break;
            case -794081673:
                if (mimeType.equals("audio/x-pn-realaudio")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -586703928:
                if (mimeType.equals("audio/x-ape")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -586701354:
                if (mimeType.equals("audio/x-dff")) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case -586700951:
                if (mimeType.equals("audio/x-dsf")) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case -586683234:
                if (mimeType.equals("audio/x-wav")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -533161071:
                if (mimeType.equals("text/markdown")) {
                    c = 'u';
                    break;
                }
                c = 65535;
                break;
            case -523973750:
                if (mimeType.equals("application/postscript")) {
                    c = 'q';
                    break;
                }
                c = 65535;
                break;
            case -442250929:
                if (mimeType.equals("video/x-sgi-movie")) {
                    c = '2';
                    break;
                }
                c = 65535;
                break;
            case -387023398:
                if (mimeType.equals("audio/x-matroska")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -366307023:
                if (mimeType.equals("application/vnd.ms-excel")) {
                    c = 'S';
                    break;
                }
                c = 65535;
                break;
            case -349937156:
                if (mimeType.equals("application/vnd.ms-works")) {
                    c = 'Q';
                    break;
                }
                c = 65535;
                break;
            case -344963113:
                if (mimeType.equals("video/x-pn-realvideo")) {
                    c = '4';
                    break;
                }
                c = 65535;
                break;
            case -334364105:
                if (mimeType.equals("application/x-bittorrent")) {
                    c = 'l';
                    break;
                }
                c = 65535;
                break;
            case -332763809:
                if (mimeType.equals("image/x-pentax-pef")) {
                    c = 'H';
                    break;
                }
                c = 65535;
                break;
            case -237688967:
                if (mimeType.equals("text/x-expandedbook")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -227171396:
                if (mimeType.equals("image/svg+xml")) {
                    c = '@';
                    break;
                }
                c = 65535;
                break;
            case -107252314:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_MOV)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case -48069494:
                if (mimeType.equals("video/3gpp2")) {
                    c = '6';
                    break;
                }
                c = 65535;
                break;
            case -43923783:
                if (mimeType.equals("application/gzip")) {
                    c = 'b';
                    break;
                }
                c = 65535;
                break;
            case 5703450:
                if (mimeType.equals("video/mp2ts")) {
                    c = '(';
                    break;
                }
                c = 65535;
                break;
            case 13915911:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_FLV)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case 13922685:
                if (mimeType.equals("video/x-mng")) {
                    c = '-';
                    break;
                }
                c = 65535;
                break;
            case 65167651:
                if (mimeType.equals("application/vnd.ms-powerpoint.template.macroenabled.12")) {
                    c = '[';
                    break;
                }
                c = 65535;
                break;
            case 81142075:
                if (mimeType.equals(APK_MIME_TYPE)) {
                    c = 'i';
                    break;
                }
                c = 65535;
                break;
            case 161240468:
                if (mimeType.equals("application/x-mobipocket-ebook")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 187078282:
                if (mimeType.equals("audio/aac")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 187078669:
                if (mimeType.equals("audio/amr")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 187080826:
                if (mimeType.equals("audio/cue")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 187090232:
                if (mimeType.equals("audio/mp4")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 187091926:
                if (mimeType.equals("audio/ogg")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 226441056:
                if (mimeType.equals("audio/imelody")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 262346941:
                if (mimeType.equals("text/x-vcalendar")) {
                    c = 'n';
                    break;
                }
                c = 65535;
                break;
            case 302189274:
                if (mimeType.equals("vnd.android.document/directory")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 394650567:
                if (mimeType.equals("application/pgp-keys")) {
                    c = 'f';
                    break;
                }
                c = 65535;
                break;
            case 415064821:
                if (mimeType.equals("application/vnd.apple.numbers")) {
                    c = 'h';
                    break;
                }
                c = 65535;
                break;
            case 437596767:
                if (mimeType.equals("image/x-photoshop")) {
                    c = 'p';
                    break;
                }
                c = 65535;
                break;
            case 494895412:
                if (mimeType.equals("video/x-ms-wm")) {
                    c = '/';
                    break;
                }
                c = 65535;
                break;
            case 501428239:
                if (mimeType.equals("text/x-vcard")) {
                    c = 'j';
                    break;
                }
                c = 65535;
                break;
            case 503763934:
                if (mimeType.equals("video/x-webex")) {
                    c = '3';
                    break;
                }
                c = 65535;
                break;
            case 545737560:
                if (mimeType.equals("audio/sp-midi")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 741270252:
                if (mimeType.equals("image/vnd.wap.wbmp")) {
                    c = '<';
                    break;
                }
                c = 65535;
                break;
            case 817335912:
                if (mimeType.equals("text/plain")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 904647503:
                if (mimeType.equals("application/msword")) {
                    c = 'L';
                    break;
                }
                c = 65535;
                break;
            case 919853812:
                if (mimeType.equals("video/vnd.mpegurl")) {
                    c = '*';
                    break;
                }
                c = 65535;
                break;
            case 978595397:
                if (mimeType.equals("application/x-msdos-program")) {
                    c = 'r';
                    break;
                }
                c = 65535;
                break;
            case 1060806194:
                if (mimeType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.template")) {
                    c = PhoneNumberUtilsExtImpl.WILD;
                    break;
                }
                c = 65535;
                break;
            case 1151341222:
                if (mimeType.equals("video/dv")) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case 1154890011:
                if (mimeType.equals("application/x-vmsc")) {
                    c = 'o';
                    break;
                }
                c = 65535;
                break;
            case 1176892386:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_ICON)) {
                    c = '?';
                    break;
                }
                c = 65535;
                break;
            case 1283455191:
                if (mimeType.equals("application/x-apple-diskimage")) {
                    c = 's';
                    break;
                }
                c = 65535;
                break;
            case 1331836736:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_AVI)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case 1331841231:
                if (mimeType.equals("video/fli")) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case 1331848029:
                if (mimeType.equals("video/mp4")) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 1378106698:
                if (mimeType.equals("image/x-olympus-orf")) {
                    c = 'G';
                    break;
                }
                c = 65535;
                break;
            case 1383644708:
                if (mimeType.equals("application/vnd.ms-word.template.macroenabled.12")) {
                    c = 'P';
                    break;
                }
                c = 65535;
                break;
            case 1439842933:
                if (mimeType.equals("application/x-theme")) {
                    c = 'k';
                    break;
                }
                c = 65535;
                break;
            case 1443689846:
                if (mimeType.equals("application/x-xmind")) {
                    c = ']';
                    break;
                }
                c = 65535;
                break;
            case 1454024983:
                if (mimeType.equals("application/x-7z-compressed")) {
                    c = '^';
                    break;
                }
                c = 65535;
                break;
            case 1496903267:
                if (mimeType.equals("chemical/x-chemdraw")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (mimeType.equals("audio/eac3")) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 1504619009:
                if (mimeType.equals("audio/flac")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1504824762:
                if (mimeType.equals("audio/midi")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 1504831518:
                if (mimeType.equals("audio/mpeg")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1544502791:
                if (mimeType.equals(MimeType.MIME_TYPE_IMAGE_MICROSOFT_BMP)) {
                    c = ':';
                    break;
                }
                c = 65535;
                break;
            case 1750539587:
                if (mimeType.equals("application/vnd.ms-powerpoint.presentation.macroenabled.12")) {
                    c = 'Y';
                    break;
                }
                c = 65535;
                break;
            case 1993842850:
                if (mimeType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
                    c = 'T';
                    break;
                }
                c = 65535;
                break;
            case 2039520277:
                if (mimeType.equals(MimeType.MIME_TYPE_VIDEO_MKV)) {
                    c = PhoneNumberUtilsExtImpl.PAUSE;
                    break;
                }
                c = 65535;
                break;
            case 2049276534:
                if (mimeType.equals("application/java-archive")) {
                    c = '`';
                    break;
                }
                c = 65535;
                break;
            case 2099152104:
                if (mimeType.equals("image/x-nikon-nef")) {
                    c = 'D';
                    break;
                }
                c = 65535;
                break;
            case 2099152524:
                if (mimeType.equals("image/x-nikon-nrw")) {
                    c = 'C';
                    break;
                }
                c = 65535;
                break;
            case 2111234748:
                if (mimeType.equals("image/x-canon-cr2")) {
                    c = 'B';
                    break;
                }
                c = 65535;
                break;
            case 2132236175:
                if (mimeType.equals("text/javascript")) {
                    c = 'v';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851085, R.string.permlab_readPhoneNumbers, -1);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851081, R.string.permlab_readPhoneNumbers, -1);
            case 7:
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851091, R.string.permlab_readPhoneNumbers, -1);
            case '\b':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851086, R.string.permlab_readInstallSessions, -1);
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851076, R.string.permlab_readCallLog, -1);
            case 30:
            case 31:
            case ' ':
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851103, R.string.permlab_recordAudio, -1);
            case '7':
            case '8':
            case '9':
            case ':':
            case ';':
            case '<':
            case '=':
            case '>':
            case '?':
            case '@':
            case 'A':
            case 'B':
            case 'C':
            case 'D':
            case 'E':
            case 'F':
            case 'G':
            case 'H':
            case 'I':
            case 'J':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851088, R.string.permlab_readSyncSettings, -1);
            case 'K':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851096, R.string.permlab_readInstallSessions, -1);
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851106, R.string.permlab_readInstallSessions, -1);
            case 'R':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851094, R.string.permlab_readPhoneNumbers, -1);
            case 'S':
            case 'T':
            case 'U':
            case 'V':
            case 'W':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851083, R.string.permlab_receiveSms, -1);
            case 'X':
            case 'Y':
            case 'Z':
            case '[':
            case '\\':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851097, R.string.permlab_receiveBootCompleted, -1);
            case ']':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851107, R.string.permlab_readPhoneNumbers, -1);
            case '^':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851073, R.string.permlab_readContacts, -1);
            case '_':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851099, R.string.permlab_readContacts, -1);
            case '`':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851087, R.string.permlab_readContacts, -1);
            case 'a':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851108, R.string.permlab_readContacts, -1);
            case 'b':
            case 'c':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851101, R.string.permlab_readContacts, -1);
            case 'd':
            case 'e':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851077, R.string.permlab_readPhoneNumbers, -1);
            case 'f':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851090, R.string.permlab_readPhoneState, -1);
            case 'g':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851095, R.string.permlab_readPhoneNumbers, -1);
            case 'h':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851093, R.string.permlab_readPhoneNumbers, -1);
            case 'i':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851075, R.string.permlab_readCalendar, -1);
            case 'j':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851079, R.string.permlab_readPhoneState, -1);
            case 'k':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851100, R.string.permlab_readPhoneNumbers, -1);
            case 'l':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851082, R.string.permlab_readPhoneNumbers, -1);
            case 'm':
            case 'n':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851078, R.string.permlab_readPhoneState, -1);
            case 'o':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851105, R.string.permlab_readPhoneNumbers, -1);
            case 'p':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851098, R.string.permlab_readPhoneNumbers, -1);
            case 'q':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851074, R.string.permlab_readPhoneNumbers, -1);
            case 'r':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851084, R.string.permlab_readPhoneNumbers, -1);
            case 's':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851080, R.string.permlab_readContacts, -1);
            case 't':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851104, R.string.permlab_readPhoneNumbers, -1);
            case 'u':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851092, R.string.permlab_readPhoneNumbers, -1);
            case 'v':
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851089, R.string.permlab_readInstallSessions, -1);
            default:
                return MimeIconUtils.getWrapper().buildTypeInfo(mimeType, 201851102, R.string.permlab_readPhoneState, -1);
        }
    }
}
