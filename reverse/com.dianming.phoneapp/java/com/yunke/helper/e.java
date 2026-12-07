package com.yunke.helper;
public class e {

    public e()
    {
        return;
    }

    public static java.util.List a(java.util.List p2, String p3)
    {
        if ((p3 != null) && (p3.length() >= 11)) {
            java.util.regex.Matcher v3_1 = java.util.regex.Pattern.compile("((13[0-9])|(14[5|7])|(15([0-3]|[5-9]))|(17[013678])|(18[0,5-9]))\\d{8}").matcher(p3.replaceAll("[\r\n]", ""));
            while (v3_1.find()) {
                v3_1.group();
                p2.add(new com.yunke.common.net.request.AddPhoneBody().setPhone(v3_1.group()));
            }
        }
        return p2;
    }

    public static void b(String p1)
    {
        java.io.File v0_1 = new java.io.File(p1);
        if (v0_1.isFile()) {
            if (!v0_1.delete()) {
                v0_1.getPath();
            } else {
                v0_1.getPath();
                return;
            }
        }
        return;
    }

    public static void c(android.app.Activity p3, int p4)
    {
        int v0_0 = 1;
        com.luck.picture.lib.PictureSelector.create(p3).openCamera(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(v0_0).previewImage(v0_0).previewVideo(v0_0).withAspectRatio(5, 2).enablePreviewAudio(v0_0).isCamera(1).isZoomAnim(1).enableCrop(1).compress(1).synOrAsy(1).glideOverride(160, 160).isGif(0).freeStyleCropEnabled(1).openClickSound(0).minimumCompressSize(32).forResult(p4);
        return;
    }
}
