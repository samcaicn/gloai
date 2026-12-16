package java.net;

import libcore.content.type.MimeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
class DefaultFileNameMap implements FileNameMap {
    DefaultFileNameMap() {
    }

    @Override // java.net.FileNameMap
    public String getContentTypeFor(String filename) {
        int fragmentIndex = filename.indexOf(35);
        if (fragmentIndex >= 0) {
            filename = filename.substring(0, fragmentIndex);
        }
        if (filename.endsWith("/")) {
            return "text/html";
        }
        int slashIndex = filename.lastIndexOf(47);
        if (slashIndex >= 0) {
            filename = filename.substring(slashIndex);
        }
        MimeMap mimeMap = MimeMap.getDefault();
        int dotIndex = -1;
        do {
            String ext = filename.substring(dotIndex + 1);
            String result = mimeMap.guessMimeTypeFromExtension(ext);
            if (result != null && (slashIndex < 0 || dotIndex >= 0)) {
                return result;
            }
            dotIndex = filename.indexOf(46, dotIndex + 1);
        } while (dotIndex >= 0);
        return null;
    }
}
