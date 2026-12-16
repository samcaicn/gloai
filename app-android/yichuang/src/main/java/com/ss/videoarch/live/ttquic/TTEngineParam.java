package com.ss.videoarch.live.ttquic;

import android.os.Environment;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTEngineParam {
    public static final String DEFAULT_AGENT_NAME = "ttplayer-live";
    public static final int DEFAULT_CACHE_MAX_SIZE = 209715200;
    public static final String DEFAULT_CACHE_PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + Environment.DIRECTORY_DOWNLOADS;
    public static final int DEFAULT_LOG_LEVEL = 2;
    public String agentName = DEFAULT_AGENT_NAME;
    public String cachePath = DEFAULT_CACHE_PATH;
    public int cacheMaxSize = 209715200;
    public int logLevel = 2;
}
