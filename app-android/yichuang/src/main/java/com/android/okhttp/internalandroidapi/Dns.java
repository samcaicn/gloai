package com.android.okhttp.internalandroidapi;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public interface Dns {
    List<InetAddress> lookup(String str) throws UnknownHostException;
}
