package com.yunke.whats4b.util;
 class MediaPlayerUtils$1 implements android.media.MediaPlayer$OnPreparedListener {
    final synthetic com.yunke.whats4b.util.MediaPlayerUtils this$0;

    MediaPlayerUtils$1(com.yunke.whats4b.util.MediaPlayerUtils p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onPrepared(android.media.MediaPlayer p2)
    {
        com.yunke.util.YunkeLog.d("MediaPlayerUtils", "录音文件准备");
        if (com.yunke.whats4b.util.MediaPlayerUtils.access$000(this.this$0) != null) {
            com.yunke.whats4b.util.MediaPlayerUtils.access$000(this.this$0).start();
        }
        return;
    }
}
